// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.serialize;

import org.mozilla.javascript.Undefined;
import org.mozilla.javascript.UniqueTag;
import java.io.ObjectStreamClass;
import java.io.IOException;
import org.mozilla.javascript.Context;
import java.io.InputStream;
import org.mozilla.javascript.Scriptable;
import java.io.ObjectInputStream;

public class ScriptableInputStream extends ObjectInputStream
{
    private Scriptable scope;
    private ClassLoader classLoader;
    
    public ScriptableInputStream(final InputStream in, final Scriptable scope) throws IOException {
        super(in);
        this.scope = scope;
        this.enableResolveObject(true);
        final Context cx = Context.getCurrentContext();
        if (cx != null) {
            this.classLoader = cx.getApplicationClassLoader();
        }
    }
    
    @Override
    protected Class<?> resolveClass(final ObjectStreamClass desc) throws IOException, ClassNotFoundException {
        final String name = desc.getName();
        if (this.classLoader != null) {
            try {
                return this.classLoader.loadClass(name);
            }
            catch (final ClassNotFoundException ex) {}
        }
        return super.resolveClass(desc);
    }
    
    @Override
    protected Object resolveObject(Object obj) throws IOException {
        if (obj instanceof ScriptableOutputStream.PendingLookup) {
            final String name = ((ScriptableOutputStream.PendingLookup)obj).getName();
            obj = ScriptableOutputStream.lookupQualifiedName(this.scope, name);
            if (obj == Scriptable.NOT_FOUND) {
                throw new IOException("Object " + name + " not found upon " + "deserialization.");
            }
        }
        else if (obj instanceof UniqueTag) {
            obj = ((UniqueTag)obj).readResolve();
        }
        else if (obj instanceof Undefined) {
            obj = ((Undefined)obj).readResolve();
        }
        return obj;
    }
}
