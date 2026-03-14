import java.util.ArrayList;

public class SistemTiket {

    public ArrayList<TiketPesawat> daftarTiket = new ArrayList<>();

    public void tambahTiket(TiketPesawat tiket){
        daftarTiket.add(tiket);
        System.out.println("Tiket berhasil ditambahkan");
    }

    public void tampilkanTiket(){

        if(daftarTiket.isEmpty()){
            System.out.println("Data tiket kosong");
        }else{

            for(int i = 0; i < daftarTiket.size(); i++){

                TiketPesawat t = daftarTiket.get(i);

                System.out.println("Index : " + i);
                System.out.println("Kode Tiket : " + t.getKodeTiket());
                System.out.println("Maskapai : " + t.getMaskapai());
                System.out.println("Asal : " + t.getAsal());
                System.out.println("Tujuan : " + t.getTujuan());
                System.out.println("Harga : " + t.getHarga());
                System.out.println("----------------------");
            }
        }
    }

    public void hapusTiket(int index){

        if(index < daftarTiket.size()){
            daftarTiket.remove(index);
            System.out.println("Tiket berhasil dihapus");
        }else{
            System.out.println("Index tidak ditemukan");
        }
    }
}