package com.atelier.model;

import org.junit.*;
import static org.junit.Assert.*;

public class ClientTest {
    private Client client;

    @Before
    public void setUp() {
        client = new Client(1, "John Doe", "john@example.com", "+380501234567");
    }

    @Test
    public void testClientCreation() {
        assertNotNull("Client should be created", client);
        assertEquals("ID should match", 1, client.getId());
        assertEquals("Name should match", "John Doe", client.getName());
    }

    @Test
    public void testClientValidation() {
        assertTrue("Valid client should pass validation", client.isValid());

        Client invalidClient = new Client(2, "", "invalid-email", "");
        assertFalse("Invalid client should fail validation", invalidClient.isValid());
    }

    @Test
    public void testClientSetters() {
        client.setName("Jane Doe");
        client.setEmail("jane@example.com");

        assertEquals("Name should be updated", "Jane Doe", client.getName());
        assertEquals("Email should be updated", "jane@example.com", client.getEmail());
    }

    @Test
    public void testClientToString() {
        String result = client.toString();
        assertTrue("ToString should contain client info",
                result.contains("John Doe") && result.contains("john@example.com"));
    }
}