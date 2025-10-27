package br.com.fiap.ideaslib.ideas;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import jakarta.transaction.Transactional;

@Service
public class IdeasService {

    private final IdeasRepository ideasRepository;

    IdeasService(IdeasRepository ideasRepository) {
        this.ideasRepository = ideasRepository;
    }

    public List<Ideas> getAllIdeas() {
        return ideasRepository.findAll();
    }

    public Ideas createIdea(IdeaRequest ideaRequest) {
       return ideasRepository.save(ideaRequest.toModel());
    }

    @Transactional
    public Ideas likeIdea(Long id) {
        Ideas idea = ideasRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Idea not found with id: " + id));
        idea.addLike();
        return idea;
    }

}
