package carros.org.model;

public class Carro extends Veiculo {
    private int numeroPortas;
    private String tipoCombustivel;

    public Carro(String marca, String modelo, int anoFabricacao, double precoDiaria, int numeroPortas, String tipoCombustivel) {
        super(marca, modelo, anoFabricacao, precoDiaria);
        this.numeroPortas = numeroPortas;
        this.tipoCombustivel = tipoCombustivel;
    }

    public void exibirInfo() {
        System.out.println("Carro: " + this.getMarca() + " " + this.getModelo() + " " + this.getAnoFabricacao());
        System.out.println("Portas: " + numeroPortas + "Tipo de Combustivel: " + this.tipoCombustivel);
    }
}
