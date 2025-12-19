package pl.edu.wszib.library.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@ToString
public class Book {
    private int id;             // Unikalny identyfikator książki
    private String title;       // Tytuł książki
    private String author;      // Autor książki
}
