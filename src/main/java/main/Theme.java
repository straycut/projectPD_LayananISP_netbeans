package main;

/**
 * Look & Feel global. Panggil sekali di setiap main() sebelum membuat frame.
 */
public final class Theme {

    private Theme() {
    }

    public static void install() {
        // tombol sedikit rounded, bukan kotak 3D gaya Metal/Windows klasik
        javax.swing.UIManager.put("Button.arc", 12);
        javax.swing.UIManager.put("Component.arc", 10);
        javax.swing.UIManager.put("TextComponent.arc", 10);
        com.formdev.flatlaf.FlatLightLaf.setup();
    }
}
