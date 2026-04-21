public class Principal {

    public static void main(String[] args) {

        // Entrega por Caminhão
        Caminhao caminhao = new Caminhao("JUH2005", 5000.0, 6);
        Pacote pacotePesado = new Pacote("BR378", 10.5, "Pendente");
        Rota rotaCaminhao = new Rota(pacotePesado, caminhao);
        rotaCaminhao.iniciarEntrega();

        // Entrega por Moto
        Moto moto = new Moto("CLA2002", 30.0, true);
        Pacote pacoteLeve = new Pacote("BR001", 1.2, "Pendente");
        Rota rotaMoto = new Rota(pacoteLeve, moto);
        rotaMoto.iniciarEntrega();
    }
}