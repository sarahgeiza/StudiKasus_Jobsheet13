import java.util.Scanner;

public class Magang26 {
    static Scanner sc = new Scanner(System.in); 

    static String[][] data = new String[100][6];
    static int jumlah = 0;

    public static void main(String[] args) {
        int menu;
        do {
            System.out.println("\n=== Sistem Pendaftaran Magang Mahasiswa ===");
            System.out.println("1. Tambah Data Magang");
            System.out.println("2. Tampilkan Semua Pendaftar Magang");
            System.out.println("3. Cari Pendaftar berdasarkan Program Studi");
            System.out.println("4. Hitung Jumlah Pendaftar per status");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu (1-5): ");

            menu = sc.nextInt();
            sc.nextLine();

            if (menu == 1) tambahData();
            else if (menu == 2) tampilData();
            else if (menu == 3) cariProdi();
            else if (menu == 4) hitungStatus();
            else if (menu == 3) System.out.println("Keluar dari program...");
            else System.out.println("Menu tidak valid");

        } while (menu != 5);
    }

    static void tambahData() {
        System.out.print("Nama Mahasiswa    : ");
        data[jumlah][0] = sc.nextLine();
        System.out.print("NIM               : ");
        data[jumlah][1] = sc.nextLine();
        System.out.print("Program Studi     : ");
        data[jumlah][2] = sc.nextLine();
        System.out.print("Perusahaan Magang : ");
        data[jumlah][3] = sc.nextLine();

        String semesterMagang;
        while (true) {
            System.out.print("Semester (6/7) : ");
            semesterMagang = sc.nextLine();
            if (semesterMagang.equals("6") || semesterMagang.equals("7")) break;
            System.out.println("Semester hanya boleh 6 atau 7!");
        }
        data[jumlah][4] = semesterMagang;

        String statusMagang;
        while (true) {
            System.out.print("Status magang (Diterima/Menunggu/Ditolak): ");
            statusMagang = sc.nextLine();

            if (statusMagang.equalsIgnoreCase("Diterima") || statusMagang.equalsIgnoreCase("Menunggu") || statusMagang.equalsIgnoreCase("Ditolak")) break;
            System.out.println("Status tidak valid!");
        }
        data[jumlah][5] = statusMagang;
        jumlah++;
        System.out.println("Data berhasil ditambahkan! Total pendaftar: " + jumlah);
    }

static void tampilData() {
    if (jumlah == 0) {
        System.out.println("Belum ada pendaftar.");
        return;
    }

    System.out.println("\nNo  Nama                NIM         Prodi                Perusahaan           Semester   Status");
        for (int i = 0; i < jumlah; i++) {
            System.out.printf("%-3d %-18s %-10s %-20s %-20s %-9s %-10s\n",
                (i + 1),
                data[i][0],
                data[i][1],
                data[i][2],
                data[i][3],
                data[i][4],
                data[i][5]
            );
        }
    }

static void cariProdi() {
        System.out.print("Masukkan Program Studi: ");
        String cari = sc.nextLine();

        boolean ada = false;

        System.out.println("\nNo  Nama                NIM         Prodi                Perusahaan           Semester   Status");

        for (int i = 0; i < jumlah; i++) {
            if (data[i][2].equalsIgnoreCase(cari)) {
                ada = true;
                System.out.printf("%-3d %-18s %-10s %-20s %-20s %-9s %-10s\n",
                    (i + 1),
                    data[i][0],
                    data[i][1],
                    data[i][2],
                    data[i][3],
                    data[i][4],
                    data[i][5]
                );
            }
        }

        if (!ada) {
            System.out.println("Tidak ada pendaftar dari prodi tersebut.");
        }
    }

    static void hitungStatus() {
        int diterima = 0;
        int menunggu = 0;
        int ditolak = 0;

        for (int i = 0; i < jumlah; i++) {
            String status = data[i][5];
            if (status.equalsIgnoreCase("Diterima")) diterima++;
            else if (status.equalsIgnoreCase("Menunggu")) menunggu++;
            else if (status.equalsIgnoreCase("Ditolak")) ditolak++;
        }

        System.out.println("\nJumlah pendaftar:");
        System.out.println("Diterima : " + diterima);
        System.out.println("Menunggu : " + menunggu);
        System.out.println("Ditolak  : " + ditolak);
        System.out.println("Total pendaftar: " + jumlah);
    }
}