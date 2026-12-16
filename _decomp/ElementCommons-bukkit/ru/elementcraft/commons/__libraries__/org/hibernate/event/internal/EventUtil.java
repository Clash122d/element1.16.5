// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

public class EventUtil
{
    public static String getLoggableName(final String entityName, final Object entity) {
        return (entityName == null) ? entity.getClass().getName() : entityName;
    }
}
