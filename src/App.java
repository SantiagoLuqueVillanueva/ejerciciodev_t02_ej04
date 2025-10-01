public class App {
    public static void main(String[] args) throws Exception {
        double eur = 6.00;
        int conv = (int)(eur * 166.386);

        System.out.printf("%f euros son %d pesetas.", eur, conv);
    }
}
