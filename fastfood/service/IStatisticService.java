package fastfood.service;

import fastfood.model.MenuItem;

import java.util.Map;

public interface IStatisticService {
    double calculatedTotalRevenue(int month);
    Map<MenuItem,Integer> getTopSellingItems();
}
