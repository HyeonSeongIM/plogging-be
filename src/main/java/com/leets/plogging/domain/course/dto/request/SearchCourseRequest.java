package com.leets.plogging.domain.course.dto.request;

import com.leets.plogging.domain.course.entity.SortType;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class SearchCourseRequest {
    private String keyword;
    private SortType sort = SortType.POPULAR;
}
