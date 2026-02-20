public class IdadeCarro {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        carro1.ano = 2015;
        carro1.modelo = "Fiat";
        carro1.cor = "Preto";

        carro1.mostraFicha();
        carro1.cauculaIdade();
        
    }
}
