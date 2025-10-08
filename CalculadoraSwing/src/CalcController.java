public class CalcController {
    private double valorAtual = 0; //valor de calculo
    private String operador = ""; //sinal da operacao
    private boolean novoNumero = true; //valor numerico

    private CalcService calcService = new CalcService();

    public String processarEntrada(String entrada, String valorDisplay){
        
        try {

            if(entrada.matches("[0-9\\.]")){
                if(novoNumero){
                    valorDisplay = entrada;
                    novoNumero = false;
                }
                else{
                    valorDisplay += entrada;
                }

            }
            if(entrada.equals("CE")){
                valorAtual = 0;
                operador = "";
                novoNumero = true;
                return "";
            }
            if(entrada.equals("=")){
                double valor2 = Double.parseDouble(valorDisplay);
                Operacao op = getOperacao(operador);
                double resultado = calcService.calcular(valorAtual, valor2, op);
                valorAtual = resultado;
                novoNumero = true;
                return String.valueOf(resultado);

            }
            if(entrada.matches("[\\+\\-X/]")){
                operador = entrada;
                valorAtual = Double.parseDouble(valorDisplay);
                novoNumero = true;
                return valorDisplay;

            }

        } catch (Exception e) {
            return "ERRO";
        }

        return valorDisplay;
    }
    private Operacao getOperacao(String op){
        switch(op){
            case "+" ->{
                return new AdicionarOperacao();
            }
            case "-" ->{
                return new SubtrairOperacao();
            }
            case "X" ->{
                return new MultiplicarOperacao();
            }
            case "/" ->{
                return new DividirOperacao();
            }
            default -> throw new IllegalArgumentException("Operação Ilegal");
        }
    }
}
