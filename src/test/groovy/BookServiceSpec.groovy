import com.example.mslibrarymanagementsystem.criteria.PageCriteria
import com.example.mslibrarymanagementsystem.dao.entity.AuthorEntity
import com.example.mslibrarymanagementsystem.dao.entity.BookEntity
import com.example.mslibrarymanagementsystem.dao.repository.AuthorRepository
import com.example.mslibrarymanagementsystem.dao.repository.BookRepository
import com.example.mslibrarymanagementsystem.dto.BookRequestDto
import com.example.mslibrarymanagementsystem.dto.CreateBookAndAuthorRequestDto
import com.example.mslibrarymanagementsystem.service.BookService
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.Pageable
import spock.lang.Specification

class BookServiceSpec extends Specification{

    private BookService bookService;
    private BookRepository bookRepository;
    private AuthorRepository authorRepository;

    def setup() {
        bookRepository = Mock(BookRepository)
        authorRepository = Mock(AuthorRepository)
        bookService = new BookService(bookRepository, authorRepository)
    }

    def "create new book"() {
        given:
        def request = new BookRequestDto("Java", "Spring Boot", 1L)

        when:
        bookService.createNewBook(request)

        then:
        1 * bookRepository.save({ BookEntity entity ->
            entity.title == request.title &&
                    entity.description == request.description &&
                    entity.author.id == request.authorId
        })
    }

    def "get book by id"() {
        given:
        Long id = 1L

        def author = new AuthorEntity(1L, "Elvin Malikov", [])

        def entity = new BookEntity(id, "Java", "Spring Boot", author)

        when:
        def result = bookService.getBookById(id)

        then:
        1 * bookRepository.findById(id) >> Optional.of(entity)
        result.title == entity.title
        result.description == entity.description
    }

    def "delete book by id"() {
        given:
        Long id = 1L

        when:
        bookService.deleteBookById(id)

        then:
        1 * bookRepository.deleteById(id)
    }

    def "update book by id"() {
        given:
        Long id = 1L

        def request = new BookRequestDto("Java", "Spring Boot", 1L)

        def author = new AuthorEntity(1L, "Elvin Malikov", [])

        def book = new BookEntity(id, "Java", "Spring Boot", author)

        bookRepository.findById(id) >> Optional.of(book)

        when:
        bookService.updateBookById(id, request)

        then:
        1 * bookRepository.save({
            it.title == request.title &&
                    it.description == request.description
        })
    }

    def "get all books"() {
        given:
        def criteria = new PageCriteria(0, 10, "id", "ASC")

        def author = new AuthorEntity(1L, "Elvin Malikov", [])

        def book = new BookEntity(1L, "Java", "Spring Boot", author)

        def page = new PageImpl<BookEntity>([book])

        bookRepository.findAll(_ as Pageable) >> page

        when:
        def response = bookService.getAllBooks(criteria)

        then:
        response.data.size() == 1
        response.page == 0
        response.count == 1
        response.totalPages == 1
        response.totalElements == 1
    }

    def "should throw exception when book save fails during create book and author"() {
        given:
        def request = new CreateBookAndAuthorRequestDto(
                "Elvin Malikov",
                "Spring Boot",
                "Spring Boot book"
        )

        when:
        bookService.createBookAndAuthor(request)

        then:
        1 * authorRepository.save(_ as AuthorEntity)
        1 * bookRepository.save(_ as BookEntity) >> {
            throw new RuntimeException("Database error")
        }

        thrown(RuntimeException)
    }
}
