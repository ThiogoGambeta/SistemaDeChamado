import java.util.ArrayList;
import java.util.List;

public class SistemaDeChamado {

    private List<Chamado> chamados;

    public SistemaDeChamado() {
        this.chamados = new ArrayList<>();
    }

    public void adicionar(Chamado chamado) {
        if (chamado == null) {
            System.out.println("Nao foi possivel adicionar um chamado nulo.");
            return;
        }

        chamados.add(chamado);
        System.out.println("Chamado adicionado: " + chamado);
    }

    public Chamado proximo() {
        if (chamados.isEmpty()) {
            return null;
        }

        int indiceProximo = buscarIndiceDoProximoChamado();
        return chamados.remove(indiceProximo);
    }

    public Chamado consultarProximo() {
        if (chamados.isEmpty()) {
            return null;
        }

        int indiceProximo = buscarIndiceDoProximoChamado();
        return chamados.get(indiceProximo);
    }

    public long tamanho() {
        return chamados.size();
    }

    private int buscarIndiceDoProximoChamado() {
        int indiceProximo = 0;

        for (int i = 1; i < chamados.size(); i++) {
            Chamado chamadoAtual = chamados.get(i);
            Chamado chamadoProximo = chamados.get(indiceProximo);

            if (chamadoAtual.getPrioridade() > chamadoProximo.getPrioridade()) {
                indiceProximo = i;
            }
        }

        return indiceProximo;
    }
}
