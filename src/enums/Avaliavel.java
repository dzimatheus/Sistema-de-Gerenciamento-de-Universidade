package enums;

import model.Aluno;

public interface Avaliavel {
    // Interface para as notas dos alunos, passando aluno e a sua nota como argumento
    void avaliarAluno(Aluno aluno, double nota);
}
