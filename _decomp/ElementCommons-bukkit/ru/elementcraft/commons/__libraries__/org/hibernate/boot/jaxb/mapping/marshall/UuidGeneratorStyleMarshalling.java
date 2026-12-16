// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.UuidGenerator;

public class UuidGeneratorStyleMarshalling
{
    public static UuidGenerator.Style fromXml(final String name) {
        return (name == null) ? null : UuidGenerator.Style.valueOf(name.toUpperCase(Locale.ROOT));
    }
    
    public static String toXml(final UuidGenerator.Style style) {
        return (style == null) ? null : style.name().toLowerCase(Locale.ROOT);
    }
}
