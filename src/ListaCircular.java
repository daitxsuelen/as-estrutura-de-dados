public class ListaCircular {
    private No fim;

    public ListaCircular() {
        this.fim = null;
    }

    public void inserir(Casa casa) {
        No novo = new No(casa);

        if (fim == null) {
            fim = novo;
            fim.proximo = fim;
        } else {
            novo.proximo = fim.proximo;
            fim.proximo = novo;
            fim = novo;
        }
    }

    public No getInicio() {
        return (fim == null ? null : fim.proximo);
    }
}
