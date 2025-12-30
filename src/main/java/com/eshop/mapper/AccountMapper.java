package com.eshop.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import com.eshop.dto.account.request.AccountRequest;
import com.eshop.dto.account.response.AccountResponse;
import com.eshop.model.Account;

@Mapper
public interface AccountMapper {
    AccountResponse toResponse(Account entity);
    Account toEntity(AccountRequest dto);
    void updateFromDto(AccountRequest dto, @MappingTarget Account entity);
}