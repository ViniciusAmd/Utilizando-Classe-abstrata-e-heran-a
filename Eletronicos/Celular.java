class Celular extends DispositivoEletronico{

    public Celular (String marca){
        super(marca);
    }

    @Override
    void ligar(){
        System.out.println("O " + eletronico + " esta ligado, aguarde a inicializacao!");
    }
}