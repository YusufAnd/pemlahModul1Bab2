public class Rasional {
    private int pembilang, penyebut;
    public Rasional (){
        pembilang = 0;
        penyebut = 0;
    }
    public Rasional (int pbl, int pyb){
        pembilang = pbl;
        penyebut = pyb;
    }

    //Mengecek suatu bilangan adalah rasional atau bukan
    public boolean isRasional(){
        return (penyebut != 0);
    }

    //Menyederhanakan Bilangan Rasional
    public void Sederhana(){
        int temp, A, B;
        if (penyebut == 0) {
            return;
        }
        A = (pembilang < penyebut) ? penyebut:pembilang;
        B = (pembilang < penyebut) ? pembilang:penyebut;

        for (; B != 0;) {
            temp = A % B;
            A = B;
            B = temp;
        }

        pembilang /= A;
        penyebut /= A;
    }

    public double Cast(){
        return (penyebut == 0.0) ? 0.0 : (double) pembilang / (double) penyebut;
    }

    //Operator > 
    public boolean moreThan (Rasional A){
        return (pembilang * A.penyebut > penyebut * A.pembilang);
    }

    //Operator <
    public boolean lessThan (Rasional A){
        return (pembilang * A.penyebut < penyebut * A.pembilang);
    }

    //Operator <=
    public boolean lessThanEqual (Rasional A){
        return (pembilang * A.penyebut <= penyebut * A.pembilang);
    }

    //Operator >=
    public boolean moreThanEqual (Rasional A){
        return (pembilang * A.penyebut >= penyebut * A.pembilang);
    }

    //Operator Unary  -----> A = -A
    public void negasi(){
        pembilang =- pembilang;
    }

    //Operator Unary += \
    public void unaryPlus (Rasional A){
        pembilang = pembilang * A.penyebut + penyebut * A.pembilang;
        penyebut *= A.penyebut;
    }
    
    //Operator -
    public void unaryMinus (Rasional A){
        pembilang = pembilang * A.penyebut - penyebut * A.pembilang;
        penyebut *= A.penyebut * A.penyebut;
    }

    //Operator *
    public void unaryMultiply (Rasional A){
        pembilang = pembilang * A.pembilang;
        penyebut = penyebut * A.penyebut;
    }

    //Operator /
    public void unaryDivide (Rasional A){
        pembilang = pembilang * A.penyebut;
        penyebut = penyebut * A.pembilang;
    }

    public void cetak(){
        System.out.println(pembilang + "/" + penyebut);
    }
}
