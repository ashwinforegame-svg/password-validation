package com.password.validator;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

public class PasswordValidatorTest {

    @Test
    public void validPasswordTest() {
        assertTrue(PasswordValidator.validate("Abc@1234"));
    }

    @Test
    public void lessThanEightCharacters() {
        assertFalse(PasswordValidator.validate("Ab@12"));
    }

    @Test
    public void noUpperCase() {
        assertFalse(PasswordValidator.validate("abc@1234"));
    }

    @Test
    public void noLowerCase() {
        assertFalse(PasswordValidator.validate("ABC@1234"));
    }

    @Test
    public void noNumber() {
        assertFalse(PasswordValidator.validate("Abc@abcd"));
    }

    @Test
    public void noSpecialCharacter() {
        assertFalse(PasswordValidator.validate("Abc12345"));
    }

    @Test
    public void containsSpace() {
        assertFalse(PasswordValidator.validate("Abc@ 1234"));
    }
}