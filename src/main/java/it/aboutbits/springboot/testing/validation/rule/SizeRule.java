package it.aboutbits.springboot.testing.validation.rule;

import com.google.errorprone.annotations.CheckReturnValue;
import it.aboutbits.springboot.testing.validation.core.BaseRuleBuilder;
import it.aboutbits.springboot.testing.validation.core.Rule;
import it.aboutbits.springboot.testing.validation.core.ValidationRulesData;
import it.aboutbits.springboot.testing.validation.source.SizeGreaterThanValueSource;
import it.aboutbits.springboot.testing.validation.source.SizeLessThanValueSource;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NullMarked;

@SuppressWarnings("unchecked")
@NullMarked
public interface SizeRule<V extends BaseRuleBuilder<?>> extends ValidationRulesData {
    @CheckReturnValue
    default Builder<V> size(String property) {
        return new Builder<>((V) this, property);
    }

    @RequiredArgsConstructor(access = AccessLevel.PRIVATE)
    final class Builder<V extends BaseRuleBuilder<?>> {
        private final V parent;
        private final String property;

        @CheckReturnValue
        public V min(long minSize) {
            checkNotNegative("minSize", minSize);

            parent.addRule(
                    new Rule(property, SizeLessThanValueSource.class, minSize)
            );
            return parent;
        }

        @CheckReturnValue
        public V max(long maxSize) {
            checkNotNegative("maxSize", maxSize);

            parent.addRule(
                    new Rule(property, SizeGreaterThanValueSource.class, maxSize)
            );
            return parent;
        }

        @CheckReturnValue
        public V minMax(long minSize, long maxSize) {
            checkNotNegative("minSize", minSize);
            checkNotNegative("maxSize", maxSize);

            if (minSize > maxSize) {
                throw new IllegalArgumentException(
                        "minSize must not be greater than maxSize [property=%s, minSize=%d, maxSize=%d]".formatted(
                                property,
                                minSize,
                                maxSize
                        )
                );
            }

            parent.addRule(
                    new Rule(property, SizeLessThanValueSource.class, minSize)
            );
            parent.addRule(
                    new Rule(property, SizeGreaterThanValueSource.class, maxSize)
            );
            return parent;
        }

        private void checkNotNegative(String boundName, long size) {
            if (size < 0) {
                throw new IllegalArgumentException(
                        "%s must not be negative [property=%s, %s=%d]".formatted(boundName, property, boundName, size)
                );
            }
        }
    }
}
