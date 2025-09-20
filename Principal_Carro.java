import java.util.Scanner;
public class Principal_Carro {

    public static void main(String[] args){
    //Carro carro1 = new Carro (null, null, 0, null, 0);
    //System.out.println("O modelo do carro é: " + carro1.getModelo());
    //carro1.setModelo("palio");
    //System.out.println("O modelo do carro é: " + carro1.getModelo());
    //System.out.println("A placa do carro é:  " + carro1.getPlaca() + " e sua velocidade é: " + carro1.getVelocidade() + "km/h");
    //------------------------carro 2-----------------------
    Scanner usuario = new Scanner(System.in);
    System.out.println("Digite o modelo do Carro: ");
    String modelo = usuario.nextLine();

    System.out.println("Digite o Ano do Carro: ");
    int ano = usuario.nextInt();
    usuario.nextLine();

    System.out.println("Digite a velocidade do Carro: ");
    int velocidade = usuario.nextInt();
    usuario.nextLine();

    System.out.println("Digite a placa do Carro: ");
    String placa = usuario.nextLine();

    System.out.println("Digite a cor do Carro: ");
    String cor = usuario.nextLine();


    Carro carro3 = new Carro(modelo, cor, ano, placa, velocidade);

    System.out.println("O modelo do carro é: " + carro3.getModelo());
    System.out.println("A cor do seu carro é: " + carro3.getCor());
    System.out.println("O ano do seu carro é: " + carro3.getAno());
    System.out.println("A placa do seu carro é: " + carro3.getPlaca());
    System.out.println("A velocidade registrada do seu carro foi de: " + carro3.getVelocidade() + " KM");

    usuario.close();




}







}