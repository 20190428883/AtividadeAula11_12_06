public class Node {
        String key;
        Aluno aluno;
        Node proximo;

        Node(String key, Aluno aluno) {
            this.key = key;
            this.aluno = aluno;
            this.proximo = null;
        }
}

