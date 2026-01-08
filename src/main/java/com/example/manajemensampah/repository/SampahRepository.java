package com.example.manajemensampah.repository;

import com.example.manajemensampah.Sampah;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SampahRepository extends MongoRepository<Sampah, String> {
}
