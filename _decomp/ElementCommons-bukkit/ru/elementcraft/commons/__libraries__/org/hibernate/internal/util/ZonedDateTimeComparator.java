// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util;

import java.io.Serializable;
import java.time.ZonedDateTime;
import java.util.Comparator;

public class ZonedDateTimeComparator implements Comparator<ZonedDateTime>, Serializable
{
    public static final Comparator<ZonedDateTime> INSTANCE;
    
    @Override
    public int compare(final ZonedDateTime one, final ZonedDateTime another) {
        return one.toInstant().compareTo(another.toInstant());
    }
    
    static {
        INSTANCE = new ZonedDateTimeComparator();
    }
}
