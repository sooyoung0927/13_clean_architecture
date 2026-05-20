package com.wanted.cleanarchitecture.catalog.presentation.api;

import com.wanted.cleanarchitecture.catalog.application.command.CreateCourseCommand;
import com.wanted.cleanarchitecture.catalog.application.usecase.CourseCommandUsecase;
import com.wanted.cleanarchitecture.catalog.application.usecase.CourseQueryUsecase;
import com.wanted.cleanarchitecture.catalog.presentation.api.request.CreateCourseRequest;
import com.wanted.cleanarchitecture.catalog.presentation.api.response.CreateCourseResponse;
import com.wanted.cleanarchitecture.global.presentation.api.common.ApiResponse;
import com.wanted.cleanarchitecture.global.presentation.api.common.ApiResponseCode;
import com.wanted.cleanarchitecture.global.presentation.api.common.ApiResponseMessage;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.connector.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseCommandUsecase courseCommandUsecase;
    private final CourseQueryUsecase courseQueryUsecase;
    /*comment
    *  서비스 로직을 호출하지 않음 = 컨트롤러와 서비스 간의 의존성을 없애버림
    *  뭘 해야하는지에 대한 유스케이스를 호출 => 유지케이스를 호출함 과 동시에 커맨드 (=명령) 을 넣어줌
    *  유스케이스를 실행시키는 건 서비스 계층 */

    // 강의 생성 api
    @PostMapping
    public ResponseEntity<ApiResponse<CreateCourseResponse>> createCourse(@RequestBody CreateCourseRequest request){

        // 유스케이스 불러옴
        // 우리가 실제 비즈니스 로직을 실행하기 위해 넘겨주는 값
        // 예를들어 createdAt 같은 거는 사용자가 넘겨주는 않지만 우리 db에 저장해야하니 우리측에서 같이 넘겨줘야함 -> 나중에 넘겨주는 게 더 추가될거임
        Long courseId = courseCommandUsecase.handle(new CreateCourseCommand(
                request.authorId(),
                request.title(),
                request.description()
        ));

        // 응답을 리턴
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.created(
                        ApiResponseCode.COURSE_CREATED,
                        ApiResponseMessage.COURSE_CREATED,
                        new CreateCourseResponse(courseId)
                ));
    }


    // courseId 로 강의 강세조회 하기
    @GetMapping("/{courseId}")
    public ResponseEntity<ApiResponse<CourseQueryUsecase.CourseView>> getCourse(@PathVariable Long courseId){

        return ResponseEntity
                .ok(ApiResponse.success(
                        ApiResponseCode.SUCCESS,
                        ApiResponseMessage.SUCCESS,
                        courseQueryUsecase.handle(courseId)
                ));
    }

}
