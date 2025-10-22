package com.blogging.controller;

import com.blogging.dto.BlogDTO;
import com.blogging.service.BlogService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/blog")
@RequiredArgsConstructor
public class BlogController {
    private final BlogService blogService;
    @PostMapping("/add")
    public BlogDTO add(@RequestBody BlogDTO blogDTO){
        return blogService.add(blogDTO);
    }
    @GetMapping("/get/{id}")
    public BlogDTO get(@PathVariable String id){
        return blogService.get(id);
    }
    @PutMapping("/put/{id}")
    public BlogDTO update(@PathVariable String  id,@RequestBody BlogDTO blogDTO){
        return blogService.update(id,blogDTO);
    }
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable String id){
        return blogService.delete(id);
    }@GetMapping("/getAll")
    public List<BlogDTO> getAll(){
        return blogService.getAll();
    }
    @GetMapping("/search")
    public List<BlogDTO> searchByTerm(@RequestParam String term){
        return blogService.searchByTerm(term);
    }
}
