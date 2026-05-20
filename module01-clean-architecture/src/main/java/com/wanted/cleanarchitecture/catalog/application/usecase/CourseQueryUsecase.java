package com.wanted.cleanarchitecture.catalog.application.usecase;

public interface CourseQueryUsecase {
    // 조회는 Query
    // DML 구문은 Command
    // CQRS 패턴 - 조회와 dml을 구분한 것

    // 강의상세 조회
    CourseView handle(Long courseId);

    // 강의 상세 조회 시 응답 객체에 담아야 하는 값
    record CourseView(
            Long courseId,
            Long authorId,
            String title,
            String description,
            String status,
            int sectionCount,
            int moduleCount

    ){}

}
