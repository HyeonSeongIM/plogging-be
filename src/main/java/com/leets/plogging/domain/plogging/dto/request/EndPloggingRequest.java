package com.leets.plogging.domain.plogging.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class EndPloggingRequest {

    @NotNull
    private Double distance;

    @NotNull
    private Integer durationSeconds;

    @NotBlank
    private String trashBagType;

    @NotBlank
    private String trashAmountValue;

    @NotBlank
    private String trashAmountUnit;
}
