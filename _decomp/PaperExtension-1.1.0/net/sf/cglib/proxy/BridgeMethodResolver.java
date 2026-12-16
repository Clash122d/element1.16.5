// 
// Decompiled by Procyon v0.6.0
// 

package net.sf.cglib.proxy;

import org.objectweb.asm.MethodVisitor;
import net.sf.cglib.core.Constants;
import net.sf.cglib.core.Signature;
import java.io.InputStream;
import java.util.Iterator;
import java.io.IOException;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassReader;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;

class BridgeMethodResolver
{
    private final Map declToBridge;
    private final ClassLoader classLoader;
    
    public BridgeMethodResolver(final Map declToBridge, final ClassLoader classLoader) {
        this.declToBridge = declToBridge;
        this.classLoader = classLoader;
    }
    
    public Map resolveAll() {
        final Map resolved = new HashMap();
        for (final Map.Entry entry : this.declToBridge.entrySet()) {
            final Class owner = entry.getKey();
            final Set bridges = entry.getValue();
            try {
                final InputStream is = this.classLoader.getResourceAsStream(owner.getName().replace('.', '/') + ".class");
                if (is == null) {
                    return resolved;
                }
                try {
                    new ClassReader(is).accept((ClassVisitor)new BridgedFinder(bridges, resolved), 6);
                }
                finally {
                    is.close();
                }
            }
            catch (final IOException ex) {}
        }
        return resolved;
    }
    
    private static class BridgedFinder extends ClassVisitor
    {
        private Map resolved;
        private Set eligibleMethods;
        private Signature currentMethod;
        
        BridgedFinder(final Set eligibleMethods, final Map resolved) {
            super(Constants.ASM_API);
            this.currentMethod = null;
            this.resolved = resolved;
            this.eligibleMethods = eligibleMethods;
        }
        
        public void visit(final int version, final int access, final String name, final String signature, final String superName, final String[] interfaces) {
        }
        
        public MethodVisitor visitMethod(final int access, final String name, final String desc, final String signature, final String[] exceptions) {
            final Signature sig = new Signature(name, desc);
            if (this.eligibleMethods.remove(sig)) {
                this.currentMethod = sig;
                return new MethodVisitor(Constants.ASM_API) {
                    public void visitMethodInsn(final int opcode, final String owner, final String name, final String desc, final boolean itf) {
                        if ((opcode == 183 || (itf && opcode == 185)) && BridgedFinder.this.currentMethod != null) {
                            final Signature target = new Signature(name, desc);
                            if (!target.equals(BridgedFinder.this.currentMethod)) {
                                BridgedFinder.this.resolved.put(BridgedFinder.this.currentMethod, target);
                            }
                            BridgedFinder.this.currentMethod = null;
                        }
                    }
                };
            }
            return null;
        }
    }
}
