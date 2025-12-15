import java.util.Random;

public class Main {
    
    public static String randomHex() {
        Random random = new Random();
        int color = random.nextInt(0x1000000); // Chiffre en base hexadécimale, x 1'000'000 pour avoir 16'777'216 couleurs possibles
        return String.format("%06X", color); // Format : 0 = remplis les valeurs nulles retournées en zéros, 6 = largeur minimum de la réponse retournée de 6, X = convertit la réponse en format hexadécimal et majuscules.
    }

    

    public static int[] hexToRgb(String hex) {
        int value = Integer.parseInt(hex.substring(1), 16); // Substring enlève premier caractère "#". Le radix est de 16 afin d'indiquer au code de s'attendre à un chiffre en base 16.
        int r = (value >> 16) & 0xFF;
        int g = (value >> 8) & 0xFF;
        int b = value & 0xFF;
        return new int[]{r, g, b};
    }

    // Shows a colored block + the HEX code
    public static void printColorSwatch(String hex) {
        int[] rgb = hexToRgb(hex);
        int r = rgb[0], g = rgb[1], b = rgb[2];

        // 24-bit background color: ESC[48;2;R;G;Bm ... ESC[0m
        String bg = String.format("\u001B[48;2;%d;%d;%dm", r, g, b);
        String reset = "\u001B[0m";

        System.out.println("HEX: " + hex);
        System.out.println(bg + "        " + reset + "  (swatch)");
        // Bigger swatch:
        System.out.println(bg + "                " + reset);
        System.out.println(bg + "                " + reset);
        System.out.println(bg + "                " + reset);
    }

    public static void main(String[] args) {
        String hex = randomHex();
        printColorSwatch(hex);
    }
}
