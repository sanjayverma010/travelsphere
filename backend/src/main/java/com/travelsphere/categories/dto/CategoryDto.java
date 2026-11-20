package com.travelsphere.categories.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CategoryDto {

    private Long id;
    private String name;
    private String slug;
    private String description;
    private String iconName;
    private boolean active;
    private int sortOrder;
    private boolean isTourism;
    private Long parentCategoryId;
    private List<CategoryDto> subCategories;
}
