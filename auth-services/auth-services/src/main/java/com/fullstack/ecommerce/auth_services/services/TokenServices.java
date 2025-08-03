package com.fullstack.ecommerce.auth_services.services;


import com.fullstack.ecommerce.auth_services.entity.Token;
import com.fullstack.ecommerce.auth_services.exceptions.ResourceNotFoundException;
import com.fullstack.ecommerce.auth_services.repository.TokeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class TokenServices {

    private final TokeRepository tokeRepository;


    public void saveToken(String token, Long user_id)
    {
        Token myToken=Token.builder().
                token(token)
                .userid(user_id)
                .is_logout(false)
                .build();


        tokeRepository.save(myToken);
    }


    public List<Token> getTokensObj(Long id)
    {
        return tokeRepository.findByUserid(id);
    }


    public boolean isTokenExist(String token)
    {
        return tokeRepository.existsByToken(token);
    }


    public void deleteTokens(Long user_id)
    {
        List<Token> tokens=tokeRepository.findByUserid(user_id);

            tokens.forEach(token->{
                    tokeRepository.deleteById(token.getId());
            });
    }

}
