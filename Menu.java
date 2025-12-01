import java.io.*;
import java.util.*;

public class Menu {
    private ArrayList<MenuItem> daftarMenu = new ArrayList<>();

    public void tambahItem(MenuItem item){
        daftarMenu.add(item);
    }

    public MenuItem getItem(int index) throws Exception{
        if(index < 0 || index >= daftarMenu.size()){
            throw new Exception("Item tidak ditemukan!");
        }
        return daftarMenu.get(index);
    }

    public void tampilMenu(){
        System.out.println("=== MENU RESTORAN ===");
        for(int i = 0; i < daftarMenu.size(); i++){
            System.out.println((i + 1) + ". ");
            daftarMenu.get(i).tampilMenu();
        }
    }

    public void simpanMenu() throws IOException {
        FileWriter fw = new FileWriter("menu.txt");
        for (MenuItem item : daftarMenu) {
            fw.write(item.getKategori()+ ";" + item.getNama() + ";" + item.getHarga() + "\n");
        }
        fw.close();
    }

    public void muatMenu() throws IOException{
        File file = new File("menu.txt");
        if (!file.exists()) return;

        Scanner scan = new Scanner(file);
        while (scan.hasNextLine()){
            String[] data = scan.nextLine().split(";");
            String kategori = data[0];
            String nama = data[1];
            double harga = Double.parseDouble(data[2]);

            if (kategori.equals("Makanan")){
                tambahItem(new Makanan(nama, harga, "N/A"));
            } else if (kategori.equals("Minuman")){
                tambahItem(new Minuman(nama, harga, "N/A"));
            }
        }
        scan.close();
    }
}
