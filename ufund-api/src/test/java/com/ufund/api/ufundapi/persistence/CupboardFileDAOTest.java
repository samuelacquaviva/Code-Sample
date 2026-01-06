package com.ufund.api.ufundapi.persistence;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.NeedType;

public class CupboardFileDAOTest {
  private CupboardFileDAO cupboardFileDAO;
  private Need[] testCupboard;
  private ObjectMapper mockObjectMapper;

  @BeforeEach
  public void setup() throws IOException {
    mockObjectMapper = mock(ObjectMapper.class);
    testCupboard = new Need[2];
    testCupboard[1] = new Need("food", NeedType.FOOD, 0, 100);
    testCupboard[0] = new Need("rent", NeedType.GENERAL, 50, 200);

    when(mockObjectMapper
        .readValue(new File("doesnt_matter.txt"), Need[].class))
        .thenReturn(testCupboard);
    cupboardFileDAO = new CupboardFileDAO("doesnt_matter.txt", mockObjectMapper);
  }

  @Test
  public void testGetCupboard() throws IOException {
    Collection<Need> needs = cupboardFileDAO.getCupboard();
    assertEquals(needs.size(), testCupboard.length);
    assertIterableEquals(List.of(testCupboard), needs);
  }

  @Test
  public void testGetNeed() throws IOException {
    Need need = cupboardFileDAO.getNeed("food");
    assertEquals(testCupboard[1], need);
  }

  @Test
  public void testGetNeedNull() throws IOException {
    Need need = cupboardFileDAO.getNeed("foo");
    assertEquals(null, need);
  }

  @Test
  public void testvalidateNeedNames() throws IOException {
    Collection<Need> expected = cupboardFileDAO.getCupboard();
    Collection<String> names = expected
      .stream()
      .map((Need need) -> need.getName())
      .toList();

    Collection<Need> needsFound = cupboardFileDAO.validateNeedNames(names);

    assertIterableEquals(expected, needsFound);
  }

  @Test
  public void testValidateNeedNamesSomeNotFound() throws IOException {
    Collection<Need> expected = List.of(testCupboard[0]);
    Collection<String> names = List.of(testCupboard[0].getName(), "Not Found");

    Collection<Need> needsFound = cupboardFileDAO.validateNeedNames(names);

    assertIterableEquals(expected, needsFound);
  }

  @Test
  public void testValidateNeedNamesNoneFound() throws IOException {
    Collection<String> names = List.of("Not Found", "Also not found");

    Collection<Need> needsFound = cupboardFileDAO.validateNeedNames(names);

    assertEquals(0, needsFound.size());
  }

  @Test
  public void testCreateNeed() throws IOException {
    Need need = new Need("water", NeedType.FOOD, 0, 100);
    Need result = assertDoesNotThrow(() -> cupboardFileDAO.createNeed(need),
        "Unexpected exception thrown");

    assertNotNull(result);
    Need actual = cupboardFileDAO.getNeed(need.getName());
    assertEquals(actual.getType(), need.getType());
    assertEquals(actual.getAccumulated(), need.getAccumulated());
    assertEquals(actual.getGoal(), need.getGoal());
  }

  @Test
  public void testCreateNeedNull() throws IOException {
    Need result = assertDoesNotThrow(() -> cupboardFileDAO.createNeed(testCupboard[0]),
        "Unexpected exception thrown");

    assertNull(result);
  }

  @Test
  public void testUpdateNeed() throws IOException {
    Need update = new Need("food", NeedType.FOOD, 10, 100);
    Need result = cupboardFileDAO.updateNeed(update);
    assertNotNull(result);
    assertEquals(10, cupboardFileDAO.getNeed("food").getAccumulated());
  }

  @Test
  public void testUpdateNeedNull() throws IOException {
    Need update = new Need("vuljin", NeedType.FOOD, 10, 100);
    Need result = cupboardFileDAO.updateNeed(update);
    assertNull(result);
  }

  @Test
  public void testDeleteNeed() throws IOException {
    boolean result = assertDoesNotThrow(() -> cupboardFileDAO.deleteNeed("food"),
        "Unexpected exception thrown");
    Collection<Need> cupboard = cupboardFileDAO.getCupboard();

    assertTrue(result);
    assertEquals(testCupboard.length - 1, cupboard.size());
  }

  @Test
  public void testDeleteNeedFalse() throws IOException {
    boolean deleted = cupboardFileDAO.deleteNeed("de_not_exist");
    assertFalse(deleted);
  }

  @Test
  public void testSearchNeeds() throws IOException {
    Collection<Need> results = cupboardFileDAO.searchNeeds("ent");
    assertEquals(1, results.size());
    assertEquals("rent", results.iterator().next().getName());
  }
}
