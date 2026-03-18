public class MainDinamica {
    public static void main(String[] args) {
        PilhaDinamica pilhaDinamica = new PilhaDinamica();

        pilhaDinamica.empilhar("A");
        pilhaDinamica.empilhar("B");
        pilhaDinamica.empilhar("C");
        pilhaDinamica.desempilhar();
        pilhaDinamica.exibir();
    }
}
