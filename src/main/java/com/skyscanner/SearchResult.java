package com.skyscanner;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class SearchResult {
    private String city;
    private String title;
    private String kind;


    public SearchResult() {}


    @JsonCreator
    public SearchResult(
            @JsonProperty("city") String city,
            @JsonProperty("title") String title,
            @JsonProperty("kind") String kind
    ) {
        this.city = city;
        this.title = title;
        this.kind = kind;
    }

    @JsonProperty("city")
    public String getCity() { return city; }

    @JsonProperty("title")
    public String getTitle() { return title; }

    @JsonProperty("kind")
    public String getKind() { return kind; }

    public void setKind(String kind){
        this.kind=kind;
    }
}
