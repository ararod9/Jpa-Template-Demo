package com.oroblanco.jpatemplate.mapper;

public interface Mapper <A,B> {

    B mapTo(A a);

    A mapFrom(B b);

}
