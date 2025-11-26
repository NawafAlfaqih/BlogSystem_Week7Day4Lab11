package org.example.blogsystem_week7day4lab11.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Entity
@NoArgsConstructor
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "categoryId cannot be null")
    @Positive(message = "categoryId must be positive")
    @Column(columnDefinition = "int not null")
    private Integer categoryId;

    @NotNull(message = "userId cannot be null")
    @Positive(message = "userId must be positive")
    @Column(columnDefinition = "int not null")
    private Integer userId;

    @NotBlank(message = "title cannot be blank")
    @Size(min = 5, message = "title must be at least '5' in length")
    @Column(columnDefinition = "varchar(50) not null")
    private String title;

    @NotBlank(message = "content cannot be blank")
    @Size(min = 20, message = "content must be at least '20' in length")
    @Column(columnDefinition = "varchar(200) not null")
    private String content;

    @NotNull(message = "Publish Date cannot be null")
    @PastOrPresent(message = "invalid date, must be in the past or present.")
    @Column(columnDefinition = "datetime not null")
    private LocalDateTime publishDate;
}
