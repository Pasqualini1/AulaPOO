
package br.unipar.primeira.aula.poo;

import br.unipar.primeira.aula.poo.model.Professor;
import javax.swing.JOptionPane;

public class PrimeiraAulaPoo {

    public static void main(String[] args) {
        
        Aluno aluno = new Aluno(); //instanciando um 
        aluno.nome = "Anderson";
        aluno.ra = "17221";
        aluno.idade = 32;
        aluno.telefone = "(45) 98908908";
        
        Aluno aluno2 = new Aluno(); //instanciando outro objeto
        aluno2.cpf = "578293847598723894";
        aluno2.idade = 11;
        aluno2.ra = "4324234234";
        aluno2.nome = "Teste";
        
        String result = JOptionPane.showInputDialog("Informe o nome: ");
        String idade = JOptionPane.showInputDialog("Informe a Idade: ");
        
        Professor professor = new Professor();
        professor.setNome(result);
        professor.setIdade(Integer.valueOf(idade));
        
        JOptionPane.showMessageDialog(null, "Nome do Professor é " + professor.getNome());
        JOptionPane.showMessageDialog(null, "Idade é " + professor.getIdade());
        
        
        
    }
}
