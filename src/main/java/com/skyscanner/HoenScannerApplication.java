package com.skyscanner;

import io.dropwizard.core.Application;
import io.dropwizard.core.setup.Bootstrap;
import io.dropwizard.core.setup.Environment;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.eclipse.jetty.servlets.CrossOriginFilter;
import jakarta.servlet.DispatcherType;
import jakarta.servlet.FilterRegistration;
import java.util.EnumSet;


public class HoenScannerApplication extends Application<HoenScannerConfiguration> {

    public static void main(final String[] args) throws Exception {
        new HoenScannerApplication().run(args);
    }

    @Override
    public String getName() {
        return "hoen-scanner";
    }

    @Override
    public void initialize(final Bootstrap<HoenScannerConfiguration> bootstrap) {

    }

    @Override
    public void run(HoenScannerConfiguration configuration, Environment environment) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        List<SearchResult> allResults = new ArrayList<>();


        List<SearchResult> hotels = mapper.readValue(
                getClass().getResourceAsStream("/hotels.json"),
                new TypeReference<List<SearchResult>>() {
                }
        );
        for (SearchResult hotel : hotels) {
            hotel.setKind("hotel"); // Ye line null ko "hotel" se badal degi
        }

        // 2. Cars read karein aur "kind" set karein
        List<SearchResult> cars = mapper.readValue(
                getClass().getResourceAsStream("/rental_cars.json"),
                new TypeReference<List<SearchResult>>() {
                }
        );
        for (SearchResult car : cars) {
            car.setKind("car"); // Ye line null ko "car" se badal degi
        }

        // 3. Dono ko main list mein add karein
        allResults.addAll(hotels);
        allResults.addAll(cars);

        // 4. Resource register karein
        final SearchResource resource = new SearchResource(allResults);
        environment.jersey().register(resource);

        final FilterRegistration.Dynamic cors =
                environment.servlets().addFilter("CORS", CrossOriginFilter.class);

        cors.setInitParameter("allowedOrigins", "*");
        cors.setInitParameter("allowedHeaders", "X-Requested-With,Content-Type,Accept,Origin");
        cors.setInitParameter("allowedMethods", "OPTIONS,GET,PUT,POST,DELETE,HEAD");

        cors.addMappingForUrlPatterns(EnumSet.allOf(DispatcherType.class), true, "/*");
    }

}
