package alunos;

import java.util.ArrayList;
import java.util.List;

public class Alunos {

    private List<Alunos> alunos;
    
    private String nome;
    private double nota;

    
     public List<Alunos> getAlunos() {
        return alunos;
    }


    public void setAlunos(List<Alunos> alunos) {
        this.alunos = alunos;
    }


    public String getNome() {
        return nome;
    }


    public void setNome(String nome) {
        this.nome = nome;
    }


    public double getNota() {
        return nota;
    }


    public void setNota(double nota) {
        this.nota = nota;
    }


     @Override
    public String toString(){
        return nome + " - Media - " + nota;
    }


     public Alunos(List<Alunos> alunos, String nome, double nota) {
        this.alunos = alunos;
        this.nome = nome;
        this.nota = nota;
     }

      public Alunos(Str){
        alunos = new ArrayList<>();
    }

     public void notasAluno(double nota){    

    for (Alunos notas : alunos){
    System.out.println("Notas" + notas);    
    }
     }
    

}
