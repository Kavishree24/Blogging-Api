package com.blogging.service;

import com.blogging.dto.BlogDTO;
import com.blogging.entity.BlogEntity;
import com.blogging.repository.BlogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BlogService {
    private final BlogRepository blogRepository;

    public BlogDTO add(BlogDTO blogDTO){
        BlogEntity blogEntity = BlogEntity.builder()
                .id(blogDTO.getId())
                .title(blogDTO.getTitle())
                .content(blogDTO.getContent())
                .category(blogDTO.getCategory())
                .tags(blogDTO.getTags())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
        blogRepository.save(blogEntity);
        return BlogDTO.builder()
                .id(blogEntity.getId())
                .title(blogEntity.getTitle())
                .content(blogEntity.getContent())
                .category(blogEntity.getCategory())
                .tags(blogEntity.getTags())
                .createdAt(blogEntity.getCreatedAt())
                .updatedAt(blogEntity.getUpdatedAt())
                .build();
    }

    public BlogDTO get(String id){
        BlogEntity blogEntity = blogRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Id not found"));
        return BlogDTO.builder()
                .id(blogEntity.getId())
                .title(blogEntity.getTitle())
                .content(blogEntity.getContent())
                .category(blogEntity.getCategory())
                .tags(blogEntity.getTags())
                .createdAt(blogEntity.getCreatedAt())
                .updatedAt(blogEntity.getUpdatedAt())
                .build();
    }

    public BlogDTO update(String id,BlogDTO dto){
        BlogEntity blogEntity = blogRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Id not found"));
        blogEntity.setTitle(dto.getTitle());
        blogEntity.setContent(dto.getContent());
        blogEntity.setCategory(dto.getCategory());
        blogEntity.setTags(dto.getTags());
        blogEntity.setUpdatedAt(LocalDateTime.now());
        blogRepository.save(blogEntity);
        return BlogDTO.builder()
                .id(blogEntity.getId())
                .title(blogEntity.getTitle())
                .content(blogEntity.getContent())
                .category(blogEntity.getCategory())
                .tags(blogEntity.getTags())
                .createdAt(blogEntity.getCreatedAt())
                .updatedAt(blogEntity.getUpdatedAt())
                .build();
    }
    public String delete(String id){
        BlogEntity blogEntity = blogRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Id not found"));
        blogRepository.delete(blogEntity);
        return id + " Deleted successfully";
    }

    public List<BlogDTO> getAll() {
        List<BlogEntity> blogEntity = blogRepository.findAll();
        List<BlogDTO> blogDTO = new ArrayList<>();
        for (BlogEntity blogEntityList : blogEntity) {
            BlogDTO blogDTO1 = BlogDTO.builder()
                    .id(blogEntityList.getId())
                    .title(blogEntityList.getTitle())
                    .content(blogEntityList.getContent())
                    .category(blogEntityList.getCategory())
                    .tags(blogEntityList.getTags())
                    .createdAt(blogEntityList.getCreatedAt())
                    .updatedAt(blogEntityList.getUpdatedAt())
                    .build();
            blogDTO.add(blogDTO1);

        }
        return blogDTO;
    }

    public List<BlogDTO> searchByTerm(String term){
        List<BlogEntity> blogEntities = blogRepository
                .findByTitleContainingIgnoreCaseOrContentContainingIgnoreCaseOrCategoryContainingIgnoreCase(term, term, term);
        List<BlogDTO> blogDTOS = new ArrayList<>();
        for (BlogEntity blogEntity : blogEntities){
            BlogDTO blogDTO = BlogDTO.builder()
                    .id(blogEntity.getId())
                    .title(blogEntity.getTitle())
                    .content(blogEntity.getContent())
                    .category(blogEntity.getCategory())
                    .tags(blogEntity.getTags())
                    .createdAt(blogEntity.getCreatedAt())
                    .updatedAt(blogEntity.getUpdatedAt())
                    .build();
            blogDTOS.add(blogDTO);
        }
        return blogDTOS;
    }



}
