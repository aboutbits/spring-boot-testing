package it.aboutbits.springboot.testing.validation.rule;

import com.google.errorprone.annotations.CheckReturnValue;
import it.aboutbits.springboot.testing.validation.core.BaseRuleBuilder;
import it.aboutbits.springboot.testing.validation.core.Rule;
import it.aboutbits.springboot.testing.validation.core.ValidationRulesData;
import it.aboutbits.springboot.testing.validation.source.LongerThanValueSource;
import it.aboutbits.springboot.testing.validation.source.ShorterThanValueSource;
import org.jspecify.annotations.NullMarked;

@SuppressWarnings("unchecked")
@NullMarked
public interface ValidPasswordRule<V extends BaseRuleBuilder<?>> extends ValidationRulesData {
    @CheckReturnValue
    default V validPassword(String property, long minLength, long maxLength) {
        if (minLength < 0) {
            throw new IllegalArgumentException(
                    "minLength must not be negative [property=%s, minLength=%d]".formatted(property, minLength)
            );
        }

        if (maxLength < 0) {
            throw new IllegalArgumentException(
                    "maxLength must not be negative [property=%s, maxLength=%d]".formatted(property, maxLength)
            );
        }

        if (minLength > maxLength) {
            throw new IllegalArgumentException(
                    "minLength must not be greater than maxLength [property=%s, minLength=%d, maxLength=%d]".formatted(
                            property,
                            minLength,
                            maxLength
                    )
            );
        }

        addRule(
                new Rule(property, LongerThanValueSource.class, maxLength)
        );
        addRule(
                new Rule(property, ShorterThanValueSource.class, minLength)
        );
        return (V) this;
    }
}
