// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

public class NativeJavaConstructor extends BaseFunction
{
    static final long serialVersionUID = -8149253217482668463L;
    MemberBox ctor;
    
    public NativeJavaConstructor(final MemberBox ctor) {
        this.ctor = ctor;
    }
    
    @Override
    public Object call(final Context cx, final Scriptable scope, final Scriptable thisObj, final Object[] args) {
        return NativeJavaClass.constructSpecific(cx, scope, args, this.ctor);
    }
    
    @Override
    public String getFunctionName() {
        final String sig = JavaMembers.liveConnectSignature(this.ctor.argTypes);
        return "<init>".concat(sig);
    }
    
    @Override
    public String toString() {
        return "[JavaConstructor " + this.ctor.getName() + "]";
    }
}
