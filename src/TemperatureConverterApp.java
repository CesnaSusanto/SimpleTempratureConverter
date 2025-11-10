import java.util.Scanner;

/**
 * Aplikasi ini merupakan program sederhana untuk melakukan konversi suhu menggunakan dari beberapa satuan suhu seperti Celsius, Fahrenheit dan Kelvin ({@link TemperatureConverter}).
 *
 * Program ini:
 * - Menampilkan menu konversi
 * - Menerima input pengguna
 * - Menangani parsing dan error dasar
 *
 * @author Cesna
 * @version 0.1
 */
public class TemperatureConverterApp {
    private static final Scanner SCANNER = new Scanner(System.in);

    private TemperatureConverterApp() {
        // prevent instantiation
    }

    public static void main(String[] args) {
        System.out.println("~~~ Aplikasi Konversi Suhu ~~~");
        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Pilih opsi (1-7): ");
            String choice = SCANNER.nextLine().trim();
            switch (choice) {
                case "1":
                    handleConversion("Celsius", "Fahrenheit");
                    break;
                case "2":
                    handleConversion("Fahrenheit", "Celsius");
                    break;
                case "3":
                    handleConversion("Celsius", "Kelvin");
                    break;
                case "4":
                    handleConversion("Kelvin", "Celsius");
                    break;
                case "5":
                    handleConversion("Fahrenheit", "Kelvin");
                    break;
                case "6":
                    handleConversion("Kelvin", "Fahrenheit");
                    break;
                case "7":
                    running = false;
                    System.out.println("Keluar. Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Pilih menu sesuai dengan tampilan");
            }
            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("Menu:");
        System.out.println("1. Celsius -> Fahrenheit");
        System.out.println("2. Fahrenheit -> Celsius");
        System.out.println("3. Celsius -> Kelvin");
        System.out.println("4. Kelvin -> Celsius");
        System.out.println("5. Fahrenheit -> Kelvin");
        System.out.println("6. Kelvin -> Fahrenheit");
        System.out.println("7. Keluar");
    }

    /**
     * Menangani input suhu dari pengguna dan memanggil metode konversi yang sesuai.
     *
     * @param from unit asal (mis. "Celsius")
     * @param to unit tujuan (mis. "Fahrenheit")
     */
    private static void handleConversion(String from, String to) {
        System.out.printf("Masukkan suhu dalam %s: ", from);
        String raw = SCANNER.nextLine().trim();
        try {
            double value = parseDoubleStrict(raw);
            double result = convert(from, to, value);
            System.out.printf("%.2f %s = %.2f %s%n", value, from, result, to);
        } catch (NumberFormatException nfe) {
            System.out.println("Input bukan angka yang valid.");
        } catch (IllegalArgumentException iae) {
            System.out.println("Kesalahan: " + iae.getMessage());
        } catch (Exception e) {
            System.out.println("Terjadi kesalahan tak terduga: " + e.getMessage());
        }
    }

    private static double convert(String from, String to, double value) {
        switch (from + "->" + to) {
            case "Celsius->Fahrenheit":
                return TemperatureConverter.convertCelsiusToFahrenheit(value);
            case "Fahrenheit->Celsius":
                return TemperatureConverter.convertFahrenheitToCelsius(value);
            case "Celsius->Kelvin":
                return TemperatureConverter.convertCelsiusToKelvin(value);
            case "Kelvin->Celsius":
                return TemperatureConverter.convertKelvinToCelsius(value);
            case "Fahrenheit->Kelvin":
                return TemperatureConverter.convertFahrenheitToKelvin(value);
            case "Kelvin->Fahrenheit":
                return TemperatureConverter.convertKelvinToFahrenheit(value);
            default:
                throw new IllegalArgumentException("Konversi tidak dikenali: " + from + " -> " + to);
        }
    }

    /**
     * Parse double dengan strict: menolak input kosong dan format yang tidak standar.
     *
     * @param s input string
     * @return nilai double
     * @throws NumberFormatException jika parsing gagal
     */
    private static double parseDoubleStrict(String s) {
        if (s == null || s.isEmpty()) {
            throw new NumberFormatException("Input kosong");
        }
        return Double.parseDouble(s);
    }
}
