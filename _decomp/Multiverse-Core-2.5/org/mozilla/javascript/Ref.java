// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

import java.io.Serializable;

public abstract class Ref implements Serializable
{
    static final long serialVersionUID = 4044540354730911424L;
    
    public boolean has(final Context cx) {
        return true;
    }
    
    public abstract Object get(final Context p0);
    
    @Deprecated
    public abstract Object set(final Context p0, final Object p1);
    
    public Object set(final Context cx, final Scriptable scope, final Object value) {
        return this.set(cx, value);
    }
    
    public boolean delete(final Context cx) {
        return false;
    }
}
