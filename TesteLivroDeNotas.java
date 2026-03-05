public class TesteLivroDeNotas {
    public static void main(String[] args) {
        LivroDeNotas livro1 = new LivroDeNotas("POO");
        // atribuir o nome POO
        //livro1.setNomeDisciplina("POO");
        livro1.exibirMensagem();
        //Fazer um novo livro de notas e exibir a sua mensagem
        LivroDeNotas livro2 = new LivroDeNotas("Engenharia de Software");
        // atribuir o nome Engenharia de Software
        //livro2.setNomeDisciplina("Engenharia de Software");
        livro2.exibirMensagem();
    
        System.out.printf("%s\n",livro1.getNomeDisciplina());
        System.out.printf("%s\n",livro2.getNomeDisciplina());
    }
}