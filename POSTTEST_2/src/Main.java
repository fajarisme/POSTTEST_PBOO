import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        SistemTiket sistem = new SistemTiket();

        int pilihan;

        do{

            System.out.println("=== Sistem Pemesanan Tiket Pesawat ===");
            System.out.println("1. Tambah Tiket");
            System.out.println("2. Lihat Tiket");
            System.out.println("3. Hapus Tiket");
            System.out.println("4. Keluar");

            System.out.print("Pilih menu : ");
            pilihan = input.nextInt();
            input.nextLine();

            switch(pilihan){

                case 1:

                    System.out.print("Kode tiket : ");
                    String kode = input.nextLine();

                    System.out.print("Maskapai : ");
                    String maskapai = input.nextLine();

                    System.out.print("Asal : ");
                    String asal = input.nextLine();

                    System.out.print("Tujuan : ");
                    String tujuan = input.nextLine();

                    System.out.print("Harga : ");
                    int harga = input.nextInt();

                    TiketPesawat tiket = new TiketPesawat(kode, maskapai, asal, tujuan, harga);

                    sistem.tambahTiket(tiket);

                    break;

                case 2:
                    sistem.tampilkanTiket();
                    break;

                case 3:

                    System.out.print("Masukkan index tiket : ");
                    int index = input.nextInt();

                    sistem.hapusTiket(index);

                    break;

            }

        }while(pilihan != 4);

        System.out.println("Program selesai");
    }
}