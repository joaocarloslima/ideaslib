package br.com.fiap.ideaslib.ideas;

import org.springframework.data.jpa.repository.JpaRepository;

public interface IdeasRepository extends JpaRepository<Ideas, Long> {
    
}
