package com.mansvi.smartinventorymanagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DashboardResponse {

    private long totalProducts;
    private long totalCategories;
    private long totalOrders;

}