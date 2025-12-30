package com.eshop.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import com.eshop.dto.wishlist.request.WishlistRequest;
import com.eshop.dto.wishlist.response.WishlistResponse;
import com.eshop.model.Wishlist;

@Mapper
public interface WishlistMapper {
    WishlistResponse toResponse(Wishlist entity);
    Wishlist toEntity(WishlistRequest dto);
    void updateFromDto(WishlistRequest dto, @MappingTarget Wishlist entity);
}