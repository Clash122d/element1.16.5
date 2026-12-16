// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ResultCheckStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;

@Deprecated(since = "6.5", forRemoval = true)
public enum ExecuteUpdateResultCheckStyle
{
    NONE, 
    COUNT, 
    PARAM;
    
    public String externalName() {
        switch (this) {
            case NONE: {
                return "none";
            }
            case COUNT: {
                return "rowcount";
            }
            case PARAM: {
                return "param";
            }
            default: {
                throw new AssertionFailure("Unrecognized ExecuteUpdateResultCheckStyle");
            }
        }
    }
    
    public static ExecuteUpdateResultCheckStyle fromResultCheckStyle(final ResultCheckStyle style) {
        switch (style) {
            case NONE: {
                return ExecuteUpdateResultCheckStyle.NONE;
            }
            case COUNT: {
                return ExecuteUpdateResultCheckStyle.COUNT;
            }
            case PARAM: {
                return ExecuteUpdateResultCheckStyle.PARAM;
            }
            default: {
                return null;
            }
        }
    }
    
    public static ExecuteUpdateResultCheckStyle fromExternalName(final String name) {
        for (final ExecuteUpdateResultCheckStyle style : values()) {
            if (style.externalName().equalsIgnoreCase(name)) {
                return style;
            }
        }
        return null;
    }
    
    public static ExecuteUpdateResultCheckStyle determineDefault(final String customSql, final boolean callable) {
        return (customSql != null && callable) ? ExecuteUpdateResultCheckStyle.PARAM : ExecuteUpdateResultCheckStyle.COUNT;
    }
    
    public static Supplier<? extends Expectation> expectationConstructor(final ExecuteUpdateResultCheckStyle style) {
        return (style == null) ? null : style.expectationConstructor();
    }
    
    public Supplier<? extends Expectation> expectationConstructor() {
        switch (this) {
            case NONE: {
                return Expectation.None::new;
            }
            case COUNT: {
                return Expectation.RowCount::new;
            }
            case PARAM: {
                return Expectation.OutParameter::new;
            }
            default: {
                throw new AssertionFailure("Unrecognized ExecuteUpdateResultCheckStyle");
            }
        }
    }
    
    public Class<? extends Expectation> expectationClass() {
        switch (this) {
            case NONE: {
                return Expectation.None.class;
            }
            case COUNT: {
                return Expectation.RowCount.class;
            }
            case PARAM: {
                return Expectation.OutParameter.class;
            }
            default: {
                throw new AssertionFailure("Unrecognized ExecuteUpdateResultCheckStyle");
            }
        }
    }
}
