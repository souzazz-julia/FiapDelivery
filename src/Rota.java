public class Rota {

    private Pacote pacote;
    private Veiculo veiculo;

    public Rota(Pacote pacote, Veiculo veiculo) {
        this.pacote = pacote;
        this.veiculo = veiculo;
    }

    public Pacote getPacote() { return pacote; }
    public Veiculo getVeiculo() { return veiculo; }

    public void iniciarEntrega() {
        pacote.atualizarStatus("Em trânsito");
        System.out.println("Levando pacote " + pacote.getCodigo()
                + " no veículo " + veiculo.getPlaca()
                + " (" + veiculo.getTipoVeiculo() + ")");
    }
}