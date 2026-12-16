// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.profile;

import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.FetchMode;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import org.checkerframework.dataflow.qual.SideEffectFree;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;

public class Fetch
{
    private final Association association;
    private final FetchStyle method;
    private final FetchTiming timing;
    
    @Deprecated(forRemoval = true)
    public Fetch(final Association association, final Style style) {
        this.association = association;
        this.method = style.toFetchStyle();
        this.timing = FetchTiming.IMMEDIATE;
    }
    
    public Fetch(final Association association, final FetchStyle method, final FetchTiming timing) {
        this.association = association;
        this.method = method;
        this.timing = timing;
    }
    
    public Association getAssociation() {
        return this.association;
    }
    
    @Deprecated(forRemoval = true)
    public Style getStyle() {
        return Style.fromFetchStyle(this.method);
    }
    
    public FetchStyle getMethod() {
        return this.method;
    }
    
    public FetchTiming getTiming() {
        return this.timing;
    }
    
    @SideEffectFree
    @Override
    public String toString() {
        return "Fetch[" + this.method + "{" + this.association.getRole() + "}]";
    }
    
    @Deprecated(forRemoval = true)
    public enum Style
    {
        JOIN, 
        SELECT, 
        SUBSELECT;
        
        public FetchStyle toFetchStyle() {
            switch (this) {
                case SELECT: {
                    return FetchStyle.SELECT;
                }
                case SUBSELECT: {
                    return FetchStyle.SUBSELECT;
                }
                case JOIN: {
                    return FetchStyle.JOIN;
                }
                default: {
                    throw new AssertionFailure("Unknown Fetch.Style");
                }
            }
        }
        
        static Style fromFetchStyle(final FetchStyle fetchStyle) {
            switch (fetchStyle) {
                case SELECT: {
                    return Style.SELECT;
                }
                case SUBSELECT: {
                    return Style.SUBSELECT;
                }
                case JOIN: {
                    return Style.JOIN;
                }
                default: {
                    throw new IllegalArgumentException("Unhandled FetchStyle");
                }
            }
        }
        
        @SideEffectFree
        @Override
        public String toString() {
            return this.name().toLowerCase(Locale.ROOT);
        }
        
        public static Style parse(final String name) {
            for (final Style style : values()) {
                if (style.name().equalsIgnoreCase(name)) {
                    return style;
                }
            }
            return Style.JOIN;
        }
        
        public static Style forMethod(final FetchMode fetchMode) {
            switch (fetchMode) {
                case JOIN: {
                    return Style.JOIN;
                }
                case SELECT: {
                    return Style.SELECT;
                }
                case SUBSELECT: {
                    return Style.SUBSELECT;
                }
                default: {
                    throw new IllegalArgumentException("Unknown FetchMode");
                }
            }
        }
    }
}
