import java.io.*;
import java.util.*;

public class Pesanan {
    private ArrayList<MenuItem> items = new ArrayList<>();

    public void tambahPesanan(MenuItem item) {
        items.add(item);
    }

    public double hitungTotal() {
        double total = 0;
        double diskon = 0;

        for (MenuItem item : items) {
            if (item instanceof Diskon) {
                diskon += ((Diskon) item).getPersentaseDiskon();
            } else {
                total += item.getHarga();
            }
        }

        return total - (total * diskon / 100);
    }

    public void cetakStruk() throws IOException {
        FileWriter fw = new FileWriter("struk.txt");
        fw.write("=== STRUK PESANAN ===\n");

        for (MenuItem item : items) {
            fw.write(item.getNama() + " - Rp " + item.getHarga() + "\n");
        }

        fw.write("TOTAL: Rp " + hitungTotal() + "\n");
        fw.close();
    }

    public void tampilStruk() {
        System.out.println("\n=== STRUK PESANAN ===");
        for (MenuItem item : items) {
            System.out.println(item.getNama() + " - Rp " + item.getHarga());
        }

        System.out.println("TOTAL: Rp " + hitungTotal());
    }
}
