package projeto;

public class Main {
    public static void main(String[] args) {
        Funcionario f = new Funcionario("João", 2000);
        f.addAumento(500);
        f.exibeDados();

        Assistente a = new Assistente("Maria", 2500, 123);
        a.exibeDados();

        Tecnico t = new Tecnico("Carlos", 3000, 456, 500);
        System.out.println("Ganho anual técnico: " + t.ganhoAnual());

        Administrativo adm = new Administrativo("Ana", 3000, 789, "noite", 300);
        System.out.println("Ganho anual adm: " + adm.ganhoAnual());
    }
}
