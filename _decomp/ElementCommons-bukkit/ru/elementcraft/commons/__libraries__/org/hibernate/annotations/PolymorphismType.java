// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import java.util.Locale;

@Deprecated(since = "6.2")
public enum PolymorphismType
{
    IMPLICIT, 
    EXPLICIT;
    
    public static PolymorphismType fromExternalValue(final Object externalValue) {
        if (externalValue != null) {
            if (externalValue instanceof PolymorphismType) {
                return (PolymorphismType)externalValue;
            }
            final String externalValueStr = externalValue.toString();
            for (final PolymorphismType checkType : values()) {
                if (checkType.name().equalsIgnoreCase(externalValueStr)) {
                    return checkType;
                }
            }
        }
        return null;
    }
    
    public String getExternalForm() {
        return this.name().toLowerCase(Locale.ROOT);
    }
}
