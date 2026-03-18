public class Main {
    public static void main(String[] args) {
        PilhaSimples pilhaSimples = new PilhaSimples(5);

        pilhaSimples.empilhar("A");
        pilhaSimples.empilhar("B");
        pilhaSimples.empilhar("C");
        pilhaSimples.empilhar("D");
        //pilhaSimples.empilhar("E");
        pilhaSimples.desempilhar();

        pilhaSimples.exibir();
    }
}
