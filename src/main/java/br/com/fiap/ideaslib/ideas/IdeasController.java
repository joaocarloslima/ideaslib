package br.com.fiap.ideaslib.ideas;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ideas")
public class IdeasController {

    private final IdeasService ideasService;

    IdeasController(IdeasService ideasService) {
        this.ideasService = ideasService;
    }

    @GetMapping
    public List<Ideas> getAllIdeas() {
        return ideasService.getAllIdeas();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Ideas createIdea(@RequestBody IdeaRequest ideaRequest) {
        return ideasService.createIdea(ideaRequest);
    }

    @PreAuthorize("hasRole('AUTHOR')")
    @PostMapping("{id}/like")
    public Ideas likeIdea(@PathVariable Long id) {
        return ideasService.likeIdea(id);
    }

    @DeleteMapping("{id}")
    @PreAuthorize("hasRole('AUTHOR')")
    public void deleteIdea(@PathVariable Long id) {
        //ideasService.deleteIdea(id);
    }

}
