package com.biblioteca.biblioteca.repository;

import com.biblioteca.biblioteca.model.Copy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ICopyRepository extends JpaRepository<Copy,Long> {
}
