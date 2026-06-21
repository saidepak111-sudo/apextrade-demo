package com.deepak.portifolio.dto;

import java.util.List;

public record PortfolioSummaryDto(String user_id,double balance ,List<AssetElementDto>assets) {

} 