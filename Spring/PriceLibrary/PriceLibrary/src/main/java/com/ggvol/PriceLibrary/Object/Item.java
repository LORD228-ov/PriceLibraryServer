package com.ggvol.PriceLibrary.Object;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
@Table(name = "Items")
public class Item {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "description cannot be empty")
    @Size(min = 2, max = 125, message = "The size of description must be ranged between 2 and 125")
    private String description;
    @PositiveOrZero(message = "Price cannot be negative")
    private int price;

    public Item (String description, int price) {
        this.description = description;
        this.price = price;
    }
}
