public class CaixaEletronico {
    public static void main(String[] args) {
       //Condicional Composta
       // CaixaEletronico.java
        

       double saldo = 25.0;
       double valorSolicitado = 26.0;

       if(valorSolicitado < saldo){
        saldo = saldo - valorSolicitado;
        System.out.println("novo saldo:" + saldo);
       
       }else
        System.out.println("Salsa insuficiente para realizar a operação");
}
}
