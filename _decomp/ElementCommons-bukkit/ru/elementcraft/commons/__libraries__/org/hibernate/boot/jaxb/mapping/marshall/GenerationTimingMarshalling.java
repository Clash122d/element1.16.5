// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.GenerationTiming;

public class GenerationTimingMarshalling
{
    public static GenerationTiming fromXml(final String name) {
        return (name == null) ? null : GenerationTiming.parseFromName(name);
    }
    
    public static String toXml(final GenerationTiming generationTiming) {
        return (null == generationTiming) ? null : generationTiming.name().toLowerCase(Locale.ENGLISH);
    }
}
