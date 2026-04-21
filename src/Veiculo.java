public abstract class Veiculo {

    private String placa;
    private double capacidadeKg;

    /**
     * Construtor da classe Veiculo.
     *
     * @param placa        Placa do veículo
     * @param capacidadeKg Capacidade máxima de carga em kg
     */
    public Veiculo(String placa, double capacidadeKg) {
        if (capacidadeKg <= 0) {
            throw new IllegalArgumentException("Capacidade deve ser um valor positivo. Valor recebido: " + capacidadeKg);
        }
        this.placa = placa;
        this.capacidadeKg = capacidadeKg;
    }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public double getCapacidadeKg() { return capacidadeKg; }
    public void setCapacidadeKg(double capacidadeKg) {
        if (capacidadeKg <= 0) throw new IllegalArgumentException("Capacidade deve ser positiva.");
        this.capacidadeKg = capacidadeKg;
    }

    public abstract String getTipoVeiculo();

    @Override
    public String toString() {
        return getTipoVeiculo() + " [placa=" + placa + ", capacidade=" + capacidadeKg + "kg]";
    }
}