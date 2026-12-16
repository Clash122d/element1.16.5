// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.build;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ByteCodeElement;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.Documented;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackSize;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.OpenedClassReader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Label;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import java.security.PrivilegedExceptionAction;
import java.security.Permission;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaType;
import java.security.PrivilegedAction;
import java.util.HashMap;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.asm.AsmVisitorWrapper;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.FieldManifestation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.Ownership;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.Visibility;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.ModifierContributor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.ClassFileLocator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import java.util.Map;

@HashCodeAndEqualsPlugin.Enhance
public class AccessControllerPlugin extends Plugin.ForElementMatcher implements Plugin.Factory
{
    private static final String ACCESS_CONTROLLER = "java.security.AccessController";
    private static final String NAME = "ACCESS_CONTROLLER";
    private static final Object[] EMPTY;
    private static final Map<MethodDescription.SignatureToken, MethodDescription.SignatureToken> SIGNATURES;
    @MaybeNull
    @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
    private final String property;
    
    public AccessControllerPlugin() {
        this((String)null);
    }
    
    @UsingReflection.Priority(Integer.MAX_VALUE)
    public AccessControllerPlugin(@MaybeNull final String property) {
        super(ElementMatchers.declaresMethod(ElementMatchers.isAnnotatedWith(Enhance.class)));
        this.property = property;
    }
    
    public Plugin make() {
        return this;
    }
    
    @SuppressFBWarnings(value = { "SBSC_USE_STRINGBUFFER_CONCATENATION" }, justification = "Collision is unlikely and buffer overhead not justified.")
    public DynamicType.Builder<?> apply(final DynamicType.Builder<?> builder, final TypeDescription typeDescription, final ClassFileLocator classFileLocator) {
        String name;
        for (name = "ACCESS_CONTROLLER"; !typeDescription.getDeclaredFields().filter(ElementMatchers.named(name)).isEmpty(); name += "$") {}
        return builder.defineField(name, Boolean.TYPE, Visibility.PRIVATE, Ownership.STATIC, FieldManifestation.FINAL).visit(new AsmVisitorWrapper.ForDeclaredMethods().method(ElementMatchers.isAnnotatedWith(Enhance.class), new AccessControlWrapper(name))).initializer((this.property == null) ? new Initializer.WithoutProperty(typeDescription, name) : new Initializer.WithProperty(typeDescription, name, this.property));
    }
    
    public void close() {
    }
    
