
public class Main {
    public static void main(String[] args) {

        // EXERCICIO 1 - SISTEMA DE USUARIOS
        System.out.println("===== EXERCICIO 1 =====");

        Administrador admin = new Administrador(
            "Carlos",
            "carlos@email.com",
            "Basico"
        );

        admin.setNivelAcesso("Total");
        admin.exibirDados();


        // EXERCICIO 2 - SISTEMA DE PRODUTOS
        System.out.println("\n===== EXERCICIO 2 =====");

        Notebook notebook = new Notebook(
            "Dell Inspiron",
            3500.00,
            8
        );

        notebook.setMemoriaRAM(16);
        notebook.mostrarProduto();


        // EXERCICIO 3 - FUNCIONARIOS
        System.out.println("\n===== EXERCICIO 3 =====");

        Desenvolvedor dev = new Desenvolvedor(
            "Mariana",
            4000.00,
            "Java"
        );

        dev.setSalario(5500.00);
        dev.mostrarFuncionario();


        // EXERCICIO 4 - SISTEMA ESCOLAR
        System.out.println("\n===== EXERCICIO 4 =====");

        Aluno aluno = new Aluno(
            "Pedro",
            18,
            "Analise e Desenvolvimento de Sistemas"
        );

        aluno.setIdade(19);
        aluno.apresentar();
    }
}


// CLASSE USUARIO
class Usuario {
    private String nome;
    private String email;

    public Usuario(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Email: " + email);
    }
}


// CLASSE ADMINISTRADOR
class Administrador extends Usuario {
    private String nivelAcesso;

    public Administrador(String nome, String email, String nivelAcesso) {
        super(nome, email);
        this.nivelAcesso = nivelAcesso;
    }

    public String getNivelAcesso() {
        return nivelAcesso;
    }

    public void setNivelAcesso(String nivelAcesso) {
        this.nivelAcesso = nivelAcesso;
    }

    @Override
    public void exibirDados() {
        System.out.println("Nome: " + getNome());
        System.out.println("Email: " + getEmail());
        System.out.println("Nivel de acesso: " + nivelAcesso);
    }
}


// CLASSE PRODUTO
class Produto {
    protected String nome;
    protected double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void mostrarProduto() {
        System.out.println("Produto: " + nome);
        System.out.println("Preco: R$ " + preco);
    }
}


// CLASSE NOTEBOOK
class Notebook extends Produto {
    private int memoriaRAM;

    public Notebook(String nome, double preco, int memoriaRAM) {
        super(nome, preco);
        this.memoriaRAM = memoriaRAM;
    }

    public int getMemoriaRAM() {
        return memoriaRAM;
    }

    public void setMemoriaRAM(int memoriaRAM) {
        this.memoriaRAM = memoriaRAM;
    }

    @Override
    public void mostrarProduto() {
        System.out.println("Produto: " + nome);
        System.out.println("Preco: R$ " + preco);
        System.out.println("Memoria RAM: " + memoriaRAM + " GB");
    }
}


// CLASSE FUNCIONARIO
class Funcionario {
    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public void mostrarFuncionario() {
        System.out.println("Nome: " + nome);
        System.out.println("Salario: R$ " + salario);
    }
}


// CLASSE DESENVOLVEDOR
class Desenvolvedor extends Funcionario {
    private String linguagemPrincipal;

    public Desenvolvedor(String nome, double salario, String linguagemPrincipal) {
        super(nome, salario);
        this.linguagemPrincipal = linguagemPrincipal;
    }

    public String getLinguagemPrincipal() {
        return linguagemPrincipal;
    }

    public void setLinguagemPrincipal(String linguagemPrincipal) {
        this.linguagemPrincipal = linguagemPrincipal;
    }

    @Override
    public void mostrarFuncionario() {
        System.out.println("Nome: " + getNome());
        System.out.println("Salario: R$ " + getSalario());
        System.out.println("Linguagem principal: " + linguagemPrincipal);
    }
}


// CLASSE PESSOA
class Pessoa {
    protected String nome;
    protected int idade;

    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void apresentar() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
    }
}


// CLASSE ALUNO
class Aluno extends Pessoa {
    private String curso;

    public Aluno(String nome, int idade, String curso) {
        super(nome, idade);
        this.curso = curso;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    @Override
    public void apresentar() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Curso: " + curso);
    }
}
