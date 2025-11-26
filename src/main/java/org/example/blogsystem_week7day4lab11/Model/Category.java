package org.example.blogsystem_week7day4lab11.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@Entity
@NoArgsConstructor
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "name cannot be blank.")
    @Size(min = 2, message = "name's length must be more than '1'.")
    @Pattern(regexp = "^[a-zA-Z]+$", message = "name must only consist of characters.")
    private String name;

}
