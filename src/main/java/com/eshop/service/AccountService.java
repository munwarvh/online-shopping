package com.eshop.service;

import org.springframework.stereotype.Service;
import com.eshop.repository.AccountRepository;
import com.eshop.mapper.AccountMapper;
import com.eshop.model.Account;
import com.eshop.dto.account.request.AccountRequest;
import com.eshop.dto.account.response.AccountResponse;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor

public class AccountService {

    private final AccountRepository repository;
    private final AccountMapper mapper;

    
    
    public List<AccountResponse> findAll() {
        return repository.findAll()
                         .stream()
                         .map(mapper::toResponse)
                         .collect(Collectors.toList());
    }

    public Optional<AccountResponse> findById(Long id) {
        return repository.findById(id).map(mapper::toResponse);
    }

    public AccountResponse save(AccountRequest request) {
        Account entity = mapper.toEntity(request);
        return mapper.toResponse(repository.save(entity));
    }

    public AccountResponse update(Long id, AccountRequest request) {
        Account existingEntity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with id " + id));
        
        mapper.updateFromDto(request, existingEntity);
        
        Account savedEntity = repository.save(existingEntity);
        return mapper.toResponse(savedEntity);
    }



    public void delete(Long id) {
        repository.deleteById(id);
    }
}