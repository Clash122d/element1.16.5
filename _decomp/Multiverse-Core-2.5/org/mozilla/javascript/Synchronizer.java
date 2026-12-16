// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

public class Synchronizer extends Delegator
{
    private Object syncObject;
    
    public Synchronizer(final Scriptable obj) {
        super(obj);
    }
    
    public Synchronizer(final Scriptable obj, final Object syncObject) {
        super(obj);
        this.syncObject = syncObject;
    }
    
    @Override
    public Object call(final Context cx, final Scriptable scope, final Scriptable thisObj, final Object[] args) {
        final Object sync = (this.syncObject != null) ? this.syncObject : thisObj;
        final Object o;
        synchronized (o = ((sync instanceof Wrapper) ? ((Wrapper)sync).unwrap() : sync)) {
            final Object call = ((Function)this.obj).call(cx, scope, thisObj, args);
            monitorexit(o);
            return call;
        }
    }
}
