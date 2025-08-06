//Object class -- tidak membutuhkan main method
public class Teman {
    // under this is property class
        String firstname;
        int usia;
        String kelas;
        String smp;
        String hobi;
        String cita_cita;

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
