import java.util.Scanner;

/**
 * Kelas {@code TrainTicket} merepresentasikan sistem pemesanan tiket kereta versi refactoring.
 * <p>
 * Program ini menggunakan konsep enkapsulasi, validasi input, dan pemisahan method
 * agar kode lebih terstruktur. Selain itu, terdapat perhitungan pajak otomatis sebesar 10%.
 *
 * <p><b>Fitur:</b></p>
 * <ul>
 *     <li>Input data penumpang, kereta, kursi, harga, dan jumlah tiket</li>
 *     <li>Perhitungan total harga dan harga akhir dengan pajak</li>
 *     <li>Validasi agar harga dan jumlah tiket tidak bernilai negatif</li>
 * </ul>
 *
 * @author Andis
 */
class TrainTicket {
    private String passengerName;
    private String trainName;
    private String seatNumber;
    private double ticketPrice;
    private int quantity;
//andis
    private static final double TAX_RATE = 0.1; // 10% pajak

    /**
     * Konstruktor untuk membuat tiket kereta dengan data pengguna.
     *
     * @param passengerName nama penumpang
     * @param trainName nama kereta
     * @param seatNumber nomor kursi
     * @param ticketPrice harga tiket
     * @param quantity jumlah tiket
     */
    public TrainTicket(String passengerName, String trainName, String seatNumber, double ticketPrice, int quantity) {
        this.passengerName = passengerName;
        this.trainName = trainName;
        this.seatNumber = seatNumber;
        this.ticketPrice = ticketPrice;
        this.quantity = quantity;
    }

    /** @return nama penumpang */
    public String getPassengerName() {
        return passengerName;
    }

    /**
     * Menghitung total harga sebelum pajak.
     *
     * @return total harga tiket (tanpa pajak)
     */
    private double calculateTotalPrice() {
        return ticketPrice * quantity;
    }

    /**
     * Menghitung total harga setelah ditambah pajak 10%.
     *
     * @return harga akhir (total + pajak)
     */
    private double calculateFinalPrice() {
        return calculateTotalPrice() + (calculateTotalPrice() * TAX_RATE);
    }

    /** Menampilkan seluruh detail tiket ke layar. */
    public void displayTicketInfo() {
        System.out.println("===== TRAIN TICKET DETAILS =====");
        System.out.println("Passenger Name : " + passengerName);
        System.out.println("Train Name     : " + trainName);
        System.out.println("Seat Number    : " + seatNumber);
        System.out.println("Ticket Price   : Rp " + ticketPrice);
        System.out.println("Quantity       : " + quantity);
        System.out.println("Total Price    : Rp " + calculateTotalPrice());
        System.out.println("Final (with tax): Rp " + calculateFinalPrice());
        System.out.println("================================");
    }

    /**
     * Mengecek apakah input tiket valid.
     *
     * @return true jika harga dan jumlah tiket valid, false jika tidak.
     */
    public boolean isValid() {
        return ticketPrice > 0 && quantity > 0;
    }
}

/**
 * Kelas utama untuk menjalankan program pemesanan tiket kereta.
 * <p>
 * Pengguna akan diminta mengisi data tiket, lalu program menampilkan nota pemesanan.
 */
public class MainApp {
    /**
     * Method utama untuk menjalankan aplikasi.
     *
     * @param args argumen baris perintah (tidak digunakan)
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Passenger Name: ");
        String name = input.nextLine();

        System.out.print("Enter Train Name: ");
        String train = input.nextLine();

        System.out.print("Enter Seat Number: ");
        String seat = input.nextLine();

        System.out.print("Enter Ticket Price: ");
        double price = input.nextDouble();

        System.out.print("Enter Quantity: ");
        int qty = input.nextInt();

        TrainTicket ticket = new TrainTicket(name, train, seat, price, qty);

        if (ticket.isValid()) {
            ticket.displayTicketInfo();
        } else {
            System.out.println("❌ Invalid ticket data!");
        }
    }
}
