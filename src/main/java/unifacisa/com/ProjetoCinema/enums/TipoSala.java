package unifacisa.com.ProjetoCinema.enums;

import com.fasterxml.jackson.annotation.JsonValue;

public enum TipoSala {
    DOIS_D("2D"),
    TRES_D("3D");

    private final String label;

    TipoSala(String label) {
        this.label = label;
    }

    @JsonValue
    public String getLabel() {
        return label;
    }
}
