// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.cfg;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

@Deprecated(since = "6", forRemoval = true)
public enum MetadataSourceType
{
    HBM("hbm"), 
    CLASS("class");
    
    private final String name;
    
    private MetadataSourceType(final String name) {
        this.name = name;
    }
    
    @Override
    public String toString() {
        return this.name;
    }
    
    public static MetadataSourceType parsePrecedence(final String value) {
        if (MetadataSourceType.HBM.name.equalsIgnoreCase(value)) {
            return MetadataSourceType.HBM;
        }
        if (MetadataSourceType.CLASS.name.equalsIgnoreCase(value)) {
            return MetadataSourceType.CLASS;
        }
        throw new HibernateException("Unknown metadata source type value [" + value);
    }
}
