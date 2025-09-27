package desafio.itau.springboot.dto;

import jakarta.validation.constraints.NotNull;

import java.time.OffsetDateTime;

public class TransactionRequest {

    @NotNull
    private double valor;

    @NotNull
    private OffsetDateTime dateTime;

    public double getValor() {
        return valor;
    }

    public OffsetDateTime getDateTime() {
        return dateTime;
    }
}
