import java.util.Scanner;

public class MainStudent {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        System.out.print("Masukkan Jumlah Siswa: ");
        int jumlahSiswa = input.nextInt();
        input.nextLine();
        
        Student[] siswa = new Student[jumlahSiswa];

        for (int i = 0; i < jumlahSiswa; i++){
            System.out.println("\nData Siswa Ke-" + (i + 1));

            System.out.print("Nama: ");
            String nama = input.nextLine();

            System.out.print("Alamat: ");
            String alamat = input.nextLine();

            System.out.print("Umur: ");
            int umur = input.nextInt();

            System.out.print("Nilai Matematika: ");
            double nilaiMatematika = input.nextDouble();

            System.out.print("Nilai Science: ");
            double nilaiScience = input.nextDouble();

            System.out.print("Nilai English: ");
            double nilaiEnglish = input.nextDouble();
            input.nextLine();

            siswa[i] = new Student(nama, alamat, umur, nilaiMatematika, nilaiScience, nilaiEnglish);
        }

        System.out.println("\n=== DATA SISWA ===");
        for (int i = 0; i < jumlahSiswa; i++){
            siswa[i].displayMessage();
            System.out.println();
        }
        Student.jumlahObjek();
        
        input.close();
    }
}
