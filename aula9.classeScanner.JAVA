import java.util.Scanner;
public class aula9b_Classe_Scanner {
    public static void main (string[]arg){
        Scanner teclado = new Scanner (System.in)
        Carro09 meucarro = new Carro09();

        System.out.println("===cadastero do veiculo");
        System.out.println("digite o modelo do carro");
        meuCarro.modelo = teclado.nextLine();

        System.out.println("digite a cor do carro");
        meuCarro.cor = teclado.nextLine();

        
        System.out.println("digite o ano do carro");
        meuCarro.ano = teclado.nextLine();

        System.out.println("\n----Carro cadastro com sucesso");
        System.out.println("modelo" + meuCarro.modelo);
        System.out.println("cor: " + meuCarro.cor);
        System.out.println("ano: " + meuCarro.ano);
        
    }teclado.close
}