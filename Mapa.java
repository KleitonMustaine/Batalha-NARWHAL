public class Mapa {
    private char[][] visivel;
    private char[][] interno;
    private int tamanho = 20;

    public Mapa() {
        visivel = new char[tamanho][tamanho];
        interno = new char[tamanho][tamanho];
        inicializar();
    }

    private void inicializar() {
        for(int i=0;i<tamanho;i++){
            for(int j=0;j<tamanho;j++){
                visivel[i][j] = 'O';
                interno[i][j] = 'V';
            }
        }
    }

    public void mostrarMapaVisivel() {
        for(char[] linha : visivel){
            for(char c : linha){
                System.out.print(c + " ");
            }
            System.out.println();
        }
    }

    public char[][] getInterno() { return interno; }
    public char[][] getVisivel() { return visivel; }
}