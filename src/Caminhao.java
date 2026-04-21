public class Caminhao extends Veiculo {

    private int numeroDeEixos;

    public Caminhao(String placa, double capacidadeKg, int numeroDeEixos) {
        super(placa, capacidadeKg);
        this.numeroDeEixos = numeroDeEixos;
    }

    public int getNumeroDeEixos() { return numeroDeEixos; }
    public void setNumeroDeEixos(int numeroDeEixos) { this.numeroDeEixos = numeroDeEixos; }

    @Override
    public String getTipoVeiculo() { return "Caminhao"; }

    @Override
    public String toString() {
        return super.toString() + ", eixos=" + numeroDeEixos + "]";
    }
}