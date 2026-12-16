// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.transform;

import java.util.function.Function;

public enum UnsupportedFeatureHandling
{
    ERROR, 
    WARN, 
    IGNORE, 
    PICK;
    
    public static UnsupportedFeatureHandling fromSetting(final Object value) {
        return fromSetting(value, v -> null);
    }
    
    public static UnsupportedFeatureHandling fromSetting(final Object value, final UnsupportedFeatureHandling defaultValue) {
        return fromSetting(value, v -> defaultValue);
    }
    
    public static UnsupportedFeatureHandling fromSetting(final Object value, final Function<Object, UnsupportedFeatureHandling> defaultValueSupplier) {
        if (value != null) {
            if (value instanceof UnsupportedFeatureHandling) {
                return (UnsupportedFeatureHandling)value;
            }
            if (UnsupportedFeatureHandling.ERROR.name().equalsIgnoreCase(value.toString())) {
                return UnsupportedFeatureHandling.ERROR;
            }
            if (UnsupportedFeatureHandling.IGNORE.name().equalsIgnoreCase(value.toString())) {
                return UnsupportedFeatureHandling.IGNORE;
            }
            if (UnsupportedFeatureHandling.PICK.name().equalsIgnoreCase(value.toString())) {
                return UnsupportedFeatureHandling.PICK;
            }
        }
        return defaultValueSupplier.apply(value);
    }
}
