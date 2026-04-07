package sistema_bilhete;

public enum TipoTarifa {
    COMUM(1.0),
    ESTUDANTE(0.5),
    PROFESSOR(0.5);

    private final double multiplicador;

    TipoTarifa(double multiplicador) {
        this.multiplicador = multiplicador;
    }

    public double getMultiplicador() {
        return multiplicador;
    }
}

