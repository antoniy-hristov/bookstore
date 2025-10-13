package com.example.bookstore.services;

import org.apache.commons.lang3.ObjectUtils;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;

public abstract class BaseService {
    @Autowired
    protected ModelMapper modelMapper;

    protected <S, D> D map(S source, Class<D> destinationClass) {
        if (ObjectUtils.anyNull(source, destinationClass)) {
            return null;
        }
        return modelMapper.map(source, destinationClass);
    }
}
