public class PilhaDinamica {
    No pilha;
    String topoPilha;

    public PilhaDinamica() {
        this.pilha = null;
    }
    private boolean existeInicio() {
        if (this.pilha == null) {
            return false;
        } else {
            return this.pilha.getConteudo() != null;
        }
    }
    public void empilhar(String elemento){
        No novoNo = new No(elemento);
        novoNo.setProx(this.pilha);
        this.pilha = novoNo;
    }
    public void desempilhar(){
        if (!existeInicio()){
            System.out.println("Pilha vazia.");
        }else {
            this.pilha = this.pilha.getProx();
        }
    }
    public void exibir(){
        if (this.pilha == null) {
            System.out.println("Pilha vazia.");
            return;
        }
        No aux = this.pilha;
        while (aux != null) {
            if (aux.getConteudo() != null) {
                System.out.println(aux.getConteudo());
            }
            aux = aux.getProx();
        }
    }
}
