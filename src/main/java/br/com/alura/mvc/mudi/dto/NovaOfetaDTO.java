package br.com.alura.mvc.mudi.dto;

import br.com.alura.mvc.mudi.model.Oferta;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public record NovaOfetaDTO(

        @NotNull
        Long pedidoId,

        @NotNull
        @Pattern(regexp = "^-?\\d+(\\.\\d{1,})?$")
        String valor,

        String dataDaEntrega,
        String comentario
){

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Oferta toOferta(){
        var novaOferta = new Oferta();

        novaOferta.setDataDaEntrega(LocalDate.parse(dataDaEntrega, formatter));
        novaOferta.setComentario(comentario);
        novaOferta.setValor(new BigDecimal(this.valor));

        return novaOferta;
    }

}


