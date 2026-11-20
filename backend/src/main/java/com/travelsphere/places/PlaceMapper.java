package com.travelsphere.places;

import com.travelsphere.places.dto.PlaceDto;
import com.travelsphere.places.dto.PlaceSummaryDto;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PlaceMapper {

    @Mapping(target = "categoryId",   expression = "java(place.getCategory() != null ? place.getCategory().getId() : null)")
    @Mapping(target = "categoryName", expression = "java(place.getCategory() != null ? place.getCategory().getName() : null)")
    @Mapping(target = "categorySlug", expression = "java(place.getCategory() != null ? place.getCategory().getSlug() : null)")
    @Mapping(target = "categoryIcon", expression = "java(place.getCategory() != null ? place.getCategory().getIconName() : null)")
    @Mapping(target = "distanceKm",   expression = "java(distanceKm)")
    @Mapping(target = "images",       source = "place.images")
    @Mapping(target = "primaryImageUrl", expression = "java(resolvePrimaryImage(place))")
    PlaceDto toDto(Place place, @Context Double distanceKm);

    @Mapping(target = "categoryId",      expression = "java(place.getCategory() != null ? place.getCategory().getId() : null)")
    @Mapping(target = "categoryName",    expression = "java(place.getCategory() != null ? place.getCategory().getName() : null)")
    @Mapping(target = "categorySlug",    expression = "java(place.getCategory() != null ? place.getCategory().getSlug() : null)")
    @Mapping(target = "categoryIcon",    expression = "java(place.getCategory() != null ? place.getCategory().getIconName() : null)")
    @Mapping(target = "distanceKm",      expression = "java(distanceKm)")
    @Mapping(target = "primaryImageUrl", expression = "java(resolvePrimaryImage(place))")
    PlaceSummaryDto toSummaryDto(Place place, @Context Double distanceKm);

    default PlaceDto.PlaceImageDto toImageDto(PlaceImage image) {
        if (image == null) return null;
        return PlaceDto.PlaceImageDto.builder()
                .id(image.getId())
                .imageUrl(image.getImageUrl())
                .caption(image.getCaption())
                .isPrimary(image.isPrimary())
                .sortOrder(image.getSortOrder())
                .build();
    }

    default List<PlaceDto.PlaceImageDto> toImageDtoList(List<PlaceImage> images) {
        if (images == null) return List.of();
        return images.stream().map(this::toImageDto).toList();
    }

    default String resolvePrimaryImage(Place place) {
        if (place.getImages() == null || place.getImages().isEmpty()) return null;
        return place.getImages().stream()
                .filter(PlaceImage::isPrimary)
                .findFirst()
                .or(() -> place.getImages().stream().findFirst())
                .map(PlaceImage::getImageUrl)
                .orElse(null);
    }
}
