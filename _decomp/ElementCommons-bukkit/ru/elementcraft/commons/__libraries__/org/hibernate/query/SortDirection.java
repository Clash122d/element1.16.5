// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

import java.util.Locale;

public enum SortDirection
{
    ASCENDING, 
    DESCENDING;
    
    public SortDirection reverse() {
        switch (this) {
            case ASCENDING: {
                return SortDirection.DESCENDING;
            }
            case DESCENDING: {
                return SortDirection.ASCENDING;
            }
            default: {
                return this;
            }
        }
    }
    
    public static SortDirection interpret(final String value) {
        if (value == null) {
            return null;
        }
        final String lowerCase = value.toLowerCase(Locale.ROOT);
        switch (lowerCase) {
            case "asc":
            case "ascending": {
                return SortDirection.ASCENDING;
            }
            case "desc":
            case "descending": {
                return SortDirection.DESCENDING;
            }
            default: {
                throw new IllegalArgumentException("Unknown sort order: " + value);
            }
        }
    }
}
