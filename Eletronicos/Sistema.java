public class Sistema{
    public static void main(String [] args){
        DispositivoEletronico Cell = new Celular("Celular");
        DispositivoEletronico Pc = new Computador("Notebook");

        Cell.ligar();
        Cell.desligar();

        Pc.ligar();
        Pc.desligar();

    }
}