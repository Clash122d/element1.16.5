// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

@Deprecated(forRemoval = true)
public class InstantAsTimestampJdbcType extends TimestampUtcAsJdbcTimestampJdbcType
{
    public static final InstantAsTimestampJdbcType INSTANCE;
    
    static {
        INSTANCE = new InstantAsTimestampJdbcType();
    }
}
