// com.example.demo.mapper.LegendMapper.java
package com.example.demo.mapper;

import org.springframework.stereotype.Component;

import com.example.demo.dto.LegendRequest;
import com.example.demo.dto.LegendResponse;
import com.example.demo.model.Legend; // <-- ¡NUEVA IMPORTACIÓN!

@Component // <-- ¡Añade esta anotación!
public final class LegendMapper {

    // Elimina 'static' de todos los métodos
    public LegendResponse toResponse(Legend entity) {
        if (entity == null) return null;
        return LegendResponse.builder()
                .idLegend(entity.getId())
                
                .title(entity.getTitle())
                .story(entity.getStory())
                .origin(entity.getOrigin())
                .build();
    }

    public Legend toEntity(LegendRequest dto) {
        if (dto == null) return null;
        return Legend.builder()
                .title(dto.getTitle())
                .story(dto.getStory())
                .origin(dto.getOrigin())
                .build();
    }

    public void copyToEntity(LegendRequest dto, Legend entity) {
        if (dto == null || entity == null) return;
        entity.setTitle(dto.getTitle());
        entity.setStory(dto.getStory());
        entity.setOrigin(dto.getOrigin());
    }
}