// 
// Decompiled by Procyon v0.6.0
// 

package net.sf.cglib.transform;

import net.sf.cglib.core.Constants;
import org.objectweb.asm.ClassVisitor;

public abstract class ClassTransformer extends ClassVisitor
{
    public ClassTransformer() {
        super(Constants.ASM_API);
    }
    
    public ClassTransformer(final int opcode) {
        super(opcode);
    }
    
    public abstract void setTarget(final ClassVisitor p0);
}
