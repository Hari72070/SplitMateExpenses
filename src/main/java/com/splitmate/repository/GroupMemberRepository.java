package com.splitmate.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.splitmate.entity.GroupMember;

public interface GroupMemberRepository extends  JpaRepository<GroupMember, Long>{

}
