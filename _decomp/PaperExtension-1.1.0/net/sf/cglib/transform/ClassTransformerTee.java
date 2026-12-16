// 
// Decompiled by Procyon v0.6.0
// 

package net.sf.cglib.transform;

import net.sf.cglib.core.Constants;
import org.objectweb.asm.ClassVisitor;

public class ClassTransformerTee extends ClassTransformer
{
    private ClassVisitor branch;
    
    public ClassTransformerTee(final ClassVisitor branch) {
        super(Constants.ASM_API);
        this.branch = branch;
    }
    
    @Override
    public void setTarget(final ClassVisitor target) {
        this.cv = new ClassVisitorTee(this.branch, target);
    }
}
