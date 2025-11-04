package carros.org.model;

public class Moto extends Veiculo{
    private int cilindradas;
    private String tipoPartida;

    public Moto(String marca, String modelo, int anoFabricacao, double precoDiaria, int cilindradas, String tipoPartida) {
        super(marca, modelo, anoFabricacao, precoDiaria);
        this.cilindradas = cilindradas;
        this.tipoPartida = tipoPartida;
    }

    public void exibirInfo(){
        System.out.println("Moto: "  + this.getMarca() + " " + this.getModelo() + " " + this.getAnoFabricacao());
        System.out.println("Cilindradas: " + this.cilindradas + "cc Tipo de Partida: " + this.tipoPartida);
    }
}
