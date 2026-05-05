package examensegundodpo;

public class Main {

    public Main() {
        probar();
    }

    private void probar() {

        try {
            System.out.println("4**3 = " + Parcial.potenciacion(4, 3));
            System.out.println("7**0 = " + Parcial.potenciacion(7, 0));
            System.out.println("0**3 = " + Parcial.potenciacion(0, 3));
            System.out.println("0**0 = " + Parcial.potenciacion(0, 0));

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            System.out.println("2**-1 = " + Parcial.potenciacion(2, -1));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            System.out.println("2**31 = " + Parcial.potenciacion(2, 31));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new Main();
    }
}