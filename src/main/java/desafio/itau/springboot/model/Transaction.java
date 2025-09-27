package desafio.itau.springboot.model;

import java.time.OffsetDateTime;

public class Transaction {

    private double valor;
    private OffsetDateTime dateTime;

    public Transaction(final double valor, final OffsetDateTime dateTime) {
        this.valor = valor;
        this.dateTime = dateTime;
    }

    public double getValor() {
        return valor;
    }

    public OffsetDateTime getDateTime() {
        return dateTime;
    }
}
