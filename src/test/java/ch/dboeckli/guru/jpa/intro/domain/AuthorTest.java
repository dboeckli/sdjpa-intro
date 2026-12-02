package ch.dboeckli.guru.jpa.intro.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AuthorTest {

    @Test
    void testAuthorSettersAndGetters() {
        Author author = new Author();

        author.setId(1L);
        author.setFirstName("John");
        author.setLastName("Doe");

        assertEquals(1L, author.getId());
        assertEquals("John", author.getFirstName());
        assertEquals("Doe", author.getLastName());
    }

    @Test
    void testAuthorEquality() {
        Author author1 = new Author();
        Author author2 = new Author();
        Author author3 = new Author();

        author1.setId(1L);
        author2.setId(1L);
        author3.setId(2L);

        assertEquals(author1, author2);
        assertNotEquals(author1, author3);
    }

    @Test
    void testAuthorHashCode() {
        Author author1 = new Author();
        Author author2 = new Author();

        author1.setId(1L);
        author2.setId(1L);

        assertEquals(author1.hashCode(), author2.hashCode());
    }

    @Test
    void testAuthorEqualityWithNullId() {
        Author author1 = new Author();
        Author author2 = new Author();

        assertEquals(author1, author2);

        author1.setId(1L);
        assertNotEquals(author1, author2);
    }

    @Test
    void testAuthorEqualityWithSameInstance() {
        Author author = new Author();
        author.setId(1L);

        assertEquals(author, author);
    }

    @Test
    void testAuthorEqualityWithNullAndDifferentType() {
        Author author = new Author();
        author.setId(1L);

        assertFalse(authorEquals(author, null));
        assertFalse(authorEquals(author, "not an author"));
    }

    private static boolean authorEquals(Author author, Object other) {
        return author.equals(other);
    }

    @Test
    void testAuthorHashCodeWithNullId() {
        Author author1 = new Author();
        Author author2 = new Author();

        assertEquals(author1.hashCode(), author2.hashCode());
        assertEquals(0, author1.hashCode());
    }

}