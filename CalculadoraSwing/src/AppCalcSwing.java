import javax.swing.SwingUtilities;

public class AppCalcSwing {
    public static void main(String[] args) throws Exception {
        SwingUtilities.invokeLater(()->{

            CalcForm fCalc = new CalcForm();
            fCalc.setVisible(true);  

        });
       
    }
}
