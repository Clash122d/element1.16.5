// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.OptimisticLockStyle;

public class OptimisticLockStyleMarshalling
{
    public static OptimisticLockStyle fromXml(final String name) {
        return (name == null) ? null : OptimisticLockStyle.valueOf(name.toUpperCase(Locale.ENGLISH));
    }
    
    public static String toXml(final OptimisticLockStyle lockMode) {
        return (lockMode == null) ? null : lockMode.name().toLowerCase(Locale.ENGLISH);
    }
}
