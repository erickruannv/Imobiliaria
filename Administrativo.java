package projeto;

public class Administrativo extends Assistente {
    String turno;
    double adicionalNoturno;

    public Administrativo(String nome, double salario, int matricula, String turno, double adicional) {
        super(nome, salario, matricula);
        this.turno = turno;
        this.adicionalNoturno = adicional;
    }

    @Override
    public double ganhoAnual() {
        if (turno.equalsIgnoreCase("noite")) {
            return super.ganhoAnual() + (adicionalNoturno * 12);
        }
        return super.ganhoAnual();
    }
}
