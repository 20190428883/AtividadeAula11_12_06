/**
 * Classe de teste que demonstra todas as operacoes da AlunoHashTable.
 */
public class Main {

    public static void main(String[] args) {
        AlunoHashTable tabela = new AlunoHashTable();

        System.out.println("--++--+--- Estado inicial -++--=--");
        System.out.println("isEmpty(): " + tabela.isEmpty());
        System.out.println("size(): " + tabela.size());

        System.out.println("\n-++--= Inserindo alunos (put) -++=---");
        tabela.put("Joao", "Engenharia", 20, new Aluno("Joao", "Engenharia", 20));
        tabela.put("Maria", "Medicina", 22, new Aluno("Maria", "Medicina", 22));
        tabela.put("Ana", "Direito", 19, new Aluno("Ana", "Direito", 19));
        System.out.println("size(): " + tabela.size());
        System.out.println("isEmpty(): " + tabela.isEmpty());

        System.out.println("\n-++--= Busca (get) -++--=");
        System.out.println("get(Joao, Engenharia, 20): " + tabela.get("Joao", "Engenharia", 20));
        System.out.println("get(Carlos, Fisica, 30): " + tabela.get("Carlos", "Fisica", 30));

        System.out.println("\n-++--= containsKey -++--=");
        System.out.println("containsKey(Maria, Medicina, 22): " + tabela.containsKey("Maria", "Medicina", 22));
        System.out.println("containsKey(Maria, Medicina, 99): " + tabela.containsKey("Maria", "Medicina", 99));

        System.out.println("\n-++--= Atualizacao (put em chave existente) -++--=");
        tabela.put("Joao", "Engenharia", 20, new Aluno("Joao Silva", "Engenharia", 20));
        System.out.println("Apos atualizar: " + tabela.get("Joao", "Engenharia", 20));
        System.out.println("size() (nao deve aumentar): " + tabela.size());

        System.out.println("\n-++--= Remocao (remove) -++--=");
        System.out.println("containsKey(Ana, Direito, 19): " + tabela.containsKey("Ana", "Direito", 19));
        System.out.println("size(): " + tabela.size());

        System.out.println("\n-++--= Teste de redimensionamento -++--=");
        for (int i = 0; i < 50; i++) {
            tabela.put("Aluno" + i, "Curso" + i, i, new Aluno("Aluno" + i, "Curso" + i, i));
        }
        System.out.println("size() apos inserir 50 alunos: " + tabela.size());
        System.out.println("get(Aluno25, Curso25, 25): " + tabela.get("Aluno25", "Curso25", 25));
        System.out.println("get(Maria, Medicina, 22) ainda presente: " + tabela.get("Maria", "Medicina", 22));

        System.out.println("\n-++--= clear -++--=");
        tabela.clear();
        System.out.println("size(): " + tabela.size());
        System.out.println("isEmpty(): " + tabela.isEmpty());
    }
}