public class SeranganFisik extends Serangan {
    public SeranganFisik() {
        this.nama = "Pedang Suci";
        this.jenisEfek = "Physical Damage";
        System.out.println("Saya memiliki senjata berupa " + this.nama);
    }

    public SeranganFisik(String senjataKustom) {
        this.nama = senjataKustom;
        this.jenisEfek = "Physical Damage";
        System.out.println("Saya memiliki senjata berupa " + this.nama);
    }
}