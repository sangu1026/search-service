package com.sangu1026.search.controller;

import com.sangu1026.search.domain.Book;
import com.sangu1026.search.service.SearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class SearchController {

    private final SearchService searchService;

    @GetMapping("/search")
    public List<Book> search(@RequestParam String keyword) {
        return searchService.searchBooks(keyword);
    }
}