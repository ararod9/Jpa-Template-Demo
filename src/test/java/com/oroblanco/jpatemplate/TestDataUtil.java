package com.oroblanco.jpatemplate;

import com.oroblanco.jpatemplate.domain.dto.AuthorDto;
import com.oroblanco.jpatemplate.domain.dto.BookDto;
import com.oroblanco.jpatemplate.domain.entities.AuthorEntity;
import com.oroblanco.jpatemplate.domain.entities.BookEntity;

public final class TestDataUtil {

    private TestDataUtil(){
    }


    public static AuthorDto createTestAuthorDtoA() {
        return AuthorDto.builder()
                .id(null)
                .name("Stephen King")
                .age(80)
                .build();

    }

    public static AuthorEntity createTestAuthorEntityA() {
        return  AuthorEntity.builder()
                .id(null)
                .name("Stephen King")
                .age(80)
                .build();

    }

    public static AuthorEntity createTestAuthorB() {
        return  AuthorEntity.builder()
                .id(null)
                .name("Thomas Cronin")
                .age(44)
                .build();

    }

    public static AuthorEntity createTestAuthorC() {
        return  AuthorEntity.builder()
                .id(null)
                .name("Jesse A Casey")
                .age(24)
                .build();

    }

    public static BookEntity createTestBookEntityA(final AuthorEntity authorEntity) {
        return BookEntity.builder()
                .isbn("978-1-2345-6789-8")
                .title("The Shadow in the Attic")
                .authorEntity(authorEntity)
                .build();
    }

    public static BookDto createTestBookDtoA (final AuthorDto authorDto) {
        return BookDto.builder()
                .isbn("978-1-2345-6789-8")
                .title("The Shadow in the Attic")
                .author(authorDto)
                .build();
    }

    public static BookEntity createTestBookB(final AuthorEntity authorEntity) {
        return BookEntity.builder()
                .isbn("978-1-2345-6789-1")
                .title("Beyond the Horizon")
                .authorEntity(authorEntity)
                .build();
    }

    public static BookEntity createTestBookC(final AuthorEntity authorEntity) {
        return BookEntity.builder()
                .isbn("978-1-2345-6789-2")
                .title("The Last Ember")
                .authorEntity(authorEntity)
                .build();
    }
}
