// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal;

import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.SpecHints;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.HibernateHints;
import java.util.HashSet;
import java.util.Set;

public class HintsCollector
{
    private static final Set<String> HINTS;
    
    public static Set<String> getDefinedHints() {
        return HintsCollector.HINTS;
    }
    
    private static Set<String> buildHintsSet() {
        final HashSet<String> hints = new HashSet<String>();
        applyHints(hints, HibernateHints.class);
        applyHints(hints, SpecHints.class);
        return Collections.unmodifiableSet((Set<? extends String>)hints);
    }
    
    private static void applyHints(final HashSet<String> hints, final Class<?> hintsClass) {
        final Field[] fields = hintsClass.getDeclaredFields();
        for (int i = 0; i < fields.length; ++i) {
            final Field field = fields[i];
            if (field.getName().startsWith("HINT_")) {
                if (field.getType().equals(String.class)) {
                    try {
                        hints.add((String)field.get(hintsClass));
                    }
                    catch (final IllegalAccessException e) {
                        throw new HibernateException("Unable to generate set of all hints - " + hintsClass.getName(), (Throwable)e);
                    }
                }
            }
        }
    }
    
    static {
        HINTS = buildHintsSet();
    }
}
