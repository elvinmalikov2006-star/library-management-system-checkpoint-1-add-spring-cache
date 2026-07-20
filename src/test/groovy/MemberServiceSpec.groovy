import com.example.mslibrarymanagementsystem.criteria.PageCriteria
import com.example.mslibrarymanagementsystem.dao.entity.MemberEntity
import com.example.mslibrarymanagementsystem.dao.repository.MemberRepository
import com.example.mslibrarymanagementsystem.dto.MemberRequestDto
import com.example.mslibrarymanagementsystem.service.MemberService
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.Pageable
import spock.lang.Specification

class MemberServiceSpec extends Specification{

    private MemberService memberService;
    private MemberRepository memberRepository;

    def setup() {
        memberRepository = Mock(MemberRepository)
        memberService = new MemberService(memberRepository)
    }

    def "create new member"() {
        given:
        def request = new MemberRequestDto("Elvin", "Malikov",
                "elvin.malikov2006@gmail.com", "0777600066")

        when:
        memberService.createNewMember(request)

        then:
        1 * memberRepository.save({ MemberEntity entity ->
            entity.name == request.name &&
                    entity.surname == request.surname &&
                    entity.email == request.email &&
                    entity.phoneNumber == request.phoneNumber
        })
    }

    def "get member by id"() {
        given:
        Long id = 1
        def entity = new MemberEntity(id, "Elvin", "Malikov",
                "elvin.malikov2006@gmail.com", "0777600066")

        when:
        def result = memberService.getMemberById(id)

        then:
        1 * memberRepository.findById(id) >> Optional.of(entity)
        result.name == entity.name
        result.surname == entity.surname
        result.email == entity.email
        result.phoneNumber == entity.phoneNumber
    }

    def "delete member by id"() {
        given:
        Long id = 1

        when:
        memberService.deleteMemberById(id)

        then:
        1 * memberRepository.deleteById(id)
    }

    def "update member by id"() {
        given:
        Long id = 1

        def request = new MemberRequestDto("Elvin", "Malikov",
                "elvin.malikov2006@gmail.com", "0777600066"
        )

        def member = new MemberEntity(id, "Elvin", "Malikov",
        "elvin.malikov2006@gmail.com", "0777600066")

        memberRepository.findById(1L) >> Optional.of(member)

        when:
        memberService.updateMemberById(1L, request)

        then:
        1 * memberRepository.save({
            it.name == request.name &&
                    it.surname == request.surname &&
                    it.email == request.email &&
                    it.phoneNumber == request.phoneNumber
        })
    }

    def "get all members"() {
        given:
        def criteria = new PageCriteria(0, 10, "id", "ASC")

        def member = new MemberEntity(1L, "Elvin", "Malikov",
        "elvin.malikov@gmail,com", "0777600066")

        def page = new PageImpl<MemberEntity>([member])

        memberRepository.findAll(_ as Pageable) >> page

        when:
        def response = memberService.getAllMembers(criteria)

        then:
        response.data.size() == 1
        response.page == 0
        response.count == 1
        response.totalPages == 1
        response.totalElements == 1
    }
}
