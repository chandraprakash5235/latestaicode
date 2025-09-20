package com.dashboard.analytics.config;

import com.dashboard.analytics.model.Dimension;
import com.dashboard.analytics.model.Measure;
import com.dashboard.analytics.repository.DimensionRepository;
import com.dashboard.analytics.repository.MeasureRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Component to initialize the database with default data on application startup.
 * Only loads data if the collections are empty.
 */
@Component
public class DataLoader implements CommandLineRunner {

    private final DimensionRepository dimensionRepository;
    private final MeasureRepository measureRepository;

    /**
     * Constructor with dependency injection
     * 
     * @param dimensionRepository Repository for dimensions
     * @param measureRepository Repository for measures
     */
    @Autowired
    public DataLoader(DimensionRepository dimensionRepository, MeasureRepository measureRepository) {
        this.dimensionRepository = dimensionRepository;
        this.measureRepository = measureRepository;
    }

    @Override
    public void run(String... args) {
        loadDimensions();
        loadMeasures();
    }

    /**
     * Load default dimensions if the collection is empty
     */
    private void loadDimensions() {
        if (dimensionRepository.count() == 0) {
            List<Dimension> dimensions = new ArrayList<>();
            
            // Add sample dimensions
            dimensions.add(new Dimension("date", "Date", "Calendar date", "DATE", "Time"));
            dimensions.add(new Dimension("month", "Month", "Calendar month", "STRING", "Time"));
            dimensions.add(new Dimension("year", "Year", "Calendar year", "NUMBER", "Time"));
            dimensions.add(new Dimension("product", "Product", "Product name", "STRING", "Product"));
            dimensions.add(new Dimension("category", "Category", "Product category", "STRING", "Product"));
            dimensions.add(new Dimension("region", "Region", "Geographic region", "STRING", "Geography"));
            dimensions.add(new Dimension("country", "Country", "Country name", "STRING", "Geography"));
            dimensions.add(new Dimension("customer", "Customer", "Customer name", "STRING", "Customer"));
            dimensions.add(new Dimension("segment", "Segment", "Customer segment", "STRING", "Customer"));
            
            dimensionRepository.saveAll(dimensions);
            System.out.println("Loaded " + dimensions.size() + " dimensions into the database");
        }
    }

    /**
     * Load default measures if the collection is empty
     */
    private void loadMeasures() {
        if (measureRepository.count() == 0) {
            List<Measure> measures = new ArrayList<>();
            
            // Add sample measures
            measures.add(new Measure("revenue", "Revenue", "Total revenue", "SUM", "sum(sales_amount)", "Financial"));
            measures.add(new Measure("cost", "Cost", "Total cost", "SUM", "sum(cost_amount)", "Financial"));
            measures.add(new Measure("profit", "Profit", "Total profit", "SUM", "sum(profit_amount)", "Financial"));
            measures.add(new Measure("margin", "Margin", "Profit margin", "CALCULATED", "profit / revenue", "Financial"));
            measures.add(new Measure("units_sold", "Units Sold", "Number of units sold", "SUM", "sum(quantity)", "Sales"));
            measures.add(new Measure("avg_price", "Average Price", "Average selling price", "AVG", "avg(unit_price)", "Sales"));
            measures.add(new Measure("customers", "Customer Count", "Number of unique customers", "COUNT_DISTINCT", "count_distinct(customer_id)", "Customer"));
            measures.add(new Measure("orders", "Order Count", "Number of orders", "COUNT", "count(order_id)", "Sales"));
            
            measureRepository.saveAll(measures);
            System.out.println("Loaded " + measures.size() + " measures into the database");
        }
    }
}