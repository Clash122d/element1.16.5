// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import java.util.Locale;

public enum OnDeleteAction
{
    NO_ACTION, 
    CASCADE, 
    RESTRICT, 
    SET_NULL, 
    SET_DEFAULT;
    
    public String getAlternativeName() {
        return this.toString().toLowerCase(Locale.ROOT).replace('_', '-');
    }
    
    public String toSqlString() {
        return this.toString().toLowerCase(Locale.ROOT).replace('_', ' ');
    }
    
    public static OnDeleteAction fromExternalForm(final Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof OnDeleteAction) {
            return (OnDeleteAction)value;
        }
        final String valueString = value.toString();
        try {
            return valueOf(valueString);
        }
        catch (final IllegalArgumentException ex) {
            for (final OnDeleteAction checkAction : values()) {
                if (checkAction.getAlternativeName().equalsIgnoreCase(valueString)) {
                    return checkAction;
                }
            }
            return null;
        }
    }
}
