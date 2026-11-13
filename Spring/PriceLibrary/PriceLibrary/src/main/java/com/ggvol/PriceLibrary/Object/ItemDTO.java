package com.ggvol.PriceLibrary.Object;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults (level = AccessLevel.PRIVATE)
public class ItemDTO {
    @NotBlank(message = "description cannot be empty")
    @Size(min = 2, max = 125, message = "The size of description must be ranged between 2 and 125")
    String description;
    @PositiveOrZero(message = "Price cannot be negative")
    int price;
}
