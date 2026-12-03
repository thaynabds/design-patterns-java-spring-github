package br.com.thaynabdstec.customer.security;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JwtServiceTest {

    private static final String SEGREDO = "segredo-de-teste-com-mais-de-32-caracteres";
    private final JwtService jwt = new JwtService(SEGREDO);

    @Test
    void shouldIssueValidTokenCarryingTheUsername() {
        String token = jwt.generate("admin");

        assertTrue(jwt.isValid(token));
        assertEquals("admin", jwt.subject(token));
    }

    @Test
    void shouldRejectTokenSignedWithAnotherSecret() {
        String alheio = new JwtService("outro-segredo-tambem-com-mais-de-32-caracteres").generate("admin");

        assertFalse(jwt.isValid(alheio));
    }

    @Test
    void shouldRejectTamperedOrGarbageToken() {
        String token = jwt.generate("admin");
        String adulterado = token.substring(0, token.length() - 2) + (token.endsWith("A") ? "BB" : "AA");

        assertFalse(jwt.isValid(adulterado));
        assertFalse(jwt.isValid("nao-e-um-token"));
    }
}
