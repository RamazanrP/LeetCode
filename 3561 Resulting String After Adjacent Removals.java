class Solution {
    public String resultingString(String s) {
        /* Dairesel alfabede (z'den sonra a geliyor yani) Verilen String'de
        yan yana olan harfler ardışık sırada ise bu ikisi silinir. Silindikten sonra 
        yan yana gelen harfler de ardışık ise silinir, son hal, return edilir denmiş.
        */
        /* Stirng Java da değiştirilemez olduğu için remove() benzeri komut aradım ve
        StringBuilder diye bir şey buldum Google'da. Bunun sayesinde
        s.deleteCharAt(indis)
        diyerek harfi silebiliyormuşuz*/
        /*Silinme işlemi sonrası yan yana gelen harfleri de baz almak için şöyle düşündüm:
        "" bir sb açayım. Harf Harf soruda verilen String i içeri aktaralım.
        Eğer ab boş değilse ve sb deki son harf ile string'ten gelen harf arasında 1 VEYA 25 
        fark varsa işte o zamn o gelen harfi HİÇ ALMAYIP karşılaştırdığımız harfi de silelim.
        "adcb" stringini çok hızlı şekilde bitirmiş oluruz böylece*/
        if(s.length() == 0 || s.length() == 1) return s;
        StringBuilder sb = new StringBuilder();
        // sb.append(s[0]); bu hata veriyordu
        sb.append(s.charAt(0));
        for(int i=1; i < s.length(); i++){
            if(sb.length() != 0 && (Math.abs(sb.charAt(sb.length() - 1) - s.charAt(i)) == 1 || Math.abs(sb.charAt(sb.length() - 1) - s.charAt(i)) == 25)) {
                sb.deleteCharAt(sb.length() - 1);
                // direkt (i-1) diyemiyoruz. Güncel uzunluktan bir önceki indis e bak demeliyudik
            }else 
                sb.append(s.charAt(i));
        }
        // return sb; -> HATA VERDİ
        return sb.toString();
    }
}
