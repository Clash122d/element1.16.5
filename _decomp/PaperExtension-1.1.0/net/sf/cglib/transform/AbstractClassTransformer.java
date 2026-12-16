// 
// Decompiled by Procyon v0.6.0
// 

package net.sf.cglib.transform;

import org.objectweb.asm.ClassVisitor;
import net.sf.cglib.core.Constants;

public abstract class AbstractClassTransformer extends ClassTransformer
{
    protected AbstractClassTransformer() {
        super(Constants.ASM_API);
    }
    
    @Override
    public void setTarget(final ClassVisitor target) {
        this.cv = target;
    }
}
