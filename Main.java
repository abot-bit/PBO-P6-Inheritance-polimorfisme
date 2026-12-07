public class Main {
    public static void main(String[] args) {
        System.out.println("Moehammad Al-Byierr' Walidhain Daulay");
        System.out.println("251110047");
        System.out.println("PBO - 6");
        System.out.println("12D1\n");

        MainCharacter hero = new MainCharacter("Uchiha Alby");

        System.out.println();
        Serangan pedang = new SeranganFisik();
        Serangan magic = new SeranganSihir();
        Serangan kusanagi = new SeranganFisik("Kusanagi no Tsurugi");
        Serangan ameterasu = new SeranganSihir("Ameterasu");
        System.out.println();
        hero.serang(pedang);
        hero.efek();
        hero.serang(magic);
        hero.efek();
        System.out.println(); 
        hero.serang(kusanagi);
        hero.efek();
        hero.serang(ameterasu);
        hero.efek();
    }
}