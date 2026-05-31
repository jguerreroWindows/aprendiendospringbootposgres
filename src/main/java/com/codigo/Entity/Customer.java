package com.codigo.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Data
@NoArgsConstructor
@Table(name = "Customer")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    @NotBlank(message = "El nombre es obligatorio")
    private String name;

    @Column(nullable = false, unique = true, length = 250)
    @Email(message = "El Email debe tener formato correcto")
    @NotBlank(message = "El email es obligatorio")
    private String email;

    @Column(length = 500)
    private String address;

}
