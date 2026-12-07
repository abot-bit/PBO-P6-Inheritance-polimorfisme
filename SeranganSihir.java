public class SeranganSihir extends Serangan {
    public SeranganSihir() {
        this.nama = "Sihir Cahaya";
        this.jenisEfek = "Magic Damage";
        System.out.println("Saya memiliki sihir berupa " + this.nama);
    }

    public SeranganSihir(String sihirKustom) {
        this.nama = sihirKustom;
        this.jenisEfek = "Magic Damage";
        System.out.println("Saya memiliki sihir berupa " + this.nama);
    }
}