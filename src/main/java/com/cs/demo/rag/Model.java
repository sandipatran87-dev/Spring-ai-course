package com.cs.demo.rag;

public record Model(
        String company,
        String model,
        Integer context_window_size
) {
}