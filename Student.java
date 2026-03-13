public class Student {
    private String name;
    private String address;
    private int age;
    private double mathGrade;
    private double englishGrade;
    private double scienceGrade;
    private static int jumlahObjek = 0;

    public Student(){
        name = "";
        address = "";
        age = 0;
        jumlahObjek++;
    }
    public Student (String n, String a, int ag){
        name = n;
        address = a;
        age = ag;
        jumlahObjek++;
    }
    public Student (String n, String a, int ag, double math, double science, double english){
        name = n;
        address = a;
        age = ag;
        mathGrade = math;
        scienceGrade = science;
        englishGrade = english;
        jumlahObjek++;
    }
    public void setName (String n){
        name = n;
    }
    public void setAddress (String a){
        address = a;
    }
    public void setAge (int ag){
        age = ag;
    }
    public void setMath (int math){
        mathGrade = math;
    }
    public void setEnglish (int english){
        englishGrade = english;
    }
    public void setScience (int science){
        scienceGrade = science;
    }
    private double getAverage(){
        double result = 0;
        result = (mathGrade + scienceGrade + englishGrade)/3;
        return result;
    }
    public boolean statusAkhir(){
        if (getAverage() >= 61){
            return true;
        } else {
            return false;
        }
    }
    public void displayMessage(){
        System.out.println("Siswa dengan nama " + name);
        System.out.println("beralamat di " + address);
        System.out.println("berumur " + age);
        System.out.println("mempunyai nilai rata rata " + getAverage());
        if (statusAkhir()) {
            System.out.println("Status Akhir: Lolos");
        } else {
            System.out.println("Status Akhir: Remidi");
        }
    }
    public static void jumlahObjek(){
        System.out.println("Jumlah Objek Student yang Dibuat: " + jumlahObjek);
    }
}
