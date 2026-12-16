// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall;

import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OnDeleteAction;

public class OnDeleteActionMarshalling
{
    public static OnDeleteAction fromXml(final String name) {
        return (name == null) ? null : OnDeleteAction.fromExternalForm(name);
    }
    
    public static String toXml(final OnDeleteAction accessType) {
        return (accessType == null) ? null : accessType.getAlternativeName();
    }
}
