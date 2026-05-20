package com.wanted.cleanarchitecture.catalog.application.service;

import com.wanted.cleanarchitecture.catalog.application.command.CreateCourseCommand;
import com.wanted.cleanarchitecture.catalog.application.usecase.CourseCommandUsecase;
import com.wanted.cleanarchitecture.catalog.domain.model.Course;
import com.wanted.cleanarchitecture.catalog.domain.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class CourseCommandService implements CourseCommandUsecase {
    // 컨트롤러가 유스케이스로 넘겨준 명령을 서비스가 상속받아 가져와서 실제 로직을 실행
    // -> 새로운 course 를 생성한다

    /*comment
    *  원래 서비스에서 레포지토리에 의존해서 넘기는데
    *  지금은 그냥 자바 객체만 만들어두고 도메인 규칙관련은 도메인 패키지로 역할을 넘길거임
    */
    private final CourseRepository repository;


    @Override
    public Long handle(CreateCourseCommand command) {

        /*comment
        *  내부 코드는 UseCase 를 직접 수행하며
        *  이벤트 스토밍 단계에서 DomainEvent(주황색) 를 수행한다 */

    /*comment
    *  서비스 계층은 유스케이스를 받아와서 조립하고 하나의 명령에 있어서 트랜잭션의 경계만 설정함
    *  객체 생성은 해당 도메인 클래스 내부에서 진행하며 메서드(= create)로만 호출한다
    *  -> 직접 new 로 Course를 만들게 되면  domain 계층을 침범하는 것임
    */
    // Course 가 원래는 엔티티 객체였지만 이제는 순수한 자바 객체 그 자체로서 활용
    Course newCourse = Course.create(command.authorId(), command.title(), command.description());
    Course savedCourse = repository.save(newCourse);

        return savedCourse.getId();
    }

}
