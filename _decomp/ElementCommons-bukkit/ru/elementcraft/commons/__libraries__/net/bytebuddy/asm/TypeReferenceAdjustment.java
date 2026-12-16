// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.asm;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Label;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ConstantDynamic;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Handle;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.TypePath;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.RecordComponentVisitor;
import java.util.Collection;
import java.util.Arrays;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.OpenedClassReader;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.FieldVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.AlwaysNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.AnnotationVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ClassVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class TypeReferenceAdjustment extends AsmVisitorWrapper.AbstractBase
{
    private final boolean strict;
    private final ElementMatcher.Junction<? super TypeDescription> filter;
    
    protected TypeReferenceAdjustment(final boolean strict, final ElementMatcher.Junction<? super TypeDescription> filter) {
        this.strict = strict;
        this.filter = filter;
    }
    
    public static TypeReferenceAdjustment strict() {
        return new TypeReferenceAdjustment(true, ElementMatchers.none());
    }
    
    public static TypeReferenceAdjustment relaxed() {
        return new TypeReferenceAdjustment(false, ElementMatchers.none());
    }
    
    public TypeReferenceAdjustment filter(final ElementMatcher<? super TypeDescription> filter) {
        return new TypeReferenceAdjustment(this.strict, this.filter.or(filter));
    }
    
    public ClassVisitor wrap(final TypeDescription instrumentedType, final ClassVisitor classVisitor, final Implementation.Context implementationContext, final TypePool typePool, final FieldList<FieldDescription.InDefinedShape> fields, final MethodList<?> methods, final int writerFlags, final int readerFlags) {
        return new TypeReferenceClassVisitor(classVisitor, this.strict, this.filter, typePool);
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.strict == ((TypeReferenceAdjustment)o).strict && this.filter.equals(((TypeReferenceAdjustment)o).filter));
    }
    
    @Override
    public int hashCode() {
        return (this.getClass().hashCode() * 31 + (this.strict ? 1 : 0)) * 31 + this.filter.hashCode();
    }
    
    protected static class TypeReferenceClassVisitor extends ClassVisitor
    {
        @AlwaysNull
        private static final AnnotationVisitor IGNORE_ANNOTATION;
        @AlwaysNull
        private static final FieldVisitor IGNORE_FIELD;
        @AlwaysNull
        private static final MethodVisitor IGNORE_METHOD;
        private final boolean strict;
        private final ElementMatcher<? super TypeDescription> filter;
        private final TypePool typePool;
        private final Set<String> observedTypes;
        private final Set<String> visitedInnerTypes;
        
        protected TypeReferenceClassVisitor(final ClassVisitor classVisitor, final boolean strict, final ElementMatcher<? super TypeDescription> filter, final TypePool typePool) {
            super(OpenedClassReader.ASM_API, classVisitor);
            this.typePool = typePool;
            this.strict = strict;
            this.filter = filter;
            this.observedTypes = new HashSet<String>();
            this.visitedInnerTypes = new HashSet<String>();
        }
        
        @Override
        public void visit(final int version, final int modifiers, final String internalName, @MaybeNull final String genericSignature, @MaybeNull final String superClassInternalName, @MaybeNull final String[] interfaceInternalName) {
            if (superClassInternalName != null) {
                this.observedTypes.add(superClassInternalName);
            }
            if (interfaceInternalName != null) {
                this.observedTypes.addAll(Arrays.asList(interfaceInternalName));
            }
            super.visit(version, modifiers, internalName, genericSignature, superClassInternalName, interfaceInternalName);
        }
        
        @Override
        public void visitNestHost(final String nestHost) {
            this.observedTypes.add(nestHost);
            super.visitNestHost(nestHost);
        }
        
        @Override
        public void visitOuterClass(final String ownerTypeInternalName, final String methodName, final String methodDescriptor) {
            this.observedTypes.add(ownerTypeInternalName);
            super.visitOuterClass(ownerTypeInternalName, methodName, methodDescriptor);
        }
        
        @Override
        public void visitNestMember(final String nestMember) {
            this.observedTypes.add(nestMember);
            super.visitNestMember(nestMember);
        }
        
        @Override
        public void visitInnerClass(final String internalName, final String outerName, final String innerName, final int modifiers) {
            this.visitedInnerTypes.add(internalName);
            super.visitInnerClass(internalName, outerName, innerName, modifiers);
        }
        
        @MaybeNull
        @Override
        public RecordComponentVisitor visitRecordComponent(final String name, final String descriptor, @MaybeNull final String signature) {
            this.observedTypes.add(Type.getType(descriptor).getInternalName());
            return super.visitRecordComponent(name, descriptor, signature);
        }
        
        @MaybeNull
        @Override
        public AnnotationVisitor visitAnnotation(final String descriptor, final boolean visible) {
            this.observedTypes.add(Type.getType(descriptor).getInternalName());
            final AnnotationVisitor annotationVisitor = super.visitAnnotation(descriptor, visible);
            if (annotationVisitor != null) {
                return new TypeReferenceAnnotationVisitor(annotationVisitor);
            }
            return TypeReferenceClassVisitor.IGNORE_ANNOTATION;
        }
        
        @MaybeNull
        @Override
        public AnnotationVisitor visitTypeAnnotation(final int typeReference, @MaybeNull final TypePath typePath, final String descriptor, final boolean visible) {
            this.observedTypes.add(Type.getType(descriptor).getInternalName());
            final AnnotationVisitor annotationVisitor = super.visitTypeAnnotation(typeReference, typePath, descriptor, visible);
            if (annotationVisitor != null) {
                return new TypeReferenceAnnotationVisitor(annotationVisitor);
            }
            return TypeReferenceClassVisitor.IGNORE_ANNOTATION;
        }
        
        @MaybeNull
        @Override
        public FieldVisitor visitField(final int modifiers, final String name, final String descriptor, @MaybeNull final String signature, @MaybeNull final Object value) {
            final FieldVisitor fieldVisitor = super.visitField(modifiers, name, descriptor, signature, value);
            if (fieldVisitor != null) {
                this.resolve(Type.getType(descriptor));
                return new TypeReferenceFieldVisitor(fieldVisitor);
            }
            return TypeReferenceClassVisitor.IGNORE_FIELD;
        }
        
        @MaybeNull
        @Override
        public MethodVisitor visitMethod(final int modifiers, final String internalName, final String descriptor, @MaybeNull final String signature, @MaybeNull final String[] exceptionInternalName) {
            final MethodVisitor methodVisitor = super.visitMethod(modifiers, internalName, descriptor, signature, exceptionInternalName);
            if (methodVisitor != null) {
                this.resolve(Type.getType(descriptor));
                if (exceptionInternalName != null) {
                    this.observedTypes.addAll(Arrays.asList(exceptionInternalName));
                }
                return new TypeReferenceMethodVisitor(methodVisitor);
            }
            return TypeReferenceClassVisitor.IGNORE_METHOD;
        }
        
        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming declaring type for type member.")
        @Override
        public void visitEnd() {
            for (final String observedType : this.observedTypes) {
                if (this.visitedInnerTypes.add(observedType)) {
                    final TypePool.Resolution resolution = this.typePool.describe(observedType.replace('/', '.'));
                    if (resolution.isResolved()) {
                        TypeDescription typeDescription = resolution.resolve();
                        if (this.filter.matches(typeDescription)) {
                            continue;
                        }
                        while (typeDescription != null && typeDescription.isNestedClass()) {
                            super.visitInnerClass(typeDescription.getInternalName(), typeDescription.isMemberType() ? typeDescription.getDeclaringType().getInternalName() : null, typeDescription.isAnonymousType() ? null : typeDescription.getSimpleName(), typeDescription.getModifiers());
                            try {
                                do {
                                    typeDescription = typeDescription.getEnclosingType();
                                } while (typeDescription != null && !this.visitedInnerTypes.add(typeDescription.getInternalName()));
                                continue;
                            }
                            catch (final RuntimeException exception) {
                                if (this.strict) {
                                    throw exception;
                                }
                            }
                            break;
                        }
                    }
                    else {
                        if (this.strict) {
                            throw new IllegalStateException("Could not locate type for: " + observedType.replace('/', '.'));
                        }
                        continue;
                    }
                }
            }
            super.visitEnd();
        }
        
        protected void resolve(Type type) {
            if (type.getSort() == 11) {
                this.resolve(type.getReturnType());
                for (final Type argumentType : type.getArgumentTypes()) {
                    this.resolve(argumentType);
                }
            }
            else {
                while (type.getSort() == 9) {
                    type = type.getElementType();
                }
                if (type.getSort() == 10) {
                    this.observedTypes.add(type.getInternalName());
                }
            }
        }
        
        protected void resolve(final Handle handle) {
            this.observedTypes.add(handle.getOwner());
            final Type methodType = Type.getType(handle.getDesc());
            this.resolve(methodType.getReturnType());
            for (final Type type : methodType.getArgumentTypes()) {
                this.resolve(type);
            }
        }
        
        protected void resolve(final ConstantDynamic constant) {
            final Type methodType = Type.getType(constant.getDescriptor());
            this.resolve(methodType.getReturnType());
            for (final Type type : methodType.getArgumentTypes()) {
                this.resolve(type);
            }
            this.resolve(constant.getBootstrapMethod());
            for (int index = 0; index < constant.getBootstrapMethodArgumentCount(); ++index) {
                this.resolve(constant.getBootstrapMethodArgument(index));
            }
        }
        
        private void observeInternalName(String internalName) {
            final int index = internalName.lastIndexOf(91);
            if (index != -1) {
                internalName = internalName.substring(index + 2, internalName.length() - 1);
            }
            this.observedTypes.add(internalName);
        }
        
        protected void resolve(final Object value) {
            if (value instanceof Type) {
                this.resolve((Type)value);
            }
            else if (value instanceof Handle) {
                this.resolve((Handle)value);
            }
            else if (value instanceof ConstantDynamic) {
                this.resolve((ConstantDynamic)value);
            }
        }
        
        static {
            IGNORE_ANNOTATION = null;
            IGNORE_FIELD = null;
            IGNORE_METHOD = null;
        }
        
        protected class TypeReferenceAnnotationVisitor extends AnnotationVisitor
        {
            protected TypeReferenceAnnotationVisitor(final AnnotationVisitor annotationVisitor) {
                super(OpenedClassReader.ASM_API, annotationVisitor);
            }
            
            @Override
            public void visit(final String name, final Object value) {
                TypeReferenceClassVisitor.this.resolve(value);
                super.visit(name, value);
            }
            
            @Override
            public void visitEnum(final String name, final String descriptor, final String value) {
                TypeReferenceClassVisitor.this.observedTypes.add(Type.getType(descriptor).getInternalName());
                super.visitEnum(name, descriptor, value);
            }
            
            @MaybeNull
            @Override
            public AnnotationVisitor visitAnnotation(final String name, final String descriptor) {
                TypeReferenceClassVisitor.this.observedTypes.add(Type.getType(descriptor).getInternalName());
                final AnnotationVisitor annotationVisitor = super.visitAnnotation(name, descriptor);
                if (annotationVisitor != null) {
                    return new TypeReferenceAnnotationVisitor(annotationVisitor);
                }
                return TypeReferenceClassVisitor.IGNORE_ANNOTATION;
            }
            
            @MaybeNull
            @Override
            public AnnotationVisitor visitArray(final String name) {
                final AnnotationVisitor annotationVisitor = super.visitArray(name);
                if (annotationVisitor != null) {
                    return new TypeReferenceAnnotationVisitor(annotationVisitor);
                }
                return TypeReferenceClassVisitor.IGNORE_ANNOTATION;
            }
        }
        
        protected class TypeReferenceFieldVisitor extends FieldVisitor
        {
            protected TypeReferenceFieldVisitor(final FieldVisitor fieldVisitor) {
                super(OpenedClassReader.ASM_API, fieldVisitor);
            }
            
            @MaybeNull
            @Override
            public AnnotationVisitor visitAnnotation(final String descriptor, final boolean visible) {
                TypeReferenceClassVisitor.this.observedTypes.add(Type.getType(descriptor).getInternalName());
                final AnnotationVisitor annotationVisitor = super.visitAnnotation(descriptor, visible);
                if (annotationVisitor != null) {
                    return new TypeReferenceAnnotationVisitor(annotationVisitor);
                }
                return TypeReferenceClassVisitor.IGNORE_ANNOTATION;
            }
        }
        
        protected class TypeReferenceMethodVisitor extends MethodVisitor
        {
            protected TypeReferenceMethodVisitor(final MethodVisitor methodVisitor) {
                super(OpenedClassReader.ASM_API, methodVisitor);
            }
            
            @MaybeNull
            @Override
            public AnnotationVisitor visitAnnotationDefault() {
                final AnnotationVisitor annotationVisitor = super.visitAnnotationDefault();
                if (annotationVisitor != null) {
                    return new TypeReferenceAnnotationVisitor(annotationVisitor);
                }
                return TypeReferenceClassVisitor.IGNORE_ANNOTATION;
            }
            
            @MaybeNull
            @Override
            public AnnotationVisitor visitAnnotation(final String descriptor, final boolean visible) {
                TypeReferenceClassVisitor.this.observedTypes.add(Type.getType(descriptor).getInternalName());
                final AnnotationVisitor annotationVisitor = super.visitAnnotation(descriptor, visible);
                if (annotationVisitor != null) {
                    return new TypeReferenceAnnotationVisitor(annotationVisitor);
                }
                return TypeReferenceClassVisitor.IGNORE_ANNOTATION;
            }
            
            @MaybeNull
            @Override
            public AnnotationVisitor visitTypeAnnotation(final int typeReference, @MaybeNull final TypePath typePath, final String descriptor, final boolean visible) {
                TypeReferenceClassVisitor.this.observedTypes.add(Type.getType(descriptor).getInternalName());
                final AnnotationVisitor annotationVisitor = super.visitTypeAnnotation(typeReference, typePath, descriptor, visible);
                if (annotationVisitor != null) {
                    return new TypeReferenceAnnotationVisitor(annotationVisitor);
                }
                return TypeReferenceClassVisitor.IGNORE_ANNOTATION;
            }
            
            @MaybeNull
            @Override
            public AnnotationVisitor visitParameterAnnotation(final int index, final String descriptor, final boolean visible) {
                TypeReferenceClassVisitor.this.observedTypes.add(Type.getType(descriptor).getInternalName());
                final AnnotationVisitor annotationVisitor = super.visitParameterAnnotation(index, descriptor, visible);
                if (annotationVisitor != null) {
                    return new TypeReferenceAnnotationVisitor(annotationVisitor);
                }
                return TypeReferenceClassVisitor.IGNORE_ANNOTATION;
            }
            
            @MaybeNull
            @Override
            public AnnotationVisitor visitInsnAnnotation(final int typeReference, @MaybeNull final TypePath typePath, final String descriptor, final boolean visible) {
                TypeReferenceClassVisitor.this.observedTypes.add(Type.getType(descriptor).getInternalName());
                final AnnotationVisitor annotationVisitor = super.visitInsnAnnotation(typeReference, typePath, descriptor, visible);
                if (annotationVisitor != null) {
                    return new TypeReferenceAnnotationVisitor(annotationVisitor);
                }
                return TypeReferenceClassVisitor.IGNORE_ANNOTATION;
            }
            
            @MaybeNull
            @Override
            public AnnotationVisitor visitTryCatchAnnotation(final int typeReference, @MaybeNull final TypePath typePath, final String descriptor, final boolean visible) {
                TypeReferenceClassVisitor.this.observedTypes.add(Type.getType(descriptor).getInternalName());
                final AnnotationVisitor annotationVisitor = super.visitTryCatchAnnotation(typeReference, typePath, descriptor, visible);
                if (annotationVisitor != null) {
                    return new TypeReferenceAnnotationVisitor(annotationVisitor);
                }
                return TypeReferenceClassVisitor.IGNORE_ANNOTATION;
            }
            
            @MaybeNull
            @Override
            public AnnotationVisitor visitLocalVariableAnnotation(final int typeReference, @MaybeNull final TypePath typePath, final Label[] start, final Label[] end, final int[] offset, final String descriptor, final boolean visible) {
                TypeReferenceClassVisitor.this.observedTypes.add(Type.getType(descriptor).getInternalName());
                final AnnotationVisitor annotationVisitor = super.visitLocalVariableAnnotation(typeReference, typePath, start, end, offset, descriptor, visible);
                if (annotationVisitor != null) {
                    return new TypeReferenceAnnotationVisitor(annotationVisitor);
                }
                return TypeReferenceClassVisitor.IGNORE_ANNOTATION;
            }
            
            @Override
            public void visitTypeInsn(final int opcode, final String internalName) {
                TypeReferenceClassVisitor.this.observeInternalName(internalName);
                super.visitTypeInsn(opcode, internalName);
            }
            
            @Override
            public void visitFieldInsn(final int opcode, final String ownerInternalName, final String name, final String descriptor) {
                TypeReferenceClassVisitor.this.observeInternalName(ownerInternalName);
                TypeReferenceClassVisitor.this.resolve(Type.getType(descriptor));
                super.visitFieldInsn(opcode, ownerInternalName, name, descriptor);
            }
            
            @Override
            public void visitMethodInsn(final int opcode, final String ownerInternalName, final String name, final String descriptor, final boolean isInterface) {
                TypeReferenceClassVisitor.this.observeInternalName(ownerInternalName);
                TypeReferenceClassVisitor.this.resolve(Type.getType(descriptor));
                super.visitMethodInsn(opcode, ownerInternalName, name, descriptor, isInterface);
            }
            
            @Override
            public void visitInvokeDynamicInsn(final String name, final String descriptor, final Handle handle, final Object... argument) {
                TypeReferenceClassVisitor.this.resolve(Type.getType(descriptor));
                TypeReferenceClassVisitor.this.resolve(handle);
                for (final Object anArgument : argument) {
                    TypeReferenceClassVisitor.this.resolve(anArgument);
                }
                super.visitInvokeDynamicInsn(name, descriptor, handle, argument);
            }
            
            @Override
            public void visitLdcInsn(final Object value) {
                TypeReferenceClassVisitor.this.resolve(value);
                super.visitLdcInsn(value);
            }
            
            @Override
            public void visitMultiANewArrayInsn(final String descriptor, final int dimension) {
                TypeReferenceClassVisitor.this.resolve(Type.getType(descriptor));
                super.visitMultiANewArrayInsn(descriptor, dimension);
            }
            
            @Override
            public void visitTryCatchBlock(final Label start, final Label end, final Label handler, @MaybeNull final String typeInternalName) {
                if (typeInternalName != null) {
                    TypeReferenceClassVisitor.this.observedTypes.add(typeInternalName);
                }
                super.visitTryCatchBlock(start, end, handler, typeInternalName);
            }
        }
    }
}
