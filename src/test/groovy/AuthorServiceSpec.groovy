import com.example.mslibrarymanagementsystem.criteria.PageCriteria
import com.example.mslibrarymanagementsystem.dao.entity.AuthorEntity
import com.example.mslibrarymanagementsystem.dao.repository.AuthorRepository
import com.example.mslibrarymanagementsystem.dto.AuthorRequestDto
import com.example.mslibrarymanagementsystem.service.AuthorService
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.Pageable
import spock.lang.Specification

class AuthorServiceSpec extends Specification{

    private AuthorService authorService
    private AuthorRepository authorRepository

    def setup() {
        authorRepository = Mock(AuthorRepository)
        authorService = new AuthorService(authorRepository)
    }

    def "create new author"() {
        given:
        def request = new AuthorRequestDto("Elvin Malikov")

        when:
        authorService.createNewAuthor(request)

        then:
        1 * authorRepository.save({ AuthorEntity entity ->
            entity.fullName == request.fullName
        })
    }

    def "get author by id"() {
        given:
        Long id = 1L
        def entity = new AuthorEntity(id, "Elvin Malikov", [])

        when:
        def result = authorService.getAuthorById(id)

        then:
        1 * authorRepository.findById(id) >> Optional.of(entity)

        result.fullName == entity.fullName
    }

    def "delete author by id"() {
        given:
        Long id = 1L

        when:
        authorService.deleteAuthorById(id)

        then:
        1 * authorRepository.deleteById(id)
    }

    def "update author by id"() {
        given:
        Long id = 1L

        def request = new AuthorRequestDto("Elvin Malikov")

        def author = new AuthorEntity(id, "Elvin Malikov", [])

        authorRepository.findById(id) >> Optional.of(author)

        when:
        authorService.updateAuthorById(id, request)

        then:
        1 * authorRepository.save({
            it.fullName == request.fullName
        })
    }

    def "get all authors"() {
        given:
        def criteria = new PageCriteria(0, 10, "id", "ASC")

        def author = new AuthorEntity(1L, "Elvin Malikov", [])

        def page = new PageImpl<AuthorEntity>([author])

        authorRepository.findAll(_ as Pageable) >> page

        when:
        def response = authorService.getAllAuthors(criteria)

        then:
        response.data.size() == 1
        response.page == 0
        response.count == 1
        response.totalPages == 1
        response.totalElements == 1
    }
}
