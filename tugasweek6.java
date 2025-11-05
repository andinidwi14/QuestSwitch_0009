import java.util.Scanner;

public class tugasweek6 {
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);

       double strukturData, pemrogramanBO, basisData, algo, rpl;

       System.out.print("masukkan nillai struktur data:");
        strukturData = input.nextDouble(); 
       System.out.print("masukkan nilai pemrograman berorientasi objek:");
        pemrogramanBO = input.nextDouble(); 
       System.out.print("masukkan nilai basis data:");
        basisData = input.nextDouble(); 
       System.out.print("masukkan nilai algoritma dan pemrograman:");
        algo = input.nextDouble(); 
       System.out.print("masukkan nilai rekayasa perangkat lunak:");
        rpl = input.nextDouble(); 

        double rataRata = (strukturData+pemrogramanBO+basisData+algo+rpl)/5;
        double ipk = (rataRata/100)*4;

        String predikat;
        if(ipk>= 3.75){
            predikat = "A";
        } else if (ipk >= 3.50 && ipk <= 3.74){
            predikat = "AB";
        } else if (ipk >= 3.00 && ipk <= 3.49){
            predikat = "B";
        } else if (ipk >=  2.50 && ipk <= 2.99){
            predikat = "BC";
        } else {
            predikat = "C";
        }


    }
}
