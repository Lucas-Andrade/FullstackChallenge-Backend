package com.lucas.fscback.adapter.inbound.dto;

import lombok.Builder;

@Builder
public record ProductDto (
        Long id,
        String name,
        String description,
        String image
) {
}
