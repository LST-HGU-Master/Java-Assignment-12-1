import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import org.junit.jupiter.api.Test;

/**
 * 課題 12-1 GuildCard クラス 文字列操作単体テスト
 * 
 * @version (20261202)
 */
public class GuildCardTest {

    /**
     * フィールド rawId の型・アクセス修飾子・初期値（空文字列）の検証
     */
    @Test
    public void testFieldSpec() {
        try {
            Field rawId = GuildCard.class.getDeclaredField("rawId");
            assertEquals(String.class, rawId.getType(),
                "GuildCardクラスのフィールド rawId の型は String にしてください!");
            assertTrue(Modifier.isPublic(rawId.getModifiers()),
                "GuildCardクラスのフィールド rawId は public 宣言してください!");

            GuildCard card = new GuildCard();
            assertEquals("", rawId.get(card),
                "GuildCardクラスのフィールド rawId の初期値は空文字列 \"\" にしてください!");
        } catch (NoSuchFieldException e) {
            fail("GuildCardクラスにフィールド rawId が定義されていません!");
        } catch (IllegalAccessException e) {
            fail("GuildCardクラスのフィールド rawId にアクセスできません!");
        }
    }

    /**
     * public String getFormattedId() の動作および rawId 不変性の検証
     */
    @Test
    public void testGetFormattedId() {
        try {
            Method getFormattedId = GuildCard.class.getMethod("getFormattedId");
            assertEquals(String.class, getFormattedId.getReturnType(),
                "getFormattedId() の戻り値型は String にしてください!");

            GuildCard card = new GuildCard();
            card.rawId = "ab-12cd-3456";
            assertEquals("AB12CD3456", getFormattedId.invoke(card),
                "getFormattedId() の戻り値が不正です!（ハイフン除去と大文字変換ができているか確認してください）");
            assertEquals("ab-12cd-3456", card.rawId,
                "getFormattedId() の呼び出しによって元のフィールド rawId が変更されています!");

            // 別パターン（ハイフン複数・小文字混在）
            card.rawId = "xy-9-z-001";
            assertEquals("XY9Z001", getFormattedId.invoke(card),
                "ハイフンや小文字が混在するIDでの getFormattedId() の処理が不正です!");
        } catch (NoSuchMethodException e) {
            fail("GuildCardクラスに public String getFormattedId() が定義されていません!");
        } catch (IllegalAccessException e) {
            fail("GuildCardクラスの getFormattedId() が public 宣言されていません!");
        } catch (InvocationTargetException e) {
            fail("getFormattedId() の実行中に例外が発生しました: " + e.getCause());
        }
    }

    /**
     * public String getMaskedId() の通常ケースおよび rawId 不変性の検証
     */
    @Test
    public void testGetMaskedId() {
        try {
            Method getMaskedId = GuildCard.class.getMethod("getMaskedId");
            assertEquals(String.class, getMaskedId.getReturnType(),
                "getMaskedId() の戻り値型は String にしてください!");

            GuildCard card = new GuildCard();
            card.rawId = "ab-12cd-3456";
            assertEquals("******3456", getMaskedId.invoke(card),
                "getMaskedId() の戻り値が不正です!（整形後の先頭側を \"*\" でマスクし末尾4文字を残してください）");
            assertEquals("ab-12cd-3456", card.rawId,
                "getMaskedId() の呼び出しによって元のフィールド rawId が変更されています!");

            // 境界値：整形後5文字（1文字だけマスクされるケース）
            card.rawId = "a-1234";
            assertEquals("*1234", getMaskedId.invoke(card),
                "整形後5文字（\"a-1234\" -> \"A1234\"）のとき getMaskedId() は \"*1234\" を返す必要があります!");
        } catch (NoSuchMethodException e) {
            fail("GuildCardクラスに public String getMaskedId() が定義されていません!");
        } catch (IllegalAccessException e) {
            fail("GuildCardクラスの getMaskedId() が public 宣言されていません!");
        } catch (InvocationTargetException e) {
            fail("getMaskedId() の実行中に例外が発生しました: " + e.getCause());
        }
    }

    /**
     * public String getMaskedId() の境界値検証（整形後4文字以下・空文字列）
     */
    @Test
    public void testGetMaskedIdShortBoundary() {
        try {
            Method getMaskedId = GuildCard.class.getMethod("getMaskedId");

            // 境界値：ハイフンを除くとちょうど4文字（"a-b-12" -> "AB12"）
            GuildCard card4 = new GuildCard();
            card4.rawId = "a-b-12";
            assertEquals("AB12", getMaskedId.invoke(card4),
                "整形後の文字数が4文字のときは \"*\" に置き換えず \"AB12\" をそのまま返す必要があります!");

            // 3文字以下（"xy-1" -> "XY1"）
            GuildCard card3 = new GuildCard();
            card3.rawId = "xy-1";
            assertEquals("XY1", getMaskedId.invoke(card3),
                "整形後の文字数が4文字未満のときは \"*\" に置き換えず整形後の文字列をそのまま返す必要があります!");

            // 空文字列
            GuildCard cardEmpty = new GuildCard();
            assertEquals("", getMaskedId.invoke(cardEmpty),
                "rawId が空文字列のときは例外を出さずに空文字列 \"\" を返す必要があります!");
        } catch (NoSuchMethodException e) {
            fail("GuildCardクラスに public String getMaskedId() が定義されていません!");
        } catch (IllegalAccessException e) {
            fail("GuildCardクラスの getMaskedId() が public 宣言されていません!");
        } catch (InvocationTargetException e) {
            fail("getMaskedId() の実行中に例外（IndexOutOfBoundsException等）が発生しました: " + e.getCause());
        }
    }
}