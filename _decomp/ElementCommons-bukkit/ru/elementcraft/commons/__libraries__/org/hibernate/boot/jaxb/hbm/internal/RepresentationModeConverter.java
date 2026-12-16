// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RepresentationMode;

public class RepresentationModeConverter
{
    public static RepresentationMode fromXml(final String name) {
        return RepresentationMode.fromExternalName(name);
    }
    
    public static String toXml(final RepresentationMode entityMode) {
        return (null == entityMode) ? null : entityMode.getExternalName();
    }
}
