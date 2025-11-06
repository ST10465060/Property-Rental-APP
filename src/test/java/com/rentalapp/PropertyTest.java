/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.rentalapp.propertyrentalapp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PropertyTest {

    @Test
    void SearchProperty_ReturnsProperty() {
        //Arrange
        Property app = new Property();
        PropertyModel p = new PropertyModel("101", "10 Main Road, 6001", 3500.0, "Joe Bloggs");
        app.addProperty(p);

        //Act
        PropertyModel found = app.searchPropertyById("101");

        //Assert
        assertNotNull(found, "Property should be found");
        assertEquals("101", found.PropertyId);
        assertEquals("10 Main Road, 6001", found.PropertyAddress);
        assertEquals(3500.0, found.PropertyRentalAmount);
        assertEquals("Joe Bloggs", found.AgentName);
    }

    @Test
    void SearchProperty_NotFound() {
        Property app = new Property();
        assertNull(app.searchPropertyById("999"), "Should be null when not found");
    }

    @Test
    void UpdateProperty_ReturnsSuccess() {
        Property app = new Property();
        app.addProperty(new PropertyModel("101", "Old Addr", 3500.0, "Old Agent"));

        boolean updated = app.updatePropertyById("101", "New Addr", 3800.0, "New Agent");

        assertTrue(updated, "Update should return true");
        PropertyModel after = app.searchPropertyById("101");
        assertNotNull(after);
        assertEquals("New Addr", after.PropertyAddress);
        assertEquals(3800.0, after.PropertyRentalAmount);
        assertEquals("New Agent", after.AgentName);
    }

    @Test
    void DeleteProperty_ReturnsSuccess() {
        Property app = new Property();
        app.addProperty(new PropertyModel("101", "10 Main Road, 6001", 3500.0, "Joe Bloggs"));

        boolean deleted = app.deletePropertyById("101");

        assertTrue(deleted, "Delete should return true");
        assertNull(app.searchPropertyById("101"), "After delete, property should not be found");
    }

    @Test
    void PropertyAmountValidation_AmountIsValid() {
        Property app = new Property();
        assertTrue(app.PropertyAmountValidation(1500.0));
        assertTrue(app.PropertyAmountValidation(2000.0));
        assertTrue(app.PropertyAmountValidation(1500.01));
    }

    @Test
    void PropertyAmountValidation_AmountInValid() {
        Property app = new Property();
        assertFalse(app.PropertyAmountValidation(1499.99));
        assertFalse(app.PropertyAmountValidation(0.0));
        assertFalse(app.PropertyAmountValidation(-100.0));
    }

    @Test
void UpdateProperty_ReturnsFalse_WhenInvalidAmount() {
    Property app = new Property();
    app.addProperty(new PropertyModel("101", "Addr", 3500.0, "Agent"));
    boolean updated = app.updatePropertyById("101", "Addr2", 1200.0, "Agent2"); // < 1500 invalid
    assertFalse(updated);
}

@Test
void DeleteProperty_ReturnsFalse_WhenNotFound() {
    Property app = new Property();
    boolean deleted = app.deletePropertyById("999");
    assertFalse(deleted);
}
}
