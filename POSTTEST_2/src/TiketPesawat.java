public class TiketPesawat {

    private String kodeTiket;
    private String maskapai;
    private String asal;
    private String tujuan;
    private int harga;

    public TiketPesawat(String kodeTiket, String maskapai, String asal, String tujuan, int harga){
        this.kodeTiket = kodeTiket;
        this.maskapai = maskapai;
        this.asal = asal;
        this.tujuan = tujuan;
        this.harga = harga;
    }

    public String getKodeTiket(){
        return kodeTiket;
    }

    public void setKodeTiket(String kodeTiket){
        this.kodeTiket = kodeTiket;
    }

    public String getMaskapai(){
        return maskapai;
    }

    public void setMaskapai(String maskapai){
        this.maskapai = maskapai;
    }

    public String getAsal(){
        return asal;
    }

    public void setAsal(String asal){
        this.asal = asal;
    }

    public String getTujuan(){
        return tujuan;
    }

    public void setTujuan(String tujuan){
        this.tujuan = tujuan;
    }

    public int getHarga(){
        return harga;
    }

    public void setHarga(int harga){
        this.harga = harga;
    }
}