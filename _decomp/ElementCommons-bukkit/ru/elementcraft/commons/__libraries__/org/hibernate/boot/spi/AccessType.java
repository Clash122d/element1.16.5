// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;

public enum AccessType
{
    DEFAULT, 
    PROPERTY, 
    FIELD, 
    RECORD;
    
    public String getType() {
        switch (this) {
            case DEFAULT:
            case PROPERTY: {
                return "property";
            }
            case FIELD: {
                return "field";
            }
            case RECORD: {
                return "record";
            }
            default: {
                throw new AssertionFailure("Unknown AccessType");
            }
        }
    }
    
    public static AccessType getAccessStrategy(final String externalName) {
        if (externalName == null) {
            return AccessType.DEFAULT;
        }
        for (final AccessType value : values()) {
            if (value.getType().equals(externalName)) {
                return value;
            }
        }
        return AccessType.DEFAULT;
    }
    
    public static AccessType getAccessStrategy(final ru.elementcraft.commons.__libraries__.jakarta.persistence.AccessType type) {
        if (type == null) {
            return AccessType.DEFAULT;
        }
        switch (type) {
            case FIELD: {
                return AccessType.FIELD;
            }
            case PROPERTY: {
                return AccessType.PROPERTY;
            }
            default: {
                throw new AssertionFailure("unrecognized AccessType");
            }
        }
    }
}
