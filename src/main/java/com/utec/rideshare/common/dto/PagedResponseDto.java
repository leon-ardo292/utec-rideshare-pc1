package com.utec.rideshare.common.dto;

import java.util.List;
import org.springframework.data.domain.Page;

public class PagedResponseDto<T> {
    private final List<T> content;
    private final int page;
    private final int size;
    private final long totalElements;

    public PagedResponseDto(Page<T> pageResult) {
        this.content = pageResult.getContent();
        this.page = pageResult.getNumber();
        this.size = pageResult.getSize();
        this.totalElements = pageResult.getTotalElements();
    }

    public List<T> getContent() {
        return content;
    }

    public int getPage() {
        return page;
    }

    public int getSize() {
        return size;
    }

    public long getTotalElements() {
        return totalElements;
    }
}
