// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.tuple;

import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public final class DynamicTuple implements Tuple
{
    private final Object[] internalArray;
    
    private DynamicTuple(final Object[] internalArray) {
        this.internalArray = internalArray;
    }
    
    public static DynamicTuple of(final Object... elements) {
        return new DynamicTuple(elements);
    }
    
    @Override
    public int size() {
        return this.internalArray.length;
    }
    
    @Override
    public Object[] toArray() {
        final Object[] newArray = new Object[this.internalArray.length];
        System.arraycopy(this.internalArray, 0, newArray, 0, this.internalArray.length);
        return newArray;
    }
}
