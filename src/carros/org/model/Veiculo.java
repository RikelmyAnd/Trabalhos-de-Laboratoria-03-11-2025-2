package carros.org.model;

public class Veiculo {
    private  String marca;
    private String modelo;
    private int anoFabricacao;
    private double precoDiaria;

    public Veiculo(String marca, String modelo, int anoFabricacao, double precoDiaria) {
        this.marca = marca;
        this.modelo = modelo;
        this.anoFabricacao = anoFabricacao;
        this.precoDiaria = precoDiaria;
    }

    public double calcularDiaria(int dias){
        return this.precoDiaria * dias;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAnoFabricacao() {
        return anoFabricacao;
    }

    public double getPrecoDiaria() {
        return precoDiaria;
    }
}
