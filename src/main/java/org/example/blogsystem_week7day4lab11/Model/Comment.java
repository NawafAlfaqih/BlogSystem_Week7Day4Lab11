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
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "userId cannot be null")
    @Positive(message = "userId must be positive")
    @Column(columnDefinition = "int not null")
    private Integer userId;

    @NotNull(message = "postId cannot be null")
    @Positive(message = "postId must be positive")
    @Column(columnDefinition = "int not null")
    private Integer postId;

    @NotBlank(message = "content cannot be blank")
    @Size(min = 20, message = "content must be at least '20' in length")
    @Column(columnDefinition = "varchar(200) not null")
    private String content;

    @NotNull(message = "Comment Date cannot be null")
    @PastOrPresent(message = "invalid date, must be in the past or present.")
    @Column(columnDefinition = "datetime not null")
    private LocalDateTime commentDate;
}
