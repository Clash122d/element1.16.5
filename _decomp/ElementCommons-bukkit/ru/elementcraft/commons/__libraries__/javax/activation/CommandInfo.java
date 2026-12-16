// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.javax.activation;

import java.security.AccessController;
import java.security.PrivilegedAction;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.Externalizable;

public class CommandInfo
{
    private String verb;
    private String className;
    
    public CommandInfo(final String verb, final String className) {
        this.verb = verb;
        this.className = className;
    }
    
    public String getCommandName() {
        return this.verb;
    }
    
    public String getCommandClass() {
        return this.className;
    }
    
    public Object getCommandObject(final DataHandler dh, final ClassLoader loader) throws IOException, ClassNotFoundException {
        Object new_bean = null;
        new_bean = Beans.instantiate(loader, this.className);
        if (new_bean != null) {
            if (new_bean instanceof CommandObject) {
                ((CommandObject)new_bean).setCommandContext(this.verb, dh);
            }
            else if (new_bean instanceof Externalizable && dh != null) {
                final InputStream is = dh.getInputStream();
                if (is != null) {
                    ((Externalizable)new_bean).readExternal(new ObjectInputStream(is));
                }
            }
        }
        return new_bean;
    }
    
    private static final class Beans
    {
        static final Method instantiateMethod;
        
        static Object instantiate(ClassLoader loader, final String cn) throws IOException, ClassNotFoundException {
            if (Beans.instantiateMethod != null) {
                try {
                    return Beans.instantiateMethod.invoke(null, loader, cn);
                }
                catch (final InvocationTargetException e) {
                    final Exception exception = e;
                    return null;
                }
                catch (final IllegalAccessException e2) {
                    final Exception exception = e2;
                    return null;
                }
            }
            final SecurityManager security = System.getSecurityManager();
            if (security != null) {
                String cname = cn.replace('/', '.');
                if (cname.startsWith("[")) {
                    final int b = cname.lastIndexOf(91) + 2;
                    if (b > 1 && b < cname.length()) {
                        cname = cname.substring(b);
                    }
                }
                final int i = cname.lastIndexOf(46);
                if (i != -1) {
                    security.checkPackageAccess(cname.substring(0, i));
                }
            }
            if (loader == null) {
                loader = AccessController.doPrivileged((PrivilegedAction<ClassLoader>)new PrivilegedAction() {
                    @Override
                    public Object run() {
                        ClassLoader cl = null;
                        try {
                            cl = ClassLoader.getSystemClassLoader();
                        }
                        catch (final SecurityException ex) {}
                        return cl;
                    }
                });
            }
            final Class<?> beanClass = Class.forName(cn, true, loader);
            try {
                return beanClass.newInstance();
            }
            catch (final Exception ex) {
                throw new ClassNotFoundException(beanClass + ": " + ex, ex);
            }
            return null;
        }
        
        static {
            Method m;
            try {
                final Class<?> c = Class.forName("java.beans.Beans");
                m = c.getDeclaredMethod("instantiate", ClassLoader.class, String.class);
            }
            catch (final ClassNotFoundException e) {
                m = null;
            }
            catch (final NoSuchMethodException e2) {
                m = null;
            }
            instantiateMethod = m;
        }
    }
}
