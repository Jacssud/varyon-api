package com.varyon.api.product;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "products")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String name;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StoreType store;

    @NotBlank
    @Column(nullable = false)
    private String storeLabel;

    @NotBlank
    @Column(nullable = false, length = 1000)
    private String link;

    @NotBlank
    @Column(nullable = false, length = 1000)
    private String image;

    @Column(nullable = false)
    private String alt;

    @ElementCollection
    @OrderColumn
    @CollectionTable(name = "product_descriptions", joinColumns = @JoinColumn(name = "product_id"))
    @Column(name = "line")
    @Builder.Default
    private List<String> description = new ArrayList<>();

    @ElementCollection
    @OrderColumn
    @CollectionTable(name = "product_youtube_ids", joinColumns = @JoinColumn(name = "product_id"))
    @Column(name = "video_id")
    @Builder.Default
    private List<String> youtubeIds = new ArrayList<>();

    @ElementCollection
    @OrderColumn
    @CollectionTable(name = "product_tags", joinColumns = @JoinColumn(name = "product_id"))
    @Column(name = "tag")
    @Builder.Default
    private List<String> tags = new ArrayList<>();

    @Column
    private String category;
}
