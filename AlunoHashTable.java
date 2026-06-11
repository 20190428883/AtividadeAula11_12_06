
public class AlunoHashTable {
    
    private int capacidadeInicial;
    private double fatorCarga;

    private Node[] buckets;
    private int tamanho; 

    public AlunoHashTable() {
        this.capacidadeInicial = 16;
        this.fatorCarga = 0.75;
        this.buckets = new Node[this.capacidadeInicial];
        this.tamanho = 0;
    }

    public AlunoHashTable(int capacidadeInicial) {
        if (capacidadeInicial < 1) {
            capacidadeInicial = this.capacidadeInicial;
        }
        this.buckets = new Node[capacidadeInicial];
        this.tamanho = 0;
    }


    private String montarChave(String nome, String curso, int idade) {
        return nome + curso + idade;
    }

    private int hashFunction(String key, int tableSize) {
        long hash = 0;
        for (int i = 0; i < key.length(); i++) {
            hash = (hash * 31) + key.charAt(i);
        }
        return (int) (Math.abs(hash) % tableSize);
    }

    public void put(String nome, String curso, int idade, Aluno aluno) {
        String chave = montarChave(nome, curso, idade);
        int indice = hashFunction(chave, buckets.length);

        Node atual = buckets[indice];
        while (atual != null) {
            if (atual.key.equals(chave)) {
                atual.aluno = aluno;
                return;
            }
            atual = atual.proximo;
        }

        Node novo = new Node(chave, aluno);
        novo.proximo = buckets[indice];
        buckets[indice] = novo;
        tamanho++;

        if (tamanho > buckets.length * this.fatorCarga) {
            resize();
        }
    }

    public Aluno get(String nome, String curso, int idade) {
        String chave = montarChave(nome, curso, idade);
        int indice = hashFunction(chave, buckets.length);

        Node atual = buckets[indice];
        while (atual != null) {
            if (atual.key.equals(chave)) {
                return atual.aluno;
            }
            atual = atual.proximo;
        }
        return null;
    }

    public void remove(String nome, String curso, int idade) {
        String chave = montarChave(nome, curso, idade);
        int indice = hashFunction(chave, buckets.length);

        Node atual = buckets[indice];
        Node anterior = null;

        while (atual != null) {
            if (atual.key.equals(chave)) {
                if (anterior == null) {
                    buckets[indice] = atual.proximo;
                } else {
                    anterior.proximo = atual.proximo;
                }
                tamanho--;
            }
            anterior = atual;
            atual = atual.proximo;
        }

    }

    public boolean containsKey(String nome, String curso, int idade) {
        return get(nome, curso, idade) != null;
    }

    public int size() {
        return tamanho;
    }

    public boolean isEmpty() {
        return tamanho == 0;
    }

    public void clear() {
        this.buckets = new Node[this.capacidadeInicial];
        this.tamanho = 0;
    }

    private void resize() {
        Node[] antigos = buckets;
        Node[] novos = new Node[antigos.length * 2];

        for (int i = 0; i < antigos.length; i++) {
            Node atual = antigos[i];
            while (atual != null) {
                Node proximo = atual.proximo; 

                int novoIndice = hashFunction(atual.key, novos.length);
                atual.proximo = novos[novoIndice];
                novos[novoIndice] = atual;

                atual = proximo;
            }
        }
        this.buckets = novos;
    }
}