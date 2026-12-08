package com.shopsphere.common;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ResultTest {

    @Test
    void okResultHoldsValue() {
        Result<String> r = Result.ok("done");
        assertTrue(r.isSuccess());
        assertEquals("done", r.getValue());
    }

    @Test
    void failResultHoldsError() {
        Result<String> r = Result.fail("out of stock");
        // TODO: assertFalse(r.isSuccess()) and check getError()
    }
}