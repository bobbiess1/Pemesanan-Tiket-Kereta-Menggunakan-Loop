package tugasPROGDAS;
import java.util.Scanner;

public class PemesananTiketKereta {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("====PROGRAM PEMESANAN TIKET KERETA API===\n===KELOMPOK 01 PROGDAS===");

        String[] names = {"Ekonomi", "Bisnis", "Eksekutif"};
        int[] minPrices = {100000, 160000, 300000};
        String[] operators = {"PT KAI, Argo Parahyangan", "KA Gumarang", "KA Argo Bromo Anggrek"};
        String[] bonuses = {"", "Akses Lounge Station", "Akses Lounge Station + Makanan Gratis"};

        boolean running = true;
        while (running) {
            System.out.print("\nBudget (min 100000): ");
            int budget = scanner.nextInt();
            if (budget < 100000) {
                System.out.println("Budget terlalu kecil.");
                continue;
            }
            System.out.println("\nPilih kelas:");
            for (int i = 0; i < names.length; i++) {
                System.out.println((i + 1) + ". " + names[i]);
            }
            System.out.print("Pilih: ");
            int pilihan = scanner.nextInt();

            if (pilihan >= 1 && pilihan <= 3) {
                int index = pilihan - 1;
                if (budget >= minPrices[index]) {
                    System.out.println("\nKelas " + names[index] + " tersedia\nOperator: " + operators[index]);
                    if ((index == 1 && budget >= 200000) || (index == 2 && budget >= 500000)) {
                        System.out.println("Bonus: " + bonuses[index]);
                    }
                } else {
                    System.out.println("Budget tidak cukup untuk " + names[index]);
                }
            } else if (pilihan == 4) {
                running = false;
                System.out.println("Terima kasih!");
            } else {
                System.out.println("Pilihan invalid.");
            }
        }
        scanner.close();
    }
}
