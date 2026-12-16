// 
// Decompiled by Procyon v0.6.0
// 

package org.khelekore.prtree;

abstract class NodeBase<N, T> implements Node<T>
{
    private MBR mbr;
    private Object[] data;
    
    public NodeBase(final Object[] data) {
        this.data = data;
    }
    
    @Override
    public int size() {
        return this.data.length;
    }
    
    public N get(final int i) {
        return (N)this.data[i];
    }
    
    @Override
    public MBR getMBR(final MBRConverter<T> converter) {
        if (this.mbr == null) {
            this.mbr = this.computeMBR(converter);
        }
        return this.mbr;
    }
    
    public abstract MBR computeMBR(final MBRConverter<T> p0);
    
    public MBR getUnion(final MBR m1, final MBR m2) {
        if (m1 == null) {
            return m2;
        }
        return m1.union(m2);
    }
}
