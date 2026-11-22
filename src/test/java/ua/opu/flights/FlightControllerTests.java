package ua.opu.flights;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class FlightControllerTests {

    private static final String NEW_FLIGHT = """
            {
              "flightNumber": "PS777",
              "departure": "Odesa",
              "arrival": "Vienna",
              "departureDateTime": "2026-12-10T09:00:00",
              "arrivalDateTime": "2026-12-10T11:30:00",
              "price": 150.00
            }
            """;

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getAllFlightsReturns200() throws Exception {
        mockMvc.perform(get("/flights"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()", greaterThanOrEqualTo(1)));
    }

    @Test
    void getFlightByIdReturns200() throws Exception {
        long id = createFlight();
        mockMvc.perform(get("/flights/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value((int) id))
                .andExpect(jsonPath("$.flightNumber").value("PS777"));
    }

    @Test
    void getUnknownFlightReturns404() throws Exception {
        mockMvc.perform(get("/flights/{id}", 999_999))
                .andExpect(status().isNotFound());
    }

    @Test
    void postFlightReturns201() throws Exception {
        mockMvc.perform(post("/flights").contentType(MediaType.APPLICATION_JSON).content(NEW_FLIGHT))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", notNullValue()))
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.creationDate").isNotEmpty())
                .andExpect(jsonPath("$.arrival").value("Vienna"));
    }

    @Test
    void postFlightWithoutRequiredFieldsReturns400() throws Exception {
        mockMvc.perform(post("/flights").contentType(MediaType.APPLICATION_JSON).content("{\"price\": 10}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void deleteFlightReturns204() throws Exception {
        long id = createFlight();
        mockMvc.perform(delete("/flights/{id}", id))
                .andExpect(status().isNoContent());
        mockMvc.perform(get("/flights/{id}", id))
                .andExpect(status().isNotFound());
    }

    private long createFlight() throws Exception {
        MvcResult result = mockMvc.perform(post("/flights")
                        .contentType(MediaType.APPLICATION_JSON).content(NEW_FLIGHT))
                .andExpect(status().isCreated())
                .andReturn();
        Matcher m = Pattern.compile("\"id\":(\\d+)").matcher(result.getResponse().getContentAsString());
        if (!m.find()) {
            throw new IllegalStateException("No id in response");
        }
        return Long.parseLong(m.group(1));
    }
}
