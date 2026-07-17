package com.example.mslibrarymanagementsystem.criteria;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PageCriteria {
    private Integer page = 0;
    private Integer count = 10;
    private String sortBy = "id";
    private String direction = "asc";
}
