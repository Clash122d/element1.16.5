// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ExecuteUpdateResultCheckStyle;

public class ResultCheckStyleMarshalling
{
    public static ExecuteUpdateResultCheckStyle fromXml(final String name) {
        return (name == null) ? null : ExecuteUpdateResultCheckStyle.fromExternalName(name);
    }
    
    public static String toXml(final ExecuteUpdateResultCheckStyle style) {
        return (style == null) ? null : style.externalName();
    }
}
