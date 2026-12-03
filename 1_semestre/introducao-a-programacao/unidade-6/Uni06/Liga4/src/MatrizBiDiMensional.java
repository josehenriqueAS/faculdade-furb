public class MatrizBiDiMensional {

    public static void main(String[] args) {
        //linha e coluna
        char[][] vetor = new char[3][3];
        vetor[0][0] = 'X';
        vetor[0][1] = 'O';
        vetor[1][0] = 'O';
        vetor[1][1] = 'O';
        vetor[1][2] = 'X';
        vetor[2][0] = 'X';
        vetor[2][1] = 'O';
        vetor[2][2] = 'X';
        for(int linha=0; linha<3; linha++){
            for(int coluna =0; coluna<3; coluna++){
                System.out.print( vetor[linha][coluna] + " ");
            }
            System.out.println();
        }

    }
    
}
