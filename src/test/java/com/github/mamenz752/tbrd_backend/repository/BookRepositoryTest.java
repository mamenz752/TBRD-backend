package com.github.mamenz752.tbrd_backend.repository;

import com.github.mamenz752.tbrd_backend.model.Book;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class BookRepositoryTest {
    
    @Autowired
    private BookRepository bookRepository;

    @Test
    @DisplayName("本を保存した時、図書館名やページ数が正しく保持されること")
    void saveBookTest() {
        // 1. インスタンスを作成
        Book book = new Book();
        book.setTitle("テスト駆動開発");
        book.setLibraryName("中央図書館");
        book.setTotalPages(300);
        book.setCurrentPage(10);

        // 2. インスタンスをDB保存
        Book savedBook = bookRepository.save(book);

        // 3. 保存されたインスタンスを取得して検証
        assertThat(savedBook.getId()).isNotNull();
        assertThat(savedBook.getLibraryName()).isEqualTo("中央図書館");
        assertThat(savedBook.getTotalPages()).isEqualTo(300);
        assertThat(savedBook.getCurrentPage()).isEqualTo(10);
    }
}
