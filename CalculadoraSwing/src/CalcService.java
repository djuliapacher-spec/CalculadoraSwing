public class CalcService {
   public double calcular(double a, double b, Operacao op){
     return op.executar(a, b);
   }
}
