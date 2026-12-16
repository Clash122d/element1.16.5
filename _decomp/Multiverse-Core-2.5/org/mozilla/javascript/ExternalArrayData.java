// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

public interface ExternalArrayData
{
    Object getArrayElement(final int p0);
    
    void setArrayElement(final int p0, final Object p1);
    
    int getArrayLength();
}
