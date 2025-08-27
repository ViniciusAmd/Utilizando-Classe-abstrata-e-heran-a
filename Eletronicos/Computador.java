class Computador extends DispositivoEletronico{
    
    public Computador(String marca){
        super(marca);
    }

    @Override
    void ligar(){
        System.out.println("O " + eletronico + " esta ligando o sistema operacional!");
    }
    
}