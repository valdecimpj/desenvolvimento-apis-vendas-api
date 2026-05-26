package com.unifunec.vendas.forms;

import java.sql.Date;
import jakarta.validation.constraints.*;

public record NovaCompraForm(
        @NotNull Date data,
        @NotNull Integer codcliente) {

}
