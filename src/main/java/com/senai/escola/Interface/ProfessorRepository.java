package com.senai.escola.Interface;

import com.senai.escola.Models.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfessorRepository extends JpaRepository<Aluno, Long> {
}
