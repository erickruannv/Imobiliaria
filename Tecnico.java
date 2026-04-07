package projeto;

public class Tecnico extends Assistente {
    double bonus;

    public Tecnico(String nome, double salario, int matricula, double bonus) {
        super(nome, salario, matricula);
        this.bonus = bonus;
    }

    @Override
    public double ganhoAnual() {
        return super.ganhoAnual() + (bonus * 12);
    }
}
