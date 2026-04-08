package com.biblioteca.biblioteca.model;

import com.biblioteca.biblioteca.enums.CopyState;
import jakarta.persistence.*;

@Entity
@Table(name = "copy")
public class Copy {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "state")
    @Enumerated(EnumType.STRING)
    private CopyState state;

    @ManyToOne
    @JoinColumn(name = "libro_id")
    private Book book;
}
