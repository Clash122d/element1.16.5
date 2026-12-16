// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.asm;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.OpenedClassReader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ClassVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;

public enum TypeConstantAdjustment implements AsmVisitorWrapper
{
    INSTANCE;
    
    public int mergeWriter(final int flags) {
        return flags;
    }
    
    public int mergeReader(final int flags) {
        return flags;
    }
    
    public ClassVisitor wrap(final TypeDescription instrumentedType, final ClassVisitor classVisitor, final Implementation.Context implementationContext, final TypePool typePool, final FieldList<FieldDescription.InDefinedShape> fields, final MethodList<?> methods, final int writerFlags, final int readerFlags) {
        return new TypeConstantDissolvingClassVisitor(classVisitor);
    }
    
    protected static class TypeConstantDissolvingClassVisitor extends ClassVisitor
    {
        private boolean supportsTypeConstants;
        
        protected TypeConstantDissolvingClassVisitor(final ClassVisitor classVisitor) {
            super(OpenedClassReader.ASM_API, classVisitor);
        }
        
        @Override
        public void visit(final int version, final int modifiers, final String name, @MaybeNull final String signature, @MaybeNull final String superClassName, @MaybeNull final String[] interfaceName) {
            this.supportsTypeConstants = ClassFileVersion.ofMinorMajor(version).isAtLeast(ClassFileVersion.JAVA_V5);
            super.visit(version, modifiers, name, signature, superClassName, interfaceName);
        }
        
        @MaybeNull
        @Override
        public MethodVisitor visitMethod(final int modifiers, final String name, final String descriptor, @MaybeNull final String signature, @MaybeNull final String[] exception) {
            final MethodVisitor methodVisitor = super.visitMethod(modifiers, name, descriptor, signature, exception);
            return (this.supportsTypeConstants || methodVisitor == null) ? methodVisitor : new TypeConstantDissolvingMethodVisitor(methodVisitor);
        }
        
        protected static class TypeConstantDissolvingMethodVisitor extends MethodVisitor
        {
            private static final String JAVA_LANG_CLASS = "java/lang/Class";
            private static final String FOR_NAME = "forName";
            private static final String DESCRIPTOR = "(Ljava/lang/String;)Ljava/lang/Class;";
            
            protected TypeConstantDissolvingMethodVisitor(final MethodVisitor methodVisitor) {
                super(OpenedClassReader.ASM_API, methodVisitor);
            }
            
            @SuppressFBWarnings(value = { "SF_SWITCH_NO_DEFAULT" }, justification = "Fall through to default case is intentional.")
            @Override
            public void visitLdcInsn(Object value) {
                if (value instanceof Type) {
                    final Type type = (Type)value;
                    switch (type.getSort()) {
                        case 9:
                        case 10: {
                            super.visitLdcInsn(type.getInternalName().replace('/', '.'));
                            super.visitMethodInsn(184, "java/lang/Class", "forName", "(Ljava/lang/String;)Ljava/lang/Class;", false);
                            return;
                        }
                    }
                }
                super.visitLdcInsn(value);
            }
        }
    }
}
