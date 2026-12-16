// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.message;

interface TraceWriter
{
    void setName(final String p0);
    
    void write(final int p0, final String p1, final String p2, final Throwable p3);
    
    void write(final int p0, final int p1, final String p2, final Throwable p3);
    
    boolean isEnabled(final int p0);
}
