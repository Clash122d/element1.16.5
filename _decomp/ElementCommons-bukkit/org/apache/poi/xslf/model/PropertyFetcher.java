// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xslf.model;

import org.apache.poi.xslf.usermodel.XSLFShape;
import org.apache.poi.util.Internal;

@Internal
public abstract class PropertyFetcher<T>
{
    private T _value;
    private boolean isSet;
    
    public PropertyFetcher() {
        this.isSet = false;
    }
    
    public abstract boolean fetch(final XSLFShape p0);
    
    public T getValue() {
        return this._value;
    }
    
    public void setValue(final T val) {
        this._value = val;
        this.isSet = true;
    }
    
    public boolean isSet() {
        return this.isSet;
    }
}
