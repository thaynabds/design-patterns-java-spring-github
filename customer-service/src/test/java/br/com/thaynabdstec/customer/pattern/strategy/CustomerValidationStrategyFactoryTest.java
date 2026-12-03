package br.com.thaynabdstec.customer.pattern.strategy;

import br.com.thaynabdstec.customer.domain.CustomerType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;

class CustomerValidationStrategyFactoryTest {

    private final StandardCustomerValidationStrategy individual = new StandardCustomerValidationStrategy();
    private final BusinessCustomerValidationStrategy business = new BusinessCustomerValidationStrategy();
    private final CustomerValidationStrategyFactory factory = new CustomerValidationStrategyFactory(individual, business);

    @Test
    void shouldPickBusinessStrategyForBusinessCustomers() {
        assertSame(business, factory.get(CustomerType.BUSINESS));
    }

    @Test
    void shouldPickStandardStrategyForIndividuals() {
        assertSame(individual, factory.get(CustomerType.INDIVIDUAL));
    }
}
