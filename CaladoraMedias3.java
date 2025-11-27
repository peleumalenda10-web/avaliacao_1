import java.util.Scanner;

public class CaladoraMedias3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[8];

        // Coleta das 8 notas
        System.out.println("Digite as 8 notas do aluno:");
        for (int i = 0; i < 8; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        // Cálculo das médias bimestrais
        double mediaBimestre1 = (notas[0] + notas[1]) / 2.0;
        double mediaBimestre2 = (notas[2] + notas[3]) / 2.0;
        double mediaBimestre3 = (notas[4] + notas[5]) / 2.0;
        double mediaBimestre4 = (notas[6] + notas[7]) / 2.0;

        // Cálculo das médias semestrais
        double mediaSemestre1 = (mediaBimestre1 + mediaBimestre2) / 2.0;
        double mediaSemestre2 = (mediaBimestre3 + mediaBimestre4) / 2.0;

        // Cálculo da média final
        double mediaFinal = (mediaSemestre1 + mediaSemestre2) / 2.0;

        // Exibição dos resultados
        System.out.println("\n--- Resultados ---");
        System.out.println("Média Bimestral 1: " + mediaBimestre1);
        System.out.println("Média Bimestral 2: " + mediaBimestre2);
        System.out.println("Média Bimestral 3: " + mediaBimestre3);
        System.out.println("Média Bimestral 4: " + mediaBimestre4);
        System.out.println("Média Semestral 1: " + mediaSemestre1);
        System.out.println("Média Semestral 2: " + mediaSemestre2);
        System.out.println("Média Final: " + mediaFinal);

        scanner.close();
    }
}