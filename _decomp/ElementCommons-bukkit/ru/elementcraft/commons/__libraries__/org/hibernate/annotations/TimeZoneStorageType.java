// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public enum TimeZoneStorageType
{
    NATIVE, 
    NORMALIZE, 
    NORMALIZE_UTC, 
    COLUMN, 
    AUTO, 
    DEFAULT;
}
