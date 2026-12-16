// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.internal;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.OptimisticLockStyle;

public class OptimisticLockStyleConverter
{
    public static OptimisticLockStyle fromXml(final String name) {
        return OptimisticLockStyle.valueOf((name == null) ? null : name.toUpperCase(Locale.ENGLISH));
    }
    
    public static String toXml(final OptimisticLockStyle lockMode) {
        return (lockMode == null) ? null : lockMode.name().toLowerCase(Locale.ENGLISH);
    }
}
