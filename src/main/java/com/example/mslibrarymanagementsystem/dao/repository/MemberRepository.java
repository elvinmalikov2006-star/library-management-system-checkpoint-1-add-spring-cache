package com.example.mslibrarymanagementsystem.dao.repository;

import com.example.mslibrarymanagementsystem.dao.entity.MemberEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MemberRepository extends JpaRepository<MemberEntity, Long> {
}
