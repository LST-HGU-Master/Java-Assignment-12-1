/**
 * クラス ProgC1
 * 
 *このコードは与えられたものをそのまま使う
 */
public class ProgC1 {
    public static void main(String[] args) {
        GuildCard card = new GuildCard();
        card.rawId = "ab-12cd-3456";

        System.out.println("整形後ID: " + card.getFormattedId());
        System.out.println("表示用ID: " + card.getMaskedId());
        System.out.println("元のID  : " + card.rawId);
    }
}