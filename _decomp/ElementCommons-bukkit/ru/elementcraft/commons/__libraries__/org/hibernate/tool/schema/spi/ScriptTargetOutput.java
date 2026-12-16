// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi;

public interface ScriptTargetOutput
{
    void prepare();
    
    void accept(final String p0);
    
    void release();
}
