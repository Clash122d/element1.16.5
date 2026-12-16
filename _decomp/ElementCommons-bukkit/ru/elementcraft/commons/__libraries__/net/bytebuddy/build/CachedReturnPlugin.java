// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.build;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.Documented;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.asm.Advice.OffsetMapping;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Label;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackSize;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.asm.Advice;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodReturn;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.TypeValidation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ByteBuddy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.asm.AsmVisitorWrapper;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.SyntheticState;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.Visibility;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.FieldPersistence;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.Ownership;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.ModifierContributor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.ClassFileLocator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.RandomString;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;

@HashCodeAndEqualsPlugin.Enhance
public class CachedReturnPlugin extends Plugin.ForElementMatcher implements Plugin.Factory
{
    private static final String NAME_INFIX = "_";
    private static final MethodDescription.InDefinedShape ENHANCE_VALUE;
    private final boolean ignoreExistingFields;
    @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)
    private final RandomString randomString;
    
    public CachedReturnPlugin() {
        this(false);
    }
    
    public CachedReturnPlugin(final boolean ignoreExistingFields) {
        super(ElementMatchers.declaresMethod(ElementMatchers.isAnnotatedWith(Enhance.class)));
        this.ignoreExistingFields = ignoreExistingFields;
        this.randomString = new RandomString();
    }
    
    public Plugin make() {
        return this;
    }
    
    @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Annotation presence is required by matcher.")
    public DynamicType.Builder<?> apply(DynamicType.Builder<?> builder, final TypeDescription typeDescription, final ClassFileLocator classFileLocator) {
        for (final MethodDescription.InDefinedShape methodDescription : typeDescription.getDeclaredMethods().filter(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.isBridge()).and((ElementMatcher<? super Object>)ElementMatchers.isAnnotatedWith(Enhance.class)))) {
            if (methodDescription.isAbstract()) {
                throw new IllegalStateException("Cannot cache the value of an abstract method: " + methodDescription);
            }
            if (!methodDescription.getParameters().isEmpty()) {
                throw new IllegalStateException("Cannot cache the value of a method with parameters: " + methodDescription);
            }
            if (methodDescription.getReturnType().represents(Void.TYPE)) {
                throw new IllegalStateException("Cannot cache void result for " + methodDescription);
            }
            String name = methodDescription.getDeclaredAnnotations().ofType(Enhance.class).getValue(CachedReturnPlugin.ENHANCE_VALUE).resolve((Class<? extends String>)String.class);
            if (name.length() == 0) {
                name = methodDescription.getName() + "_" + this.randomString.nextString();
            }
            else if (this.ignoreExistingFields && !typeDescription.getDeclaredFields().filter(ElementMatchers.named(name)).isEmpty()) {
                return builder;
            }
            builder = builder.defineField(name, methodDescription.getReturnType().asErasure(), methodDescription.isStatic() ? Ownership.STATIC : Ownership.MEMBER, methodDescription.isStatic() ? FieldPersistence.PLAIN : FieldPersistence.TRANSIENT, Visibility.PRIVATE, SyntheticState.SYNTHETIC).visit(AdviceResolver.of(methodDescription.getReturnType()).toAdvice(name).on(ElementMatchers.is(methodDescription)));
        }
        return builder;
    }
    
    public void close() {
    }
    
    static {
        ENHANCE_VALUE = (MethodDescription.InDefinedShape)TypeDescription.ForLoadedType.of(Enhance.class).getDeclaredMethods().filter(ElementMatchers.named("value")).getOnly();
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.ignoreExistingFields == ((CachedReturnPlugin)o).ignoreExistingFields));
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() * 31 + (this.ignoreExistingFields ? 1 : 0);
    }
    
    protected enum AdviceResolver
    {
        BOOLEAN((Class<?>)Boolean.TYPE, 21, 54, 0, 154), 
        BYTE((Class<?>)Byte.TYPE, 21, 54, 0, 154), 
        SHORT((Class<?>)Short.TYPE, 21, 54, 0, 154), 
        CHARACTER((Class<?>)Character.TYPE, 21, 54, 0, 154), 
        INTEGER((Class<?>)Integer.TYPE, 21, 54, 0, 154), 
        LONG((Class<?>)Long.TYPE, 22, 55, 136, 154), 
        FLOAT((Class<?>)Float.TYPE, 23, 56, 139, 154), 
        DOUBLE((Class<?>)Double.TYPE, 24, 57, 142, 154), 
        REFERENCE((Class<?>)Object.class, 25, 58, 0, 199);
        
        private final DynamicType dynamicType;
        
        private AdviceResolver(final Class<?> type, final int load, final int store, final int convert, final int branch) {
            this.dynamicType = new ByteBuddy(ClassFileVersion.JAVA_V6).with(TypeValidation.DISABLED).subclass(Object.class, ConstructorStrategy.Default.NO_CONSTRUCTORS).name(CachedReturnPlugin.class.getName() + "$Advice$" + this).defineMethod("enter", type, Ownership.STATIC).withParameter(type).annotateParameter(AnnotationDescription.Builder.ofType(CacheField.class).build()).intercept(new Implementation.Simple(new StackManipulation[] { MethodVariableAccess.of(TypeDescription.ForLoadedType.of(type)).loadFrom(0), MethodReturn.of(TypeDescription.ForLoadedType.of(type)) })).annotateMethod(AnnotationDescription.Builder.ofType(Advice.OnMethodEnter.class).define("skipOn", Advice.OnNonDefaultValue.class).build()).defineMethod("exit", Void.TYPE, Ownership.STATIC).withParameter(type).annotateParameter(AnnotationDescription.Builder.ofType(Advice.Return.class).define("readOnly", false).define("typing", Assigner.Typing.DYNAMIC).build()).withParameter(type).annotateParameter(AnnotationDescription.Builder.ofType(CacheField.class).build()).intercept(new Implementation.Simple(new ByteCodeAppender[] { new ExitAdviceByteCodeAppender(load, store, convert, branch, StackSize.of(type).getSize()) })).annotateMethod(AnnotationDescription.Builder.ofType(Advice.OnMethodExit.class).build()).make();
        }
        
        protected static AdviceResolver of(final TypeDefinition typeDefinition) {
            if (typeDefinition.represents(Boolean.TYPE)) {
                return AdviceResolver.BOOLEAN;
            }
            if (typeDefinition.represents(Byte.TYPE)) {
                return AdviceResolver.BYTE;
            }
            if (typeDefinition.represents(Short.TYPE)) {
                return AdviceResolver.SHORT;
            }
            if (typeDefinition.represents(Character.TYPE)) {
                return AdviceResolver.CHARACTER;
            }
            if (typeDefinition.represents(Integer.TYPE)) {
                return AdviceResolver.INTEGER;
            }
            if (typeDefinition.represents(Long.TYPE)) {
                return AdviceResolver.LONG;
            }
            if (typeDefinition.represents(Float.TYPE)) {
                return AdviceResolver.FLOAT;
            }
            if (typeDefinition.represents(Double.TYPE)) {
                return AdviceResolver.DOUBLE;
            }
            if (typeDefinition.isPrimitive()) {
                throw new IllegalArgumentException("Unexpected advice type: " + typeDefinition);
            }
            return AdviceResolver.REFERENCE;
        }
        
        protected Advice toAdvice(final String name) {
            return Advice.withCustomMapping().bind(CacheField.class, new CacheFieldOffsetMapping(name)).to(this.dynamicType.getTypeDescription(), this.dynamicType);
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class ExitAdviceByteCodeAppender implements ByteCodeAppender
        {
            private final int load;
            private final int store;
            private final int convert;
            private final int branch;
            private final int size;
            
            protected ExitAdviceByteCodeAppender(final int load, final int store, final int convert, final int branch, final int size) {
                this.load = load;
                this.store = store;
                this.convert = convert;
                this.branch = branch;
                this.size = size;
            }
            
            public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
                final Label complete = new Label();
                final Label uncached = new Label();
                methodVisitor.visitVarInsn(this.load, 0);
                if (this.convert != 0) {
                    methodVisitor.visitInsn(this.convert);
                }
                methodVisitor.visitJumpInsn(this.branch, uncached);
                methodVisitor.visitVarInsn(this.load, this.size);
                methodVisitor.visitVarInsn(this.store, 0);
                methodVisitor.visitJumpInsn(167, complete);
                methodVisitor.visitFrame(3, 0, null, 0, null);
                methodVisitor.visitLabel(uncached);
                methodVisitor.visitVarInsn(this.load, 0);
                methodVisitor.visitVarInsn(this.store, this.size);
                methodVisitor.visitLabel(complete);
                methodVisitor.visitFrame(3, 0, null, 0, null);
                methodVisitor.visitInsn(177);
                return new Size(this.size * 2, instrumentedMethod.getStackSize());
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.load == ((ExitAdviceByteCodeAppender)o).load && this.store == ((ExitAdviceByteCodeAppender)o).store && this.convert == ((ExitAdviceByteCodeAppender)o).convert && this.branch == ((ExitAdviceByteCodeAppender)o).branch && this.size == ((ExitAdviceByteCodeAppender)o).size);
            }
            
            @Override
            public int hashCode() {
                return ((((this.getClass().hashCode() * 31 + this.load) * 31 + this.store) * 31 + this.convert) * 31 + this.branch) * 31 + this.size;
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class CacheFieldOffsetMapping implements Advice.OffsetMapping
    {
        private final String name;
        
        protected CacheFieldOffsetMapping(final String name) {
            this.name = name;
        }
        
        public Target resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final Advice.ArgumentHandler argumentHandler, final Sort sort) {
            return new Target.ForField.ReadWrite((FieldDescription)instrumentedType.getDeclaredFields().filter(ElementMatchers.named(this.name)).getOnly());
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((CacheFieldOffsetMapping)o).name));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.name.hashCode();
        }
    }
    
    @Documented
    @Target({ ElementType.METHOD })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Enhance {
        String value() default "";
    }
    
    @Target({ ElementType.PARAMETER })
    @Retention(RetentionPolicy.RUNTIME)
    protected @interface CacheField {
    }
}
