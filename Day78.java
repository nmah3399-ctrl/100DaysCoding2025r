public class Day78 {

    public static void main(String[] args) {
       Scanner n = new Scanner(System.in);
        System.out.print("Masukkan kalimat: ");
        String kalimat = n.nextLine();

        System.out.println("\nlength");
        System.out.println("jumlah kalimat: " + kalimat.length());

        System.out.println("\ntoUpperCase()");
        System.out.println("Huruf besar : " + kalimat.toUpperCase());

        System.out.println("\ntoLowerCase");
        System.out.println("Huruf kecil : " + kalimat.toLowerCase());

        System.out.println("\nequals() dan equalsIgnoreCase()");
        System.out.print("Masukkan kalimat pembanding : ");
        String kataBanding = n.nextLine();
        System.out.println("equals() : " + kalimat.equals(kataBanding));
        System.out.println("equalsIgnoreCase() : " + kalimat.equalsIgnoreCase(kataBanding));

        System.out.println("\ncontains()");
        System.out.print("Masukkan kata untuk dicek : ");
        String cek = n.nextLine();
        System.out.println("Mengandung \"" + cek + "\":"+ kalimat.contains(cek));

        System.out.println("\nisEmpty()");
        System.out.println("Apakah kalimat kosong? : " + kalimat.isEmpty());

        System.out.println("\nsubstring()");
        if (kalimat.length()==0) {
            System.out.println("Substring : " + kalimat.substring (0, 7));
        } else {
            System.out.println("Kalimat terlalu pendek untuk substring ");
        }

        System.out.println("\nreplace()");
        System.out.print("Masukkan kalimat yang ingin diganti: ");
        String cari = n.nextLine();
        System.out.print("Ganti dengan: ");
        String ganti = n.nextLine();
        System.out.println("Hasil replace : " + kalimat.replace (cari, ganti));

        System.out.println("\ntrim()");
        System.out.println("Kalimat setelah trim: " + kalimat.trim() );

    }
}
