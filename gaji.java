import java.util.Scanner;

public class gaji {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("gaji:");
        int gaji = in.nextInt();
        System.out.println("jarak rumah:");
        int jarak = in.nextInt();

        System.out.println("gaji : " + gaji);
        if (gaji >= 4000000 && jarak >= 10) {
            System.out.println("ga dapet lu uda rich");
        } else {
            System.out.println("selamat dpet yh dekk");
        }

        in.close();

    }

}
