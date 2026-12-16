// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

public class RhinoSecurityManager extends SecurityManager
{
    protected Class<?> getCurrentScriptClass() {
        final Class[] context = this.getClassContext();
        Class[] array;
        for (int length = (array = context).length, i = 0; i < length; ++i) {
            final Class<?> c = array[i];
            if ((c != InterpretedFunction.class && NativeFunction.class.isAssignableFrom(c)) || PolicySecurityController.SecureCaller.class.isAssignableFrom(c)) {
                return c;
            }
        }
        return null;
    }
}
