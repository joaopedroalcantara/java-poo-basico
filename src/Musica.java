public class Musica {
    String titulo;
    String artista;
    int anoDelancamento;
    double nota;
    double avaliacao;
    int numDeAvaliacao;

    void exibeFichaTecnica(){
        System.out.println("Música: " + titulo);
        System.out.println("Artista: " + artista);
        System.out.println("Ano de Lançamento: " + anoDelancamento);
    }

    void avalia(double nota){
        avaliacao += nota;
        numDeAvaliacao++;
    }

    double retornaMedia(){
        return avaliacao / numDeAvaliacao;
    }
}
