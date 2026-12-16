// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.kyori.option.value;

import java.util.regex.Matcher;
import com.earth2me.essentials.libs.kyori.option.Option;
import java.util.Locale;
import java.util.regex.Pattern;

final class ValueSources
{
    static final ValueSource ENVIRONMENT;
    static final ValueSource SYSTEM_PROPERTIES;
    
    private ValueSources() {
    }
    
    static {
        ENVIRONMENT = new EnvironmentVariable("");
        SYSTEM_PROPERTIES = new SystemProperty("");
    }
    
    static final class EnvironmentVariable implements ValueSource
    {
        private static final Pattern ENVIRONMENT_SUBST_PATTERN;
        private static final String ENVIRONMENT_VAR_SEPARATOR = "_";
        private final String prefix;
        
        EnvironmentVariable(final String prefix) {
            this.prefix = (prefix.isEmpty() ? "" : (prefix.toUpperCase(Locale.ROOT) + "_"));
        }
        
        @Override
        public <T> T value(final Option<T> option) {
            final StringBuffer buf = new StringBuffer(option.id().length() + this.prefix.length());
            buf.append(this.prefix);
            final Matcher match = EnvironmentVariable.ENVIRONMENT_SUBST_PATTERN.matcher(option.id());
            while (match.find()) {
                match.appendReplacement(buf, "_");
            }
            match.appendTail(buf);
            final String value = System.getenv(buf.toString().toUpperCase(Locale.ROOT));
            if (value == null) {
                return null;
            }
            return option.valueType().parse(value);
        }
        
        static {
            ENVIRONMENT_SUBST_PATTERN = Pattern.compile("[:\\-/]");
        }
    }
    
    static final class SystemProperty implements ValueSource
    {
        private static final Pattern SYSTEM_PROP_SUBST_PATTERN;
        private static final String SYSTEM_PROPERTY_SEPARATOR = ".";
        private final String prefix;
        
        SystemProperty(final String prefix) {
            this.prefix = (prefix.isEmpty() ? "" : (prefix + "."));
        }
        
        @Override
        public <T> T value(final Option<T> option) {
            final StringBuffer buf = new StringBuffer(option.id().length() + this.prefix.length());
            buf.append(this.prefix);
            final Matcher match = SystemProperty.SYSTEM_PROP_SUBST_PATTERN.matcher(option.id());
            while (match.find()) {
                match.appendReplacement(buf, ".");
            }
            match.appendTail(buf);
            final String value = System.getProperty(buf.toString());
            if (value == null) {
                return null;
            }
            return option.valueType().parse(value);
        }
        
        static {
            SYSTEM_PROP_SUBST_PATTERN = Pattern.compile("[:/]");
        }
    }
}
