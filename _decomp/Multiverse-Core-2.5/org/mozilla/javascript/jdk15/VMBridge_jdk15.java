// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.jdk15;

import org.mozilla.javascript.Wrapper;
import java.util.Iterator;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Context;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import org.mozilla.javascript.jdk13.VMBridge_jdk13;

public class VMBridge_jdk15 extends VMBridge_jdk13
{
    public VMBridge_jdk15() throws SecurityException, InstantiationException {
        try {
            Method.class.getMethod("isVarArgs", (Class<?>[])null);
        }
        catch (final NoSuchMethodException e) {
            throw new InstantiationException(e.getMessage());
        }
    }
    
    public boolean isVarArgs(final Member member) {
        if (member instanceof Method) {
            return ((Method)member).isVarArgs();
        }
        return member instanceof Constructor && ((Constructor)member).isVarArgs();
    }
    
    @Override
    public Iterator<?> getJavaIterator(final Context cx, final Scriptable scope, final Object obj) {
        if (obj instanceof Wrapper) {
            final Object unwrapped = ((Wrapper)obj).unwrap();
            Iterator<?> iterator = null;
            if (unwrapped instanceof Iterator) {
                iterator = (Iterator)unwrapped;
            }
            if (unwrapped instanceof Iterable) {
                iterator = ((Iterable)unwrapped).iterator();
            }
            return iterator;
        }
        return null;
    }
}
