public class PilhaSimples {
    String [] pilha;
    String topoPilha;

    public PilhaSimples(int tamanho) {
        this.pilha = new String[tamanho];
    }

    private boolean estaCheia() {
        for (String string : this.pilha) {
            if (string == null) {
                return false;
            }
        }
        return true;
    }
    private int encontrarPosicaoVazia() {
        int i;
        for (i = 0; i < this.pilha.length; i++) {
            if (this.pilha[i] == null) {
                return i;
            }
        }
        return i;
    }
    public void empilhar(String elemento){
        if (!estaCheia()){
            this.pilha[encontrarPosicaoVazia()] = elemento;
            this.topoPilha = elemento;
        }else{
            System.out.println("A pilha está cheia!");
        }
    }
    public void desempilhar(){
        if (estaCheia()){
            for (int i = 0; i < this.pilha.length; i++){
                if (this.pilha[i].equals(topoPilha)){
                    this.pilha[i] = null;
                }
            }
        }else{
            for (int i = 0; i < this.pilha.length-1; i++){
                if (this.pilha[i].equals(topoPilha)){
                    this.pilha[i] = null;
                }
            }
        }
    }
    public void exibir(){
        for(String pilha : this.pilha){
            System.out.println(pilha);
        }
    }
}
