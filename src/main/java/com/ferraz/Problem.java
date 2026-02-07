package com.ferraz;

public interface Problem<T, I> {

    T execute(I input);

}
