public class TemperatureConverter {
    private TemperatureConverter() {
        // Utility class - prevent instantiation
    }

    /**
     * Offset untuk mengkonversi Celsius ke Kelvin dan sebaliknya.
     */
    public static final double KELVIN_OFFSET = 273.15;

    /**
     * Mengkonversi derajat Celsius ke Fahrenheit.
     *
     * @param celsius nilai suhu dalam derajat Celsius
     * @return suhu dalam derajat Fahrenheit
     */
    public static double convertCelsiusToFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32.0;
    }

    /**
     * Mengkonversi derajat Fahrenheit ke Celsius.
     *
     * @param fahrenheit nilai suhu dalam derajat Fahrenheit
     * @return suhu dalam derajat Celsius
     */
    public static double convertFahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32.0) * 5.0 / 9.0;
    }

    /**
     * Mengkonversi derajat Celsius ke Kelvin.
     *
     * @param celsius nilai suhu dalam derajat Celsius
     * @return suhu dalam Kelvin
     */
    public static double convertCelsiusToKelvin(double celsius) {
        return celsius + KELVIN_OFFSET;
    }

    /**
     * Mengkonversi Kelvin ke Celsius.
     *
     * @param kelvin nilai suhu dalam Kelvin
     * @return suhu dalam derajat Celsius
     * @throws IllegalArgumentException jika nilai Kelvin negatif
     */
    public static double convertKelvinToCelsius(double kelvin) {
        if (kelvin < 0) {
            throw new IllegalArgumentException("Kelvin tidak boleh negatif: " + kelvin);
        }
        return kelvin - KELVIN_OFFSET;
    }

    /**
     * Mengkonversi Fahrenheit ke Kelvin.
     *
     * @param fahrenheit nilai suhu dalam derajat Fahrenheit
     * @return suhu dalam Kelvin
     */
    public static double convertFahrenheitToKelvin(double fahrenheit) {
        double celsius = convertFahrenheitToCelsius(fahrenheit);
        return convertCelsiusToKelvin(celsius);
    }

    /**
     * Mengkonversi Kelvin ke Fahrenheit.
     *
     * @param kelvin nilai suhu dalam Kelvin
     * @return suhu dalam derajat Fahrenheit
     * @throws IllegalArgumentException jika nilai Kelvin negatif
     */
    public static double convertKelvinToFahrenheit(double kelvin) {
        double celsius = convertKelvinToCelsius(kelvin); // will validate kelvin
        return convertCelsiusToFahrenheit(celsius);
    }
}
