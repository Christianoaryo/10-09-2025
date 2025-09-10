import java.util.Scanner;

public class JumlahDeretBilangan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan Nilai Awal");
        int awal = input.nextInt();
        int temp = 0;
        int nilai;

       for (int i = 1; i <= awal; i ++) {
        System.out.println("Masukkan nilai siswa ke "+i);
        nilai = input.nextInt();
        temp += nilai;
        
       }
        System.out.println("Rata Rata Nilai "+(temp/awal));

        input.close();
    }
}
