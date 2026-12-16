// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

@FunctionalInterface
public interface DeletedObjectListener extends ObjectListener
{
    void onDeleted(final String p0);
}
