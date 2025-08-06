//Object class -- tidak membutuhkan main method
public class Teman {
    // under this is property class
        String firstname = "Grisli ";
        String lastname = "Billywanto";
        String fullname = firstname + lastname;
        int usia = 16;
        String kelas = "X RPL 7";
        String smp = "SMP Negeri 4 Kepanjen";
        String hobi = "Belajar";
        String cita_cita = "Data scientist";

        String firstname1 = "M Rohman ";
        String lastname1 = "Muhammad";
        String fullname1 = firstname1 + lastname1;
        int usia1 = 15;
        String kelas1 = "X RPL 7";
        String smp1 = "SMP Negeri 2 Sumberpucung";
        String hobi1 = "Running";
        String cita_cita1 = "Web designer";

        String firstname2 = "M. Nasywan ";
        String lastname2 = "Alfardan";
        String fullname2 = firstname2 + lastname2;
        int usia2 = 15;
        String kelas2 = "X RPL 7";
        String smp2 = "SMPIT Insan Permata Malang";
        String hobi2 = "Olahraga";
        String cita_cita2 = "Pengusaha";

        String firstname3 = "Daffa ";
        String lastname3 = "Al-Hakim";
        String fullname3 = firstname3 + lastname3;
        int usia3 = 15;
        String kelas3 = "X RPL 7";
        String smp3 = "Billingual Terpadu Sidoarjo";
        String hobi3 = "Main chess";
        String cita_cita3 = "Intellingent";

        String firstname4 = "Abdurrahman ";
        String lastname4 = "Al Ghazi";
        String fullname4 = firstname4 + lastname4;
        int usia4 = 15;
        String kelas4 = "X RPL 7";
        String smp4 = "SMPIT Insan Permata Malang";
        String hobi4 = "Olahraga";
        String cita_cita4 = "Kerja di luar negeri";

        String firstname5 = "Janeeta ";
        String lastname5 = "Nowa";
        String fullname5 = firstname5 + lastname5;
        int usia5 = 15;
        String kelas5 = "X RPL 7";
        String smp5 = "MTS M3 Al Furqan Banjarmasin";
        String hobi5 = "Badminton";
        String cita_cita5 = "Pianist";

        String firstname6 = "Jasmine ";
        String lastname6 = "Puturuhu";
        String fullname6 = firstname6 + lastname6;
        int usia6 = 15;
        String kelas6 = "X RPL 7";
        String smp6 = "SMPK Frateran Celaket 21";
        String hobi6 = "Main game";
        String cita_cita6 = "Kerja di luar negeri";

        //Constractor
        public Teman(String f, int u, String k, String s, String c, String h) {
            firstname = f;
            usia = u;
            kelas = k;
            smp = s;
            cita_cita = c;
            hobi = h;

        }
        public void print() {
            System.out.println(firstname);
            System.out.println("Usia ; " + usia);
            System.out.println(kelas);
            System.out.println(smp);
            System.out.println(hobi);
            System.out.println(cita_cita);
            System.out.println("");
        }
}