// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;

public class FlushModeMarshalling
{
    public static FlushMode fromXml(final String name) {
        if (name == null) {
            return null;
        }
        if ("never".equalsIgnoreCase(name)) {
            return FlushMode.MANUAL;
        }
        if ("auto".equalsIgnoreCase(name)) {
            return FlushMode.AUTO;
        }
        if ("always".equalsIgnoreCase(name)) {
            return FlushMode.ALWAYS;
        }
        throw new HibernateException("Unrecognized flush mode : " + name);
    }
    
    public static String toXml(final FlushMode mode) {
        if (mode == null) {
            return null;
        }
        if (mode == FlushMode.MANUAL) {
            return "never";
        }
        return mode.name().toLowerCase(Locale.ENGLISH);
    }
}
