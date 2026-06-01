public class Main {

    public static void main(String[] args) {

        SistemaDeChamado sistema = new SistemaDeChamado();

        System.out.println("========================================");
        System.out.println(" SISTEMA DE FILA DE CHAMADOS - TI");
        System.out.println("========================================\n");

        sistema.adicionar(new Chamado(2, "Computador nao liga"));
        sistema.adicionar(new Chamado(5, "Servidor fora do ar"));
        sistema.adicionar(new Chamado(1, "Impressora sem conexao"));
        sistema.adicionar(new Chamado(5, "Sistema ERP travando"));
        sistema.adicionar(new Chamado(3, "Internet lenta"));
        sistema.adicionar(new Chamado(1, "Troca de teclado"));

        System.out.println("\nQuantidade de chamados na fila: " + sistema.tamanho());

        System.out.println("\nConsultando o proximo chamado sem remover:");
        System.out.println(sistema.consultarProximo());

        System.out.println("\nQuantidade continua igual apos consultar: " + sistema.tamanho());

        System.out.println("\nIniciando atendimento dos chamados:\n");

        while (sistema.tamanho() > 0) {
            Chamado chamadoAtendido = sistema.proximo();

            System.out.println("Chamado atendido: " + chamadoAtendido);
            System.out.println("Chamados restantes: " + sistema.tamanho());
            System.out.println("----------------------------------------");
        }

        System.out.println("\nTodos os chamados foram atendidos.");

        System.out.println("\nTentando consultar chamado em fila vazia:");
        System.out.println(sistema.consultarProximo());

        System.out.println("\nTentando atender chamado em fila vazia:");
        System.out.println(sistema.proximo());
    }
}