    static {
        EMPTY = new Object[0];
        (SIGNATURES = new HashMap<MethodDescription.SignatureToken, MethodDescription.SignatureToken>()).put(new MethodDescription.SignatureToken("doPrivileged", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[] { TypeDescription.ForLoadedType.of(PrivilegedAction.class) }), new MethodDescription.SignatureToken("doPrivileged", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[] { TypeDescription.ForLoadedType.of(PrivilegedAction.class) }));
        AccessControllerPlugin.SIGNATURES.put(new MethodDescription.SignatureToken("doPrivilegedWithCombiner", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[] { TypeDescription.ForLoadedType.of(PrivilegedAction.class) }), new MethodDescription.SignatureToken("doPrivilegedWithCombiner", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[] { TypeDescription.ForLoadedType.of(PrivilegedAction.class) }));
        AccessControllerPlugin.SIGNATURES.put(new MethodDescription.SignatureToken("doPrivileged", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[] { TypeDescription.ForLoadedType.of(PrivilegedAction.class), TypeDescription.ForLoadedType.of(Object.class) }), new MethodDescription.SignatureToken("doPrivileged", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[] { TypeDescription.ForLoadedType.of(PrivilegedAction.class), JavaType.ACCESS_CONTROL_CONTEXT.getTypeStub() }));
        AccessControllerPlugin.SIGNATURES.put(new MethodDescription.SignatureToken("doPrivileged", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[] { TypeDescription.ForLoadedType.of(PrivilegedAction.class), TypeDescription.ForLoadedType.of(Object.class), TypeDescription.ForLoadedType.of(Permission[].class) }), new MethodDescription.SignatureToken("doPrivileged", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[] { TypeDescription.ForLoadedType.of(PrivilegedAction.class), JavaType.ACCESS_CONTROL_CONTEXT.getTypeStub(), TypeDescription.ForLoadedType.of(Permission[].class) }));
        AccessControllerPlugin.SIGNATURES.put(new MethodDescription.SignatureToken("doPrivilegedWithCombiner", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[] { TypeDescription.ForLoadedType.of(PrivilegedAction.class), TypeDescription.ForLoadedType.of(Object.class), TypeDescription.ForLoadedType.of(Permission[].class) }), new MethodDescription.SignatureToken("doPrivilegedWithCombiner", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[] { TypeDescription.ForLoadedType.of(PrivilegedAction.class), JavaType.ACCESS_CONTROL_CONTEXT.getTypeStub(), TypeDescription.ForLoadedType.of(Permission[].class) }));
        AccessControllerPlugin.SIGNATURES.put(new MethodDescription.SignatureToken("doPrivileged", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[] { TypeDescription.ForLoadedType.of(PrivilegedExceptionAction.class) }), new MethodDescription.SignatureToken("doPrivileged", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[] { TypeDescription.ForLoadedType.of(PrivilegedExceptionAction.class) }));
        AccessControllerPlugin.SIGNATURES.put(new MethodDescription.SignatureToken("doPrivilegedWithCombiner", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[] { TypeDescription.ForLoadedType.of(PrivilegedExceptionAction.class) }), new MethodDescription.SignatureToken("doPrivilegedWithCombiner", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[] { TypeDescription.ForLoadedType.of(PrivilegedExceptionAction.class) }));
        AccessControllerPlugin.SIGNATURES.put(new MethodDescription.SignatureToken("doPrivileged", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[] { TypeDescription.ForLoadedType.of(PrivilegedExceptionAction.class), TypeDescription.ForLoadedType.of(Object.class) }), new MethodDescription.SignatureToken("doPrivileged", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[] { TypeDescription.ForLoadedType.of(PrivilegedExceptionAction.class), JavaType.ACCESS_CONTROL_CONTEXT.getTypeStub() }));
        AccessControllerPlugin.SIGNATURES.put(new MethodDescription.SignatureToken("doPrivileged", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[] { TypeDescription.ForLoadedType.of(PrivilegedExceptionAction.class), TypeDescription.ForLoadedType.of(Object.class), TypeDescription.ForLoadedType.of(Permission[].class) }), new MethodDescription.SignatureToken("doPrivileged", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[] { TypeDescription.ForLoadedType.of(PrivilegedExceptionAction.class), JavaType.ACCESS_CONTROL_CONTEXT.getTypeStub(), TypeDescription.ForLoadedType.of(Permission[].class) }));
        AccessControllerPlugin.SIGNATURES.put(new MethodDescription.SignatureToken("doPrivilegedWithCombiner", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[] { TypeDescription.ForLoadedType.of(PrivilegedExceptionAction.class), TypeDescription.ForLoadedType.of(Object.class), TypeDescription.ForLoadedType.of(Permission[].class) }), new MethodDescription.SignatureToken("doPrivilegedWithCombiner", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[] { TypeDescription.ForLoadedType.of(PrivilegedExceptionAction.class), JavaType.ACCESS_CONTROL_CONTEXT.getTypeStub(), TypeDescription.ForLoadedType.of(Permission[].class) }));
        AccessControllerPlugin.SIGNATURES.put(new MethodDescription.SignatureToken("getContext", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[0]), new MethodDescription.SignatureToken("getContext", JavaType.ACCESS_CONTROL_CONTEXT.getTypeStub(), new TypeDescription[0]));
        AccessControllerPlugin.SIGNATURES.put(new MethodDescription.SignatureToken("checkPermission", TypeDescription.ForLoadedType.of(Void.TYPE), new TypeDescription[] { TypeDescription.ForLoadedType.of(Permission.class) }), new MethodDescription.SignatureToken("checkPermission", TypeDescription.ForLoadedType.of(Void.TYPE), new TypeDescription[] { TypeDescription.ForLoadedType.of(Permission.class) }));
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        if (!super.equals(o)) {
            return false;
        }
        if (this == o) {
            return true;
        }
        if (o == null) {
            return false;
        }
        if (this.getClass() != o.getClass()) {
            return false;
        }
        final String property = this.property;
        final String property2 = ((AccessControllerPlugin)o).property;
        final String s2;
        final String s = s2 = property;
        if (property2 != null) {
            if (s2 != null) {
                if (!s.equals(property2)) {
                    return false;
                }
                return true;
            }
        }
        else if (s2 == null) {
            return true;
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        final int n = super.hashCode() * 31;
        final String property = this.property;
        if (property != null) {
            final int n2 = n + property.hashCode();
        }
        return n;
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected abstract static class Initializer implements ByteCodeAppender
    {
        private final TypeDescription instrumentedType;
        private final String name;
        
        protected Initializer(final TypeDescription instrumentedType, final String name) {
            this.instrumentedType = instrumentedType;
            this.name = name;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
            final Label start = new Label();
            final Label end = new Label();
            final Label classNotFound = new Label();
            final Label securityException = new Label();
            final Label complete = new Label();
            methodVisitor.visitTryCatchBlock(start, end, classNotFound, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(ClassNotFoundException.class));
            methodVisitor.visitTryCatchBlock(start, end, securityException, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(SecurityException.class));
            methodVisitor.visitLabel(start);
            methodVisitor.visitLdcInsn("java.security.AccessController");
            methodVisitor.visitInsn(3);
            methodVisitor.visitInsn(1);
            methodVisitor.visitMethodInsn(184, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(Class.class), "forName", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(Class.class), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(String.class), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(Boolean.TYPE), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(ClassLoader.class)), false);
            methodVisitor.visitInsn(87);
            final int size = this.onAccessController(methodVisitor);
            methodVisitor.visitFieldInsn(179, this.instrumentedType.getInternalName(), this.name, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getDescriptor(Boolean.TYPE));
            methodVisitor.visitLabel(end);
            methodVisitor.visitJumpInsn(167, complete);
            methodVisitor.visitLabel(classNotFound);
            implementationContext.getFrameGeneration().same1(methodVisitor, TypeDescription.ForLoadedType.of(ClassNotFoundException.class), Collections.emptyList());
            methodVisitor.visitInsn(87);
            methodVisitor.visitInsn(3);
            methodVisitor.visitFieldInsn(179, this.instrumentedType.getInternalName(), this.name, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getDescriptor(Boolean.TYPE));
            methodVisitor.visitJumpInsn(167, complete);
            methodVisitor.visitLabel(securityException);
            implementationContext.getFrameGeneration().same1(methodVisitor, TypeDescription.ForLoadedType.of(SecurityException.class), Collections.emptyList());
            methodVisitor.visitInsn(87);
            methodVisitor.visitInsn(4);
            methodVisitor.visitFieldInsn(179, this.instrumentedType.getInternalName(), this.name, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getDescriptor(Boolean.TYPE));
            methodVisitor.visitLabel(complete);
            implementationContext.getFrameGeneration().same(methodVisitor, Collections.emptyList());
            return new Size(Math.max(3, size), 0);
        }
        
        protected abstract int onAccessController(final MethodVisitor p0);
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((Initializer)o).name) && this.instrumentedType.equals(((Initializer)o).instrumentedType));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.name.hashCode();
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class WithProperty extends Initializer
        {
            private final String property;
            
            protected WithProperty(final TypeDescription instrumentedType, final String name, final String property) {
                super(instrumentedType, name);
                this.property = property;
            }
            
            @Override
            protected int onAccessController(final MethodVisitor methodVisitor) {
                methodVisitor.visitLdcInsn(this.property);
                methodVisitor.visitLdcInsn("true");
                methodVisitor.visitMethodInsn(184, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(System.class), "getProperty", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(String.class), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(String.class), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(String.class)), false);
                methodVisitor.visitMethodInsn(184, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(Boolean.class), "parseBoolean", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(Boolean.TYPE), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(String.class)), false);
                return 2;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.property.equals(((WithProperty)o).property)));
            }
            
            @Override
            public int hashCode() {
                return super.hashCode() * 31 + this.property.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class WithoutProperty extends Initializer
        {
            protected WithoutProperty(final TypeDescription instrumentedType, final String name) {
                super(instrumentedType, name);
            }
            
            @Override
            protected int onAccessController(final MethodVisitor methodVisitor) {
                methodVisitor.visitInsn(4);
                return 1;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass()));
            }
            
            @Override
            public int hashCode() {
                return super.hashCode();
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class AccessControlWrapper implements AsmVisitorWrapper.ForDeclaredMethods.MethodVisitorWrapper
    {
        private final String name;
        
        protected AccessControlWrapper(final String name) {
            this.name = name;
        }
        
        public MethodVisitor wrap(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final TypePool typePool, final int writerFlags, final int readerFlags) {
            final MethodDescription.SignatureToken token = AccessControllerPlugin.SIGNATURES.get(((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)instrumentedMethod).asDefined().asSignatureToken());
            if (token == null) {
                throw new IllegalStateException(instrumentedMethod + " does not have a method with a matching signature in " + "java.security.AccessController");
            }
            if (instrumentedMethod.isPublic() || instrumentedMethod.isProtected()) {
                throw new IllegalStateException(instrumentedMethod + " is either public or protected what is not permitted to avoid context leaks");
            }
            return new PrefixingMethodVisitor(methodVisitor, instrumentedType, token, this.name, instrumentedMethod.isStatic() ? 0 : 1, implementationContext.getFrameGeneration());
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((AccessControlWrapper)o).name));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.name.hashCode();
        }
        
        protected static class PrefixingMethodVisitor extends MethodVisitor
        {
            private final TypeDescription instrumentedType;
            private final MethodDescription.SignatureToken token;
            private final String name;
            private final int offset;
            private final Implementation.Context.FrameGeneration frameGeneration;
            
            protected PrefixingMethodVisitor(final MethodVisitor methodVisitor, final TypeDescription instrumentedType, final MethodDescription.SignatureToken token, final String name, final int offset, final Implementation.Context.FrameGeneration frameGeneration) {
                super(OpenedClassReader.ASM_API, methodVisitor);
                this.instrumentedType = instrumentedType;
                this.token = token;
                this.name = name;
                this.offset = offset;
                this.frameGeneration = frameGeneration;
            }
            
            @Override
            public void visitCode() {
                this.mv.visitCode();
                this.mv.visitFieldInsn(178, this.instrumentedType.getInternalName(), this.name, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getDescriptor(Boolean.TYPE));
                final Label label = new Label();
                this.mv.visitJumpInsn(153, label);
                int offset = this.offset;
                for (final TypeDescription typeDescription : this.token.getParameterTypes()) {
                    this.mv.visitVarInsn(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(typeDescription.getDescriptor()).getOpcode(21), offset);
                    if (typeDescription.equals(JavaType.ACCESS_CONTROL_CONTEXT.getTypeStub())) {
                        this.mv.visitTypeInsn(192, typeDescription.getInternalName());
                    }
                    offset += typeDescription.getStackSize().getSize();
                }
                this.mv.visitMethodInsn(184, "java.security.AccessController".replace('.', '/'), this.token.getName(), this.token.getDescriptor(), false);
                this.mv.visitInsn(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(this.token.getReturnType().getDescriptor()).getOpcode(172));
                this.mv.visitLabel(label);
                this.frameGeneration.same(this.mv, this.token.getParameterTypes());
            }
            
            @Override
            public void visitMaxs(final int stackSize, final int localVariableLength) {
                this.mv.visitMaxs(Math.max(Math.max(StackSize.of(this.token.getParameterTypes()), this.token.getReturnType().getStackSize().getSize()), stackSize), localVariableLength);
            }
        }
    }
    
    @Documented
    @Target({ ElementType.METHOD })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Enhance {
    }
}
