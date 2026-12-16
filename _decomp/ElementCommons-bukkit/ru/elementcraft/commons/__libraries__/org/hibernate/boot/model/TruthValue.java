// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model;

public enum TruthValue
{
    TRUE, 
    FALSE, 
    UNKNOWN;
    
    public boolean toBoolean(final boolean defaultValue) {
        switch (this) {
            case TRUE: {
                return true;
            }
            case FALSE: {
                return false;
            }
            default: {
                return defaultValue;
            }
        }
    }
    
    public static boolean toBoolean(final TruthValue value, final boolean defaultValue) {
        return (value != null) ? value.toBoolean(defaultValue) : defaultValue;
    }
}
