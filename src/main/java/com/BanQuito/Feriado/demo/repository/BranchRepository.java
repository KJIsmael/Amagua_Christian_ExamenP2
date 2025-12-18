package com.BanQuito.Feriado.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.BanQuito.Feriado.demo.model.Branch;

@Repository
public interface BranchRepository extends MongoRepository<Branch, String> {
}
