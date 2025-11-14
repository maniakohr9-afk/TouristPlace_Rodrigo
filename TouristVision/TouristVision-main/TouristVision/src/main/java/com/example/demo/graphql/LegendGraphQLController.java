package com.example.demo.graphql;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.example.demo.dto.LegendRequest;
import com.example.demo.dto.LegendResponse;
import com.example.demo.service.LegendService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class LegendGraphQLController {

    private final LegendService legendService;

    // --- Queries ---
    @QueryMapping
    public List<LegendResponse> getAllLegends() {
        return legendService.getAllLegends();
    }

    @QueryMapping
    public LegendResponse getLegendById(@Argument Integer id) {
        return legendService.getById(id);
    }

    @QueryMapping
    public Page<LegendResponse> findByPlaceName(@Argument String name, Pageable pageable) {
        return legendService.findByPlaceName(name, pageable);
    }

    @QueryMapping
    public Page<LegendResponse> findByMunicipalityStateName(@Argument String name, Pageable pageable) {
        return legendService.findByMunicipalityStateName(name, pageable);
    }

    @QueryMapping
    public Page<LegendResponse> findByStateName(@Argument String name, Pageable pageable) {
        return legendService.findByStateName(name, pageable);
    }

    // --- Mutations ---
    @MutationMapping
    public LegendResponse createLegend(@Argument Integer placeId, @Argument LegendRequest request) {
        return legendService.create(placeId, request);
    }

    @MutationMapping
    public LegendResponse updateLegend(@Argument Integer id, @Argument LegendRequest request) {
        return legendService.update(id, request);
    }
}
