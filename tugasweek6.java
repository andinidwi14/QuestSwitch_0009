import java.util.Scanner;

public class tugasweek6 {
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);

       double strukturData, pemrogramanBO, basisData, algo, rpl;

       System.out.print("masukkan struktur data");
        strukturData = input.nextDouble(); 
       System.out.print("masukkan pemrograman berorientasi objek");
        pemrogramanBO = input.nextDouble(); 
       System.out.print("masukkan basis data");
        basisData = input.nextDouble(); 
       System.out.print("masukkan algoritma dan pemrograman");
        algo = input.nextDouble(); 
       System.out.print("masukkan rekayasa perangkat lunak");
        rpl = input.nextDouble(); 

        double rataRata = (strukturData+pemrogramanBO+basisData+algo+rpl)/5;
        double ipk = (rataRata/100)*4;


    }
}
