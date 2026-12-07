public class MainCharacter {
    private String namaKarakter;
    private Serangan seranganAktif; 

    public MainCharacter(String namaKarakter) {
        this.namaKarakter = namaKarakter;
        System.out.println("Saya " + this.namaKarakter);
        System.out.println("Saya tergabung di kubu Hero, untuk menyerang Demon King");
    }

    public void serang(Serangan s) {
        this.seranganAktif = s;
        System.out.println(this.namaKarakter + " menggunakan " + s.getNama());
    }

    public void efek() {
    System.out.println(this.namaKarakter + " memberikan efek " + this.seranganAktif.getJenisEfek());
    }
}