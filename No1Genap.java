import java.util.Scanner;

public class No1Genap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Masukkan bilangan pecahan 1: ");
        double a = sc.nextDouble();
        System.out.println("Masukkan bilangan pecahan 2: ");
        double b = sc.nextDouble();
        System.out.println("Masukkan bilangan pecahan 3: ");
        double c = sc.nextDouble();
        
        System.out.println("Hasil penjumlahan (+): " + (a + b + c));
        System.out.println("Hasil pengurangan (-): " + (a - b - c));
        System.out.println("Hasil perkalian (*): " + (a * b * c));
        System.out.println("Hasil pembagian (/): " + (a / b / c));
    }
}