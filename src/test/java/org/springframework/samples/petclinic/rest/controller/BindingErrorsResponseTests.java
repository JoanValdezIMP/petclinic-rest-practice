package org.springframework.samples.petclinic.rest.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BindingErrorsResponseTests {
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void bodyIdMismatchIsReportedInJson() throws Exception {
        BindingErrorsResponse response = new BindingErrorsResponse(3, 4);

        JsonNode errors = objectMapper.readTree(response.toJSON());

        assertEquals(1, errors.size());
        assertEquals("body", errors.get(0).get("objectName").asText());
        assertEquals("id", errors.get(0).get("fieldName").asText());
        assertEquals("4", errors.get(0).get("fieldValue").asText());
        assertEquals("does not match pathId: 3", errors.get(0).get("errorMessage").asText());
    }

    @Test
    void bodyIdIsRejectedWhenOnlyBodyIdIsSpecified() throws Exception {
        JsonNode errors = objectMapper.readTree(new BindingErrorsResponse(4).toJSON());

        assertEquals(1, errors.size());
        assertEquals("must not be specified", errors.get(0).get("errorMessage").asText());
    }

    @Test
    void matchingIdsProduceNoErrors() throws Exception {
        assertTrue(objectMapper.readTree(new BindingErrorsResponse(3, 3).toJSON()).isEmpty());
    }

    @Test
    void fieldValidationErrorsRetainFieldValueAndMessage() throws Exception {
        BindingResult result = new BeanPropertyBindingResult(new Object(), "pet");
        result.addError(new FieldError("pet", "name", "", false, null, null, "must not be empty"));
        BindingErrorsResponse response = new BindingErrorsResponse();
        response.addAllErrors(result);

        JsonNode error = objectMapper.readTree(response.toJSON()).get(0);

        assertEquals("pet", error.get("objectName").asText());
        assertEquals("name", error.get("fieldName").asText());
        assertEquals("", error.get("fieldValue").asText());
        assertEquals("must not be empty", error.get("errorMessage").asText());
    }
}
