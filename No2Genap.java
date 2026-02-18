import java.util.Scanner;

public class No2Genap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Masukkan ranking: ");
        int rangking = sc.nextInt();
        System.out.println("Apakah naik kelas? (true/false): ");
        boolean naikKelas = sc.nextBoolean();
        
        boolean dapatHadiah = (rangking == 1) && (naikKelas);
        
        System.out.println("Mendapat hadiah: " + dapatHadiah);
    }
}