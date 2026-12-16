// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind;

import java.util.logging.Logger;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedParameter;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedField;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.MapperConfig;
import java.io.Serializable;

public class PropertyNamingStrategy implements Serializable
{
    private static final long serialVersionUID = 2L;
    @Deprecated
    public static final PropertyNamingStrategy LOWER_CAMEL_CASE;
    @Deprecated
    public static final PropertyNamingStrategy UPPER_CAMEL_CASE;
    @Deprecated
    public static final PropertyNamingStrategy SNAKE_CASE;
    @Deprecated
    public static final PropertyNamingStrategy LOWER_CASE;
    @Deprecated
    public static final PropertyNamingStrategy KEBAB_CASE;
    @Deprecated
    public static final PropertyNamingStrategy LOWER_DOT_CASE;
    
    public String nameForField(final MapperConfig<?> config, final AnnotatedField field, final String defaultName) {
        return defaultName;
    }
    
    public String nameForGetterMethod(final MapperConfig<?> config, final AnnotatedMethod method, final String defaultName) {
        return defaultName;
    }
    
    public String nameForSetterMethod(final MapperConfig<?> config, final AnnotatedMethod method, final String defaultName) {
        return defaultName;
    }
    
    public String nameForConstructorParameter(final MapperConfig<?> config, final AnnotatedParameter ctorParam, final String defaultName) {
        return defaultName;
    }
    
    static {
        LOWER_CAMEL_CASE = new PropertyNamingStrategy();
        UPPER_CAMEL_CASE = new UpperCamelCaseStrategy(false);
        SNAKE_CASE = new SnakeCaseStrategy(false);
        LOWER_CASE = new LowerCaseStrategy(false);
        KEBAB_CASE = new KebabCaseStrategy(false);
        LOWER_DOT_CASE = new LowerDotCaseStrategy(false);
    }
    
    @Deprecated
    public abstract static class PropertyNamingStrategyBase extends PropertyNamingStrategy
    {
        protected PropertyNamingStrategyBase() {
            this(true);
        }
        
        protected PropertyNamingStrategyBase(final boolean logWarning) {
            if (logWarning) {
                final String simple = this.getClass().getSimpleName();
                Logger.getLogger(this.getClass().getName()).warning("PropertyNamingStrategy." + simple + " is used but it has been deprecated due to risk of deadlock. Consider using PropertyNamingStrategies." + simple + " instead. See https://github.com/FasterXML/jackson-databind/issues/2715 for more details.");
            }
        }
        
        @Override
        public String nameForField(final MapperConfig<?> config, final AnnotatedField field, final String defaultName) {
            return this.translate(defaultName);
        }
        
        @Override
        public String nameForGetterMethod(final MapperConfig<?> config, final AnnotatedMethod method, final String defaultName) {
            return this.translate(defaultName);
        }
        
        @Override
        public String nameForSetterMethod(final MapperConfig<?> config, final AnnotatedMethod method, final String defaultName) {
            return this.translate(defaultName);
        }
        
        @Override
        public String nameForConstructorParameter(final MapperConfig<?> config, final AnnotatedParameter ctorParam, final String defaultName) {
            return this.translate(defaultName);
        }
        
        public abstract String translate(final String p0);
        
        protected static String translateLowerCaseWithSeparator(final String input, final char separator) {
            if (input == null) {
                return input;
            }
            final int length = input.length();
            if (length == 0) {
                return input;
            }
            final StringBuilder result = new StringBuilder(length + (length >> 1));
            int upperCount = 0;
            for (int i = 0; i < length; ++i) {
                final char ch = input.charAt(i);
                final char lc = Character.toLowerCase(ch);
                if (lc == ch) {
                    if (upperCount > 1) {
                        result.insert(result.length() - 1, separator);
                    }
                    upperCount = 0;
                }
                else {
                    if (upperCount == 0 && i > 0) {
                        result.append(separator);
                    }
                    ++upperCount;
                }
                result.append(lc);
            }
            return result.toString();
        }
    }
    
    @Deprecated
    public static class SnakeCaseStrategy extends PropertyNamingStrategyBase
    {
        public SnakeCaseStrategy() {
        }
        
        protected SnakeCaseStrategy(final boolean logWarning) {
            super(logWarning);
        }
        
        @Override
        public String translate(final String input) {
            if (input == null) {
                return input;
            }
            final int length = input.length();
            final StringBuilder result = new StringBuilder(length * 2);
            int resultLength = 0;
            boolean wasPrevTranslated = false;
            for (int i = 0; i < length; ++i) {
                char c = input.charAt(i);
                if (i > 0 || c != '_') {
                    if (Character.isUpperCase(c)) {
                        if (!wasPrevTranslated && resultLength > 0 && result.charAt() != '_') {
                            result.append('_');
                            ++resultLength;
                        }
                        c = Character.toLowerCase(c);
                        wasPrevTranslated = true;
                    }
                    else {
                        wasPrevTranslated = false;
                    }
                    result.append(c);
                    ++resultLength;
                }
            }
            return (resultLength > 0) ? result.toString() : input;
        }
    }
    
    @Deprecated
    public static class UpperCamelCaseStrategy extends PropertyNamingStrategyBase
    {
        public UpperCamelCaseStrategy() {
        }
        
        protected UpperCamelCaseStrategy(final boolean logWarning) {
            super(logWarning);
        }
        
        @Override
        public String translate(final String input) {
            if (input == null || input.isEmpty()) {
                return input;
            }
            final char c = input.charAt(0);
            final char uc = Character.toUpperCase(c);
            if (c == uc) {
                return input;
            }
            final StringBuilder sb = new StringBuilder(input);
            sb.setCharAt();
            return sb.toString();
        }
    }
    
    @Deprecated
    public static class LowerCaseStrategy extends PropertyNamingStrategyBase
    {
        public LowerCaseStrategy() {
        }
        
        protected LowerCaseStrategy(final boolean logWarning) {
            super(logWarning);
        }
        
        @Override
        public String translate(final String input) {
            return input.toLowerCase();
        }
    }
    
    @Deprecated
    public static class KebabCaseStrategy extends PropertyNamingStrategyBase
    {
        public KebabCaseStrategy() {
        }
        
        protected KebabCaseStrategy(final boolean logWarning) {
            super(logWarning);
        }
        
        @Override
        public String translate(final String input) {
            return PropertyNamingStrategyBase.translateLowerCaseWithSeparator(input, '-');
        }
    }
    
    @Deprecated
    public static class LowerDotCaseStrategy extends PropertyNamingStrategyBase
    {
        public LowerDotCaseStrategy() {
        }
        
        protected LowerDotCaseStrategy(final boolean logWarning) {
            super(logWarning);
        }
        
        @Override
        public String translate(final String input) {
            return PropertyNamingStrategyBase.translateLowerCaseWithSeparator(input, '.');
        }
    }
}
