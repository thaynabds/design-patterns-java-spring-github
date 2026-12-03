package br.com.thaynabdstec.customer.pattern.strategy;

import br.com.thaynabdstec.customer.domain.CustomerType;
import br.com.thaynabdstec.customer.dto.CustomerRequest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BusinessCustomerValidationStrategyTest {

    private final BusinessCustomerValidationStrategy strategy = new BusinessCustomerValidationStrategy();

    private static CustomerRequest empresa(String documento) {
        return new CustomerRequest("Empresa Exemplo", "contato@example.com", documento,
                CustomerType.BUSINESS, "50030000", "100");
    }

    @Test
    void shouldAcceptFourteenDigitsEvenWithPunctuation() {
        assertDoesNotThrow(() -> strategy.validate(empresa("12345678000190")));
        assertDoesNotThrow(() -> strategy.validate(empresa("12.345.678/0001-90")));
    }

    @Test
    void shouldRejectElevenDigitPersonalDocument() {
        assertThrows(IllegalArgumentException.class, () -> strategy.validate(empresa("12345678901")));
    }
}
