package nl.ithelden;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import java.util.Map;
import nl.ithelden.model.ndtrc.RouteInfo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PoiExternalIdTest {
    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void testExternalIdSurvivesARoundTrip() throws Exception {
        // route-feeds sends the Routemaker id of each POI, so a site can link to one POI
        RouteInfo routeInfo = mapper.readValue(
                "{\"pois\":[{\"externalId\":\"routemaker_poi_924465\",\"label\":\"F85\"}]}", RouteInfo.class);

        Assertions.assertEquals("routemaker_poi_924465", routeInfo.getPois().get(0).getExternalId());
        Map<?, ?> json = mapper.readValue(mapper.writeValueAsString(routeInfo), Map.class);
        Assertions.assertEquals("routemaker_poi_924465", ((Map<?, ?>) ((List<?>) json.get("pois")).get(0)).get("externalId"));
    }

    @Test
    void testExternalIdIsTheFirstPoiIdentificationField() throws Exception {
        RouteInfo.Poi poi = new RouteInfo.Poi();
        poi.setExternalId("routemaker_poi_1");
        poi.setLabel("F85");

        String json = mapper.writeValueAsString(poi);

        Assertions.assertTrue(json.indexOf("\"location\"") < json.indexOf("\"externalId\""), json);
        Assertions.assertTrue(json.indexOf("\"externalId\"") < json.indexOf("\"label\""), json);
    }
}
