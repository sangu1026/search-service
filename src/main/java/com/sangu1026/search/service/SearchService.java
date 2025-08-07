package com.sangu1026.search.service;

import com.sangu1026.search.domain.Book;
import lombok.RequiredArgsConstructor;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.query.Criteria;
import org.springframework.data.elasticsearch.core.query.CriteriaQuery;
import org.springframework.data.elasticsearch.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SearchService {

    private final ElasticsearchOperations operations;

    public List<Book> searchBooks(String keyword) {
        Criteria criteria = new Criteria("title").contains(keyword)
                .or(new Criteria("author").contains(keyword));
        Query query = new CriteriaQuery(criteria);

        return operations.search(query, Book.class)
                .stream()
                .map(SearchHit::getContent)
                .toList();
    }
}
