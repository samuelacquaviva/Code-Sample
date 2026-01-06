package com.ufund.api.ufundapi.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;

import com.ufund.api.ufundapi.persistence.*;
import com.ufund.api.ufundapi.model.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@Tag("Controller-tier")
public class CupboardControllerTest {
    private CupboardDAO mockCupboardDAO;
    private CupboardController controller;

    @BeforeEach
    public void setupCupboardController() {
        mockCupboardDAO = mock(CupboardDAO.class);
        controller = new CupboardController(mockCupboardDAO);
    }

    // Get Need tests
    @Test
    public void testGetNeed() throws IOException {
        Need need = new Need("I NEED HELP!", NeedType.FOOD, 42, 96);
        when(mockCupboardDAO.getNeed(need.getName())).thenReturn(need);
        ResponseEntity<Need> response = controller.getNeed(need.getName());
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(need, response.getBody());
    }

    @Test
    public void testGetNeedNotFound() throws Exception {
        String needName = "Aaarrrggh!";
        when(mockCupboardDAO.getNeed(needName)).thenReturn(null);
        ResponseEntity<Need> response = controller.getNeed(needName);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    public void testGetNeedHandleException() throws Exception {
        String needName = "Aaarrrggh!";
        doThrow(new IOException()).when(mockCupboardDAO).getNeed(needName);
        ResponseEntity<Need> response = controller.getNeed(needName);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    // Get Needs tests
    @Test
    public void testValidateNeedNames() throws IOException {
        List<String> needNames = List.of("Need1", "Need2");
        Collection<Need> cupboard = List.of(
            new Need(needNames.get(0), NeedType.FOOD, 42, 96),
            new Need(needNames.get(1), NeedType.WATER, 50, 100)
        );
        when(mockCupboardDAO.validateNeedNames(needNames)).thenReturn(cupboard);

        ResponseEntity<Collection<Need>> response = controller.validateNeedNames(needNames);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertIterableEquals(cupboard, response.getBody());
    }

    @Test
    public void testValidateNeedNamesSomeNotFound() throws Exception {
        List<String> needNames = List.of("Need1", "Not Found");
        Collection<Need> expected = List.of(new Need(needNames.get(0), NeedType.FOOD, 42, 96));
        when(mockCupboardDAO.validateNeedNames(needNames)).thenReturn(expected);

        ResponseEntity<Collection<Need>> response = controller.validateNeedNames(needNames);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertIterableEquals(expected, response.getBody());
    }

    @Test
    public void testValidateNeedNamesNoneFound() throws Exception {
        List<String> needNames = List.of("Need1", "Need2");
        when(mockCupboardDAO.validateNeedNames(needNames)).thenReturn(List.of());

        ResponseEntity<Collection<Need>> response = controller.validateNeedNames(needNames);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(0, response.getBody().size());
    }

    @Test
    public void testValidateNeedNamesHandleException() throws Exception {
        doThrow(new IOException()).when(mockCupboardDAO).validateNeedNames(List.of());
        ResponseEntity<Collection<Need>> response = controller.validateNeedNames(List.of());
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNull(response.getBody());
    }

    // Get Cupboard tests
    @Test
    public void testGetCupbaord() throws IOException {
        Collection<Need> cupboard = new HashSet<>();
        cupboard.add(new Need("NEED1", NeedType.FOOD, 10.0, 20.0));
        cupboard.add(new Need("NEED2", NeedType.WATER, 16.0, 32.0));
        when(mockCupboardDAO.getCupboard()).thenReturn(cupboard);
        ResponseEntity<Collection<Need>> response = controller.getCupboard();
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(cupboard, response.getBody());
    }

    @Test
    public void testGetEmptyCupbaord() throws IOException {
        Collection<Need> cupboard = new HashSet<>();
        when(mockCupboardDAO.getCupboard()).thenReturn(cupboard);
        ResponseEntity<Collection<Need>> response = controller.getCupboard();
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(cupboard, response.getBody());
    }

    @Test
    public void testGetCupbaordHandleException() throws IOException {;
        doThrow(new IOException()).when(mockCupboardDAO).getCupboard();
        ResponseEntity<Collection<Need>> response = controller.getCupboard();
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    // Search Needs tests
    @Test
    public void testSearchNeeds() throws IOException {
        final String PARTIAL_NAME = "WANT";
        Collection<Need> needs = new HashSet<>();
        needs.add(new Need("WANT", NeedType.FOOD, 12.0, 24.0));
        needs.add(new Need("WANT2", NeedType.WATER, 13.0, 25.0));
        needs.add(new Need("WANT3", NeedType.EDUCATION, 14.0, 27.0));

        when(mockCupboardDAO.searchNeeds(PARTIAL_NAME)).thenReturn(needs);
        ResponseEntity<Collection<Need>> response = controller.searchNeeds(PARTIAL_NAME);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(needs, response.getBody());
    }

    @Test
    public void testSearchNeedsNoResults() throws IOException {
        final String PARTIAL_NAME = "WANT";
        Collection<Need> needs = new HashSet<>();

        when(mockCupboardDAO.searchNeeds(PARTIAL_NAME)).thenReturn(needs);
        ResponseEntity<Collection<Need>> response = controller.searchNeeds(PARTIAL_NAME);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(needs, response.getBody());
    }

    @Test
    public void testSearchNeedsEmptyQuery() throws IOException {
        final String PARTIAL_NAME = null;
        Collection<Need> cupboard = new HashSet<>();
        cupboard.add(new Need("WANT", NeedType.MEDICAL, 12.0, 24.0));
        cupboard.add(new Need("WANT2", NeedType.GENERAL, 13.0, 25.0));
        cupboard.add(new Need("WANT3", NeedType.WATER, 14.0, 27.0));

        when(mockCupboardDAO.getCupboard()).thenReturn(cupboard);
        ResponseEntity<Collection<Need>> response = controller.searchNeeds(PARTIAL_NAME);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(cupboard, response.getBody());
    }

    @Test
    public void testSearchNeedsError() throws IOException {
        final String PARTIAL_NAME = "WANT";

        doThrow(new IOException()).when(mockCupboardDAO).searchNeeds(PARTIAL_NAME);
        ResponseEntity<Collection<Need>> response = controller.searchNeeds(PARTIAL_NAME);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals(null, response.getBody());
    }

    // Create Need tests
    @Test
    public void testCreateNeed() throws IOException {
        Need need = new Need("I NEED HELP!", NeedType.FOOD, 42, 96);
        when(mockCupboardDAO.createNeed(need)).thenReturn(need);
        ResponseEntity<Need> response = controller.createNeed(need);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(need, response.getBody());
    }

    @Test
    public void testCreateNeedFailed() throws IOException {
        Need need = new Need("I NEED HELP!", NeedType.FOOD, 45, 90);
        when(mockCupboardDAO.createNeed(need)).thenReturn(null);
        ResponseEntity<Need> response = controller.createNeed(need);
        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
    }

    @Test
    public void testCreateNeedHandleException() throws IOException {
        Need need = new Need("I NEED HELP!", NeedType.FOOD, 45, 90);
        doThrow(new IOException()).when(mockCupboardDAO).createNeed(need);
        ResponseEntity<Need> response = controller.createNeed(need);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    // Delete Need test
    @Test
    public void testDeleteNeed() throws IOException {
        String needName = "Help";
        when(mockCupboardDAO.deleteNeed(needName)).thenReturn(true);
        ResponseEntity<Need> response = controller.deleteNeed(needName);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testDeleteNeedNotFound() throws IOException {
        String needName = "Help";
        when(mockCupboardDAO.deleteNeed(needName)).thenReturn(false);
        ResponseEntity<Need> response = controller.deleteNeed(needName);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    public void testDeleteNeedHandleException() throws IOException {
        String needName = "Help";
        doThrow(new IOException()).when(mockCupboardDAO).deleteNeed(needName);
        ResponseEntity<Need> response = controller.deleteNeed(needName);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    // Update Need tests
    @Test
    public void testExistingNeed() throws IOException {
        Need need = new Need("Need", NeedType.FOOD, 1, 1);
        Need updatedNeed = new Need("Updated Need", NeedType.WATER, 2, 2);
        when(mockCupboardDAO.createNeed(need)).thenReturn(need);
        when(mockCupboardDAO.updateNeed(updatedNeed)).thenReturn(updatedNeed);
        controller.createNeed(need);
        ResponseEntity<Need> response = controller.updateNeed(updatedNeed);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(updatedNeed, response.getBody());
    }

    @Test
    public void testNonExistentgNeed() throws IOException {
        Need need = new Need("Need", NeedType.FOOD, 2, 2);
        when(mockCupboardDAO.updateNeed(need)).thenReturn(null);
        ResponseEntity<Need> response = controller.updateNeed(need);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals(null, response.getBody());
    }

    @Test
    public void testUpdateNeedFailed() throws IOException {
        Need need = new Need("Need", NeedType.FOOD, 2, 2);
        doThrow(new IOException()).when(mockCupboardDAO).updateNeed(need);
        ResponseEntity<Need> response = controller.updateNeed(need);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals(null, response.getBody());
    }
}