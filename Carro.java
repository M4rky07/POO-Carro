public class Carro {
    private String modelo;
    private String cor;
    private int ano;
    private String placa;
    private int velocidade;

public Carro (String modelo, String cor, int ano, String placa, int velocidade){
    this.modelo = modelo;
    this.cor = cor;
    this.ano = ano;
    this.placa = placa;
    this.velocidade = velocidade;
    }

    public void setModelo(String modelo){
        this.modelo = modelo;
    }
    public void setCor(String cor){
        this.cor = cor;
    }
    public void setAno(int ano){
        this.ano = ano;
    }
    public void setPlaca(String placa){
        this.placa = placa;
    }
    public void setVelocidade(int velocidade){
        this.velocidade = velocidade;
    }
    public String getModelo(){
        return modelo;
    }
    public String getCor(){
        return cor; 
    }
    public int getAno(){
        return ano;
    }
    public String getPlaca(){
        return placa;
    }
    public int getVelocidade(){
        return velocidade;
    }
}