public class ResultadoEscolar {
    public static void main(String[] args) {
        
      //Condicional Encadeada
      
        int nota = 5;
        String resultado;

        if (nota >= 7) {
            resultado = "Aprovado";
        
        }else if (nota >=7 && nota <=10){
        System.out.println("Aprovado");
        
       }else{
            resultado = "Reprovado";
        

        System.out.println(resultado);
    }
}
    }