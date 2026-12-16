// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.NullOrdering;

public enum NullPrecedence
{
    NONE, 
    FIRST, 
    LAST;
    
    public boolean isDefaultOrdering(final SortDirection sortOrder, final NullOrdering nullOrdering) {
        switch (this) {
            case NONE: {
                return true;
            }
            case FIRST: {
                switch (nullOrdering) {
                    case FIRST: {
                        return true;
                    }
                    case LAST: {
                        return false;
                    }
                    case SMALLEST: {
                        return sortOrder == SortDirection.ASCENDING;
                    }
                    case GREATEST: {
                        return sortOrder == SortDirection.DESCENDING;
                    }
                    default: {
                        throw new AssertionFailure("Unrecognized NullOrdering");
                    }
                }
                break;
            }
            case LAST: {
                switch (nullOrdering) {
                    case LAST: {
                        return true;
                    }
                    case FIRST: {
                        return false;
                    }
                    case SMALLEST: {
                        return sortOrder == SortDirection.DESCENDING;
                    }
                    case GREATEST: {
                        return sortOrder == SortDirection.ASCENDING;
                    }
                    default: {
                        throw new AssertionFailure("Unrecognized NullOrdering");
                    }
                }
                break;
            }
            default: {
                throw new AssertionFailure("Unrecognized NullPrecedence");
            }
        }
    }
    
    public static NullPrecedence parse(final String name) {
        for (final NullPrecedence value : values()) {
            if (value.name().equalsIgnoreCase(name)) {
                return value;
            }
        }
        return null;
    }
    
    public static NullPrecedence parse(final String name, final NullPrecedence defaultValue) {
        final NullPrecedence value = parse(name);
        return (value != null) ? value : defaultValue;
    }
}
