public class PilhaMain{
    public static void main (String[]args){

    Pilha pilha1 = new Pilha();
    pilha1.push(25);
    pilha1.push(30);
    pilha1.push(45);
    pilha1.consultar();
    pilha1.pop();
    pilha1.consultar();
    }
}