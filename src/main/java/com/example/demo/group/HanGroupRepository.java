package com.example.demo.group;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HanGroupRepository extends JpaRepository<HanGroup, GroupFuncPK> {

	Page<HanGroup> findAll(Pageable pageable);
}