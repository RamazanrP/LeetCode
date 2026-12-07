class Solution {
    public int minimumBuckets(String hamsters) {
        int result = 0;
        // if(hamsters.contains("HHH")) return -1; Bunu yazınca 7 ms yazmayınca 5 ms idi. Gereksiz yere yoruyormuşuz bilgisayarı
        for(int i=0; i< hamsters.length(); i++){
            if(hamsters.charAt(i) == 'H'){
                if(i+1 < hamsters.length() && hamsters.charAt(i+1) == '.'){
                    result++;
                    i+=2; // H - . - H da olur H - . - . da Olur. Yani ilk .'dan sonrası fark etmez.
                          // Bu sebeple 2 indis arttırdık.
                }else if( i != 0 && hamsters.charAt(i-1) == '.'){
                    result++;
                    // Burada i arttırımı yok çünkü sağdaki tarafta kesinlikle HH vardı. 2 sonrali H için özel olarak if'e girmesini sağlamalıyız. Bu yüzden arttırım yok
                }else 
                    return -1;
            }
        }
        return result;
    }
}
