// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ExecuteUpdateResultCheckStyle;

public class ExecuteUpdateResultCheckStyleConverter
{
    public static ExecuteUpdateResultCheckStyle fromXml(final String name) {
        return ExecuteUpdateResultCheckStyle.fromExternalName(name);
    }
    
    public static String toXml(final ExecuteUpdateResultCheckStyle style) {
        return style.externalName();
    }
}
