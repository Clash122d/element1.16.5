// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class StringMatcher extends ElementMatcher.Junction.ForNonNullValues<String>
{
    private final String value;
    private final Mode mode;
    
    public StringMatcher(final String value, final Mode mode) {
        this.value = value;
        this.mode = mode;
    }
    
    @Override
    protected boolean doMatch(final String target) {
        return this.mode.matches(this.value, target);
    }
    
    @Override
    public String toString() {
        return this.mode.getDescription() + '(' + this.value + ')';
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.mode.equals(((StringMatcher)o).mode) && this.value.equals(((StringMatcher)o).value)));
    }
    
    @Override
    public int hashCode() {
        return (super.hashCode() * 31 + this.value.hashCode()) * 31 + this.mode.hashCode();
    }
    
    public enum Mode
    {
        EQUALS_FULLY("equals") {
            @Override
            protected boolean matches(final String expected, final String actual) {
                return actual.equals(expected);
            }
        }, 
        EQUALS_FULLY_IGNORE_CASE("equalsIgnoreCase") {
            @Override
            protected boolean matches(final String expected, final String actual) {
                return actual.equalsIgnoreCase(expected);
            }
        }, 
        STARTS_WITH("startsWith") {
            @Override
            protected boolean matches(final String expected, final String actual) {
                return actual.startsWith(expected);
            }
        }, 
        STARTS_WITH_IGNORE_CASE("startsWithIgnoreCase") {
            @SuppressFBWarnings(value = { "DM_CONVERT_CASE" }, justification = "Both strings are transformed by the default locale.")
            @Override
            protected boolean matches(final String expected, final String actual) {
                return actual.toLowerCase().startsWith(expected.toLowerCase());
            }
        }, 
        ENDS_WITH("endsWith") {
            @Override
            protected boolean matches(final String expected, final String actual) {
                return actual.endsWith(expected);
            }
        }, 
        ENDS_WITH_IGNORE_CASE("endsWithIgnoreCase") {
            @SuppressFBWarnings(value = { "DM_CONVERT_CASE" }, justification = "Both strings are transformed by the default locale.")
            @Override
            protected boolean matches(final String expected, final String actual) {
                return actual.toLowerCase().endsWith(expected.toLowerCase());
            }
        }, 
        CONTAINS("contains") {
            @Override
            protected boolean matches(final String expected, final String actual) {
                return actual.contains(expected);
            }
        }, 
        CONTAINS_IGNORE_CASE("containsIgnoreCase") {
            @SuppressFBWarnings(value = { "DM_CONVERT_CASE" }, justification = "Both strings are transformed by the default locale.")
            @Override
            protected boolean matches(final String expected, final String actual) {
                return actual.toLowerCase().contains(expected.toLowerCase());
            }
        }, 
        MATCHES("matches") {
            @Override
            protected boolean matches(final String expected, final String actual) {
                return actual.matches(expected);
            }
        };
        
        private final String description;
        
        private Mode(final String description) {
            this.description = description;
        }
        
        protected String getDescription() {
            return this.description;
        }
        
        protected abstract boolean matches(final String p0, final String p1);
    }
}
