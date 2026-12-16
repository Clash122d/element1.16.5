// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.bytebuddy;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.NamedElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.EnhancementException;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.OpenedClassReader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.asm.AsmVisitorWrapper;

final class FieldAccessEnhancer implements AsmVisitorWrapper.ForDeclaredMethods.MethodVisitorWrapper
{
    private static final CoreMessageLogger log;
    private final TypeDescription managedCtClass;
    private final ByteBuddyEnhancementContext enhancementContext;
    private final TypePool classPool;
    
    FieldAccessEnhancer(final TypeDescription managedCtClass, final ByteBuddyEnhancementContext enhancementContext, final TypePool classPool) {
        this.managedCtClass = managedCtClass;
        this.enhancementContext = enhancementContext;
        this.classPool = classPool;
    }
    
    @Override
    public MethodVisitor wrap(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final TypePool typePool, final int writerFlags, final int readerFlags) {
        return new MethodVisitor(OpenedClassReader.ASM_API, methodVisitor) {
            @Override
            public void visitFieldInsn(final int opcode, final String owner, final String name, final String desc) {
                if (opcode != 180 && opcode != 181) {
                    super.visitFieldInsn(opcode, owner, name, desc);
                    return;
                }
                final TypeDescription declaredOwnerType = FieldAccessEnhancer.this.findDeclaredType(owner);
                final EnhancerImpl.AnnotatedFieldDescription field = FieldAccessEnhancer.this.findField(declaredOwnerType, name, desc);
                FieldAccessEnhancer.this.enhancementContext.discoverCompositeTypes(declaredOwnerType, typePool);
                if ((FieldAccessEnhancer.this.enhancementContext.isEntityClass(declaredOwnerType.asErasure()) || FieldAccessEnhancer.this.enhancementContext.isCompositeClass(declaredOwnerType.asErasure())) && !field.getType().asErasure().equals(FieldAccessEnhancer.this.managedCtClass) && FieldAccessEnhancer.this.enhancementContext.isPersistentField(field) && !field.hasAnnotation(Id.class) && !field.getName().equals("this$0")) {
                    FieldAccessEnhancer.log.debugf("Extended enhancement: Transforming access to field [%s#%s] from method [%s#%s()]", declaredOwnerType.getName(), field.getName(), instrumentedType.getName(), instrumentedMethod.getName());
                    switch (opcode) {
                        case 180: {
                            methodVisitor.visitMethodInsn(182, owner, "$$_hibernate_read_" + name, Type.getMethodDescriptor(Type.getType(desc), new Type[0]), false);
                            return;
                        }
                        case 181: {
                            if (field.getFieldDescription().isFinal()) {
                                break;
                            }
                            methodVisitor.visitMethodInsn(182, owner, "$$_hibernate_write_" + name, Type.getMethodDescriptor(Type.getType(Void.TYPE), Type.getType(desc)), false);
                            return;
                        }
                        default: {
                            throw new EnhancementException("Unexpected opcode: " + opcode);
                        }
                    }
                }
                super.visitFieldInsn(opcode, owner, name, desc);
            }
        };
    }
    
    private TypeDescription findDeclaredType(final String name) {
        final String cleanedName = name.replace('/', '.');
        final TypePool.Resolution resolution = this.classPool.describe(cleanedName);
        if (!resolution.isResolved()) {
            final String msg = String.format("Unable to perform extended enhancement - Unable to locate [%s]", cleanedName);
            throw new EnhancementException(msg);
        }
        return resolution.resolve();
    }
    
    private EnhancerImpl.AnnotatedFieldDescription findField(final TypeDescription declaredOwnedType, final String name, final String desc) {
        TypeDefinition ownerType;
        ElementMatcher.Junction<NamedElement.WithDescriptor> fieldFilter;
        FieldList<?> fields;
        for (ownerType = declaredOwnedType, fieldFilter = ElementMatchers.named(name).and((ElementMatcher<? super NamedElement.WithDescriptor>)ElementMatchers.hasDescriptor(desc)), fields = ownerType.getDeclaredFields().filter((ElementMatcher<? super Object>)fieldFilter); fields.isEmpty() && ownerType.getSuperClass() != null; ownerType = ownerType.getSuperClass(), fields = ownerType.getDeclaredFields().filter((ElementMatcher<? super Object>)fieldFilter)) {}
        if (fields.size() != 1) {
            final String msg = String.format("Unable to perform extended enhancement - No unique field [%s] defined by [%s]", name, declaredOwnedType.getName());
            throw new EnhancementException(msg);
        }
        return new EnhancerImpl.AnnotatedFieldDescription(this.enhancementContext, fields.getOnly());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || FieldAccessEnhancer.class != o.getClass()) {
            return false;
        }
        final FieldAccessEnhancer that = (FieldAccessEnhancer)o;
        return Objects.equals(this.managedCtClass, that.managedCtClass);
    }
    
    @Override
    public int hashCode() {
        return this.managedCtClass.hashCode();
    }
    
    static {
        log = CoreLogging.messageLogger(FieldAccessEnhancer.class);
    }
}
