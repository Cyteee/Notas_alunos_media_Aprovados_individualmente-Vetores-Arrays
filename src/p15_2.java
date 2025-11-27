import java.util.Locale;
import java.util.Scanner;

public class p15_2 {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a quantidade de alunos que deseja cadastrar: ");
        int N = sc.nextInt();

        String[] nomes = new String[N];
        double[] notas1 = new double[N];
        double[] notas2 = new double[N];

        double soma = 0.0;

        for (int i=0;i<N; i++){
            System.out.println("Digite o nome do Aluno, a nota do 1o semestre e a nota do 2o semestre: ");
            nomes[i] = sc.next();
            notas1[i] = sc.nextDouble();
            notas2[i] = sc.nextDouble();
        }

        System.out.println("Alunos aprovados: ");
        for (int i=0;i<N;i++){
            double mediaAluno = (notas1[i] + notas2[i]) / 2.0 ;
            if (mediaAluno >= 6.0){
                System.out.println(nomes[i]);
            }
        }

        sc.close();
    }
}