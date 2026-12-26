import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        BigDecimal n1 = new BigDecimal("65.932718465893025556108368910267493");
        System.out.println(n1);
        System.out.println(n1.negate());
        System.out.println(n1.multiply(new BigDecimal("34.19276600111175")));
        System.out.println(n1.compareTo(new BigDecimal(20)));
    }
}