package com.unifunec.vendas.forms;

import java.sql.Date;
import jakarta.validation.constraints.*;

public record CompraForm(
        @NotNull Long codcompra,
        @NotNull Date data,
        @NotNull Integer codcliente) {

}
