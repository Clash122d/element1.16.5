// 
// Decompiled by Procyon v0.6.0
// 

package net.sf.cglib.core;

import org.objectweb.asm.MethodVisitor;
import java.lang.reflect.Member;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Map;
import java.io.IOException;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassReader;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class DuplicatesPredicate implements Predicate
{
    private final Set unique;
    private final Set rejected;
    
    public DuplicatesPredicate() {
        this.unique = new HashSet();
        this.rejected = Collections.emptySet();
    }
    
    public DuplicatesPredicate(final List allMethods) {
        this.rejected = new HashSet();
        this.unique = new HashSet();
        final Map scanned = new HashMap();
        final Map suspects = new HashMap();
        for (final Object o : allMethods) {
            final Method method = (Method)o;
            final Object sig = MethodWrapper.create(method);
            final Method existing = scanned.get(sig);
            if (existing == null) {
                scanned.put(sig, method);
            }
            else {
                if (suspects.containsKey(sig) || !existing.isBridge() || method.isBridge()) {
                    continue;
                }
                suspects.put(sig, existing);
            }
        }
        if (!suspects.isEmpty()) {
            final Set classes = new HashSet();
            final UnnecessaryBridgeFinder finder = new UnnecessaryBridgeFinder(this.rejected);
            for (final Object o2 : suspects.values()) {
                final Method m = (Method)o2;
                classes.add(m.getDeclaringClass());
                finder.addSuspectMethod(m);
            }
            for (final Object o2 : classes) {
                final Class c = (Class)o2;
                try {
                    final ClassLoader cl = getClassLoader(c);
                    if (cl == null) {
                        continue;
                    }
                    final InputStream is = cl.getResourceAsStream(c.getName().replace('.', '/') + ".class");
                    if (is == null) {
                        continue;
                    }
                    try {
                        new ClassReader(is).accept((ClassVisitor)finder, 6);
                    }
                    finally {
                        is.close();
                    }
                }
                catch (final IOException ex) {}
            }
        }
    }
    
    public boolean evaluate(final Object arg) {
        return !this.rejected.contains(arg) && this.unique.add(MethodWrapper.create((Method)arg));
    }
    
    private static ClassLoader getClassLoader(final Class c) {
        ClassLoader cl = c.getClassLoader();
        if (cl == null) {
            cl = DuplicatesPredicate.class.getClassLoader();
        }
        if (cl == null) {
            cl = Thread.currentThread().getContextClassLoader();
        }
        return cl;
    }
    
    private static class UnnecessaryBridgeFinder extends ClassVisitor
    {
        private final Set rejected;
        private Signature currentMethodSig;
        private Map methods;
        
        UnnecessaryBridgeFinder(final Set rejected) {
            super(Constants.ASM_API);
            this.currentMethodSig = null;
            this.methods = new HashMap();
            this.rejected = rejected;
        }
        
        void addSuspectMethod(final Method m) {
            this.methods.put(ReflectUtils.getSignature(m), m);
        }
        
        public void visit(final int version, final int access, final String name, final String signature, final String superName, final String[] interfaces) {
        }
        
        public MethodVisitor visitMethod(final int access, final String name, final String desc, final String signature, final String[] exceptions) {
            final Signature sig = new Signature(name, desc);
            final Method currentMethod = this.methods.remove(sig);
            if (currentMethod != null) {
                this.currentMethodSig = sig;
                return new MethodVisitor(Constants.ASM_API) {
                    public void visitMethodInsn(final int opcode, final String owner, final String name, final String desc, final boolean itf) {
                        if (opcode == 183 && UnnecessaryBridgeFinder.this.currentMethodSig != null) {
                            final Signature target = new Signature(name, desc);
                            if (target.equals(UnnecessaryBridgeFinder.this.currentMethodSig)) {
                                UnnecessaryBridgeFinder.this.rejected.add(currentMethod);
                            }
                            UnnecessaryBridgeFinder.this.currentMethodSig = null;
                        }
                    }
                };
            }
            return null;
        }
    }
}
