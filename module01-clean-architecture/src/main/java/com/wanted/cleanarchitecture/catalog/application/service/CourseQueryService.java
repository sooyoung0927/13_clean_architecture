package com.wanted.cleanarchitecture.catalog.application.service;

import com.wanted.cleanarchitecture.catalog.application.usecase.CourseQueryUsecase;
import com.wanted.cleanarchitecture.catalog.domain.model.Course;
import com.wanted.cleanarchitecture.catalog.domain.repository.CourseRepository;
import com.wanted.cleanarchitecture.global.domain.common.exception.DomainRuleViolationException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class CourseQueryService implements CourseQueryUsecase {

    private final CourseRepository courseRepository;

    // 강의 상세 조회 UseCase
    @Override
    public CourseView handle(Long courseId) {

        Course foundCourse = courseRepository.findById(courseId).orElseThrow(
                () -> new DomainRuleViolationException("couserID" +"에 해당하는 강의를 찾을 수 없습니다 ")
        );

        int moduleCount = foundCourse.getSections().stream()
                .mapToInt(section -> section.getModules().size())
                .sum();

        return new CourseView(
                foundCourse.getId(),
                foundCourse.getAuthorId(),
                foundCourse.getTitle(),
                foundCourse.getDescription(),
                foundCourse.getStatus().name(),
                foundCourse.getSections().size(),
                moduleCount
        );
    }

}
