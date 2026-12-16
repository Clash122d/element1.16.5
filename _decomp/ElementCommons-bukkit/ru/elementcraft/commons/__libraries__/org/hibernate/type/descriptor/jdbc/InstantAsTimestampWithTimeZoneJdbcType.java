// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

@Deprecated(forRemoval = true)
public class InstantAsTimestampWithTimeZoneJdbcType extends TimestampUtcAsOffsetDateTimeJdbcType
{
    public static final InstantAsTimestampWithTimeZoneJdbcType INSTANCE;
    
    static {
        INSTANCE = new InstantAsTimestampWithTimeZoneJdbcType();
    }
}
