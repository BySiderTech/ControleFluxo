public class ExemploForArray {
    public static void main(String[] args){

    // em arrays o indice inicia-se em 0, ou seja, o primeiro elemento do array está no indice 0, o segundo no indice 1 e assim por diante.
    
    String alunos[] = { "FELIPE", "JONAS", "JULIA", "MARCOS" };

	for (int x=0; x<alunos.length; x++) {

		System.out.println("O aluno no indice x=" + x + " é " + alunos[x]);
	}

}
}