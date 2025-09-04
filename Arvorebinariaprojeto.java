public class Arvorebinariaprojeto <T extends Comparable<T>> implements ProjetoArvore <T>{
    Nodoprojeto <T> raiz;
    
    public Arvorebinariaprojeto (){
        this.raiz = null;
        
    }

    @Override
    public void inserir(T objeto) {
        this.raiz = inserirRecursivo(this.raiz, objeto);
    }

    private Nodoprojeto<T> inserirRecursivo(Nodoprojeto<T> noAtual, T objeto){
        if (noAtual == null){
            return new Nodoprojeto (objeto);

        }
        if (noAtual.objeto.compareto (objeto) >= 1 );{  
        noAtual.filhoesquerda = inserirRecursivo  (noAtual.filhoesquerda, objeto);}

        else if(noAtual.objeto,compareto(objeto) < 1);{ 
        noAtual.filhodireita = inserirRecursivo (noAtual.filhodireita, objeto);  }
   
        return noAtual; }

        public Nodoprojeto<T> pesquisa (T objeto){
            return pesquisaRecursivo (this.raiz, objeto);
            
        }

        private Nodoprojeto<T> pesquisaRecursivo (Nodoprojeto<T> noAtual,T objeto){
            if (noAtual == null || noAtual.objeto == objeto){
                return noAtual;
            }
            if (noAtual.objeto.compareto(objeto) <1 ){
                return pesquisaRecursivo(noAtual.filhoesquerda, objeto); 
            }
            else{
                return pesquisaRecursivo(noAtual.filhodireita, objeto);
            }
        } 

public void imprimePrefixado (){
    imprimePrefixado ();
}

private void imprimePreFixadoRecursivo (Nodoprojeto<T> no){
    if (no != null){
        System.out.println(no.objeto +"");
        imprimePreFixadoRecursivo(no.filhoesquerda);
        imprimePreFixadoRecursivo(no.filhodireita);
    }
}

public void imprimeemOrdem(){
        imprimeemOrdemRecursivo(this.raiz);
    }

    private void imprimeemOrdemRecursivo(Nodoprojeto <T> no){
        if(no!= null){
            imprimeemOrdemRecursivo(no.filhoesquerda);
            System.out.print(no.objeto + " ");
            imprimeemOrdemRecursivo(no.filhodireita);
        }
    }

    @Override
    public void imprimePreFixado() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

}



    


