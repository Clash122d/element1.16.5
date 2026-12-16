// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.listener;

import ru.elementcraft.commons.__libraries__.org.redisson.api.ObjectListener;

@FunctionalInterface
public interface StreamTrimListener extends ObjectListener
{
    void onTrim(final String p0);
}
