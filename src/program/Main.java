package program;

import javax.swing.JOptionPane;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double a = Double.parseDouble(JOptionPane.showInputDialog("Informe o seu peso atual: "));
        double b = Double.parseDouble(JOptionPane.showInputDialog("Informe a sua altura exata:"));

        double imc = a / (b * b);
        String formatado = String.format("%.2f -- ", imc);


        if (imc < 18.5) {

            JOptionPane.showMessageDialog(null,
                    "O IMC do paciente é: " + formatado + " Abaixo do peso! ");


        } else if (imc >= 18.6 && imc <= 24.9) {

            JOptionPane.showMessageDialog(null,
                    "O IMC do paciente é: " + formatado + " Peso ideal! Parabéns!!! ");

        } else if (imc >= 25 && imc <= 29.9) {

            JOptionPane.showMessageDialog(null,
                    "O IMC do paciente é: " + formatado + " Atenção! Voce esta acima do peso. ");

        } else if (imc >= 30 && imc <= 34.9) {

            JOptionPane.showMessageDialog(null,
                    "O IMC do paciente é: " + formatado + " Obesidade Grau I ");

        } else if (imc >= 35 && imc <= 39.9) {

            JOptionPane.showMessageDialog(null,
                    "O IMC do paciente é: " + formatado + " Obesidade Grau II (Severa) ");

        } else {

            JOptionPane.showMessageDialog(null,
                    "O IMC do paciente é: " + formatado + " Obesidade Grau III (Morbida) ");

        }


        sc.close();

    }
}
