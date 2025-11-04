import carros.org.model.Carro;
import carros.org.model.Moto;
import formas.org.model.Circulo;
import formas.org.model.Retangulo;
import formas.org.model.Triangulo;
import funcionarios.org.model.Desenvolvedor;
import funcionarios.org.model.Funcionario;
import funcionarios.org.model.Gerente;
import produtos.org.model.Eletronico;
import produtos.org.model.Livro;
import produtos.org.model.Roupa;

public class Main {
    public static void main(String[] args) {
//Atividade 1
        Funcionario f1 = new Funcionario("Carlos", "111.222.333-44", 3000);
        Gerente g1 = new Gerente("Mariana", "444.555.666-77", 5000, "Recursos Humanos", 26);
        Desenvolvedor d1 = new Desenvolvedor("Rikelmy", "638.914.125-05", 4000, "Java", 980);

        System.out.println("----------------- Atividade 1 ----------------");
        System.out.println("Funcionário: " + f1.getNome() + " / Salário Total: " + f1.calcularSalario());
        System.out.println("Gerente: " + g1.getNome() + " / Salário Total: " + g1.calcularSalario() + " / Departamento: " + g1.getDepartamento());
        System.out.println("Nome: " + d1.getNome() + " / Salário Total: " + d1.calcularSalario() + " / Linguagem Principal: " + d1.getLinguagemPrincipal());

//Atividade2

        Carro carro1 = new Carro("Toyota", "Corolla", 2020, 220, 4, "Gasolina");
        Moto moto1 = new Moto("Honda", "CG 160", 2022, 120, 160, "Elétrica");

        System.out.println("----------------- Atividade 2 ----------------");
        carro1.exibirInfo();
        System.out.println("Custo da locação por 5 dias: R$" + carro1.calcularDiaria(5));
        System.out.println("Custo de locação por 13 dias: R$" + moto1.calcularDiaria(13));

//Ativadade 3

        Eletronico eletronico1 = new Eletronico ("Smartphone", 3000, "8889997777", "Samsung", "Bivolt");
        Livro livro1 = new Livro("O Senhor dos Anéis", 89.90, "878798989", "J.R.R. Tolkien", "978-85-359-0277-7");
        Roupa roupa1 = new Roupa("Camiseta", 79.90, "909545321", "M", "Algodão");

        System.out.println("----------------- Atividade 3 ----------------");
        eletronico1.exibirInfo();
        livro1.exibirInfo();
        roupa1.exibirInfo();

//Atividade 4

        Circulo circulo1 = new Circulo(5);
        Retangulo retangulo1 = new Retangulo(8, 20);
        Triangulo triangulo1 = new Triangulo(13, 15, 12, 14, 15);

        System.out.println("----------------- Atividade 4 ----------------");
        System.out.println("Área: " + circulo1.calcularArea());
        System.out.println("Perimetro: " + circulo1.calcularPerimetro());
        System.out.println("Área: " + retangulo1.calcularArea());
        System.out.println("Perimetro: " + retangulo1.calcularPerimetro());
        System.out.println("Área: " + triangulo1.calcularArea());
        System.out.println("Perimetro: " + triangulo1.calcularPerimetro());



    }
}