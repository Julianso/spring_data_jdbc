package org.itk.spring_jdbc.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Setter
@Getter
@AllArgsConstructor
@Table("itk_books")
public class Book {

    @Id
    private Long id;
    private String title;
    private String author;
    private int publicationYear;
}
