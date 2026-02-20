public class Carro {
    String modelo;
    int ano;
    String cor;

    void mostraFicha(){
        System.out.println("Modelo do Carro: " + modelo);
        System.out.println("Ano do Carro: " + ano);
        System.out.println("Cor do carro: " + cor);
    }

    void cauculaIdade (){
        System.out.println("Idade do Carro: " + (2025 - ano) + " anos");

    }

}
