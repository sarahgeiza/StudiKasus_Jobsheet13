import java.util.Scanner;

public class pendaftaranBeasiswa {
    static Scanner sc = new Scanner(System.in);

    static String[] nama = new String[100];
    static int[] nim = new int[100];
    static double[] ipk = new double[100];
    static String[] beasiswa = new String[100];
    static int[] penghasilan = new int[100];

    static int jumlah = 0;

    public static void main(String[] args) {
        int menu = 0;   
        do {
            System.out.println("\n === Sistem Pendaftaran Beasiswa ===");
            System.out.println("1. Tambah Data Pendaftaran Beasiswa");
            System.out.println("2. Tampilkan Semua Data Pendaftar");
            System.out.println("3. Cari Pendaftar berdasarkan Jenis Beasiswa");
            System.out.println("4. Hitung Rata-rata IPK per Jenis Beasiswa");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu (1-5): ");
            menu = sc.nextInt();
            sc.nextLine();

            if (menu == 1) {
                tambahData();
            } else if (menu == 2) {
                tampilData();
            } else if (menu == 3) {
                cariData();
            } else if (menu == 4) {
                rataRata();
            } else if (menu == 5) {
                System.out.println("Keluar...");
            } else {
                System.out.println("Menu tidak valid!");
            }
      
        } while (menu != 5);
    }

    static void tambahData() {
        System.out.print("Nama Mahasiswa: ");
        nama[jumlah] = sc.nextLine();
        System.out.print("NIM: ");
        nim[jumlah] = sc.nextInt();
        System.out.print("IPK terakhir: ");
        ipk[jumlah] = sc.nextDouble();
        sc.nextLine();

        String jumlahBeasiswa;
        while (true) {
            System.out.print("Jenis beasiswa (Reguler/Unggulan/Riset) : ");
            jumlahBeasiswa = sc.nextLine();

            if (jumlahBeasiswa.equalsIgnoreCase("Reguler") || jumlahBeasiswa.equalsIgnoreCase("Unggulan") || jumlahBeasiswa.equalsIgnoreCase("Riset")) {
                break;
            } else {
                System.out.println("Jenis Beasiswa salah, coba lagi !");
            }
        }
        beasiswa[jumlah] = jumlahBeasiswa;

        System.out.print("Penghasilan Ortu (maks 2000000): ");
        int penghasilanOrtu = sc.nextInt();
        sc.nextLine();

            if (penghasilanOrtu > 2000000) {
                System.out.println("Pendaftar dibatalkan karena penghasilan melebihi batas maksimal.");
                return; 
            }

            penghasilan[jumlah] = penghasilanOrtu;

            jumlah++;
            System.out.println("Pendaftar berhasil disimpan. Total pendaftar : " + jumlah);
        }

    public static void tampilData() {
        if (jumlah == 0) {
            System.out.println("Belum ada pendaftar.");
            return;
        }

        System.out.println("Nama\t\tNIM\t\tIPK\tBeasiswa\tPenghasilan");
        for (int i = 0; i < jumlah; i++) {
            System.out.println(nama[i] + "\t" + nim[i] + "\t" + ipk[i] + "\t" + beasiswa[i] + "\t" + penghasilan[i]);
        }
    }

    public static void cariData() {
        System.out.print("\nJenis beasiswa yang dicari: ");
        String cari = sc.nextLine();

        boolean ada = false;

        for (int i = 0; i < jumlah; i++) {
            if (beasiswa[i].equalsIgnoreCase(cari)) {
                System.out.println(nama[i] + "\t" + nim[i] + "\t" + ipk[i] + "\t" + beasiswa[i] + "\t" + penghasilan[i]);
                ada = true;
            }
        }

        if (!ada) {
            System.out.println("Tidak ada data dengan jenis beasiswa tersebut.");
        }
    }

    public static void rataRata() {
        String[] jenis = {"Reguler", "Unggulan", "Riset"};

        for (int j = 0; j < jenis.length; j++) {
            double total = 0;
            int hitung = 0;

            for (int i = 0; i < jumlah; i++) {
                if (beasiswa[i].equalsIgnoreCase(jenis[j])) {
                    total += ipk[i];
                    hitung++;
                }
            }

            if (hitung > 0) {
                System.out.println(jenis[j] + " : rata-rata IPK = " + (total / hitung));
            } else {
                System.out.println(jenis[j] + " : Tidak ada pendaftar");
            }
        }
    }
}