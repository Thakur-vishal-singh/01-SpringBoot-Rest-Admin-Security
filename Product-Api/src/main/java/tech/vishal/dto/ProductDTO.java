package tech.vishal.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {

    private Long id;
    private String name;
    private String title;
    private String description;
    private String imgUrl;
    private Long productCategoryId;
}
