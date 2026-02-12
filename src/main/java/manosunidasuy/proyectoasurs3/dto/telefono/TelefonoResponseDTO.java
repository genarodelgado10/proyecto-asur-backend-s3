package manosunidasuy.proyectoasurs3.dto.telefono;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import manosunidasuy.proyectoasurs3.enums.TipoTelefono;

@Data
@Builder
public class TelefonoResponseDTO {

    @Schema(description = "Identificador compuesto del teléfono")
    private TelefonoIdDTO id;

    @Data
    @Builder
    public static class TelefonoIdDTO {

        @Schema(description = "Número de teléfono", example = "098765432")
        private String nroTelefono;

        @Schema(description = "Tipo de teléfono", example = "CELULAR")
        private TipoTelefono tipoTelefono;
    }
}
