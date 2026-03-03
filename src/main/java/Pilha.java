public class Pilha {
    private No topo = null;

    public void push (int valor){
        No p = new No();
        p.setDado(valor);
        p.setProximo(topo);
        topo = p;
    }

    public void consultar(){
        if(topo == null){
            System.out.println("A pilha está vazia");
        }else{
            No aux = topo;
            System.out.println("Elementos da pilha:");
            while(aux != null){
                System.out.println(aux.getDado());
                aux = aux.getProximo();
            }
        }
    }

    public int pop(){
        if(topo == null){
            System.out.println("A pilha está vazia");
            return -1;
        }else{
            int valorRemovido = topo.getDado();
            topo = topo.getProximo();
            return valorRemovido;
        }
    }
}