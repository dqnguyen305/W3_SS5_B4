package org.example.b2.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PageResponse<T> {
    private List<T> items;      // Thay thế cho "content" của Spring Page
    private int page;           // Số trang hiện tại
    private int size;           // Số phần tử trên một trang
    private long totalItems;    // Tổng số phần tử trong DB (dùng kiểu long/int tùy bạn, Spring trả về long)
    private int totalPages;     // Tổng số trang
    private boolean isLast;     // Có phải trang cuối cùng không
}