// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.impl.client;

class SystemClock implements Clock
{
    @Override
    public long getCurrentTime() {
        return System.currentTimeMillis();
    }
}
