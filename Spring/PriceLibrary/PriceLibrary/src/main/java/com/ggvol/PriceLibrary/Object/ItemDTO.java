package com.ggvol.PriceLibrary.Object;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults (level = AccessLevel.PRIVATE)
public class ItemDTO {
    String description;
    int price;
}
