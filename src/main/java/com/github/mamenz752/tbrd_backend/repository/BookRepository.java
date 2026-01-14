package com.github.mamenz752.tbrd_backend.repository;

import com.github.mamenz752.tbrd_backend.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    
}
