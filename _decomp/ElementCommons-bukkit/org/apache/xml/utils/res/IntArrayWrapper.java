// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.utils.res;

public class IntArrayWrapper
{
    private int[] m_int;
    
    public IntArrayWrapper(final int[] arg) {
        this.m_int = arg;
    }
    
    public int getInt(final int index) {
        return this.m_int[index];
    }
    
    public int getLength() {
        return this.m_int.length;
    }
}
