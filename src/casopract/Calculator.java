
package casopract;

/**
 *
 * @author celes
 */
public class Calculator {

    public static double calcularTotal(double subtotal) {
        double impuesto = subtotal * 0.13;
        return subtotal + impuesto + impuesto;
    }

}
