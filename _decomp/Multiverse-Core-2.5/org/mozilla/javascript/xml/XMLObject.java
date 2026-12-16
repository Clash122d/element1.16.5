// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.xml;

import org.mozilla.javascript.NativeWith;
import org.mozilla.javascript.Ref;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.IdScriptableObject;

public abstract class XMLObject extends IdScriptableObject
{
    static final long serialVersionUID = 8455156490438576500L;
    
    public XMLObject() {
    }
    
    public XMLObject(final Scriptable scope, final Scriptable prototype) {
        super(scope, prototype);
    }
    
    public abstract boolean has(final Context p0, final Object p1);
    
    public abstract Object get(final Context p0, final Object p1);
    
    public abstract void put(final Context p0, final Object p1, final Object p2);
    
    public abstract boolean delete(final Context p0, final Object p1);
    
    public abstract Object getFunctionProperty(final Context p0, final String p1);
    
    public abstract Object getFunctionProperty(final Context p0, final int p1);
    
    public abstract Scriptable getExtraMethodSource(final Context p0);
    
    public abstract Ref memberRef(final Context p0, final Object p1, final int p2);
    
    public abstract Ref memberRef(final Context p0, final Object p1, final Object p2, final int p3);
    
    public abstract NativeWith enterWith(final Scriptable p0);
    
    public abstract NativeWith enterDotQuery(final Scriptable p0);
    
    public Object addValues(final Context cx, final boolean thisIsLeft, final Object value) {
        return Scriptable.NOT_FOUND;
    }
    
    @Override
    public String getTypeOf() {
        return this.avoidObjectDetection() ? "undefined" : "xml";
    }
}
