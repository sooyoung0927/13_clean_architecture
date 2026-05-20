package com.wanted.cleanarchitecture.catalog.presentation.api.request;

public record CreateCourseRequest(
        // 요청 받는 거
        Long authorId,
        String title,
        String description
) {
}
