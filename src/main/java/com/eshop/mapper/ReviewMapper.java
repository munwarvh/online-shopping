package com.eshop.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import com.eshop.dto.review.request.ReviewRequest;
import com.eshop.dto.review.response.ReviewResponse;
import com.eshop.model.Review;

@Mapper
public interface ReviewMapper {
    ReviewResponse toResponse(Review entity);
    Review toEntity(ReviewRequest dto);
    void updateFromDto(ReviewRequest dto, @MappingTarget Review entity);
}