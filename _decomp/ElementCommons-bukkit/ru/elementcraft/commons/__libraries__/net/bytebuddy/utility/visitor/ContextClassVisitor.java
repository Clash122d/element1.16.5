// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.visitor;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.LoadedTypeInitializer;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.OpenedClassReader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ClassVisitor;

public abstract class ContextClassVisitor extends ClassVisitor
{
    private boolean active;
    
    protected ContextClassVisitor(final ClassVisitor classVisitor) {
        super(OpenedClassReader.ASM_API, classVisitor);
    }
    
    public ContextClassVisitor active() {
        this.active = true;
        return this;
    }
    
    public abstract List<DynamicType> getAuxiliaryTypes();
    
    public abstract LoadedTypeInitializer getLoadedTypeInitializer();
    
    @Override
    public void visitEnd() {
        super.visitEnd();
        if (!this.active && (!this.getAuxiliaryTypes().isEmpty() || this.getLoadedTypeInitializer().isAlive())) {
            throw new IllegalStateException(this + " is not defined 'active' but defines auxiliary types or an alive type initializer");
        }
    }
}
