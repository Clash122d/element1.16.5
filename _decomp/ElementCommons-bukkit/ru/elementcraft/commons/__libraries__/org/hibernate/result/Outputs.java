// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.result;

public interface Outputs
{
    Output getCurrent();
    
    boolean goToNext();
    
    void release();
}
