package com.ggvol.PriceLibrary.Object;

import jakarta.validation.constraints.NotBlank;

public record AuthDTO(@NotBlank(message = "password cannot be empty") String password) {
}
