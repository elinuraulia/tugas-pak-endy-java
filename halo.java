import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class halo {
    public static void main(String[] args) {
        LocalDateTime waktuSekarang = LocalDateTime.now();
        DateTimeFormatter formatWaktu = DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy HH:mm:ss");

        System.out.println("Training Java Fundamental");
        System.out.println("Waktu saat ini : " + waktuSekarang.format(formatWaktu));
    }
}
