package br.ufscar.dc.dsw.muralrest.domain.dtos;

import jakarta.validation.constraints.NotBlank;

public class SendMessageForm {

    @NotBlank(message = "from mandatory")
    private String from;

    @NotBlank(message = "to mandatory")
    private String to;

    @NotBlank(message = "message mandatory")
    private String message;

    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "SendMessageForm{" +
                "from='" + from + '\'' +
                ", to='" + to + '\'' +
                ", message='" + message + '\'' +
                '}';
    }
}
