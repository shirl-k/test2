package com.example.test2.repository;

import com.example.test2.domain.item.Item;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ItemRepository {

    private final EntityManager em;
    //변경감지 방식
 //저장과 수정을 분리 (저장은 Repository에 수정은 Service에

}
