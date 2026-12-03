class MedianFinder {
    // En büyük elemanın üstte olduğu Heap (Çıkarma işleminde büyük olan çıkacak)
    PriorityQueue<Integer> LeftHeap = new PriorityQueue<>(Collections.reverseOrder());
    // En küçüğün üstte olduğu Heap (Çıkarma işemind eküçük olan çıkacak)
    PriorityQueue<Integer> RightHeap = new PriorityQueue<>();

    public MedianFinder() {
        
    }
    
    public void addNum(int num) {
        // soldaki her sayı için <= sag sağlanmalı
        /* Diğer kuralımız da dizi çift elemanlıysa eşit dağılmalı
        Ortanca eleman var ise sol heap +1 fazla elemanlı olmalı*/
        // .add() de kullanilabilir ama offer() hata vermeyen türden ekleme yapar
        LeftHeap.offer(num);

        /*LeftHeap'in en büyüğünü alıp RightHeap'e (Min-Heap) geçirelim
        Bu sayede "Soldaki her şey <= Sağdaki her şey" kuralı %100 korunur */
        RightHeap.offer(LeftHeap.poll());

        if(RightHeap.size() > LeftHeap.size()){
            //Sağ taraf sayıca öne geçtiyse, RightHeap'in en küçüğünü çekip LeftHeap'e geri ver
            LeftHeap.offer(RightHeap.poll());
        }
    }
    /* 
        ÖRNEK TAKİP: Mevcut durum -> LeftHeap: [2] (tepe: 2), RightHeap: [5] (tepe: 5)
        Şimdi addNum(10) çağrıldığını düşünelim:
        
        1) LeftHeap.offer(10)  -> Left: [10, 2] (Max-Heap 10'u tepeye çıkardı), Right: [5]
        2) RightHeap.offer(LeftHeap.poll()) -> 10 soldan sökülüp sağa geçti!
           Durum: Left: [2], Right: [5, 10] (Min-Heap 5'i tepede tutuyor)
        3) if (RightHeap.size() > LeftHeap.size()) -> Sağ (2) > Sol (1) olduğu için içeri girer:
           LeftHeap.offer(RightHeap.poll()) -> Sağın en küçüğü olan 5 sola geçer.
        
        SONUÇ: LeftHeap: [5, 2] (tepe: 5), RightHeap: [10] (tepe: 10)
        Artık findMedian() çağrılırsa tek sayı olduğu için direkt LeftHeap.peek() = 5 dönecek
         */
    
    public double findMedian() {
        if(RightHeap.size() < LeftHeap.size()){
            return LeftHeap.peek(); // En üstekkini fırlatır
        }
        return (LeftHeap.peek() + RightHeap.peek()) / 2.0;
    }
}
/* ================= Bunu yazdığımda 228 ms yedi. Solutionslarda ise şu 117 ms lik çözümü buldum
   Bu çözümün çok daha hızlı olmasının sebebi yaptığı düzenleme sayısı. Ben en az 3 en fazla 5 işlem yaparken bu adam 1.5 işlem yapıyor.
   Çok çok daha hızlı oluyor böylelikle =========================*/
class MedianFinder {
// maxHeap for left side to access centermost element.
    private PriorityQueue<Integer> left = new PriorityQueue<>((a, b) -> b - a);
// minHeap for right side to access centermost element.
    private PriorityQueue<Integer> right = new PriorityQueue<>();

    public MedianFinder() { }

    public void addNum(int num) {
// Doğru olamn yere atama ve Edge Cases Kontrolleri
        if (right.isEmpty() && left.isEmpty()) // İkisi boşsa ilk eleman sol'a girsin
            left.offer(num);
        else if (right.isEmpty()) // Solda eleman var sağda yoksa eğer => num, sol'dan küçükse sol'a girsin; >= ise sağ'a girsin
            if (left.peek() > num)
                left.offer(num);
            else
                right.offer(num);
        else if (right.peek() > num) // İkisi de doluysa ve sağ'daki en küçük, num'dan büyükse sol'a girer
            left.offer(num);
        else
            right.offer(num); // İkisi de doluysa ve eğer yukardaki şart sağlanmıyorsa yani Sağ'ın en küçüğünden büüykse sağa girer
// Moves Top Element if one Queue is Larger than the Other.
      // İkisi arasındaki fark en fazla 1 olabileceği için kontrolleri +2 olark yaptık. +2 bizim için kabyl edilemez durum çünkü
        if (right.size() == left.size() + 2)
            left.offer(right.poll());
        if (right.size() + 2 == left.size())
            right.offer(left.poll());
    }

    public double findMedian() {
// Returns mean of top of left and right Queues if size is equal.
        if (left.size() == right.size())
            return (((double) right.peek() + left.peek()) / 2);
// Returns top of the Larger Heap.
      // Aralarında bir fark varsa DEMEK Kİ TEK SAYIDA ELEMAN VARDIR. Ya solun en büyüğü ya sağın en küçüğünü fırlatırız
        return right.size() > left.size() ? (double) right.peek() : (double) left.peek();
    }
}
