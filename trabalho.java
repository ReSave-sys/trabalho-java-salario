import java.util.Scanner;

public class Trabalho {
    public static void main(String[]args) {
        Scanner LeitorDeEntradas = new Scanner(System.in);
        float ValorSalario = LeitorDeEntradas.nextFloat();
        Float ValorBeneficios = LeitorDeEntradas.nextFloat();

        Float ValorImposto = 0;
        If (ValorSalario >= 0 && ValorSalario <= 1100) {
            ValorImposto = 0.05f * ValorSalario;
            else if (ValorSalario >= 1100.01 && ValorSalario <= 2500.00) {
                ValorImposto = 0.10f * ValorSalario;
            } else{
                ValorImposto = 0.15f * ValorSalario;

            }
               float Saida = ValorSalario - ValorImposto + ValorBeneficios;
               System.out.printf("O salario final e: %.2f", Saida); 
            }

    }
}