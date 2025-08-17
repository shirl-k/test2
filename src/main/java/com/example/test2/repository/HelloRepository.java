package com.example.test2.repository;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
//@PersistenceContext - // -> 스프링 최신버전에서 @PersistenceContext를 @Autowired로 변경할 수 있음
// -> @RequiredArgsConstructor로 변경 가능

public class HelloRepository {

    private final EntityManager em; //코드 줄일 수 있음 - @AllArgsConstructor





}
