// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;

public enum RepresentationMode
{
    POJO, 
    MAP;
    
    public String getExternalName() {
        switch (this) {
            case POJO: {
                return "pojo";
            }
            case MAP: {
                return "dynamic-map";
            }
            default: {
                throw new AssertionFailure("Unknown RepresentationMode");
            }
        }
    }
    
    public static RepresentationMode fromExternalName(final String externalName) {
        if (externalName == null) {
            return RepresentationMode.POJO;
        }
        final String lowerCase = externalName.toLowerCase(Locale.ROOT);
        switch (lowerCase) {
            case "pojo": {
                return RepresentationMode.POJO;
            }
            case "dynamic-map":
            case "map": {
                return RepresentationMode.MAP;
            }
            default: {
                throw new IllegalArgumentException("Unknown RepresentationMode");
            }
        }
    }
}
