import alunos.Alunos;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class App {

    public static void main(String[] args) {

        Alunos a1 = new Alunos("Cassio", 8);
        Alunos a2 = new Alunos("Duda", 7);
        Alunos a3 = new Alunos("Helena", 7);
        Alunos a4 = new Alunos("Raquel", 8);

        List<Alunos> alunos = new ArrayList<>();
        alunos.add(a1);
        alunos.add(a2);
        alunos.add(a3);
        alunos.add(a4);

        alunos.sort(Comparator.comparingDouble(Alunos::getNota).reversed());

        System.out.println("Alunos ordenados por nota (do maior para o menor):");
        for (Alunos a : alunos) {
            a.exibirDados();
        }


    }
}