// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.arrays;

import java.util.NoSuchElementException;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.JSType;
import com.extendedclip.deluxemenus.libs.nashorn.api.scripting.JSObject;

class JSObjectIterator extends ArrayLikeIterator<Object>
{
    protected final JSObject obj;
    private final long length;
    
    JSObjectIterator(final JSObject obj, final boolean includeUndefined) {
        super(includeUndefined);
        this.obj = obj;
        this.length = JSType.toUint32(obj.hasMember("length") ? obj.getMember("length") : Integer.valueOf(0));
        this.index = 0L;
    }
    
    protected boolean indexInArray() {
        return this.index < this.length;
    }
    
    @Override
    public long getLength() {
        return this.length;
    }
    
    @Override
    public boolean hasNext() {
        if (this.length == 0L) {
            return false;
        }
        while (this.indexInArray() && !this.obj.hasSlot((int)this.index) && !this.includeUndefined) {
            this.bumpIndex();
        }
        return this.indexInArray();
    }
    
    @Override
    public Object next() {
        if (this.indexInArray()) {
            return this.obj.getSlot((int)this.bumpIndex());
        }
        throw new NoSuchElementException();
    }
}
