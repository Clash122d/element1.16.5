// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec;

import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ScriptSourceInput;

public interface GenerationTarget
{
    void prepare();
    
    default void beforeScript(final ScriptSourceInput scriptSource) {
    }
    
    void accept(final String p0);
    
    void release();
}
