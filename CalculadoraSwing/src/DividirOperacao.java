public class DividirOperacao implements Operacao {

    @Override
    public double executar(double a, double b) {
        if (b == 0) throw new ArithmeticException("Divisão por Zero");
        return a / b;
    }

}
