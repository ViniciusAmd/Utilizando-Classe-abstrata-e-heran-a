abstract class DispositivoEletronico{
    String eletronico;

    public DispositivoEletronico(String eletronico){
        this.eletronico = eletronico;
    }

    public void desligar(){
        System.out.println("O " + eletronico + " foi desligado!");
    }

    abstract void ligar();
}