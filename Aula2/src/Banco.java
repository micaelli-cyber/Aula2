public class Banco {
    private int[] contas;
    private int tamanho;

    public Banco() {
        contas = new int[3];
        tamanho = 0;
    }

    public void adicionar(int posicao, int valor) {
        if (posicao < 0 || posicao > tamanho) {
            System.out.println("Posição inválida.");
            return;
        }

        if (tamanho == contas.length) {
            aumentarVetor();
        }

        for (int i = tamanho; i > posicao; i--) {
            contas[i] = contas[i - 1];
        }

        contas[posicao] = valor;
        tamanho++;
    }

    private void aumentarVetor() {
        int[] novo = new int[contas.length * 2];
        for (int i = 0; i < contas.length; i++) {
            novo[i] = contas[i];
        }
        contas = novo;
        System.out.println("Vetor aumentado para: " + contas.length);
    }

    public void mostrar() {
        for (int i = 0; i < tamanho; i++) {
            System.out.print(contas[i] + " ");
        }
        System.out.println();
    }

    public boolean posicaoOcupada(int posicao) {
        return posicao >= 0 && posicao < tamanho;
    }

    public void remover(int posicao) {
        if (!posicaoOcupada(posicao)) {
            System.out.println("Posição inválida para remoção.");
            return;
        }

        for (int i = posicao; i < tamanho - 1; i++) {
            contas[i] = contas[i + 1];
        }

        tamanho--;
        contas[tamanho] = 0; 

        System.out.println("Elemento removido da posição " + posicao);
    }

    public void removerUltimo() {
        if (tamanho == 0) {
            System.out.println("Nenhum elemento para remover.");
            return;
        }

        tamanho--;
        contas[tamanho] = 0; 
        System.out.println("Último elemento removido.");
    }

    public static void main(String[] args) {
        Banco banco = new Banco();

        banco.adicionar(0, 10);
        banco.adicionar(1, 15);
        banco.adicionar(2, 30);
        banco.adicionar(3, 40);
        banco.mostrar(); // 10 15 30 40

        banco.removerUltimo();  
        banco.mostrar();       

        banco.removerUltimo(); 
        banco.mostrar();       
        banco.remover(0);      
        banco.mostrar();       
        banco.removerUltimo(); 
        banco.mostrar();       
        banco.removerUltimo(); 
}
}
