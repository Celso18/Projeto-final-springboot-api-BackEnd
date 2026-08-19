package com.example.ProjetofinalspringbootapiBackEnd.repository;

import com.example.ProjetofinalspringbootapiBackEnd.model.Clima;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClimaRepository extends JpaRepository<Clima, Long> {
}
