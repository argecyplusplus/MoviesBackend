package ru.chernyukai.moviesbackend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "movies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Название фильма не может быть пустым")
    @Size(min = 2, max = 100, message = "Длина названия должна быть от 2 до 100 символов") // [cite: 165]
    @Column(nullable = false)
    private String title;

    @NotBlank(message = "Имя режиссера обязательно")
    @Column(nullable = false)
    private String director;

    @Min(value = 1888, message = "Год выпуска не может быть раньше 1888")
    @Max(value = 2026, message = "Год выпуска не может быть в будущем")
    private Integer releaseYear;

    @DecimalMin(value = "0.0", message = "Рейтинг не может быть меньше 0")
    @DecimalMax(value = "10.0", message = "Рейтинг не может быть больше 10")
    private Double rating;

    @Column(nullable = false)
    private Boolean available;
}