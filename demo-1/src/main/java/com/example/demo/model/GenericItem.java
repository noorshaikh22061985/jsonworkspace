package com.example.demo.model;

public class GenericItem<T> {

    private Long id;
    private String name;
    private CategoryType category;
    private T details;

    public GenericItem() {}

    public GenericItem(Long id, String name, CategoryType category, T details) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.details = details;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public CategoryType getCategory() { return category; }
    public void setCategory(CategoryType category) { this.category = category; }

    public T getDetails() { return details; }
    public void setDetails(T details) { this.details = details; }
}
