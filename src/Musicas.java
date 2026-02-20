public class Musicas {
    public static void main(String[] args) {
        Musica musica1 = new Musica();
        musica1.titulo = "Sad";
        musica1.artista = "XXXtentation";
        musica1.anoDelancamento = 2018;

        musica1.exibeFichaTecnica();

        musica1.avalia(8);
        musica1.avalia(9);
        musica1.avalia(10);

        System.out.println("Média da Avaliação: " + musica1.retornaMedia());

    }
}
