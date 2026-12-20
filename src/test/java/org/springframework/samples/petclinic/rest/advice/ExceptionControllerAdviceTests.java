package org.springframework.samples.petclinic.rest.advice;

import java.net.URI;

import org.junit.jupiter.api.Test;
import org.springframework.core.MethodParameter;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.samples.petclinic.rest.controller.PetRestController;
import org.springframework.samples.petclinic.rest.dto.PetDto;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class ExceptionControllerAdviceTests {
    private final ExceptionControllerAdvice advice = new ExceptionControllerAdvice();
    private final MockHttpServletRequest request = new MockHttpServletRequest("GET", "/api/pets/1");

    @Test
    void generalExceptionProducesProblemDetailWithServerError() {
        ResponseEntity<ProblemDetail> response =
            advice.handleGeneralException(new IllegalStateException("test failure"), request);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("IllegalStateException", response.getBody().getTitle());
        assertEquals("test failure", response.getBody().getDetail());
        assertEquals(URI.create(request.getRequestURL().toString()), response.getBody().getType());
        assertNotNull(response.getBody().getProperties().get("timestamp"));
    }

    @Test
    void dataIntegrityFailureProducesNotFoundProblem() {
        ResponseEntity<ProblemDetail> response =
            advice.handleDataIntegrityViolationException(new DataIntegrityViolationException("test failure"), request);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("DataIntegrityViolationException", response.getBody().getTitle());
    }

    @Test
    void invalidArgumentsWithErrorsProduceBadRequestProblem() throws Exception {
        BindingResult errors = new BeanPropertyBindingResult(new Object(), "pet");
        errors.addError(new FieldError("pet", "name", "must not be empty"));

        ResponseEntity<ProblemDetail> response = advice.handleMethodArgumentNotValidException(
            new MethodArgumentNotValidException(petParameter(), errors), request);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("MethodArgumentNotValidException", response.getBody().getTitle());
    }

    @Test
    void invalidArgumentsWithoutBindingErrorsProduceEmptyBadRequest() throws Exception {
        BindingResult errors = new BeanPropertyBindingResult(new Object(), "pet");

        ResponseEntity<ProblemDetail> response = advice.handleMethodArgumentNotValidException(
            new MethodArgumentNotValidException(petParameter(), errors), request);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNull(response.getBody());
    }

    private MethodParameter petParameter() throws NoSuchMethodException {
        return new MethodParameter(PetRestController.class.getMethod("updatePet", Integer.class, PetDto.class), 1);
    }
}
