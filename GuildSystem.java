import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class GuildSystem {

    public static void main(String[] args) {

        // =========================
        // IMPLEMENTASI SET
        // =========================
        HashSet<String> registeredID = new HashSet<>();

        registeredID.add("A01");
        registeredID.add("A02");
        registeredID.add("A01"); // Data dobel otomatis ditolak oleh HashSet

        // =========================
        // IMPLEMENTASI LIST
        // =========================
        ArrayList<String> loginHistory = new ArrayList<>();

        loginHistory.add("A01 logged in");
        loginHistory.add("A02 logged in");

        // =========================
        // IMPLEMENTASI MAP
        // =========================
        HashMap<String, String> memberJob = new HashMap<>();

        memberJob.put("A01", "Sniper");
        memberJob.put("A02", "Healer");

        // =========================
        // OUTPUT
        // =========================

        // Menampilkan jumlah ID unik
        System.out.println("Jumlah registeredID: " + registeredID.size());

        // Menampilkan isi loginHistory menggunakan foreach
        System.out.println("\nLogin History:");
        for (String history : loginHistory) {
            System.out.println(history);
        }

        // Method get() digunakan untuk mengambil value berdasarkan key tertentu secara cepat
        System.out.println("\nJob A02: " + memberJob.get("A02"));
    }
}