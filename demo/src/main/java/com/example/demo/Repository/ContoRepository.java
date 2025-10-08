package com.example.demo.Repository;

import com.example.demo.Model.Conto;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContoRepository extends MongoRepository<Conto, Integer> {

}
