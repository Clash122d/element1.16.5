// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;

public class LockModeConverter
{
    public static LockMode fromXml(final String name) {
        return LockMode.fromExternalForm(name);
    }
    
    public static String toXml(final LockMode lockMode) {
        return lockMode.toExternalForm();
    }
}
