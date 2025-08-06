//Driver class -- membutuhkan main method
public class TemanTes {
    public static void main(String[] args) {
        //membuat object
        Teman Grisli = new Teman("Grisli", 16,"X RPL 7","SMP Negeri 4 Kepanjen","Data scientist","Belajar");
        Teman M_Rohman = new Teman("M Rohman",15,"X RPL 7","SMP Negeri 2 Sumberpucung","Web designer","Running");
        Teman M_Nasywan = new Teman("M. Nasywan", 15,"X RPL 7","SMPIT Insan Permata Malang","Pengusaha","Olahraga");
        Teman Daffa = new Teman("Daffa",15,"X RPL 7","Billingual Terpadu Sidoarjo","Intelligent","Main chess");
        Teman Abdurrahman = new Teman("Abdurrahman",15,"X RPL 7","SMPIT Insan Permata Malang","Kerja di luar negeri","Olahraga");
        Teman Janeeta = new Teman("Janeeta",15,"X RPL 7","MTS M3 Al Furqan Banjarmasin","Pianist","Badminton");
        Teman Jasmine = new Teman("Jasmine",15,"X RPL 7","SMPK Frateran Celaket 21","Kerja di luar negeri","Main game");

        Grisli.print();
        M_Rohman.print();
        M_Nasywan.print();
        Daffa.print();
        Abdurrahman.print();
        Janeeta.print();
        Jasmine.print();
    }
}
