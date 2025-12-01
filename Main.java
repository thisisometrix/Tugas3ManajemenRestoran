import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Menu menu = new Menu();
        Pesanan pesanan = new Pesanan();

        boolean jalan = true;

        while (jalan) {
            System.out.println("\n=== SISTEM MANAJEMEN RESTORAN ===");
            System.out.println("1. Tambah Menu");
            System.out.println("2. Tampilkan Menu");
            System.out.println("3. Pesan Menu");
            System.out.println("4. Tampilkan Struk");
            System.out.println("5. Simpan Menu ke File");
            System.out.println("6. Keluar");
            System.out.print("Pilih: ");

            int pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1:
                    System.out.println("Tambah: \n 1) Makanan \n 2) Minuman \n 3) Diskon");
                    int pilihTambah = input.nextInt();
                    input.nextLine();

                    System.out.print("Nama: ");
                    String nama = input.nextLine();

                    if (pilihTambah == 3) {
                        System.out.print("Persentase Diskon: ");
                        double d = input.nextDouble();
                        menu.tambahItem(new Diskon(nama, d));
                    } else {
                        System.out.print("Harga: ");
                        double harga = input.nextDouble();
                        input.nextLine();

                        if (pilihTambah == 1) {
                            System.out.print("Jenis Makanan: ");
                            String jm = input.nextLine();
                            menu.tambahItem(new Makanan(nama, harga, jm));

                        } else if (pilihTambah == 2) {
                            System.out.print("Jenis Minuman: ");
                            String jn = input.nextLine();
                            menu.tambahItem(new Minuman(nama, harga, jn));
                        }
                    }
                    break;

                case 2:
                    menu.tampilMenu();
                    break;

                case 3:
                    menu.tampilMenu();
                    System.out.print("Pilih item (nomor): ");
                    int index = input.nextInt() - 1;

                    try {
                        MenuItem item = menu.getItem(index);
                        pesanan.tambahPesanan(item);
                        System.out.println("Ditambahkan!");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    pesanan.tampilStruk();
                    try {
                        pesanan.cetakStruk();
                    } catch (Exception e) {}
                    break;

                case 5:
                    try {
                        menu.simpanMenu();
                        System.out.println("Menu disimpan!");
                    } catch (Exception e) {
                        System.out.println("Gagal menyimpan.");
                    }
                    break;

                case 6:
                    jalan = false;
                    break;
            }
        }
    }
}
