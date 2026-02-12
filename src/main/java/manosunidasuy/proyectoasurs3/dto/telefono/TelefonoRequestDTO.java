package manosunidasuy.proyectoasurs3.dto.telefono;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import manosunidasuy.proyectoasurs3.enums.TipoTelefono;

@Data
@Builder
public class TelefonoRequestDTO {

    @Valid
    @NotNull
    @Schema(description = "Identificador compuesto del teléfono")
    private TelefonoIdDTO id;

    @Data
    @Builder
    public static class TelefonoIdDTO {
        @NotNull(message = "El idUsuario no puede ser nulo")
        @Schema(description = "ID del usuario", example = "1")
        private Integer idUsuario;

        @NotBlank(message = "El número de teléfono no puede estar vacío")
        @Schema(description = "Número de teléfono", example = "098765432")
        private String nroTelefono;

        @NotNull(message = "El tipo de teléfono no puede ser nulo")
        @Schema(description = "Tipo de teléfono", example = "CELULAR")
        private TipoTelefono tipoTelefono;
    }
}
