package com.blogging.repository;

import com.blogging.entity.BlogEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface BlogRepository extends MongoRepository<BlogEntity,String > {

    List<BlogEntity> findByTitleContainingIgnoreCaseOrContentContainingIgnoreCaseOrCategoryContainingIgnoreCase(String title, String Content, String Category);
}
