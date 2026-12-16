// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.asm;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.ClassFileLocator;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.TextConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.ClassConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.FieldConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.MethodConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.TargetType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.FieldLocator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.collection.ArrayFactory;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.NullConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.SerializedConstant;
import java.util.Collection;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaType;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.enumeration.EnumerationDescription;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.TypeCreation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import java.util.HashMap;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.DefaultValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import java.util.ArrayList;
import java.util.Map;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.OpenedClassReader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackSize;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.Removal;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.Duplication;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.CompoundList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.FieldAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.visitor.LocalVariableAwareMethodVisitor;
import java.util.List;
import java.util.Arrays;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.ConstantValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ByteCodeElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.MethodGraph;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class MemberSubstitution implements AsmVisitorWrapper.ForDeclaredMethods.MethodVisitorWrapper
{
    protected static final int THIS_REFERENCE = 0;
    private final MethodGraph.Compiler methodGraphCompiler;
    private final TypePoolResolver typePoolResolver;
    private final boolean strict;
    private final boolean failIfNoMatch;
    private final Replacement.Factory replacementFactory;
    
    protected MemberSubstitution(final boolean strict) {
        this(MethodGraph.Compiler.DEFAULT, TypePoolResolver.OfImplicitPool.INSTANCE, strict, false, Replacement.NoOp.INSTANCE);
    }
    
    protected MemberSubstitution(final MethodGraph.Compiler methodGraphCompiler, final TypePoolResolver typePoolResolver, final boolean strict, final boolean failIfNoMatch, final Replacement.Factory replacementFactory) {
        this.methodGraphCompiler = methodGraphCompiler;
        this.typePoolResolver = typePoolResolver;
        this.failIfNoMatch = failIfNoMatch;
        this.strict = strict;
        this.replacementFactory = replacementFactory;
    }
    
    public static MemberSubstitution strict() {
        return new MemberSubstitution(true);
    }
    
    public static MemberSubstitution relaxed() {
        return new MemberSubstitution(false);
    }
    
    public WithoutSpecification element(final ElementMatcher<? super ByteCodeElement.Member> matcher) {
        return new WithoutSpecification.ForMatchedByteCodeElement(this.methodGraphCompiler, this.typePoolResolver, this.strict, this.failIfNoMatch, this.replacementFactory, matcher);
    }
    
    public WithoutSpecification.ForMatchedField field(final ElementMatcher<? super FieldDescription> matcher) {
        return new WithoutSpecification.ForMatchedField(this.methodGraphCompiler, this.typePoolResolver, this.strict, this.failIfNoMatch, this.replacementFactory, matcher);
    }
    
    public WithoutSpecification.ForMatchedMethod method(final ElementMatcher<? super MethodDescription> matcher) {
        return new WithoutSpecification.ForMatchedMethod(this.methodGraphCompiler, this.typePoolResolver, this.strict, this.failIfNoMatch, this.replacementFactory, matcher);
    }
    
    public WithoutSpecification constructor(final ElementMatcher<? super MethodDescription> matcher) {
        return this.invokable(ElementMatchers.isConstructor().and((ElementMatcher<? super Object>)matcher));
    }
    
    public WithoutSpecification invokable(final ElementMatcher<? super MethodDescription> matcher) {
        return new WithoutSpecification.ForMatchedMethod(this.methodGraphCompiler, this.typePoolResolver, this.strict, this.failIfNoMatch, this.replacementFactory, matcher);
    }
    
    public MemberSubstitution with(final MethodGraph.Compiler methodGraphCompiler) {
        return new MemberSubstitution(methodGraphCompiler, this.typePoolResolver, this.strict, this.failIfNoMatch, this.replacementFactory);
    }
    
    public MemberSubstitution with(final TypePoolResolver typePoolResolver) {
        return new MemberSubstitution(this.methodGraphCompiler, typePoolResolver, this.strict, this.failIfNoMatch, this.replacementFactory);
    }
    
    public MemberSubstitution failIfNoMatch(final boolean failIfNoMatch) {
        return new MemberSubstitution(this.methodGraphCompiler, this.typePoolResolver, this.strict, failIfNoMatch, this.replacementFactory);
    }
    
    public AsmVisitorWrapper.ForDeclaredMethods on(final ElementMatcher<? super MethodDescription> matcher) {
        return new AsmVisitorWrapper.ForDeclaredMethods().invokable(matcher, this);
    }
    
    public MethodVisitor wrap(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final MethodVisitor methodVisitor, final Implementation.Context implementationContext, TypePool typePool, final int writerFlags, final int readerFlags) {
        typePool = this.typePoolResolver.resolve(instrumentedType, instrumentedMethod, typePool);
        return new SubstitutingMethodVisitor(methodVisitor, instrumentedType, instrumentedMethod, this.methodGraphCompiler, this.strict, this.failIfNoMatch, this.replacementFactory.make(instrumentedType, instrumentedMethod, typePool), implementationContext, typePool, implementationContext.getClassFileVersion().isAtLeast(ClassFileVersion.JAVA_V11));
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.strict == ((MemberSubstitution)o).strict && this.failIfNoMatch == ((MemberSubstitution)o).failIfNoMatch && this.methodGraphCompiler.equals(((MemberSubstitution)o).methodGraphCompiler) && this.typePoolResolver.equals(((MemberSubstitution)o).typePoolResolver) && this.replacementFactory.equals(((MemberSubstitution)o).replacementFactory));
    }
    
    @Override
    public int hashCode() {
        return ((((this.getClass().hashCode() * 31 + this.methodGraphCompiler.hashCode()) * 31 + this.typePoolResolver.hashCode()) * 31 + (this.strict ? 1 : 0)) * 31 + (this.failIfNoMatch ? 1 : 0)) * 31 + this.replacementFactory.hashCode();
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public abstract static class WithoutSpecification
    {
        protected final MethodGraph.Compiler methodGraphCompiler;
        protected final TypePoolResolver typePoolResolver;
        protected final boolean strict;
        protected final boolean failIfNoMatch;
        protected final Replacement.Factory replacementFactory;
        
        protected WithoutSpecification(final MethodGraph.Compiler methodGraphCompiler, final TypePoolResolver typePoolResolver, final boolean strict, final boolean failIfNoMatch, final Replacement.Factory replacementFactory) {
            this.methodGraphCompiler = methodGraphCompiler;
            this.typePoolResolver = typePoolResolver;
            this.strict = strict;
            this.failIfNoMatch = failIfNoMatch;
            this.replacementFactory = replacementFactory;
        }
        
        public MemberSubstitution stub() {
            return this.replaceWith(Substitution.Stubbing.INSTANCE);
        }
        
        public MemberSubstitution replaceWithConstant(final Object value) {
            final ConstantValue constant = ConstantValue.Simple.wrap(value);
            return this.replaceWith(new Substitution.ForValue(constant.toStackManipulation(), constant.getTypeDescription().asGenericType()));
        }
        
        public MemberSubstitution replaceWith(final Field field) {
            return this.replaceWith(new FieldDescription.ForLoadedField(field));
        }
        
        public MemberSubstitution replaceWith(final FieldDescription fieldDescription) {
            return this.replaceWith(new Substitution.ForFieldAccess.OfGivenField(fieldDescription));
        }
        
        public MemberSubstitution replaceWithField(final ElementMatcher<? super FieldDescription> matcher) {
            return this.replaceWith(new Substitution.ForFieldAccess.OfMatchedField(matcher));
        }
        
        public MemberSubstitution replaceWith(final Method method) {
            return this.replaceWith(new MethodDescription.ForLoadedMethod(method));
        }
        
        public MemberSubstitution replaceWith(final MethodDescription methodDescription) {
            if (!methodDescription.isMethod()) {
                throw new IllegalArgumentException("Cannot use " + methodDescription + " as a replacement");
            }
            return this.replaceWith(new Substitution.ForMethodInvocation.OfGivenMethod(methodDescription));
        }
        
        public MemberSubstitution replaceWithMethod(final ElementMatcher<? super MethodDescription> matcher) {
            return this.replaceWithMethod(matcher, this.methodGraphCompiler);
        }
        
        public MemberSubstitution replaceWithMethod(final ElementMatcher<? super MethodDescription> matcher, final MethodGraph.Compiler methodGraphCompiler) {
            return this.replaceWith(new Substitution.ForMethodInvocation.OfMatchedMethod(matcher, methodGraphCompiler));
        }
        
        public MemberSubstitution replaceWithInstrumentedMethod() {
            return this.replaceWith(Substitution.ForMethodInvocation.OfInstrumentedMethod.INSTANCE);
        }
        
        public MemberSubstitution replaceWithChain(final Substitution.Chain.Step.Factory... step) {
            return this.replaceWithChain(Arrays.asList(step));
        }
        
        public MemberSubstitution replaceWithChain(final List<? extends Substitution.Chain.Step.Factory> steps) {
            return this.replaceWith(Substitution.Chain.withDefaultAssigner().executing(steps));
        }
        
        public abstract MemberSubstitution replaceWith(final Substitution.Factory p0);
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.strict == ((WithoutSpecification)o).strict && this.failIfNoMatch == ((WithoutSpecification)o).failIfNoMatch && this.methodGraphCompiler.equals(((WithoutSpecification)o).methodGraphCompiler) && this.typePoolResolver.equals(((WithoutSpecification)o).typePoolResolver) && this.replacementFactory.equals(((WithoutSpecification)o).replacementFactory));
        }
        
        @Override
        public int hashCode() {
            return ((((this.getClass().hashCode() * 31 + this.methodGraphCompiler.hashCode()) * 31 + this.typePoolResolver.hashCode()) * 31 + (this.strict ? 1 : 0)) * 31 + (this.failIfNoMatch ? 1 : 0)) * 31 + this.replacementFactory.hashCode();
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class ForMatchedByteCodeElement extends WithoutSpecification
        {
            private final ElementMatcher<? super ByteCodeElement.Member> matcher;
            
            protected ForMatchedByteCodeElement(final MethodGraph.Compiler methodGraphCompiler, final TypePoolResolver typePoolResolver, final boolean strict, final boolean failIfNoMatch, final Replacement.Factory replacementFactory, final ElementMatcher<? super ByteCodeElement.Member> matcher) {
                super(methodGraphCompiler, typePoolResolver, strict, failIfNoMatch, replacementFactory);
                this.matcher = matcher;
            }
            
            @Override
            public MemberSubstitution replaceWith(final Substitution.Factory substitutionFactory) {
                return new MemberSubstitution(this.methodGraphCompiler, this.typePoolResolver, this.strict, this.failIfNoMatch, new Replacement.Factory.Compound(new Replacement.Factory[] { this.replacementFactory, Replacement.ForElementMatchers.Factory.of(this.matcher, substitutionFactory) }));
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.matcher.equals(((ForMatchedByteCodeElement)o).matcher)));
            }
            
            @Override
            public int hashCode() {
                return super.hashCode() * 31 + this.matcher.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForMatchedField extends WithoutSpecification
        {
            private final ElementMatcher<? super FieldDescription> matcher;
            private final boolean matchRead;
            private final boolean matchWrite;
            
            protected ForMatchedField(final MethodGraph.Compiler methodGraphCompiler, final TypePoolResolver typePoolResolver, final boolean strict, final boolean failIfNoMatch, final Replacement.Factory replacementFactory, final ElementMatcher<? super FieldDescription> matcher) {
                this(methodGraphCompiler, typePoolResolver, strict, failIfNoMatch, replacementFactory, matcher, true, true);
            }
            
            protected ForMatchedField(final MethodGraph.Compiler methodGraphCompiler, final TypePoolResolver typePoolResolver, final boolean strict, final boolean failIfNoMatch, final Replacement.Factory replacementFactory, final ElementMatcher<? super FieldDescription> matcher, final boolean matchRead, final boolean matchWrite) {
                super(methodGraphCompiler, typePoolResolver, strict, failIfNoMatch, replacementFactory);
                this.matcher = matcher;
                this.matchRead = matchRead;
                this.matchWrite = matchWrite;
            }
            
            public WithoutSpecification onRead() {
                return new ForMatchedField(this.methodGraphCompiler, this.typePoolResolver, this.strict, this.failIfNoMatch, this.replacementFactory, this.matcher, true, false);
            }
            
            public WithoutSpecification onWrite() {
                return new ForMatchedField(this.methodGraphCompiler, this.typePoolResolver, this.strict, this.failIfNoMatch, this.replacementFactory, this.matcher, false, true);
            }
            
            @Override
            public MemberSubstitution replaceWith(final Substitution.Factory substitutionFactory) {
                return new MemberSubstitution(this.methodGraphCompiler, this.typePoolResolver, this.strict, this.failIfNoMatch, new Replacement.Factory.Compound(new Replacement.Factory[] { this.replacementFactory, Replacement.ForElementMatchers.Factory.ofField(this.matcher, this.matchRead, this.matchWrite, substitutionFactory) }));
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.matchRead == ((ForMatchedField)o).matchRead && this.matchWrite == ((ForMatchedField)o).matchWrite && this.matcher.equals(((ForMatchedField)o).matcher)));
            }
            
            @Override
            public int hashCode() {
                return ((super.hashCode() * 31 + this.matcher.hashCode()) * 31 + (this.matchRead ? 1 : 0)) * 31 + (this.matchWrite ? 1 : 0);
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForMatchedMethod extends WithoutSpecification
        {
            private final ElementMatcher<? super MethodDescription> matcher;
            private final boolean includeVirtualCalls;
            private final boolean includeSuperCalls;
            
            protected ForMatchedMethod(final MethodGraph.Compiler methodGraphCompiler, final TypePoolResolver typePoolResolver, final boolean strict, final boolean failIfNoMatch, final Replacement.Factory replacementFactory, final ElementMatcher<? super MethodDescription> matcher) {
                this(methodGraphCompiler, typePoolResolver, strict, failIfNoMatch, replacementFactory, matcher, true, true);
            }
            
            protected ForMatchedMethod(final MethodGraph.Compiler methodGraphCompiler, final TypePoolResolver typePoolResolver, final boolean strict, final boolean failIfNoMatch, final Replacement.Factory replacementFactory, final ElementMatcher<? super MethodDescription> matcher, final boolean includeVirtualCalls, final boolean includeSuperCalls) {
                super(methodGraphCompiler, typePoolResolver, strict, failIfNoMatch, replacementFactory);
                this.matcher = matcher;
                this.includeVirtualCalls = includeVirtualCalls;
                this.includeSuperCalls = includeSuperCalls;
            }
            
            public WithoutSpecification onVirtualCall() {
                return new ForMatchedMethod(this.methodGraphCompiler, this.typePoolResolver, this.strict, this.failIfNoMatch, this.replacementFactory, ElementMatchers.isVirtual().and((ElementMatcher<? super Object>)this.matcher), true, false);
            }
            
            public WithoutSpecification onSuperCall() {
                return new ForMatchedMethod(this.methodGraphCompiler, this.typePoolResolver, this.strict, this.failIfNoMatch, this.replacementFactory, ElementMatchers.isVirtual().and((ElementMatcher<? super Object>)this.matcher), false, true);
            }
            
            @Override
            public MemberSubstitution replaceWith(final Substitution.Factory substitutionFactory) {
                return new MemberSubstitution(this.methodGraphCompiler, this.typePoolResolver, this.strict, this.failIfNoMatch, new Replacement.Factory.Compound(new Replacement.Factory[] { this.replacementFactory, Replacement.ForElementMatchers.Factory.ofMethod(this.matcher, this.includeVirtualCalls, this.includeSuperCalls, substitutionFactory) }));
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.includeVirtualCalls == ((ForMatchedMethod)o).includeVirtualCalls && this.includeSuperCalls == ((ForMatchedMethod)o).includeSuperCalls && this.matcher.equals(((ForMatchedMethod)o).matcher)));
            }
            
            @Override
            public int hashCode() {
                return ((super.hashCode() * 31 + this.matcher.hashCode()) * 31 + (this.includeVirtualCalls ? 1 : 0)) * 31 + (this.includeSuperCalls ? 1 : 0);
            }
        }
    }
    
    protected static class SubstitutingMethodVisitor extends LocalVariableAwareMethodVisitor
    {
        private final TypeDescription instrumentedType;
        private final MethodDescription instrumentedMethod;
        private final MethodGraph.Compiler methodGraphCompiler;
        private final boolean strict;
        private final boolean failIfNoMatch;
        private final Replacement replacement;
        private final Implementation.Context implementationContext;
        private final TypePool typePool;
        private final boolean virtualPrivateCalls;
        private int stackSizeBuffer;
        private int localVariableExtension;
        private boolean matched;
        
        protected SubstitutingMethodVisitor(final MethodVisitor methodVisitor, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final MethodGraph.Compiler methodGraphCompiler, final boolean strict, final boolean failIfNoMatch, final Replacement replacement, final Implementation.Context implementationContext, final TypePool typePool, final boolean virtualPrivateCalls) {
            super(methodVisitor, instrumentedMethod);
            this.instrumentedType = instrumentedType;
            this.instrumentedMethod = instrumentedMethod;
            this.methodGraphCompiler = methodGraphCompiler;
            this.strict = strict;
            this.failIfNoMatch = failIfNoMatch;
            this.replacement = replacement;
            this.implementationContext = implementationContext;
            this.typePool = typePool;
            this.virtualPrivateCalls = virtualPrivateCalls;
            this.stackSizeBuffer = 0;
            this.localVariableExtension = 0;
        }
        
        @Override
        public void visitFieldInsn(final int opcode, final String owner, final String internalName, final String descriptor) {
            final TypePool.Resolution resolution = this.typePool.describe(owner.replace('/', '.'));
            if (resolution.isResolved()) {
                final Iterator<TypeDefinition> iterator = resolution.resolve().iterator();
                FieldList<?> candidates;
                do {
                    candidates = iterator.next().getDeclaredFields().filter(this.strict ? ElementMatchers.named(internalName).and((ElementMatcher<? super Object>)ElementMatchers.hasDescriptor(descriptor)) : ElementMatchers.failSafe(ElementMatchers.named(internalName).and((ElementMatcher<? super Object>)ElementMatchers.hasDescriptor(descriptor))));
                } while (iterator.hasNext() && candidates.isEmpty());
                if (!candidates.isEmpty()) {
                    final Replacement.Binding binding = this.replacement.bind(this.instrumentedType, this.instrumentedMethod, resolution.resolve(), candidates.getOnly(), opcode == 181 || opcode == 179);
                    if (binding.isBound()) {
                        TypeList.Generic parameters = null;
                        TypeDescription.Generic result = null;
                        boolean read = false;
                        switch (opcode) {
                            case 181: {
                                parameters = new TypeList.Generic.Explicit(new TypeDefinition[] { candidates.getOnly().getDeclaringType(), candidates.getOnly().getType() });
                                result = TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Void.TYPE);
                                read = false;
                                break;
                            }
                            case 179: {
                                parameters = new TypeList.Generic.Explicit(new TypeDefinition[] { candidates.getOnly().getType() });
                                result = TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Void.TYPE);
                                read = false;
                                break;
                            }
                            case 180: {
                                parameters = new TypeList.Generic.Explicit(new TypeDefinition[] { candidates.getOnly().getDeclaringType() });
                                result = candidates.getOnly().getType();
                                read = true;
                                break;
                            }
                            case 178: {
                                parameters = new TypeList.Generic.Empty();
                                result = candidates.getOnly().getType();
                                read = true;
                                break;
                            }
                            default: {
                                throw new IllegalStateException("Unexpected opcode: " + opcode);
                            }
                        }
                        this.stackSizeBuffer = Math.max(this.stackSizeBuffer, binding.make(parameters, result, read ? JavaConstant.MethodHandle.ofGetter(((ByteCodeElement.TypeDependant<FieldDescription.InDefinedShape, S>)candidates.getOnly()).asDefined()) : JavaConstant.MethodHandle.ofSetter(((ByteCodeElement.TypeDependant<FieldDescription.InDefinedShape, S>)candidates.getOnly()).asDefined()), read ? FieldAccess.forField(candidates.getOnly()).read() : FieldAccess.forField(candidates.getOnly()).write(), this.getFreeOffset()).apply(new LocalVariableTracingMethodVisitor(this.mv), this.implementationContext).getMaximalSize());
                        this.matched = true;
                        return;
                    }
                }
                else if (this.strict) {
                    throw new IllegalStateException("Could not resolve " + owner.replace('/', '.') + "." + internalName + descriptor + " using " + this.typePool);
                }
            }
            else if (this.strict) {
                throw new IllegalStateException("Could not resolve " + owner.replace('/', '.') + " using " + this.typePool);
            }
            super.visitFieldInsn(opcode, owner, internalName, descriptor);
        }
        
        @Override
        public void visitMethodInsn(final int opcode, final String owner, final String internalName, final String descriptor, final boolean isInterface) {
            final TypePool.Resolution resolution = this.typePool.describe(owner.replace('/', '.'));
            if (resolution.isResolved()) {
                MethodList<?> candidates;
                if (opcode == 183 && internalName.equals("<init>")) {
                    candidates = resolution.resolve().getDeclaredMethods().filter(this.strict ? ElementMatchers.isConstructor().and((ElementMatcher<? super Object>)ElementMatchers.hasDescriptor(descriptor)) : ElementMatchers.failSafe(ElementMatchers.isConstructor().and((ElementMatcher<? super Object>)ElementMatchers.hasDescriptor(descriptor))));
                }
                else if (opcode == 184) {
                    final Iterator<TypeDefinition> iterator = resolution.resolve().iterator();
                    do {
                        candidates = iterator.next().getDeclaredMethods().filter(this.strict ? ElementMatchers.named(internalName).and((ElementMatcher<? super Object>)ElementMatchers.hasDescriptor(descriptor)) : ElementMatchers.failSafe(ElementMatchers.named(internalName).and((ElementMatcher<? super Object>)ElementMatchers.hasDescriptor(descriptor))));
                    } while (iterator.hasNext() && candidates.isEmpty());
                }
                else if (opcode == 183) {
                    candidates = resolution.resolve().getDeclaredMethods().filter(this.strict ? ElementMatchers.named(internalName).and((ElementMatcher<? super Object>)ElementMatchers.hasDescriptor(descriptor)) : ElementMatchers.failSafe(ElementMatchers.named(internalName).and((ElementMatcher<? super Object>)ElementMatchers.hasDescriptor(descriptor))));
                }
                else if (this.virtualPrivateCalls) {
                    candidates = resolution.resolve().getDeclaredMethods().filter(this.strict ? ElementMatchers.isPrivate().and(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.isStatic())).and(ElementMatchers.named(internalName).and((ElementMatcher<? super Object>)ElementMatchers.hasDescriptor(descriptor))) : ElementMatchers.failSafe(ElementMatchers.isPrivate().and(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.isStatic())).and(ElementMatchers.named(internalName).and((ElementMatcher<? super Object>)ElementMatchers.hasDescriptor(descriptor)))));
                    if (candidates.isEmpty()) {
                        candidates = this.methodGraphCompiler.compile((TypeDefinition)resolution.resolve(), this.instrumentedType).listNodes().asMethodList().filter(this.strict ? ElementMatchers.named(internalName).and((ElementMatcher<? super Object>)ElementMatchers.hasDescriptor(descriptor)) : ElementMatchers.failSafe(ElementMatchers.named(internalName).and((ElementMatcher<? super Object>)ElementMatchers.hasDescriptor(descriptor))));
                    }
                }
                else {
                    candidates = this.methodGraphCompiler.compile((TypeDefinition)resolution.resolve(), this.instrumentedType).listNodes().asMethodList().filter(this.strict ? ElementMatchers.named(internalName).and((ElementMatcher<? super Object>)ElementMatchers.hasDescriptor(descriptor)) : ElementMatchers.failSafe(ElementMatchers.named(internalName).and((ElementMatcher<? super Object>)ElementMatchers.hasDescriptor(descriptor))));
                }
                if (!candidates.isEmpty()) {
                    final Replacement.Binding binding = this.replacement.bind(this.instrumentedType, this.instrumentedMethod, resolution.resolve(), candidates.getOnly(), Replacement.InvocationType.of(opcode, candidates.getOnly()));
                    if (binding.isBound()) {
                        final StackManipulation.Size size = binding.make((candidates.getOnly().isStatic() || candidates.getOnly().isConstructor()) ? candidates.getOnly().getParameters().asTypeList() : new TypeList.Generic.Explicit(CompoundList.of(resolution.resolve(), (List<? extends TypeDescription>)candidates.getOnly().getParameters().asTypeList())), candidates.getOnly().isConstructor() ? candidates.getOnly().getDeclaringType().asGenericType() : candidates.getOnly().getReturnType(), (opcode == 183 && candidates.getOnly().isMethod() && !candidates.getOnly().isPrivate()) ? JavaConstant.MethodHandle.ofSpecial(((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)candidates.getOnly()).asDefined(), resolution.resolve()) : JavaConstant.MethodHandle.of(((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)candidates.getOnly()).asDefined()), (opcode == 183 && candidates.getOnly().isMethod() && !candidates.getOnly().isPrivate()) ? MethodInvocation.invoke(candidates.getOnly()).special(resolution.resolve()) : MethodInvocation.invoke(candidates.getOnly()), this.getFreeOffset()).apply(new LocalVariableTracingMethodVisitor(this.mv), this.implementationContext);
                        if (candidates.getOnly().isConstructor()) {
                            this.stackSizeBuffer = Math.max(this.stackSizeBuffer, size.getMaximalSize() + 2);
                            this.stackSizeBuffer = Math.max(this.stackSizeBuffer, new StackManipulation.Compound(new StackManipulation[] { Duplication.SINGLE.flipOver(TypeDescription.ForLoadedType.of(Object.class)), Removal.SINGLE, Removal.SINGLE, Duplication.SINGLE.flipOver(TypeDescription.ForLoadedType.of(Object.class)), Removal.SINGLE, Removal.SINGLE }).apply(this.mv, this.implementationContext).getMaximalSize() + StackSize.SINGLE.getSize());
                        }
                        else {
                            this.stackSizeBuffer = Math.max(this.stackSizeBuffer, size.getMaximalSize());
                        }
                        this.matched = true;
                        return;
                    }
                }
                else if (this.strict) {
                    throw new IllegalStateException("Could not resolve " + owner.replace('/', '.') + "." + internalName + descriptor + " using " + this.typePool);
                }
            }
            else if (this.strict) {
                throw new IllegalStateException("Could not resolve " + owner.replace('/', '.') + " using " + this.typePool);
            }
            super.visitMethodInsn(opcode, owner, internalName, descriptor, isInterface);
        }
        
        @Override
        public void visitMaxs(final int stackSize, final int localVariableLength) {
            if (this.failIfNoMatch && !this.matched) {
                throw new IllegalStateException("No substitution found within " + this.instrumentedMethod + " of " + this.instrumentedType);
            }
            super.visitMaxs(stackSize + this.stackSizeBuffer, Math.max(this.localVariableExtension, localVariableLength));
        }
        
        private class LocalVariableTracingMethodVisitor extends MethodVisitor
        {
            private LocalVariableTracingMethodVisitor(final MethodVisitor methodVisitor) {
                super(OpenedClassReader.ASM_API, methodVisitor);
            }
            
            @SuppressFBWarnings(value = { "SF_SWITCH_NO_DEFAULT" }, justification = "No action required on default option.")
            @Override
            public void visitVarInsn(final int opcode, final int offset) {
                switch (opcode) {
                    case 54:
                    case 56:
                    case 58: {
                        SubstitutingMethodVisitor.this.localVariableExtension = Math.max(SubstitutingMethodVisitor.this.localVariableExtension, offset + 1);
                        break;
                    }
                    case 55:
                    case 57: {
                        SubstitutingMethodVisitor.this.localVariableExtension = Math.max(SubstitutingMethodVisitor.this.localVariableExtension, offset + 2);
                        break;
                    }
                }
                super.visitVarInsn(opcode, offset);
            }
        }
    }
    
    public enum Source
    {
        SUBSTITUTED_ELEMENT {
            @Override
            protected ByteCodeElement.Member element(final ByteCodeElement.Member original, final MethodDescription instrumentedMethod) {
                return original;
            }
            
            @MaybeNull
            @Override
            protected Value self(final TypeList.Generic parameters, final Map<Integer, Integer> offsets, final ByteCodeElement.Member original, final MethodDescription instrumentedMethod) {
                return original.isStatic() ? null : new Value(parameters.get(0), offsets.get(0));
            }
            
            @MaybeNull
            @Override
            protected Value argument(final int index, final TypeList.Generic parameters, final Map<Integer, Integer> offsets, final ByteCodeElement.Member original, final MethodDescription instrumentedMethod) {
                return (index < parameters.size() - (original.isStatic() ? 0 : 1)) ? new Value(parameters.get(index + (original.isStatic() ? 0 : 1)), offsets.get(index + (original.isStatic() ? 0 : 1))) : null;
            }
            
            @Override
            protected List<Value> arguments(final boolean includesSelf, final TypeList.Generic parameters, final Map<Integer, Integer> offsets, final ByteCodeElement.Member original, final MethodDescription instrumentedMethod) {
                final List<Value> values = new ArrayList<Value>(parameters.size() - ((!includesSelf && !original.isStatic()) ? 1 : 0));
                for (int index = (!original.isStatic() && !includesSelf) ? 1 : 0; index < parameters.size(); ++index) {
                    values.add(new Value(parameters.get(index), offsets.get(index)));
                }
                return values;
            }
            
            @Override
            protected JavaConstant.MethodHandle handle(final JavaConstant.MethodHandle methodHandle, final MethodDescription instrumentedMethod) {
                return methodHandle;
            }
            
            @Override
            protected boolean isRepresentable(final Substitution.Chain.Step.ForDelegation.OffsetMapping.ForOrigin.Sort sort, final ByteCodeElement.Member original, final MethodDescription instrumentedMethod) {
                return sort.isRepresentable(original);
            }
            
            @Override
            protected StackManipulation resolve(final Substitution.Chain.Step.ForDelegation.OffsetMapping.ForOrigin.Sort sort, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result, final MethodDescription instrumentedMethod) {
                return sort.resolve(original, parameters.asErasures(), result.asErasure());
            }
        }, 
        ENCLOSING_METHOD {
            @Override
            protected ByteCodeElement.Member element(final ByteCodeElement.Member original, final MethodDescription instrumentedMethod) {
                return instrumentedMethod;
            }
            
            @MaybeNull
            @Override
            protected Value self(final TypeList.Generic parameters, final Map<Integer, Integer> offsets, final ByteCodeElement.Member original, final MethodDescription instrumentedMethod) {
                return instrumentedMethod.isStatic() ? null : new Value(instrumentedMethod.getDeclaringType().asGenericType(), 0);
            }
            
            @MaybeNull
            @Override
            protected Value argument(final int index, final TypeList.Generic parameters, final Map<Integer, Integer> offsets, final ByteCodeElement.Member original, final MethodDescription instrumentedMethod) {
                if (index < instrumentedMethod.getParameters().size()) {
                    final ParameterDescription parameterDescription = instrumentedMethod.getParameters().get(index);
                    return new Value(parameterDescription.getType(), parameterDescription.getOffset());
                }
                return null;
            }
            
            @Override
            protected List<Value> arguments(final boolean includesSelf, final TypeList.Generic parameters, final Map<Integer, Integer> offsets, final ByteCodeElement.Member original, final MethodDescription instrumentedMethod) {
                List<Value> values;
                if (includesSelf && !instrumentedMethod.isStatic()) {
                    values = new ArrayList<Value>(instrumentedMethod.getParameters().size() + 1);
                    values.add(new Value(instrumentedMethod.getDeclaringType().asGenericType(), 0));
                }
                else {
                    values = new ArrayList<Value>(instrumentedMethod.getParameters().size());
                }
                for (final ParameterDescription parameterDescription : instrumentedMethod.getParameters()) {
                    values.add(new Value(parameterDescription.getType(), parameterDescription.getOffset()));
                }
                return values;
            }
            
            @Override
            protected JavaConstant.MethodHandle handle(final JavaConstant.MethodHandle methodHandle, final MethodDescription instrumentedMethod) {
                return JavaConstant.MethodHandle.of(((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)instrumentedMethod).asDefined());
            }
            
            @Override
            protected boolean isRepresentable(final Substitution.Chain.Step.ForDelegation.OffsetMapping.ForOrigin.Sort sort, final ByteCodeElement.Member original, final MethodDescription instrumentedMethod) {
                return sort.isRepresentable(instrumentedMethod);
            }
            
            @Override
            protected StackManipulation resolve(final Substitution.Chain.Step.ForDelegation.OffsetMapping.ForOrigin.Sort sort, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result, final MethodDescription instrumentedMethod) {
                return sort.resolve(instrumentedMethod, (instrumentedMethod.isStatic() || instrumentedMethod.isConstructor()) ? instrumentedMethod.getParameters().asTypeList().asErasures() : CompoundList.of(instrumentedMethod.getDeclaringType().asErasure(), instrumentedMethod.getParameters().asTypeList().asErasures()), instrumentedMethod.isConstructor() ? instrumentedMethod.getDeclaringType().asErasure() : instrumentedMethod.getReturnType().asErasure());
            }
        };
        
        protected abstract ByteCodeElement.Member element(final ByteCodeElement.Member p0, final MethodDescription p1);
        
        @MaybeNull
        protected abstract Value self(final TypeList.Generic p0, final Map<Integer, Integer> p1, final ByteCodeElement.Member p2, final MethodDescription p3);
        
        @MaybeNull
        protected abstract Value argument(final int p0, final TypeList.Generic p1, final Map<Integer, Integer> p2, final ByteCodeElement.Member p3, final MethodDescription p4);
        
        protected abstract List<Value> arguments(final boolean p0, final TypeList.Generic p1, final Map<Integer, Integer> p2, final ByteCodeElement.Member p3, final MethodDescription p4);
        
        protected abstract JavaConstant.MethodHandle handle(final JavaConstant.MethodHandle p0, final MethodDescription p1);
        
        protected abstract boolean isRepresentable(final Substitution.Chain.Step.ForDelegation.OffsetMapping.ForOrigin.Sort p0, final ByteCodeElement.Member p1, final MethodDescription p2);
        
        protected abstract StackManipulation resolve(final Substitution.Chain.Step.ForDelegation.OffsetMapping.ForOrigin.Sort p0, final ByteCodeElement.Member p1, final TypeList.Generic p2, final TypeDescription.Generic p3, final MethodDescription p4);
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class Value
        {
            private final TypeDescription.Generic typeDescription;
            private final int offset;
            
            protected Value(final TypeDescription.Generic typeDescription, final int offset) {
                this.typeDescription = typeDescription;
                this.offset = offset;
            }
            
            protected TypeDescription.Generic getTypeDescription() {
                return this.typeDescription;
            }
            
            protected int getOffset() {
                return this.offset;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.offset == ((Value)o).offset && this.typeDescription.equals(((Value)o).typeDescription));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.typeDescription.hashCode()) * 31 + this.offset;
            }
        }
    }
    
    public interface Substitution
    {
        StackManipulation resolve(final TypeDescription p0, final ByteCodeElement.Member p1, final TypeList.Generic p2, final TypeDescription.Generic p3, final JavaConstant.MethodHandle p4, final StackManipulation p5, final int p6);
        
        public enum Stubbing implements Substitution, Factory
        {
            INSTANCE;
            
            public Substitution make(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final TypePool typePool) {
                return this;
            }
            
            public StackManipulation resolve(final TypeDescription receiver, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result, final JavaConstant.MethodHandle methodHandle, final StackManipulation stackManipulation, final int freeOffset) {
                final List<StackManipulation> stackManipulations = new ArrayList<StackManipulation>(parameters.size());
                for (int index = parameters.size() - 1; index >= 0; --index) {
                    stackManipulations.add(Removal.of(((List<TypeDefinition>)parameters).get(index)));
                }
                return new StackManipulation.Compound(CompoundList.of(stackManipulations, DefaultValue.of(result.asErasure())));
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForValue implements Substitution, Factory
        {
            private final StackManipulation stackManipulation;
            private final TypeDescription.Generic typeDescription;
            
            public ForValue(final StackManipulation stackManipulation, final TypeDescription.Generic typeDescription) {
                this.stackManipulation = stackManipulation;
                this.typeDescription = typeDescription;
            }
            
            public Substitution make(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final TypePool typePool) {
                return this;
            }
            
            public StackManipulation resolve(final TypeDescription receiver, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result, final JavaConstant.MethodHandle methodHandle, final StackManipulation stackManipulation, final int freeOffset) {
                final List<StackManipulation> stackManipulations = new ArrayList<StackManipulation>(parameters.size());
                for (int index = parameters.size() - 1; index >= 0; --index) {
                    stackManipulations.add(Removal.of(((List<TypeDefinition>)parameters).get(index)));
                }
                if (!this.typeDescription.asErasure().isAssignableTo(result.asErasure())) {
                    throw new IllegalStateException("Cannot assign " + this.typeDescription + " to " + result);
                }
                return new StackManipulation.Compound(CompoundList.of(stackManipulations, this.stackManipulation));
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.stackManipulation.equals(((ForValue)o).stackManipulation) && this.typeDescription.equals(((ForValue)o).typeDescription));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.stackManipulation.hashCode()) * 31 + this.typeDescription.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForFieldAccess implements Substitution
        {
            private final TypeDescription instrumentedType;
            private final FieldResolver fieldResolver;
            
            public ForFieldAccess(final TypeDescription instrumentedType, final FieldResolver fieldResolver) {
                this.instrumentedType = instrumentedType;
                this.fieldResolver = fieldResolver;
            }
            
            @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming declaring type for type member.")
            public StackManipulation resolve(final TypeDescription receiver, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result, final JavaConstant.MethodHandle methodHandle, final StackManipulation stackManipulation, final int freeOffset) {
                final FieldDescription fieldDescription = this.fieldResolver.resolve(receiver, original, parameters, result);
                if (!fieldDescription.isAccessibleTo(this.instrumentedType)) {
                    throw new IllegalStateException(this.instrumentedType + " cannot access " + fieldDescription);
                }
                if (result.represents(Void.TYPE)) {
                    if (parameters.size() != (fieldDescription.isStatic() ? 1 : 2)) {
                        throw new IllegalStateException("Cannot set " + fieldDescription + " with " + parameters);
                    }
                    if (!fieldDescription.isStatic() && !parameters.get(0).asErasure().isAssignableTo(fieldDescription.getDeclaringType().asErasure())) {
                        throw new IllegalStateException("Cannot set " + fieldDescription + " on " + ((List<Object>)parameters).get(0));
                    }
                    if (!parameters.get(fieldDescription.isStatic() ? 0 : 1).asErasure().isAssignableTo(fieldDescription.getType().asErasure())) {
                        throw new IllegalStateException("Cannot set " + fieldDescription + " to " + ((List<Object>)parameters).get((int)(fieldDescription.isStatic() ? 0 : 1)));
                    }
                    return FieldAccess.forField(fieldDescription).write();
                }
                else {
                    if (parameters.size() != (fieldDescription.isStatic() ? 0 : 1)) {
                        throw new IllegalStateException("Cannot set " + fieldDescription + " with " + parameters);
                    }
                    if (!fieldDescription.isStatic() && !parameters.get(0).asErasure().isAssignableTo(fieldDescription.getDeclaringType().asErasure())) {
                        throw new IllegalStateException("Cannot get " + fieldDescription + " on " + ((List<Object>)parameters).get(0));
                    }
                    if (!fieldDescription.getType().asErasure().isAssignableTo(result.asErasure())) {
                        throw new IllegalStateException("Cannot get " + fieldDescription + " as " + result);
                    }
                    return FieldAccess.forField(fieldDescription).read();
                }
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedType.equals(((ForFieldAccess)o).instrumentedType) && this.fieldResolver.equals(((ForFieldAccess)o).fieldResolver));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.fieldResolver.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class OfGivenField implements Factory
            {
                private final FieldDescription fieldDescription;
                
                public OfGivenField(final FieldDescription fieldDescription) {
                    this.fieldDescription = fieldDescription;
                }
                
                public Substitution make(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final TypePool typePool) {
                    return new ForFieldAccess(instrumentedType, new FieldResolver.Simple(this.fieldDescription));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.fieldDescription.equals(((OfGivenField)o).fieldDescription));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.fieldDescription.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class OfMatchedField implements Factory
            {
                private final ElementMatcher<? super FieldDescription> matcher;
                
                public OfMatchedField(final ElementMatcher<? super FieldDescription> matcher) {
                    this.matcher = matcher;
                }
                
                public Substitution make(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final TypePool typePool) {
                    return new ForFieldAccess(instrumentedType, new FieldResolver.ForElementMatcher(instrumentedType, this.matcher));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.matcher.equals(((OfMatchedField)o).matcher));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.matcher.hashCode();
                }
            }
            
            public interface FieldResolver
            {
                FieldDescription resolve(final TypeDescription p0, final ByteCodeElement.Member p1, final TypeList.Generic p2, final TypeDescription.Generic p3);
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class Simple implements FieldResolver
                {
                    private final FieldDescription fieldDescription;
                    
                    public Simple(final FieldDescription fieldDescription) {
                        this.fieldDescription = fieldDescription;
                    }
                    
                    public FieldDescription resolve(final TypeDescription receiver, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result) {
                        return this.fieldDescription;
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.fieldDescription.equals(((Simple)o).fieldDescription));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.fieldDescription.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForElementMatcher implements FieldResolver
                {
                    private final TypeDescription instrumentedType;
                    private final ElementMatcher<? super FieldDescription> matcher;
                    
                    protected ForElementMatcher(final TypeDescription instrumentedType, final ElementMatcher<? super FieldDescription> matcher) {
                        this.instrumentedType = instrumentedType;
                        this.matcher = matcher;
                    }
                    
                    public FieldDescription resolve(final TypeDescription receiver, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result) {
                        if (parameters.isEmpty()) {
                            throw new IllegalStateException("Cannot substitute parameterless instruction with " + original);
                        }
                        if (parameters.get(0).isPrimitive() || parameters.get(0).isArray()) {
                            throw new IllegalStateException("Cannot access field on primitive or array type for " + original);
                        }
                        TypeDefinition current = parameters.get(0).accept((TypeDescription.Generic.Visitor<TypeDefinition>)new TypeDescription.Generic.Visitor.Substitutor.ForReplacement(this.instrumentedType));
                        do {
                            final FieldList<?> fields = current.getDeclaredFields().filter(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.isStatic()).and((ElementMatcher<? super Object>)ElementMatchers.isVisibleTo(this.instrumentedType)).and((ElementMatcher<? super Object>)this.matcher));
                            if (fields.size() == 1) {
                                return fields.getOnly();
                            }
                            if (fields.size() > 1) {
                                throw new IllegalStateException("Ambiguous field location of " + fields);
                            }
                            current = current.getSuperClass();
                        } while (current != null);
                        throw new IllegalStateException("Cannot locate field matching " + this.matcher + " on " + receiver);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedType.equals(((ForElementMatcher)o).instrumentedType) && this.matcher.equals(((ForElementMatcher)o).matcher));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.matcher.hashCode();
                    }
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForMethodInvocation implements Substitution
        {
            private final TypeDescription instrumentedType;
            private final MethodResolver methodResolver;
            
            public ForMethodInvocation(final TypeDescription instrumentedType, final MethodResolver methodResolver) {
                this.instrumentedType = instrumentedType;
                this.methodResolver = methodResolver;
            }
            
            public StackManipulation resolve(final TypeDescription receiver, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result, final JavaConstant.MethodHandle methodHandle, final StackManipulation stackManipulation, final int freeOffset) {
                final MethodDescription methodDescription = this.methodResolver.resolve(receiver, original, parameters, result);
                if (!methodDescription.isAccessibleTo(this.instrumentedType)) {
                    throw new IllegalStateException(this.instrumentedType + " cannot access " + methodDescription);
                }
                final TypeList.Generic mapped = methodDescription.isStatic() ? methodDescription.getParameters().asTypeList() : new TypeList.Generic.Explicit(CompoundList.of(methodDescription.getDeclaringType(), methodDescription.getParameters().asTypeList()));
                if (!methodDescription.getReturnType().asErasure().isAssignableTo(result.asErasure())) {
                    throw new IllegalStateException("Cannot assign return value of " + methodDescription + " to " + result);
                }
                if (mapped.size() != parameters.size()) {
                    throw new IllegalStateException("Cannot invoke " + methodDescription + " on " + parameters.size() + " parameters");
                }
                for (int index = 0; index < mapped.size(); ++index) {
                    if (!parameters.get(index).asErasure().isAssignableTo(mapped.get(index).asErasure())) {
                        throw new IllegalStateException("Cannot invoke " + methodDescription + " on parameter " + index + " of type " + ((List<Object>)parameters).get(index));
                    }
                }
                return methodDescription.isVirtual() ? MethodInvocation.invoke(methodDescription).virtual(mapped.get(0).asErasure()) : MethodInvocation.invoke(methodDescription);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedType.equals(((ForMethodInvocation)o).instrumentedType) && this.methodResolver.equals(((ForMethodInvocation)o).methodResolver));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.methodResolver.hashCode();
            }
            
            enum OfInstrumentedMethod implements Factory
            {
                INSTANCE;
                
                public Substitution make(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final TypePool typePool) {
                    return new ForMethodInvocation(instrumentedType, new MethodResolver.Simple(instrumentedMethod));
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class OfGivenMethod implements Factory
            {
                private final MethodDescription methodDescription;
                
                public OfGivenMethod(final MethodDescription methodDescription) {
                    this.methodDescription = methodDescription;
                }
                
                public Substitution make(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final TypePool typePool) {
                    return new ForMethodInvocation(instrumentedType, new MethodResolver.Simple(this.methodDescription));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.methodDescription.equals(((OfGivenMethod)o).methodDescription));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.methodDescription.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class OfMatchedMethod implements Factory
            {
                private final ElementMatcher<? super MethodDescription> matcher;
                private final MethodGraph.Compiler methodGraphCompiler;
                
                public OfMatchedMethod(final ElementMatcher<? super MethodDescription> matcher, final MethodGraph.Compiler methodGraphCompiler) {
                    this.matcher = matcher;
                    this.methodGraphCompiler = methodGraphCompiler;
                }
                
                public Substitution make(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final TypePool typePool) {
                    return new ForMethodInvocation(instrumentedType, new MethodResolver.Matching(instrumentedType, this.methodGraphCompiler, this.matcher));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.matcher.equals(((OfMatchedMethod)o).matcher) && this.methodGraphCompiler.equals(((OfMatchedMethod)o).methodGraphCompiler));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + this.methodGraphCompiler.hashCode();
                }
            }
            
            public interface MethodResolver
            {
                MethodDescription resolve(final TypeDescription p0, final ByteCodeElement.Member p1, final TypeList.Generic p2, final TypeDescription.Generic p3);
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class Simple implements MethodResolver
                {
                    private final MethodDescription methodDescription;
                    
                    public Simple(final MethodDescription methodDescription) {
                        this.methodDescription = methodDescription;
                    }
                    
                    public MethodDescription resolve(final TypeDescription receiver, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result) {
                        return this.methodDescription;
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.methodDescription.equals(((Simple)o).methodDescription));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.methodDescription.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class Matching implements MethodResolver
                {
                    private final TypeDescription instrumentedType;
                    private final MethodGraph.Compiler methodGraphCompiler;
                    private final ElementMatcher<? super MethodDescription> matcher;
                    
                    public Matching(final TypeDescription instrumentedType, final MethodGraph.Compiler methodGraphCompiler, final ElementMatcher<? super MethodDescription> matcher) {
                        this.instrumentedType = instrumentedType;
                        this.methodGraphCompiler = methodGraphCompiler;
                        this.matcher = matcher;
                    }
                    
                    public MethodDescription resolve(final TypeDescription receiver, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result) {
                        if (parameters.isEmpty()) {
                            throw new IllegalStateException("Cannot substitute parameterless instruction with " + original);
                        }
                        if (parameters.get(0).isPrimitive() || parameters.get(0).isArray()) {
                            throw new IllegalStateException("Cannot invoke method on primitive or array type for " + original);
                        }
                        final TypeDefinition typeDefinition = parameters.get(0).accept((TypeDescription.Generic.Visitor<TypeDefinition>)new TypeDescription.Generic.Visitor.Substitutor.ForReplacement(this.instrumentedType));
                        final List<MethodDescription> candidates = CompoundList.of(this.methodGraphCompiler.compile(typeDefinition, this.instrumentedType).listNodes().asMethodList().filter(this.matcher), typeDefinition.getDeclaredMethods().filter(ElementMatchers.isPrivate().and((ElementMatcher<? super Object>)ElementMatchers.isVisibleTo(this.instrumentedType)).and((ElementMatcher<? super Object>)this.matcher)));
                        if (candidates.size() == 1) {
                            return candidates.get(0);
                        }
                        throw new IllegalStateException("Not exactly one method that matches " + this.matcher + ": " + candidates);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedType.equals(((Matching)o).instrumentedType) && this.methodGraphCompiler.equals(((Matching)o).methodGraphCompiler) && this.matcher.equals(((Matching)o).matcher));
                    }
                    
                    @Override
                    public int hashCode() {
                        return ((this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.methodGraphCompiler.hashCode()) * 31 + this.matcher.hashCode();
                    }
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Chain implements Substitution
        {
            private final Assigner assigner;
            private final Assigner.Typing typing;
            private final List<Step> steps;
            
            protected Chain(final Assigner assigner, final Assigner.Typing typing, final List<Step> steps) {
                this.assigner = assigner;
                this.typing = typing;
                this.steps = steps;
            }
            
            public static Factory withDefaultAssigner() {
                return with(Assigner.DEFAULT, Assigner.Typing.STATIC);
            }
            
            public static Factory with(final Assigner assigner, final Assigner.Typing typing) {
                return new Factory(assigner, typing, Collections.emptyList());
            }
            
            public StackManipulation resolve(final TypeDescription receiver, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result, final JavaConstant.MethodHandle methodHandle, final StackManipulation stackManipulation, int freeOffset) {
                final List<StackManipulation> stackManipulations = new ArrayList<StackManipulation>(1 + parameters.size() + this.steps.size() * 2 + (result.represents(Void.TYPE) ? 0 : 2));
                final Map<Integer, Integer> offsets = new HashMap<Integer, Integer>();
                for (int index = parameters.size() - 1; index >= 0; --index) {
                    stackManipulations.add(MethodVariableAccess.of(((List<TypeDefinition>)parameters).get(index)).storeAt(freeOffset));
                    offsets.put(index, freeOffset);
                    freeOffset += parameters.get(index).getStackSize().getSize();
                }
                stackManipulations.add(DefaultValue.of(result));
                TypeDescription.Generic current = result;
                for (final Step step : this.steps) {
                    final Step.Resolution resolution = step.resolve(receiver, original, parameters, result, methodHandle, stackManipulation, current, offsets, freeOffset);
                    stackManipulations.add(resolution.getStackManipulation());
                    current = resolution.getResultType();
                }
                final StackManipulation assignment = this.assigner.assign(current, result, this.typing);
                if (!assignment.isValid()) {
                    throw new IllegalStateException("Failed to assign " + current + " to " + result);
                }
                stackManipulations.add(assignment);
                return new StackManipulation.Compound(stackManipulations);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.typing.equals(((Chain)o).typing) && this.assigner.equals(((Chain)o).assigner) && this.steps.equals(((Chain)o).steps));
            }
            
            @Override
            public int hashCode() {
                return ((this.getClass().hashCode() * 31 + this.assigner.hashCode()) * 31 + this.typing.hashCode()) * 31 + this.steps.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Factory implements Substitution.Factory
            {
                private final Assigner assigner;
                private final Assigner.Typing typing;
                private final List<Step.Factory> steps;
                
                protected Factory(final Assigner assigner, final Assigner.Typing typing, final List<Step.Factory> steps) {
                    this.assigner = assigner;
                    this.typing = typing;
                    this.steps = steps;
                }
                
                public Substitution make(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final TypePool typePool) {
                    if (this.steps.isEmpty()) {
                        return Stubbing.INSTANCE;
                    }
                    final List<Step> steps = new ArrayList<Step>(this.steps.size());
                    for (final Step.Factory step : this.steps) {
                        steps.add(step.make(this.assigner, this.typing, instrumentedType, instrumentedMethod));
                    }
                    return new Chain(this.assigner, this.typing, steps);
                }
                
                public Factory executing(final Step.Factory... step) {
                    return this.executing(Arrays.asList(step));
                }
                
                public Factory executing(final List<? extends Step.Factory> steps) {
                    return new Factory(this.assigner, this.typing, CompoundList.of((List<? extends Step.Factory>)this.steps, steps));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.typing.equals(((Factory)o).typing) && this.assigner.equals(((Factory)o).assigner) && this.steps.equals(((Factory)o).steps));
                }
                
                @Override
                public int hashCode() {
                    return ((this.getClass().hashCode() * 31 + this.assigner.hashCode()) * 31 + this.typing.hashCode()) * 31 + this.steps.hashCode();
                }
            }
            
            public interface Step
            {
                Resolution resolve(final TypeDescription p0, final ByteCodeElement.Member p1, final TypeList.Generic p2, final TypeDescription.Generic p3, final JavaConstant.MethodHandle p4, final StackManipulation p5, final TypeDescription.Generic p6, final Map<Integer, Integer> p7, final int p8);
                
                public enum OfOriginalExpression implements Step, Factory
                {
                    INSTANCE;
                    
                    public Resolution resolve(final TypeDescription receiver, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result, final JavaConstant.MethodHandle methodHandle, final StackManipulation stackManipulation, final TypeDescription.Generic current, final Map<Integer, Integer> offsets, final int freeOffset) {
                        List<StackManipulation> stackManipulations;
                        if (original instanceof MethodDescription && ((MethodDescription)original).isConstructor()) {
                            stackManipulations = new ArrayList<StackManipulation>(parameters.size() + 4);
                            stackManipulations.add(Removal.of(current));
                            stackManipulations.add(TypeCreation.of(original.getDeclaringType().asErasure()));
                            stackManipulations.add(Duplication.SINGLE);
                        }
                        else {
                            stackManipulations = new ArrayList<StackManipulation>(parameters.size() + 4);
                            stackManipulations.add(Removal.of(current));
                        }
                        for (int index = 0; index < parameters.size(); ++index) {
                            stackManipulations.add(MethodVariableAccess.of(((List<TypeDefinition>)parameters).get(index)).loadFrom(offsets.get(index)));
                        }
                        if (original instanceof MethodDescription) {
                            stackManipulations.add(stackManipulation);
                            return new Simple(new StackManipulation.Compound(stackManipulations), ((MethodDescription)original).isConstructor() ? original.getDeclaringType().asGenericType() : ((MethodDescription)original).getReturnType());
                        }
                        if (!(original instanceof FieldDescription)) {
                            throw new IllegalArgumentException("Unexpected target type: " + original);
                        }
                        if (original.isStatic()) {
                            if (parameters.isEmpty()) {
                                stackManipulations.add(stackManipulation);
                                return new Simple(new StackManipulation.Compound(stackManipulations), ((FieldDescription)original).getType());
                            }
                            stackManipulations.add(stackManipulation);
                            return new Simple(new StackManipulation.Compound(stackManipulations), TypeDefinition.Sort.describe(Void.TYPE));
                        }
                        else {
                            if (parameters.size() == 1) {
                                stackManipulations.add(FieldAccess.forField((FieldDescription)original).read());
                                return new Simple(new StackManipulation.Compound(stackManipulations), ((FieldDescription)original).getType());
                            }
                            stackManipulations.add(FieldAccess.forField((FieldDescription)original).write());
                            return new Simple(new StackManipulation.Compound(stackManipulations), TypeDefinition.Sort.describe(Void.TYPE));
                        }
                    }
                    
                    public Step make(final Assigner assigner, final Assigner.Typing typing, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                        return this;
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class Simple implements Step, Resolution, Factory
                {
                    private final StackManipulation stackManipulation;
                    private final TypeDescription.Generic resultType;
                    
                    public Simple(final StackManipulation stackManipulation, final Type resultType) {
                        this(stackManipulation, TypeDefinition.Sort.describe(resultType));
                    }
                    
                    public Simple(final StackManipulation stackManipulation, final TypeDescription.Generic resultType) {
                        this.stackManipulation = stackManipulation;
                        this.resultType = resultType;
                    }
                    
                    public static Factory of(final Object value) {
                        final ConstantValue constant = ConstantValue.Simple.wrap(value);
                        return new Simple(constant.toStackManipulation(), constant.getTypeDescription().asGenericType());
                    }
                    
                    public Step make(final Assigner assigner, final Assigner.Typing typing, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                        return this;
                    }
                    
                    public Resolution resolve(final TypeDescription receiver, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result, final JavaConstant.MethodHandle methodHandle, final StackManipulation stackManipulation, final TypeDescription.Generic current, final Map<Integer, Integer> offsets, final int freeOffset) {
                        Simple simple;
                        if (receiver.represents(Void.TYPE)) {
                            simple = this;
                        }
                        else {
                            final StackManipulation.Compound stackManipulation2;
                            simple = new Simple(stackManipulation2, this.resultType);
                            stackManipulation2 = new StackManipulation.Compound(new StackManipulation[] { Removal.of(current), this.stackManipulation });
                        }
                        return simple;
                    }
                    
                    public StackManipulation getStackManipulation() {
                        return this.stackManipulation;
                    }
                    
                    public TypeDescription.Generic getResultType() {
                        return this.resultType;
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.stackManipulation.equals(((Simple)o).stackManipulation) && this.resultType.equals(((Simple)o).resultType));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.stackManipulation.hashCode()) * 31 + this.resultType.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForAssignment implements Step
                {
                    @MaybeNull
                    @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                    private final TypeDescription.Generic result;
                    private final Assigner assigner;
                    
                    protected ForAssignment(@MaybeNull final TypeDescription.Generic result, final Assigner assigner) {
                        this.result = result;
                        this.assigner = assigner;
                    }
                    
                    public static Step.Factory castTo(final Type type) {
                        return new Factory(TypeDefinition.Sort.describe(type));
                    }
                    
                    public static Step.Factory castTo(final TypeDescription.Generic typeDescription) {
                        return new Factory(typeDescription);
                    }
                    
                    public static Step.Factory castToSubstitutionResult() {
                        return new Factory(null);
                    }
                    
                    public Resolution resolve(final TypeDescription receiver, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result, final JavaConstant.MethodHandle methodHandle, final StackManipulation stackManipulation, final TypeDescription.Generic current, final Map<Integer, Integer> offsets, final int freeOffset) {
                        final StackManipulation assignment = this.assigner.assign(current, (this.result == null) ? result : this.result, Assigner.Typing.DYNAMIC);
                        if (!assignment.isValid()) {
                            throw new IllegalStateException("Failed to assign " + current + " to " + ((this.result == null) ? result : this.result));
                        }
                        return new Simple(assignment, (this.result == null) ? result : this.result);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        if (this == o) {
                            return true;
                        }
                        if (o == null) {
                            return false;
                        }
                        if (this.getClass() != o.getClass()) {
                            return false;
                        }
                        final TypeDescription.Generic result = this.result;
                        final TypeDescription.Generic result2 = ((ForAssignment)o).result;
                        final TypeDescription.Generic generic2;
                        final TypeDescription.Generic generic = generic2 = result;
                        if (result2 != null) {
                            if (generic2 != null) {
                                if (!generic.equals(result2)) {
                                    return false;
                                }
                                return this.assigner.equals(((ForAssignment)o).assigner);
                            }
                        }
                        else if (generic2 == null) {
                            return this.assigner.equals(((ForAssignment)o).assigner);
                        }
                        return false;
                    }
                    
                    @Override
                    public int hashCode() {
                        final int n = this.getClass().hashCode() * 31;
                        final TypeDescription.Generic result = this.result;
                        if (result != null) {
                            final int n2 = n + result.hashCode();
                        }
                        return n * 31 + this.assigner.hashCode();
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance
                    protected static class Factory implements Step.Factory
                    {
                        @MaybeNull
                        @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                        private final TypeDescription.Generic result;
                        
                        protected Factory(@MaybeNull final TypeDescription.Generic result) {
                            this.result = result;
                        }
                        
                        public Step make(final Assigner assigner, final Assigner.Typing typing, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                            return new ForAssignment(this.result, assigner);
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            if (this == o) {
                                return true;
                            }
                            if (o == null) {
                                return false;
                            }
                            if (this.getClass() != o.getClass()) {
                                return false;
                            }
                            final TypeDescription.Generic result = this.result;
                            final TypeDescription.Generic result2 = ((Factory)o).result;
                            final TypeDescription.Generic generic2;
                            final TypeDescription.Generic generic = generic2 = result;
                            if (result2 != null) {
                                if (generic2 != null) {
                                    if (!generic.equals(result2)) {
                                        return false;
                                    }
                                    return true;
                                }
                            }
                            else if (generic2 == null) {
                                return true;
                            }
                            return false;
                        }
                        
                        @Override
                        public int hashCode() {
                            final int n = this.getClass().hashCode() * 31;
                            final TypeDescription.Generic result = this.result;
                            if (result != null) {
                                final int n2 = n + result.hashCode();
                            }
                            return n;
                        }
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForArgumentSubstitution implements Step
                {
                    private final StackManipulation substitution;
                    private final TypeDescription.Generic typeDescription;
                    private final int index;
                    private final Assigner assigner;
                    private final Assigner.Typing typing;
                    
                    protected ForArgumentSubstitution(final StackManipulation substitution, final TypeDescription.Generic typeDescription, final int index, final Assigner assigner, final Assigner.Typing typing) {
                        this.substitution = substitution;
                        this.typeDescription = typeDescription;
                        this.index = index;
                        this.assigner = assigner;
                        this.typing = typing;
                    }
                    
                    public static Step.Factory of(final Object value, final int index) {
                        if (index < 0) {
                            throw new IllegalArgumentException("Index cannot be negative: " + index);
                        }
                        final ConstantValue constant = ConstantValue.Simple.wrap(value);
                        return new Factory(constant.toStackManipulation(), constant.getTypeDescription().asGenericType(), index);
                    }
                    
                    public Resolution resolve(final TypeDescription receiver, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result, final JavaConstant.MethodHandle methodHandle, final StackManipulation stackManipulation, final TypeDescription.Generic current, final Map<Integer, Integer> offsets, final int freeOffset) {
                        if (this.index >= parameters.size()) {
                            throw new IllegalStateException(original + " has not " + this.index + " arguments");
                        }
                        final StackManipulation assignment = this.assigner.assign(this.typeDescription, parameters.get(this.index), this.typing);
                        if (!assignment.isValid()) {
                            throw new IllegalStateException("Cannot assign " + this.typeDescription + " to " + ((List<Object>)parameters).get(this.index));
                        }
                        return new Simple(new StackManipulation.Compound(new StackManipulation[] { this.substitution, assignment, MethodVariableAccess.of(((List<TypeDefinition>)parameters).get(this.index)).storeAt(offsets.get(this.index)) }), current);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.index == ((ForArgumentSubstitution)o).index && this.typing.equals(((ForArgumentSubstitution)o).typing) && this.substitution.equals(((ForArgumentSubstitution)o).substitution) && this.typeDescription.equals(((ForArgumentSubstitution)o).typeDescription) && this.assigner.equals(((ForArgumentSubstitution)o).assigner));
                    }
                    
                    @Override
                    public int hashCode() {
                        return ((((this.getClass().hashCode() * 31 + this.substitution.hashCode()) * 31 + this.typeDescription.hashCode()) * 31 + this.index) * 31 + this.assigner.hashCode()) * 31 + this.typing.hashCode();
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance
                    public static class Factory implements Step.Factory
                    {
                        private final StackManipulation stackManipulation;
                        private final TypeDescription.Generic typeDescription;
                        private final int index;
                        
                        public Factory(final StackManipulation stackManipulation, final Type type, final int index) {
                            this(stackManipulation, TypeDefinition.Sort.describe(type), index);
                        }
                        
                        public Factory(final StackManipulation stackManipulation, final TypeDescription.Generic typeDescription, final int index) {
                            this.stackManipulation = stackManipulation;
                            this.typeDescription = typeDescription;
                            this.index = index;
                        }
                        
                        public Step make(final Assigner assigner, final Assigner.Typing typing, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                            return new ForArgumentSubstitution(this.stackManipulation, this.typeDescription, this.index, assigner, typing);
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return this == o || (o != null && this.getClass() == o.getClass() && this.index == ((Factory)o).index && this.stackManipulation.equals(((Factory)o).stackManipulation) && this.typeDescription.equals(((Factory)o).typeDescription));
                        }
                        
                        @Override
                        public int hashCode() {
                            return ((this.getClass().hashCode() * 31 + this.stackManipulation.hashCode()) * 31 + this.typeDescription.hashCode()) * 31 + this.index;
                        }
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForArgumentLoading implements Step, Factory
                {
                    private final int index;
                    
                    protected ForArgumentLoading(final int index) {
                        this.index = index;
                    }
                    
                    public static Factory ofTarget(final int index) {
                        if (index < 0) {
                            throw new IllegalArgumentException("Argument index cannot be negative: " + index);
                        }
                        return new ForArgumentLoading(index);
                    }
                    
                    public static Factory ofInstrumentedMethod(final int index) {
                        if (index < 0) {
                            throw new IllegalArgumentException("Argument index cannot be negative: " + index);
                        }
                        return new OfInstrumentedMethod(index);
                    }
                    
                    public static Factory ofThis() {
                        return OfInstrumentedMethodThis.INSTANCE;
                    }
                    
                    public Step make(final Assigner assigner, final Assigner.Typing typing, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                        return this;
                    }
                    
                    public Resolution resolve(final TypeDescription receiver, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result, final JavaConstant.MethodHandle methodHandle, final StackManipulation stackManipulation, final TypeDescription.Generic current, final Map<Integer, Integer> offsets, final int freeOffset) {
                        if (this.index >= parameters.size()) {
                            throw new IllegalStateException(original + " has not " + this.index + " arguments");
                        }
                        return new Simple(new StackManipulation.Compound(new StackManipulation[] { Removal.of(current), MethodVariableAccess.of(((List<TypeDefinition>)parameters).get(this.index)).loadFrom(offsets.get(this.index)) }), parameters.get(this.index));
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.index == ((ForArgumentLoading)o).index);
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.index;
                    }
                    
                    protected enum OfInstrumentedMethodThis implements Factory
                    {
                        INSTANCE;
                        
                        public Step make(final Assigner assigner, final Assigner.Typing typing, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                            if (instrumentedMethod.isStatic()) {
                                throw new IllegalStateException(instrumentedMethod + " is static and does not define a this reference");
                            }
                            return new Simple(MethodVariableAccess.loadThis(), instrumentedType.asGenericType());
                        }
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance
                    protected static class OfInstrumentedMethod implements Factory
                    {
                        private final int index;
                        
                        protected OfInstrumentedMethod(final int index) {
                            this.index = index;
                        }
                        
                        public Step make(final Assigner assigner, final Assigner.Typing typing, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                            if (instrumentedMethod.getParameters().size() < this.index) {
                                throw new IllegalStateException(instrumentedMethod + " does not declare " + this.index + " parameters");
                            }
                            final ParameterDescription parameterDescription = instrumentedMethod.getParameters().get(this.index);
                            return new Simple(MethodVariableAccess.load(parameterDescription), parameterDescription.getType());
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return this == o || (o != null && this.getClass() == o.getClass() && this.index == ((OfInstrumentedMethod)o).index);
                        }
                        
                        @Override
                        public int hashCode() {
                            return this.getClass().hashCode() * 31 + this.index;
                        }
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public abstract static class ForField implements Step
                {
                    protected final FieldDescription fieldDescription;
                    protected final Assigner assigner;
                    protected final Assigner.Typing typing;
                    
                    protected ForField(final FieldDescription fieldDescription, final Assigner assigner, final Assigner.Typing typing) {
                        this.fieldDescription = fieldDescription;
                        this.assigner = assigner;
                        this.typing = typing;
                    }
                    
                    @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Field description always has declaring type.")
                    public Resolution resolve(final TypeDescription receiver, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result, final JavaConstant.MethodHandle methodHandle, final StackManipulation stackManipulation, final TypeDescription.Generic current, final Map<Integer, Integer> offsets, final int freeOffset) {
                        final List<StackManipulation> stackManipulations = new ArrayList<StackManipulation>(2);
                        if (this.fieldDescription.isStatic()) {
                            stackManipulations.add(Removal.of(current));
                        }
                        else {
                            final StackManipulation assignment = this.assigner.assign(current, this.fieldDescription.getDeclaringType().asGenericType(), this.typing);
                            if (!assignment.isValid()) {
                                throw new IllegalStateException("Cannot assign " + current + " to " + this.fieldDescription.getDeclaringType());
                            }
                            stackManipulations.add(assignment);
                        }
                        return this.doResolve(original, parameters, offsets, new StackManipulation.Compound(stackManipulations));
                    }
                    
                    protected abstract Resolution doResolve(final ByteCodeElement.Member p0, final TypeList.Generic p1, final Map<Integer, Integer> p2, final StackManipulation p3);
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.typing.equals(((ForField)o).typing) && this.fieldDescription.equals(((ForField)o).fieldDescription) && this.assigner.equals(((ForField)o).assigner));
                    }
                    
                    @Override
                    public int hashCode() {
                        return ((this.getClass().hashCode() * 31 + this.fieldDescription.hashCode()) * 31 + this.assigner.hashCode()) * 31 + this.typing.hashCode();
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance
                    public static class Read extends ForField
                    {
                        protected Read(final FieldDescription fieldDescription, final Assigner assigner, final Assigner.Typing typing) {
                            super(fieldDescription, assigner, typing);
                        }
                        
                        @Override
                        protected Resolution doResolve(final ByteCodeElement.Member original, final TypeList.Generic parameters, final Map<Integer, Integer> offsets, final StackManipulation stackManipulation) {
                            return new Simple(new StackManipulation.Compound(new StackManipulation[] { stackManipulation, FieldAccess.forField(this.fieldDescription).read() }), this.fieldDescription.getType());
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass()));
                        }
                        
                        @Override
                        public int hashCode() {
                            return super.hashCode();
                        }
                        
                        @HashCodeAndEqualsPlugin.Enhance
                        public static class Factory implements Step.Factory
                        {
                            private final FieldDescription fieldDescription;
                            
                            public Factory(final Field field) {
                                this(new FieldDescription.ForLoadedField(field));
                            }
                            
                            public Factory(final FieldDescription fieldDescription) {
                                this.fieldDescription = fieldDescription;
                            }
                            
                            public Step make(final Assigner assigner, final Assigner.Typing typing, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                                return new Read(this.fieldDescription, assigner, typing);
                            }
                            
                            @Override
                            public boolean equals(@MaybeNull final Object o) {
                                return this == o || (o != null && this.getClass() == o.getClass() && this.fieldDescription.equals(((Factory)o).fieldDescription));
                            }
                            
                            @Override
                            public int hashCode() {
                                return this.getClass().hashCode() * 31 + this.fieldDescription.hashCode();
                            }
                        }
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance
                    public static class Write extends ForField
                    {
                        private final int index;
                        
                        protected Write(final FieldDescription fieldDescription, final Assigner assigner, final Assigner.Typing typing, final int index) {
                            super(fieldDescription, assigner, typing);
                            this.index = index;
                        }
                        
                        @Override
                        protected Resolution doResolve(final ByteCodeElement.Member original, final TypeList.Generic parameters, final Map<Integer, Integer> offsets, final StackManipulation stackManipulation) {
                            final int index = ((original.getModifiers() & 0x8) == 0x0 && (!(original instanceof MethodDescription) || !((MethodDescription)original).isConstructor())) ? (this.index + 1) : this.index;
                            if (index >= parameters.size()) {
                                throw new IllegalStateException(original + " does not define an argument with index " + index);
                            }
                            final StackManipulation assignment = this.assigner.assign(parameters.get(index), this.fieldDescription.getType(), this.typing);
                            if (!assignment.isValid()) {
                                throw new IllegalStateException("Cannot write " + ((List<Object>)parameters).get(index) + " to " + this.fieldDescription);
                            }
                            return new Simple(new StackManipulation.Compound(new StackManipulation[] { stackManipulation, MethodVariableAccess.of(((List<TypeDefinition>)parameters).get(index)).loadFrom(offsets.get(index)), assignment, FieldAccess.forField(this.fieldDescription).write() }), TypeDefinition.Sort.describe(Void.TYPE));
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.index == ((Write)o).index));
                        }
                        
                        @Override
                        public int hashCode() {
                            return super.hashCode() * 31 + this.index;
                        }
                        
                        @HashCodeAndEqualsPlugin.Enhance
                        public static class Factory implements Step.Factory
                        {
                            private final FieldDescription fieldDescription;
                            private final int index;
                            
                            public Factory(final Field field, final int index) {
                                this(new FieldDescription.ForLoadedField(field), index);
                            }
                            
                            public Factory(final FieldDescription fieldDescription, final int index) {
                                this.fieldDescription = fieldDescription;
                                this.index = index;
                            }
                            
                            public Step make(final Assigner assigner, final Assigner.Typing typing, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                                return new Write(this.fieldDescription, assigner, typing, this.index);
                            }
                            
                            @Override
                            public boolean equals(@MaybeNull final Object o) {
                                return this == o || (o != null && this.getClass() == o.getClass() && this.index == ((Factory)o).index && this.fieldDescription.equals(((Factory)o).fieldDescription));
                            }
                            
                            @Override
                            public int hashCode() {
                                return (this.getClass().hashCode() * 31 + this.fieldDescription.hashCode()) * 31 + this.index;
                            }
                        }
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForInvocation implements Step
                {
                    private final MethodDescription methodDescription;
                    private final Map<Integer, Integer> substitutions;
                    private final Assigner assigner;
                    private final Assigner.Typing typing;
                    
                    protected ForInvocation(final MethodDescription methodDescription, final Map<Integer, Integer> substitutions, final Assigner assigner, final Assigner.Typing typing) {
                        this.methodDescription = methodDescription;
                        this.substitutions = substitutions;
                        this.assigner = assigner;
                        this.typing = typing;
                    }
                    
                    public Resolution resolve(final TypeDescription receiver, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result, final JavaConstant.MethodHandle methodHandle, final StackManipulation stackManipulation, final TypeDescription.Generic current, final Map<Integer, Integer> offsets, final int freeOffset) {
                        final List<StackManipulation> stackManipulations = new ArrayList<StackManipulation>(3 + parameters.size() * 2);
                        if (this.methodDescription.isStatic()) {
                            stackManipulations.add(Removal.of(current));
                        }
                        else if (this.methodDescription.isConstructor()) {
                            stackManipulations.add(Removal.of(current));
                            stackManipulations.add(TypeCreation.of(this.methodDescription.getDeclaringType().asErasure()));
                        }
                        else {
                            final StackManipulation assignment = this.assigner.assign(current, this.methodDescription.getDeclaringType().asGenericType(), this.typing);
                            if (!assignment.isValid()) {
                                throw new IllegalStateException("Cannot assign " + current + " to " + this.methodDescription.getDeclaringType());
                            }
                            stackManipulations.add(assignment);
                        }
                        final boolean shift = (original.getModifiers() & 0x8) == 0x0 && (!(original instanceof MethodDescription) || !((MethodDescription)original).isConstructor());
                        for (int index = 0; index < this.methodDescription.getParameters().size(); ++index) {
                            final int substitution = this.substitutions.containsKey(index + (shift ? 1 : 0)) ? this.substitutions.get(index + (shift ? 1 : 0)) : (index + (shift ? 1 : 0));
                            if (substitution >= parameters.size()) {
                                throw new IllegalStateException(original + " does not support an index " + substitution);
                            }
                            stackManipulations.add(MethodVariableAccess.of(((List<TypeDefinition>)parameters).get(substitution)).loadFrom(offsets.get(substitution)));
                            final StackManipulation assignment2 = this.assigner.assign(parameters.get(substitution), this.methodDescription.getParameters().get(index).getType(), this.typing);
                            if (!assignment2.isValid()) {
                                throw new IllegalStateException("Cannot assign parameter with " + index + " of type " + ((List<Object>)parameters).get(substitution) + " to " + this.methodDescription);
                            }
                            stackManipulations.add(assignment2);
                        }
                        stackManipulations.add(MethodInvocation.invoke(this.methodDescription));
                        return new Simple(new StackManipulation.Compound(stackManipulations), this.methodDescription.getReturnType());
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.typing.equals(((ForInvocation)o).typing) && this.methodDescription.equals(((ForInvocation)o).methodDescription) && this.substitutions.equals(((ForInvocation)o).substitutions) && this.assigner.equals(((ForInvocation)o).assigner));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (((this.getClass().hashCode() * 31 + this.methodDescription.hashCode()) * 31 + this.substitutions.hashCode()) * 31 + this.assigner.hashCode()) * 31 + this.typing.hashCode();
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance
                    public static class Factory implements Step.Factory
                    {
                        private final MethodDescription methodDescription;
                        private final Map<Integer, Integer> substitutions;
                        
                        public Factory(final Method method) {
                            this(new MethodDescription.ForLoadedMethod(method));
                        }
                        
                        public Factory(final Constructor<?> constructor) {
                            this(new MethodDescription.ForLoadedConstructor(constructor));
                        }
                        
                        public Factory(final MethodDescription methodDescription) {
                            this(methodDescription, Collections.emptyMap());
                        }
                        
                        public Factory(final MethodDescription methodDescription, final Map<Integer, Integer> substitutions) {
                            this.methodDescription = methodDescription;
                            this.substitutions = substitutions;
                        }
                        
                        public Step make(final Assigner assigner, final Assigner.Typing typing, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                            return new ForInvocation(this.methodDescription, this.substitutions, assigner, typing);
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return this == o || (o != null && this.getClass() == o.getClass() && this.methodDescription.equals(((Factory)o).methodDescription) && this.substitutions.equals(((Factory)o).substitutions));
                        }
                        
                        @Override
                        public int hashCode() {
                            return (this.getClass().hashCode() * 31 + this.methodDescription.hashCode()) * 31 + this.substitutions.hashCode();
                        }
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForDelegation implements Step
                {
                    private final TypeDescription.Generic returned;
                    private final Dispatcher.Resolved dispatcher;
                    private final List<OffsetMapping.Resolved> offsetMappings;
                    
                    protected ForDelegation(final TypeDescription.Generic returned, final Dispatcher.Resolved dispatcher, final List<OffsetMapping.Resolved> offsetMappings) {
                        this.returned = returned;
                        this.dispatcher = dispatcher;
                        this.offsetMappings = offsetMappings;
                    }
                    
                    public static Step.Factory to(final Method method) {
                        return to(new MethodDescription.ForLoadedMethod(method));
                    }
                    
                    public static Step.Factory to(final Constructor<?> constructor) {
                        return to(new MethodDescription.ForLoadedConstructor(constructor));
                    }
                    
                    public static Step.Factory to(final MethodDescription.InDefinedShape methodDescription) {
                        if (methodDescription.isTypeInitializer()) {
                            throw new IllegalArgumentException("Cannot delegate to a type initializer: " + methodDescription);
                        }
                        return to(methodDescription, Dispatcher.ForRegularInvocation.Factory.INSTANCE, Collections.emptyList());
                    }
                    
                    private static Step.Factory to(final MethodDescription.InDefinedShape delegate, final Dispatcher.Factory dispatcherFactory, final List<? extends OffsetMapping.Factory<?>> userFactories) {
                        if (delegate.isTypeInitializer()) {
                            throw new IllegalArgumentException("Cannot delegate to type initializer: " + delegate);
                        }
                        return new Factory(delegate, dispatcherFactory.make(delegate), CompoundList.of((List<? extends OffsetMapping.Factory<?>>)Arrays.asList(OffsetMapping.ForArgument.Factory.INSTANCE, OffsetMapping.ForThisReference.Factory.INSTANCE, OffsetMapping.ForAllArguments.Factory.INSTANCE, OffsetMapping.ForSelfCallHandle.Factory.INSTANCE, OffsetMapping.ForField.Unresolved.Factory.INSTANCE, OffsetMapping.ForFieldHandle.Unresolved.GetterFactory.INSTANCE, OffsetMapping.ForFieldHandle.Unresolved.SetterFactory.INSTANCE, OffsetMapping.ForOrigin.Factory.INSTANCE, OffsetMapping.ForStubValue.Factory.INSTANCE, new OffsetMapping.ForStackManipulation.OfDefaultValue(Unused.class), OffsetMapping.ForCurrent.Factory.INSTANCE), userFactories));
                    }
                    
                    public static WithCustomMapping withCustomMapping() {
                        return new WithCustomMapping(Dispatcher.ForRegularInvocation.Factory.INSTANCE, Collections.emptyMap());
                    }
                    
                    public Resolution resolve(final TypeDescription receiver, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result, final JavaConstant.MethodHandle methodHandle, final StackManipulation stackManipulation, final TypeDescription.Generic current, final Map<Integer, Integer> offsets, final int freeOffset) {
                        final List<StackManipulation> stackManipulations = new ArrayList<StackManipulation>(this.offsetMappings.size() + 3);
                        stackManipulations.add(current.represents(Void.TYPE) ? StackManipulation.Trivial.INSTANCE : MethodVariableAccess.of(current).storeAt(freeOffset));
                        stackManipulations.add(this.dispatcher.initialize());
                        for (final OffsetMapping.Resolved offsetMapping : this.offsetMappings) {
                            stackManipulations.add(offsetMapping.apply(receiver, original, parameters, result, current, methodHandle, offsets, freeOffset));
                        }
                        stackManipulations.add(this.dispatcher.apply(receiver, original, methodHandle));
                        return new Simple(new StackManipulation.Compound(stackManipulations), this.returned);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.returned.equals(((ForDelegation)o).returned) && this.dispatcher.equals(((ForDelegation)o).dispatcher) && this.offsetMappings.equals(((ForDelegation)o).offsetMappings));
                    }
                    
                    @Override
                    public int hashCode() {
                        return ((this.getClass().hashCode() * 31 + this.returned.hashCode()) * 31 + this.dispatcher.hashCode()) * 31 + this.offsetMappings.hashCode();
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance
                    protected static class Factory implements Step.Factory
                    {
                        private final MethodDescription.InDefinedShape delegate;
                        private final Dispatcher dispatcher;
                        private final List<OffsetMapping> offsetMappings;
                        
                        protected Factory(final MethodDescription.InDefinedShape delegate, final Dispatcher dispatcher, final List<? extends OffsetMapping.Factory<?>> factories) {
                            final Map<TypeDescription, OffsetMapping.Factory<?>> offsetMappings = new HashMap<TypeDescription, OffsetMapping.Factory<?>>();
                            for (final OffsetMapping.Factory<?> factory : factories) {
                                offsetMappings.put(TypeDescription.ForLoadedType.of(factory.getAnnotationType()), factory);
                            }
                            this.offsetMappings = new ArrayList<OffsetMapping>(factories.size());
                            if (delegate.isMethod() && !delegate.isStatic()) {
                                OffsetMapping offsetMapping = null;
                                for (final AnnotationDescription annotationDescription : delegate.getDeclaredAnnotations()) {
                                    final OffsetMapping.Factory<?> factory2 = offsetMappings.get(annotationDescription.getAnnotationType());
                                    if (factory2 != null) {
                                        final OffsetMapping current = factory2.make(delegate, annotationDescription.prepare(factory2.getAnnotationType()));
                                        if (offsetMapping != null) {
                                            throw new IllegalStateException(delegate + " is bound to both " + current + " and " + offsetMapping);
                                        }
                                        offsetMapping = current;
                                    }
                                }
                                this.offsetMappings.add((offsetMapping == null) ? new OffsetMapping.ForThisReference(delegate.getDeclaringType().asGenericType(), null, Source.SUBSTITUTED_ELEMENT, false) : offsetMapping);
                            }
                            for (int index = 0; index < delegate.getParameters().size(); ++index) {
                                final ParameterDescription.InDefinedShape parameterDescription = delegate.getParameters().get(index);
                                OffsetMapping offsetMapping2 = null;
                                for (final AnnotationDescription annotationDescription2 : parameterDescription.getDeclaredAnnotations()) {
                                    final OffsetMapping.Factory<?> factory3 = offsetMappings.get(annotationDescription2.getAnnotationType());
                                    if (factory3 != null) {
                                        final OffsetMapping current2 = factory3.make(parameterDescription, annotationDescription2.prepare(factory3.getAnnotationType()));
                                        if (offsetMapping2 != null) {
                                            throw new IllegalStateException(parameterDescription + " is bound to both " + current2 + " and " + offsetMapping2);
                                        }
                                        offsetMapping2 = current2;
                                    }
                                }
                                this.offsetMappings.add((offsetMapping2 == null) ? new OffsetMapping.ForArgument(parameterDescription.getType(), index, null, Source.SUBSTITUTED_ELEMENT, false) : offsetMapping2);
                            }
                            this.delegate = delegate;
                            this.dispatcher = dispatcher;
                        }
                        
                        public Step make(final Assigner assigner, final Assigner.Typing typing, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                            final List<OffsetMapping.Resolved> targets = new ArrayList<OffsetMapping.Resolved>(this.offsetMappings.size());
                            for (final OffsetMapping offsetMapping : this.offsetMappings) {
                                targets.add(offsetMapping.resolve(assigner, typing, instrumentedType, instrumentedMethod));
                            }
                            return new ForDelegation(this.delegate.getReturnType(), this.dispatcher.resolve(instrumentedType, instrumentedMethod), targets);
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return this == o || (o != null && this.getClass() == o.getClass() && this.delegate.equals(((Factory)o).delegate) && this.dispatcher.equals(((Factory)o).dispatcher) && this.offsetMappings.equals(((Factory)o).offsetMappings));
                        }
                        
                        @Override
                        public int hashCode() {
                            return ((this.getClass().hashCode() * 31 + this.delegate.hashCode()) * 31 + this.dispatcher.hashCode()) * 31 + this.offsetMappings.hashCode();
                        }
                    }
                    
                    public static class WithCustomMapping
                    {
                        private final Dispatcher.Factory dispatcherFactory;
                        private final Map<Class<? extends Annotation>, OffsetMapping.Factory<?>> offsetMappings;
                        
                        protected WithCustomMapping(final Dispatcher.Factory dispatcherFactory, final Map<Class<? extends Annotation>, OffsetMapping.Factory<?>> offsetMappings) {
                            this.dispatcherFactory = dispatcherFactory;
                            this.offsetMappings = offsetMappings;
                        }
                        
                        public <T extends Annotation> WithCustomMapping bind(final Class<T> type, @MaybeNull final Object value) {
                            return this.bind(OffsetMapping.ForStackManipulation.of(type, value));
                        }
                        
                        public <T extends Annotation> WithCustomMapping bind(final Class<T> type, final Field field) {
                            return this.bind(type, new FieldDescription.ForLoadedField(field));
                        }
                        
                        public <T extends Annotation> WithCustomMapping bind(final Class<T> type, final FieldDescription fieldDescription) {
                            return this.bind(new OffsetMapping.ForField.Resolved.Factory<Object>(type, fieldDescription));
                        }
                        
                        public <T extends Annotation> WithCustomMapping bind(final Class<T> type, final Class<?> value) {
                            return this.bind(type, TypeDescription.ForLoadedType.of(value));
                        }
                        
                        public <T extends Annotation> WithCustomMapping bind(final Class<T> type, final TypeDescription value) {
                            return this.bind(new OffsetMapping.ForStackManipulation.Factory<Object>(type, ConstantValue.Simple.wrap(value)));
                        }
                        
                        public <T extends Annotation> WithCustomMapping bind(final Class<T> type, final Enum<?> value) {
                            return this.bind(type, new EnumerationDescription.ForLoadedEnumeration(value));
                        }
                        
                        public <T extends Annotation> WithCustomMapping bind(final Class<T> type, final EnumerationDescription value) {
                            return this.bind(new OffsetMapping.ForStackManipulation.Factory<Object>(type, ConstantValue.Simple.wrap(value)));
                        }
                        
                        public <T extends Annotation> WithCustomMapping bindSerialized(final Class<T> type, final Serializable value) {
                            return this.bindSerialized(type, value, (Class<? super Serializable>)value.getClass());
                        }
                        
                        public <T extends Annotation, S extends Serializable> WithCustomMapping bindSerialized(final Class<T> type, final S value, final Class<? super S> targetType) {
                            return this.bind(OffsetMapping.ForStackManipulation.OfSerializedConstant.of(type, value, targetType));
                        }
                        
                        public <T extends Annotation> WithCustomMapping bindProperty(final Class<T> type, final String property) {
                            return this.bind(OffsetMapping.ForStackManipulation.OfAnnotationProperty.of(type, property));
                        }
                        
                        public <T extends Annotation> WithCustomMapping bind(final Class<T> type, final ConstantValue constant) {
                            return this.bind(new OffsetMapping.ForStackManipulation.Factory<Object>(type, constant.toStackManipulation(), constant.getTypeDescription().asGenericType()));
                        }
                        
                        public <T extends Annotation> WithCustomMapping bind(final Class<T> type, final StackManipulation stackManipulation, final Type targetType) {
                            return this.bind(type, stackManipulation, TypeDefinition.Sort.describe(targetType));
                        }
                        
                        public <T extends Annotation> WithCustomMapping bind(final Class<T> type, final StackManipulation stackManipulation, final TypeDescription.Generic targetType) {
                            return this.bind(new OffsetMapping.ForStackManipulation.Factory<Object>(type, stackManipulation, targetType));
                        }
                        
                        public <T extends Annotation> WithCustomMapping bindLambda(final Class<T> type, final Constructor<?> constructor, final Class<?> functionalInterface) {
                            return this.bindLambda(type, new MethodDescription.ForLoadedConstructor(constructor), TypeDescription.ForLoadedType.of(functionalInterface));
                        }
                        
                        public <T extends Annotation> WithCustomMapping bindLambda(final Class<T> type, final Constructor<?> constructor, final Class<?> functionalInterface, final MethodGraph.Compiler methodGraphCompiler) {
                            return this.bindLambda(type, new MethodDescription.ForLoadedConstructor(constructor), TypeDescription.ForLoadedType.of(functionalInterface), methodGraphCompiler);
                        }
                        
                        public <T extends Annotation> WithCustomMapping bindLambda(final Class<T> type, final Method method, final Class<?> functionalInterface) {
                            return this.bindLambda(type, new MethodDescription.ForLoadedMethod(method), TypeDescription.ForLoadedType.of(functionalInterface));
                        }
                        
                        public <T extends Annotation> WithCustomMapping bindLambda(final Class<T> type, final Method method, final Class<?> functionalInterface, final MethodGraph.Compiler methodGraphCompiler) {
                            return this.bindLambda(type, new MethodDescription.ForLoadedMethod(method), TypeDescription.ForLoadedType.of(functionalInterface), methodGraphCompiler);
                        }
                        
                        public <T extends Annotation> WithCustomMapping bindLambda(final Class<T> type, final MethodDescription.InDefinedShape methodDescription, final TypeDescription functionalInterface) {
                            return this.bindLambda(type, methodDescription, functionalInterface, MethodGraph.Compiler.DEFAULT);
                        }
                        
                        public <T extends Annotation> WithCustomMapping bindLambda(final Class<T> type, final MethodDescription.InDefinedShape methodDescription, final TypeDescription functionalInterface, final MethodGraph.Compiler methodGraphCompiler) {
                            if (!functionalInterface.isInterface()) {
                                throw new IllegalArgumentException(functionalInterface + " is not an interface type");
                            }
                            final MethodList<?> methods = methodGraphCompiler.compile((TypeDefinition)functionalInterface).listNodes().asMethodList().filter((ElementMatcher<? super Object>)ElementMatchers.isAbstract());
                            if (methods.size() != 1) {
                                throw new IllegalArgumentException(functionalInterface + " does not define exactly one abstract method: " + methods);
                            }
                            return this.bindDynamic(type, new MethodDescription.Latent(new TypeDescription.Latent("java.lang.invoke.LambdaMetafactory", 1, TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class), new TypeDescription.Generic[0]), "metafactory", 9, Collections.emptyList(), JavaType.CALL_SITE.getTypeStub().asGenericType(), Arrays.asList(new ParameterDescription.Token(JavaType.METHOD_HANDLES_LOOKUP.getTypeStub().asGenericType()), new ParameterDescription.Token(TypeDescription.ForLoadedType.of(String.class).asGenericType()), new ParameterDescription.Token(JavaType.METHOD_TYPE.getTypeStub().asGenericType()), new ParameterDescription.Token(JavaType.METHOD_TYPE.getTypeStub().asGenericType()), new ParameterDescription.Token(JavaType.METHOD_HANDLE.getTypeStub().asGenericType()), new ParameterDescription.Token(JavaType.METHOD_TYPE.getTypeStub().asGenericType())), Collections.emptyList(), Collections.emptyList(), AnnotationValue.UNDEFINED, TypeDescription.Generic.UNDEFINED), JavaConstant.MethodType.ofSignature(methods.asDefined().getOnly()), JavaConstant.MethodHandle.of(methodDescription), JavaConstant.MethodType.ofSignature(methods.asDefined().getOnly()));
                        }
                        
                        public <T extends Annotation> WithCustomMapping bindDynamic(final Class<T> type, final Method bootstrapMethod, final Object... constant) {
                            return this.bindDynamic(type, bootstrapMethod, Arrays.asList((Object[])constant));
                        }
                        
                        public <T extends Annotation> WithCustomMapping bindDynamic(final Class<T> type, final Method bootstrapMethod, final List<?> constants) {
                            return this.bindDynamic(type, new MethodDescription.ForLoadedMethod(bootstrapMethod), constants);
                        }
                        
                        public <T extends Annotation> WithCustomMapping bindDynamic(final Class<T> type, final Constructor<?> bootstrapMethod, final Object... constant) {
                            return this.bindDynamic(type, bootstrapMethod, Arrays.asList((Object[])constant));
                        }
                        
                        public <T extends Annotation> WithCustomMapping bindDynamic(final Class<T> type, final Constructor<?> bootstrapMethod, final List<?> constants) {
                            return this.bindDynamic(type, new MethodDescription.ForLoadedConstructor(bootstrapMethod), constants);
                        }
                        
                        public <T extends Annotation> WithCustomMapping bindDynamic(final Class<T> type, final MethodDescription.InDefinedShape bootstrapMethod, final Object... constant) {
                            return this.bindDynamic(type, bootstrapMethod, Arrays.asList((Object[])constant));
                        }
                        
                        public <T extends Annotation> WithCustomMapping bindDynamic(final Class<T> type, final MethodDescription.InDefinedShape bootstrapMethod, final List<?> constants) {
                            final List<JavaConstant> arguments = JavaConstant.Simple.wrap(constants);
                            if (!bootstrapMethod.isInvokeBootstrap(TypeList.Explicit.of((List<? extends JavaConstant>)arguments))) {
                                throw new IllegalArgumentException("Not a valid bootstrap method " + bootstrapMethod + " for " + arguments);
                            }
                            return this.bind(new OffsetMapping.ForStackManipulation.OfDynamicInvocation<Object>(type, bootstrapMethod, arguments));
                        }
                        
                        public <T extends Annotation> WithCustomMapping bind(final Class<T> type, final OffsetMapping offsetMapping) {
                            return this.bind(new OffsetMapping.Factory.Simple<Object>(type, offsetMapping));
                        }
                        
                        public WithCustomMapping bind(final OffsetMapping.Factory<?> offsetMapping) {
                            final Map<Class<? extends Annotation>, OffsetMapping.Factory<?>> offsetMappings = new LinkedHashMap<Class<? extends Annotation>, OffsetMapping.Factory<?>>(this.offsetMappings);
                            if (!offsetMapping.getAnnotationType().isAnnotation()) {
                                throw new IllegalArgumentException("Not an annotation type: " + offsetMapping.getAnnotationType());
                            }
                            if (offsetMappings.put((Class<? extends Annotation>)offsetMapping.getAnnotationType(), offsetMapping) != null) {
                                throw new IllegalArgumentException("Annotation type already mapped: " + offsetMapping.getAnnotationType());
                            }
                            return new WithCustomMapping(this.dispatcherFactory, offsetMappings);
                        }
                        
                        public WithCustomMapping bootstrap(final Constructor<?> constructor) {
                            return this.bootstrap(new MethodDescription.ForLoadedConstructor(constructor));
                        }
                        
                        public WithCustomMapping bootstrap(final Constructor<?> constructor, final BootstrapArgumentResolver.Factory resolverFactory) {
                            return this.bootstrap(new MethodDescription.ForLoadedConstructor(constructor), resolverFactory);
                        }
                        
                        public WithCustomMapping bootstrap(final Method method) {
                            return this.bootstrap(new MethodDescription.ForLoadedMethod(method));
                        }
                        
                        public WithCustomMapping bootstrap(final Method method, final BootstrapArgumentResolver.Factory resolverFactory) {
                            return this.bootstrap(new MethodDescription.ForLoadedMethod(method), resolverFactory);
                        }
                        
                        public WithCustomMapping bootstrap(final MethodDescription.InDefinedShape bootstrap) {
                            return this.bootstrap(bootstrap, BootstrapArgumentResolver.ForDefaultValues.Factory.INSTANCE);
                        }
                        
                        public WithCustomMapping bootstrap(final MethodDescription.InDefinedShape bootstrap, final BootstrapArgumentResolver.Factory resolverFactory) {
                            return new WithCustomMapping(Dispatcher.ForDynamicInvocation.of(bootstrap, resolverFactory), this.offsetMappings);
                        }
                        
                        public Step.Factory to(final Method method) {
                            return this.to(new MethodDescription.ForLoadedMethod(method));
                        }
                        
                        public Step.Factory to(final Constructor<?> constructor) {
                            return this.to(new MethodDescription.ForLoadedConstructor(constructor));
                        }
                        
                        public Step.Factory to(final MethodDescription.InDefinedShape methodDescription) {
                            return to(methodDescription, this.dispatcherFactory, new ArrayList(this.offsetMappings.values()));
                        }
                    }
                    
                    protected interface Dispatcher
                    {
                        Resolved resolve(final TypeDescription p0, final MethodDescription p1);
                        
                        @HashCodeAndEqualsPlugin.Enhance
                        public static class ForRegularInvocation implements Dispatcher, Resolved
                        {
                            private final MethodDescription delegate;
                            
                            protected ForRegularInvocation(final MethodDescription delegate) {
                                this.delegate = delegate;
                            }
                            
                            public Resolved resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                                return this;
                            }
                            
                            public StackManipulation initialize() {
                                return this.delegate.isConstructor() ? new StackManipulation.Compound(new StackManipulation[] { TypeCreation.of(this.delegate.getDeclaringType().asErasure()), Duplication.SINGLE }) : StackManipulation.Trivial.INSTANCE;
                            }
                            
                            public StackManipulation apply(final TypeDescription receiver, final ByteCodeElement.Member original, final JavaConstant.MethodHandle methodHandle) {
                                return MethodInvocation.invoke(this.delegate);
                            }
                            
                            @Override
                            public boolean equals(@MaybeNull final Object o) {
                                return this == o || (o != null && this.getClass() == o.getClass() && this.delegate.equals(((ForRegularInvocation)o).delegate));
                            }
                            
                            @Override
                            public int hashCode() {
                                return this.getClass().hashCode() * 31 + this.delegate.hashCode();
                            }
                            
                            protected enum Factory implements Dispatcher.Factory
                            {
                                INSTANCE;
                                
                                public Dispatcher make(final MethodDescription.InDefinedShape delegate) {
                                    return new ForRegularInvocation(delegate);
                                }
                            }
                        }
                        
                        @HashCodeAndEqualsPlugin.Enhance
                        public static class ForDynamicInvocation implements Dispatcher
                        {
                            private final MethodDescription.InDefinedShape bootstrapMethod;
                            private final MethodDescription.InDefinedShape delegate;
                            private final BootstrapArgumentResolver resolver;
                            
                            protected ForDynamicInvocation(final MethodDescription.InDefinedShape bootstrapMethod, final MethodDescription.InDefinedShape delegate, final BootstrapArgumentResolver resolver) {
                                this.bootstrapMethod = bootstrapMethod;
                                this.delegate = delegate;
                                this.resolver = resolver;
                            }
                            
                            protected static Dispatcher.Factory of(final MethodDescription.InDefinedShape bootstrapMethod, final BootstrapArgumentResolver.Factory resolverFactory) {
                                if (!bootstrapMethod.isInvokeBootstrap()) {
                                    throw new IllegalStateException("Not a bootstrap method: " + bootstrapMethod);
                                }
                                return new Factory(bootstrapMethod, resolverFactory);
                            }
                            
                            public Dispatcher.Resolved resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                                return new Resolved(this.bootstrapMethod, this.delegate, this.resolver.resolve(instrumentedType, instrumentedMethod));
                            }
                            
                            @Override
                            public boolean equals(@MaybeNull final Object o) {
                                return this == o || (o != null && this.getClass() == o.getClass() && this.bootstrapMethod.equals(((ForDynamicInvocation)o).bootstrapMethod) && this.delegate.equals(((ForDynamicInvocation)o).delegate) && this.resolver.equals(((ForDynamicInvocation)o).resolver));
                            }
                            
                            @Override
                            public int hashCode() {
                                return ((this.getClass().hashCode() * 31 + this.bootstrapMethod.hashCode()) * 31 + this.delegate.hashCode()) * 31 + this.resolver.hashCode();
                            }
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            protected static class Resolved implements Dispatcher.Resolved
                            {
                                private final MethodDescription.InDefinedShape bootstrapMethod;
                                private final MethodDescription.InDefinedShape delegate;
                                private final BootstrapArgumentResolver.Resolved resolver;
                                
                                protected Resolved(final MethodDescription.InDefinedShape bootstrapMethod, final MethodDescription.InDefinedShape delegate, final BootstrapArgumentResolver.Resolved resolver) {
                                    this.bootstrapMethod = bootstrapMethod;
                                    this.delegate = delegate;
                                    this.resolver = resolver;
                                }
                                
                                public StackManipulation initialize() {
                                    return StackManipulation.Trivial.INSTANCE;
                                }
                                
                                public StackManipulation apply(final TypeDescription receiver, final ByteCodeElement.Member original, final JavaConstant.MethodHandle methodHandle) {
                                    final List<JavaConstant> constants = this.resolver.make(receiver, original, methodHandle);
                                    if (!this.bootstrapMethod.isInvokeBootstrap(TypeList.Explicit.of((List<? extends JavaConstant>)constants))) {
                                        throw new IllegalArgumentException(this.bootstrapMethod + " is not accepting advice bootstrap arguments: " + constants);
                                    }
                                    return MethodInvocation.invoke(this.bootstrapMethod).dynamic(this.delegate.getInternalName(), this.delegate.getReturnType().asErasure(), this.delegate.getParameters().asTypeList().asErasures(), constants);
                                }
                                
                                @Override
                                public boolean equals(@MaybeNull final Object o) {
                                    return this == o || (o != null && this.getClass() == o.getClass() && this.bootstrapMethod.equals(((Resolved)o).bootstrapMethod) && this.delegate.equals(((Resolved)o).delegate) && this.resolver.equals(((Resolved)o).resolver));
                                }
                                
                                @Override
                                public int hashCode() {
                                    return ((this.getClass().hashCode() * 31 + this.bootstrapMethod.hashCode()) * 31 + this.delegate.hashCode()) * 31 + this.resolver.hashCode();
                                }
                            }
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            protected static class Factory implements Dispatcher.Factory
                            {
                                private final MethodDescription.InDefinedShape bootstrapMethod;
                                private final BootstrapArgumentResolver.Factory resolverFactory;
                                
                                protected Factory(final MethodDescription.InDefinedShape bootstrapMethod, final BootstrapArgumentResolver.Factory resolverFactory) {
                                    this.bootstrapMethod = bootstrapMethod;
                                    this.resolverFactory = resolverFactory;
                                }
                                
                                public Dispatcher make(final MethodDescription.InDefinedShape delegate) {
                                    return new ForDynamicInvocation(this.bootstrapMethod, delegate, this.resolverFactory.make(delegate));
                                }
                                
                                @Override
                                public boolean equals(@MaybeNull final Object o) {
                                    return this == o || (o != null && this.getClass() == o.getClass() && this.bootstrapMethod.equals(((Factory)o).bootstrapMethod) && this.resolverFactory.equals(((Factory)o).resolverFactory));
                                }
                                
                                @Override
                                public int hashCode() {
                                    return (this.getClass().hashCode() * 31 + this.bootstrapMethod.hashCode()) * 31 + this.resolverFactory.hashCode();
                                }
                            }
                        }
                        
                        public interface Factory
                        {
                            Dispatcher make(final MethodDescription.InDefinedShape p0);
                        }
                        
                        public interface Resolved
                        {
                            StackManipulation initialize();
                            
                            StackManipulation apply(final TypeDescription p0, final ByteCodeElement.Member p1, final JavaConstant.MethodHandle p2);
                        }
                    }
                    
                    public interface BootstrapArgumentResolver
                    {
                        Resolved resolve(final TypeDescription p0, final MethodDescription p1);
                        
                        @HashCodeAndEqualsPlugin.Enhance
                        public static class ForDefaultValues implements BootstrapArgumentResolver
                        {
                            private final MethodDescription.InDefinedShape delegate;
                            
                            protected ForDefaultValues(final MethodDescription.InDefinedShape delegate) {
                                this.delegate = delegate;
                            }
                            
                            public BootstrapArgumentResolver.Resolved resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                                return new Resolved(this.delegate, instrumentedType, instrumentedMethod);
                            }
                            
                            @Override
                            public boolean equals(@MaybeNull final Object o) {
                                return this == o || (o != null && this.getClass() == o.getClass() && this.delegate.equals(((ForDefaultValues)o).delegate));
                            }
                            
                            @Override
                            public int hashCode() {
                                return this.getClass().hashCode() * 31 + this.delegate.hashCode();
                            }
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            protected static class Resolved implements BootstrapArgumentResolver.Resolved
                            {
                                private final MethodDescription.InDefinedShape delegate;
                                private final TypeDescription instrumentedType;
                                private final MethodDescription instrumentedMethod;
                                
                                protected Resolved(final MethodDescription.InDefinedShape delegate, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                                    this.delegate = delegate;
                                    this.instrumentedType = instrumentedType;
                                    this.instrumentedMethod = instrumentedMethod;
                                }
                                
                                public List<JavaConstant> make(final TypeDescription receiver, final ByteCodeElement.Member original, final JavaConstant.MethodHandle methodHandle) {
                                    if (this.instrumentedMethod.isTypeInitializer()) {
                                        return Arrays.asList(JavaConstant.Simple.ofLoaded(this.delegate.getDeclaringType().getName()), JavaConstant.Simple.of(receiver), JavaConstant.Simple.ofLoaded(original.getInternalName()), methodHandle, JavaConstant.Simple.of(this.instrumentedType), JavaConstant.Simple.ofLoaded(this.instrumentedMethod.getInternalName()));
                                    }
                                    return Arrays.asList(JavaConstant.Simple.ofLoaded(this.delegate.getDeclaringType().getName()), JavaConstant.Simple.of(receiver), JavaConstant.Simple.ofLoaded(original.getInternalName()), methodHandle, JavaConstant.Simple.of(this.instrumentedType), JavaConstant.Simple.ofLoaded(this.instrumentedMethod.getInternalName()), JavaConstant.MethodHandle.of(((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)this.instrumentedMethod).asDefined()));
                                }
                                
                                @Override
                                public boolean equals(@MaybeNull final Object o) {
                                    return this == o || (o != null && this.getClass() == o.getClass() && this.delegate.equals(((Resolved)o).delegate) && this.instrumentedType.equals(((Resolved)o).instrumentedType) && this.instrumentedMethod.equals(((Resolved)o).instrumentedMethod));
                                }
                                
                                @Override
                                public int hashCode() {
                                    return ((this.getClass().hashCode() * 31 + this.delegate.hashCode()) * 31 + this.instrumentedType.hashCode()) * 31 + this.instrumentedMethod.hashCode();
                                }
                            }
                            
                            public enum Factory implements BootstrapArgumentResolver.Factory
                            {
                                INSTANCE;
                                
                                public BootstrapArgumentResolver make(final MethodDescription.InDefinedShape delegate) {
                                    return new ForDefaultValues(delegate);
                                }
                            }
                        }
                        
                        public interface Factory
                        {
                            BootstrapArgumentResolver make(final MethodDescription.InDefinedShape p0);
                        }
                        
                        public interface Resolved
                        {
                            List<JavaConstant> make(final TypeDescription p0, final ByteCodeElement.Member p1, final JavaConstant.MethodHandle p2);
                        }
                    }
                    
                    public interface OffsetMapping
                    {
                        Resolved resolve(final Assigner p0, final Assigner.Typing p1, final TypeDescription p2, final MethodDescription p3);
                        
                        @HashCodeAndEqualsPlugin.Enhance
                        public static class ForStackManipulation implements OffsetMapping
                        {
                            private final StackManipulation stackManipulation;
                            private final TypeDescription.Generic typeDescription;
                            private final TypeDescription.Generic targetType;
                            
                            public ForStackManipulation(final StackManipulation stackManipulation, final TypeDescription.Generic typeDescription, final TypeDescription.Generic targetType) {
                                this.targetType = targetType;
                                this.stackManipulation = stackManipulation;
                                this.typeDescription = typeDescription;
                            }
                            
                            public static <S extends Annotation> OffsetMapping.Factory<S> of(final Class<S> annotationType, @MaybeNull final Object value) {
                                return (OffsetMapping.Factory<S>)((value == null) ? new OfDefaultValue<S>((Class<Annotation>)annotationType) : new Factory<S>((Class<Annotation>)annotationType, ConstantValue.Simple.wrap(value)));
                            }
                            
                            public OffsetMapping.Resolved resolve(final Assigner assigner, final Assigner.Typing typing, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                                return new Resolved(assigner, typing, this.stackManipulation, this.typeDescription, this.targetType);
                            }
                            
                            @Override
                            public boolean equals(@MaybeNull final Object o) {
                                return this == o || (o != null && this.getClass() == o.getClass() && this.stackManipulation.equals(((ForStackManipulation)o).stackManipulation) && this.typeDescription.equals(((ForStackManipulation)o).typeDescription) && this.targetType.equals(((ForStackManipulation)o).targetType));
                            }
                            
                            @Override
                            public int hashCode() {
                                return ((this.getClass().hashCode() * 31 + this.stackManipulation.hashCode()) * 31 + this.typeDescription.hashCode()) * 31 + this.targetType.hashCode();
                            }
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            protected static class Resolved implements OffsetMapping.Resolved
                            {
                                private final Assigner assigner;
                                private final Assigner.Typing typing;
                                private final StackManipulation stackManipulation;
                                private final TypeDescription.Generic typeDescription;
                                private final TypeDescription.Generic targetType;
                                
                                protected Resolved(final Assigner assigner, final Assigner.Typing typing, final StackManipulation stackManipulation, final TypeDescription.Generic typeDescription, final TypeDescription.Generic targetType) {
                                    this.assigner = assigner;
                                    this.typing = typing;
                                    this.stackManipulation = stackManipulation;
                                    this.typeDescription = typeDescription;
                                    this.targetType = targetType;
                                }
                                
                                public StackManipulation apply(final TypeDescription receiver, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result, final TypeDescription.Generic current, final JavaConstant.MethodHandle methodHandle, final Map<Integer, Integer> offsets, final int offset) {
                                    final StackManipulation assignment = this.assigner.assign(this.typeDescription, this.targetType, this.typing);
                                    if (!assignment.isValid()) {
                                        throw new IllegalStateException("Cannot assign " + this.typeDescription + " to " + this.targetType);
                                    }
                                    return new StackManipulation.Compound(new StackManipulation[] { this.stackManipulation, assignment });
                                }
                                
                                @Override
                                public boolean equals(@MaybeNull final Object o) {
                                    return this == o || (o != null && this.getClass() == o.getClass() && this.typing.equals(((Resolved)o).typing) && this.assigner.equals(((Resolved)o).assigner) && this.stackManipulation.equals(((Resolved)o).stackManipulation) && this.typeDescription.equals(((Resolved)o).typeDescription) && this.targetType.equals(((Resolved)o).targetType));
                                }
                                
                                @Override
                                public int hashCode() {
                                    return ((((this.getClass().hashCode() * 31 + this.assigner.hashCode()) * 31 + this.typing.hashCode()) * 31 + this.stackManipulation.hashCode()) * 31 + this.typeDescription.hashCode()) * 31 + this.targetType.hashCode();
                                }
                            }
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            public static class OfDefaultValue<T extends Annotation> implements OffsetMapping.Factory<T>
                            {
                                private final Class<T> annotationType;
                                
                                public OfDefaultValue(final Class<T> annotationType) {
                                    this.annotationType = annotationType;
                                }
                                
                                public Class<T> getAnnotationType() {
                                    return this.annotationType;
                                }
                                
                                public OffsetMapping make(final MethodDescription.InDefinedShape target, final AnnotationDescription.Loadable<T> annotation) {
                                    throw new UnsupportedOperationException("This factory does not support binding a method receiver");
                                }
                                
                                public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<T> annotation) {
                                    return new ForStackManipulation(DefaultValue.of(target.getType()), target.getType(), target.getType());
                                }
                                
                                @Override
                                public boolean equals(@MaybeNull final Object o) {
                                    return this == o || (o != null && this.getClass() == o.getClass() && this.annotationType.equals(((OfDefaultValue)o).annotationType));
                                }
                                
                                @Override
                                public int hashCode() {
                                    return this.getClass().hashCode() * 31 + this.annotationType.hashCode();
                                }
                            }
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            public static class OfAnnotationProperty<T extends Annotation> extends WithParameterSupportOnly<T>
                            {
                                private final Class<T> annotationType;
                                private final MethodDescription.InDefinedShape property;
                                
                                protected OfAnnotationProperty(final Class<T> annotationType, final MethodDescription.InDefinedShape property) {
                                    this.annotationType = annotationType;
                                    this.property = property;
                                }
                                
                                public static <S extends Annotation> OffsetMapping.Factory<S> of(final Class<S> annotationType, final String property) {
                                    if (!annotationType.isAnnotation()) {
                                        throw new IllegalArgumentException("Not an annotation type: " + annotationType);
                                    }
                                    try {
                                        return new OfAnnotationProperty<S>(annotationType, new MethodDescription.ForLoadedMethod(annotationType.getMethod(property, (Class<?>[])new Class[0])));
                                    }
                                    catch (final NoSuchMethodException exception) {
                                        throw new IllegalArgumentException("Cannot find a property " + property + " on " + annotationType, exception);
                                    }
                                }
                                
                                public Class<T> getAnnotationType() {
                                    return this.annotationType;
                                }
                                
                                public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<T> annotation) {
                                    final ConstantValue value = ConstantValue.Simple.wrapOrNull(annotation.getValue(this.property).resolve());
                                    if (value == null) {
                                        throw new IllegalStateException("Not a constant value property: " + this.property);
                                    }
                                    return new ForStackManipulation(value.toStackManipulation(), value.getTypeDescription().asGenericType(), target.getType());
                                }
                                
                                @Override
                                public boolean equals(@MaybeNull final Object o) {
                                    return this == o || (o != null && this.getClass() == o.getClass() && this.annotationType.equals(((OfAnnotationProperty)o).annotationType) && this.property.equals(((OfAnnotationProperty)o).property));
                                }
                                
                                @Override
                                public int hashCode() {
                                    return (this.getClass().hashCode() * 31 + this.annotationType.hashCode()) * 31 + this.property.hashCode();
                                }
                            }
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            public static class OfSerializedConstant<T extends Annotation> extends OffsetMapping.Factory.AbstractBase<T>
                            {
                                private final Class<T> annotationType;
                                private final StackManipulation deserialization;
                                private final TypeDescription.Generic typeDescription;
                                
                                protected OfSerializedConstant(final Class<T> annotationType, final StackManipulation deserialization, final TypeDescription.Generic typeDescription) {
                                    this.annotationType = annotationType;
                                    this.deserialization = deserialization;
                                    this.typeDescription = typeDescription;
                                }
                                
                                public static <S extends Annotation, U extends Serializable> OffsetMapping.Factory<S> of(final Class<S> type, final U value, final Class<? super U> targetType) {
                                    if (!targetType.isInstance(value)) {
                                        throw new IllegalArgumentException(value + " is no instance of " + targetType);
                                    }
                                    return new OfSerializedConstant<S>(type, SerializedConstant.of(value), TypeDescription.ForLoadedType.of(targetType).asGenericType());
                                }
                                
                                public Class<T> getAnnotationType() {
                                    return this.annotationType;
                                }
                                
                                @Override
                                protected OffsetMapping make(final TypeDescription.Generic target, final AnnotationDescription.Loadable<T> annotation) {
                                    return new ForStackManipulation(this.deserialization, this.typeDescription, target);
                                }
                                
                                @Override
                                public boolean equals(@MaybeNull final Object o) {
                                    return this == o || (o != null && this.getClass() == o.getClass() && this.annotationType.equals(((OfSerializedConstant)o).annotationType) && this.deserialization.equals(((OfSerializedConstant)o).deserialization) && this.typeDescription.equals(((OfSerializedConstant)o).typeDescription));
                                }
                                
                                @Override
                                public int hashCode() {
                                    return ((this.getClass().hashCode() * 31 + this.annotationType.hashCode()) * 31 + this.deserialization.hashCode()) * 31 + this.typeDescription.hashCode();
                                }
                            }
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            public static class OfDynamicInvocation<T extends Annotation> extends OffsetMapping.Factory.AbstractBase<T>
                            {
                                private final Class<T> annotationType;
                                private final MethodDescription.InDefinedShape bootstrapMethod;
                                private final List<? extends JavaConstant> arguments;
                                
                                public OfDynamicInvocation(final Class<T> annotationType, final MethodDescription.InDefinedShape bootstrapMethod, final List<? extends JavaConstant> arguments) {
                                    this.annotationType = annotationType;
                                    this.bootstrapMethod = bootstrapMethod;
                                    this.arguments = arguments;
                                }
                                
                                public Class<T> getAnnotationType() {
                                    return this.annotationType;
                                }
                                
                                @Override
                                protected OffsetMapping make(final TypeDescription.Generic target, final AnnotationDescription.Loadable<T> annotation) {
                                    if (!target.isInterface()) {
                                        throw new IllegalArgumentException(target + " is not an interface");
                                    }
                                    if (!target.getInterfaces().isEmpty()) {
                                        throw new IllegalArgumentException(target + " must not extend other interfaces");
                                    }
                                    if (!target.isPublic()) {
                                        throw new IllegalArgumentException(target + " is mot public");
                                    }
                                    final MethodList<?> methodCandidates = target.getDeclaredMethods().filter(ElementMatchers.isAbstract());
                                    if (methodCandidates.size() != 1) {
                                        throw new IllegalArgumentException(target + " must declare exactly one abstract method");
                                    }
                                    return new ForStackManipulation(MethodInvocation.invoke(this.bootstrapMethod).dynamic(methodCandidates.getOnly().getInternalName(), target.asErasure(), Collections.emptyList(), this.arguments), target, target);
                                }
                                
                                @Override
                                public boolean equals(@MaybeNull final Object o) {
                                    return this == o || (o != null && this.getClass() == o.getClass() && this.annotationType.equals(((OfDynamicInvocation)o).annotationType) && this.bootstrapMethod.equals(((OfDynamicInvocation)o).bootstrapMethod) && this.arguments.equals(((OfDynamicInvocation)o).arguments));
                                }
                                
                                @Override
                                public int hashCode() {
                                    return ((this.getClass().hashCode() * 31 + this.annotationType.hashCode()) * 31 + this.bootstrapMethod.hashCode()) * 31 + this.arguments.hashCode();
                                }
                            }
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            public static class Factory<T extends Annotation> extends OffsetMapping.Factory.AbstractBase<T>
                            {
                                private final Class<T> annotationType;
                                private final StackManipulation stackManipulation;
                                private final TypeDescription.Generic typeDescription;
                                
                                public Factory(final Class<T> annotationType, final ConstantValue value) {
                                    this(annotationType, value.toStackManipulation(), value.getTypeDescription().asGenericType());
                                }
                                
                                public Factory(final Class<T> annotationType, final StackManipulation stackManipulation, final TypeDescription.Generic typeDescription) {
                                    this.annotationType = annotationType;
                                    this.stackManipulation = stackManipulation;
                                    this.typeDescription = typeDescription;
                                }
                                
                                public Class<T> getAnnotationType() {
                                    return this.annotationType;
                                }
                                
                                @Override
                                protected OffsetMapping make(final TypeDescription.Generic target, final AnnotationDescription.Loadable<T> annotation) {
                                    return new ForStackManipulation(this.stackManipulation, this.typeDescription, target);
                                }
                                
                                @Override
                                public boolean equals(@MaybeNull final Object o) {
                                    return this == o || (o != null && this.getClass() == o.getClass() && this.annotationType.equals(((Factory)o).annotationType) && this.stackManipulation.equals(((Factory)o).stackManipulation) && this.typeDescription.equals(((Factory)o).typeDescription));
                                }
                                
                                @Override
                                public int hashCode() {
                                    return ((this.getClass().hashCode() * 31 + this.annotationType.hashCode()) * 31 + this.stackManipulation.hashCode()) * 31 + this.typeDescription.hashCode();
                                }
                            }
                        }
                        
                        @HashCodeAndEqualsPlugin.Enhance
                        public static class ForArgument implements OffsetMapping
                        {
                            private final TypeDescription.Generic targetType;
                            private final int index;
                            @MaybeNull
                            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                            private final Assigner.Typing typing;
                            private final Source source;
                            private final boolean optional;
                            
                            public ForArgument(final TypeDescription.Generic targetType, final int index, @MaybeNull final Assigner.Typing typing, final Source source, final boolean optional) {
                                this.targetType = targetType;
                                this.index = index;
                                this.typing = typing;
                                this.source = source;
                                this.optional = optional;
                            }
                            
                            public OffsetMapping.Resolved resolve(final Assigner assigner, final Assigner.Typing typing, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                                return new Resolved(this.targetType, this.index, (this.typing == null) ? typing : this.typing, this.source, this.optional, assigner, instrumentedMethod);
                            }
                            
                            @Override
                            public boolean equals(@MaybeNull final Object o) {
                                if (this == o) {
                                    return true;
                                }
                                if (o == null) {
                                    return false;
                                }
                                if (this.getClass() != o.getClass()) {
                                    return false;
                                }
                                if (this.index != ((ForArgument)o).index) {
                                    return false;
                                }
                                if (this.optional != ((ForArgument)o).optional) {
                                    return false;
                                }
                                final Assigner.Typing typing = this.typing;
                                final Assigner.Typing typing2 = ((ForArgument)o).typing;
                                final Assigner.Typing typing4;
                                final Assigner.Typing typing3 = typing4 = typing;
                                if (typing2 != null) {
                                    if (typing4 != null) {
                                        if (!typing3.equals(typing2)) {
                                            return false;
                                        }
                                        return this.source.equals(((ForArgument)o).source) && this.targetType.equals(((ForArgument)o).targetType);
                                    }
                                }
                                else if (typing4 == null) {
                                    return this.source.equals(((ForArgument)o).source) && this.targetType.equals(((ForArgument)o).targetType);
                                }
                                return false;
                            }
                            
                            @Override
                            public int hashCode() {
                                final int n = ((this.getClass().hashCode() * 31 + this.targetType.hashCode()) * 31 + this.index) * 31;
                                final Assigner.Typing typing = this.typing;
                                if (typing != null) {
                                    final int n2 = n + typing.hashCode();
                                }
                                return (n * 31 + this.source.hashCode()) * 31 + (this.optional ? 1 : 0);
                            }
                            
                            protected enum Factory implements OffsetMapping.Factory<Argument>
                            {
                                INSTANCE;
                                
                                private static final MethodDescription.InDefinedShape ARGUMENT_VALUE;
                                private static final MethodDescription.InDefinedShape ARGUMENT_TYPING;
                                private static final MethodDescription.InDefinedShape ARGUMENT_SOURCE;
                                private static final MethodDescription.InDefinedShape ARGUMENT_OPTIONAL;
                                
                                public Class<Argument> getAnnotationType() {
                                    return Argument.class;
                                }
                                
                                public OffsetMapping make(final MethodDescription.InDefinedShape target, final AnnotationDescription.Loadable<Argument> annotation) {
                                    return new ForArgument(target.getDeclaringType().asGenericType(), annotation.getValue(Factory.ARGUMENT_VALUE).resolve((Class<? extends Integer>)Integer.class), annotation.getValue(Factory.ARGUMENT_TYPING).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Assigner.Typing.class), annotation.getValue(Factory.ARGUMENT_SOURCE).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Source.class), annotation.getValue(Factory.ARGUMENT_OPTIONAL).resolve((Class<? extends Boolean>)Boolean.class));
                                }
                                
                                public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<Argument> annotation) {
                                    final int index = annotation.getValue(Factory.ARGUMENT_VALUE).resolve((Class<? extends Integer>)Integer.class);
                                    if (index < 0) {
                                        throw new IllegalStateException("Cannot assign negative parameter index " + index + " for " + target);
                                    }
                                    return new ForArgument(target.getType(), index, annotation.getValue(Factory.ARGUMENT_TYPING).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Assigner.Typing.class), annotation.getValue(Factory.ARGUMENT_SOURCE).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Source.class), annotation.getValue(Factory.ARGUMENT_OPTIONAL).resolve((Class<? extends Boolean>)Boolean.class));
                                }
                                
                                static {
                                    final MethodList<MethodDescription.InDefinedShape> methods = TypeDescription.ForLoadedType.of(Argument.class).getDeclaredMethods();
                                    ARGUMENT_VALUE = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("value")).getOnly();
                                    ARGUMENT_TYPING = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("typing")).getOnly();
                                    ARGUMENT_SOURCE = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("source")).getOnly();
                                    ARGUMENT_OPTIONAL = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("optional")).getOnly();
                                }
                            }
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            protected static class Resolved implements OffsetMapping.Resolved
                            {
                                private final TypeDescription.Generic targetType;
                                private final int index;
                                private final Assigner.Typing typing;
                                private final Source source;
                                private final boolean optional;
                                private final Assigner assigner;
                                private final MethodDescription instrumentedMethod;
                                
                                protected Resolved(final TypeDescription.Generic targetType, final int index, final Assigner.Typing typing, final Source source, final boolean optional, final Assigner assigner, final MethodDescription instrumentedMethod) {
                                    this.targetType = targetType;
                                    this.index = index;
                                    this.typing = typing;
                                    this.source = source;
                                    this.optional = optional;
                                    this.assigner = assigner;
                                    this.instrumentedMethod = instrumentedMethod;
                                }
                                
                                public StackManipulation apply(final TypeDescription receiver, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result, final TypeDescription.Generic current, final JavaConstant.MethodHandle methodHandle, final Map<Integer, Integer> offsets, final int offset) {
                                    final Source.Value value = this.source.argument(this.index, parameters, offsets, original, this.instrumentedMethod);
                                    if (value != null) {
                                        final StackManipulation assignment = this.assigner.assign(value.getTypeDescription(), this.targetType, this.typing);
                                        if (!assignment.isValid()) {
                                            throw new IllegalStateException("Cannot assign " + value.getTypeDescription() + " to " + this.targetType);
                                        }
                                        return new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.of(value.getTypeDescription()).loadFrom(value.getOffset()), assignment });
                                    }
                                    else {
                                        if (this.optional) {
                                            return DefaultValue.of(this.targetType);
                                        }
                                        throw new IllegalStateException("No argument with index " + this.index + " available for " + original);
                                    }
                                }
                                
                                @Override
                                public boolean equals(@MaybeNull final Object o) {
                                    return this == o || (o != null && this.getClass() == o.getClass() && this.index == ((Resolved)o).index && this.optional == ((Resolved)o).optional && this.typing.equals(((Resolved)o).typing) && this.source.equals(((Resolved)o).source) && this.targetType.equals(((Resolved)o).targetType) && this.assigner.equals(((Resolved)o).assigner) && this.instrumentedMethod.equals(((Resolved)o).instrumentedMethod));
                                }
                                
                                @Override
                                public int hashCode() {
                                    return ((((((this.getClass().hashCode() * 31 + this.targetType.hashCode()) * 31 + this.index) * 31 + this.typing.hashCode()) * 31 + this.source.hashCode()) * 31 + (this.optional ? 1 : 0)) * 31 + this.assigner.hashCode()) * 31 + this.instrumentedMethod.hashCode();
                                }
                            }
                        }
                        
                        @HashCodeAndEqualsPlugin.Enhance
                        public static class ForThisReference implements OffsetMapping
                        {
                            private final TypeDescription.Generic targetType;
                            @MaybeNull
                            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                            private final Assigner.Typing typing;
                            private final Source source;
                            private final boolean optional;
                            
                            public ForThisReference(final TypeDescription.Generic targetType, @MaybeNull final Assigner.Typing typing, final Source source, final boolean optional) {
                                this.targetType = targetType;
                                this.typing = typing;
                                this.source = source;
                                this.optional = optional;
                            }
                            
                            public Resolved resolve(final Assigner assigner, final Assigner.Typing typing, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                                return new Resolved(this.targetType, (this.typing == null) ? typing : this.typing, this.source, this.optional, assigner, instrumentedMethod);
                            }
                            
                            @Override
                            public boolean equals(@MaybeNull final Object o) {
                                if (this == o) {
                                    return true;
                                }
                                if (o == null) {
                                    return false;
                                }
                                if (this.getClass() != o.getClass()) {
                                    return false;
                                }
                                if (this.optional != ((ForThisReference)o).optional) {
                                    return false;
                                }
                                final Assigner.Typing typing = this.typing;
                                final Assigner.Typing typing2 = ((ForThisReference)o).typing;
                                final Assigner.Typing typing4;
                                final Assigner.Typing typing3 = typing4 = typing;
                                if (typing2 != null) {
                                    if (typing4 != null) {
                                        if (!typing3.equals(typing2)) {
                                            return false;
                                        }
                                        return this.source.equals(((ForThisReference)o).source) && this.targetType.equals(((ForThisReference)o).targetType);
                                    }
                                }
                                else if (typing4 == null) {
                                    return this.source.equals(((ForThisReference)o).source) && this.targetType.equals(((ForThisReference)o).targetType);
                                }
                                return false;
                            }
                            
                            @Override
                            public int hashCode() {
                                final int n = (this.getClass().hashCode() * 31 + this.targetType.hashCode()) * 31;
                                final Assigner.Typing typing = this.typing;
                                if (typing != null) {
                                    final int n2 = n + typing.hashCode();
                                }
                                return (n * 31 + this.source.hashCode()) * 31 + (this.optional ? 1 : 0);
                            }
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            protected static class Resolved implements OffsetMapping.Resolved
                            {
                                private final TypeDescription.Generic targetType;
                                private final Assigner.Typing typing;
                                private final Source source;
                                private final boolean optional;
                                private final Assigner assigner;
                                private final MethodDescription instrumentedMethod;
                                
                                protected Resolved(final TypeDescription.Generic targetType, final Assigner.Typing typing, final Source source, final boolean optional, final Assigner assigner, final MethodDescription instrumentedMethod) {
                                    this.targetType = targetType;
                                    this.typing = typing;
                                    this.source = source;
                                    this.optional = optional;
                                    this.assigner = assigner;
                                    this.instrumentedMethod = instrumentedMethod;
                                }
                                
                                public StackManipulation apply(final TypeDescription receiver, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result, final TypeDescription.Generic current, final JavaConstant.MethodHandle methodHandle, final Map<Integer, Integer> offsets, final int offset) {
                                    final Source.Value value = this.source.self(parameters, offsets, original, this.instrumentedMethod);
                                    if (value != null) {
                                        final StackManipulation assignment = this.assigner.assign(value.getTypeDescription(), this.targetType, this.typing);
                                        if (!assignment.isValid()) {
                                            throw new IllegalStateException("Cannot assign " + value.getTypeDescription() + " to " + this.targetType);
                                        }
                                        return new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.of(value.getTypeDescription()).loadFrom(value.getOffset()), assignment });
                                    }
                                    else {
                                        if (this.optional) {
                                            return DefaultValue.of(this.targetType);
                                        }
                                        throw new IllegalStateException("No this reference available for " + original);
                                    }
                                }
                                
                                @Override
                                public boolean equals(@MaybeNull final Object o) {
                                    return this == o || (o != null && this.getClass() == o.getClass() && this.optional == ((Resolved)o).optional && this.typing.equals(((Resolved)o).typing) && this.source.equals(((Resolved)o).source) && this.targetType.equals(((Resolved)o).targetType) && this.assigner.equals(((Resolved)o).assigner) && this.instrumentedMethod.equals(((Resolved)o).instrumentedMethod));
                                }
                                
                                @Override
                                public int hashCode() {
                                    return (((((this.getClass().hashCode() * 31 + this.targetType.hashCode()) * 31 + this.typing.hashCode()) * 31 + this.source.hashCode()) * 31 + (this.optional ? 1 : 0)) * 31 + this.assigner.hashCode()) * 31 + this.instrumentedMethod.hashCode();
                                }
                            }
                            
                            protected enum Factory implements OffsetMapping.Factory<This>
                            {
                                INSTANCE;
                                
                                private static final MethodDescription.InDefinedShape THIS_TYPING;
                                private static final MethodDescription.InDefinedShape THIS_SOURCE;
                                private static final MethodDescription.InDefinedShape THIS_OPTIONAL;
                                
                                public Class<This> getAnnotationType() {
                                    return This.class;
                                }
                                
                                public OffsetMapping make(final MethodDescription.InDefinedShape target, final AnnotationDescription.Loadable<This> annotation) {
                                    return new ForThisReference(target.getDeclaringType().asGenericType(), annotation.getValue(Factory.THIS_TYPING).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Assigner.Typing.class), annotation.getValue(Factory.THIS_SOURCE).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Source.class), annotation.getValue(Factory.THIS_OPTIONAL).resolve((Class<? extends Boolean>)Boolean.class));
                                }
                                
                                public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<This> annotation) {
                                    return new ForThisReference(target.getType(), annotation.getValue(Factory.THIS_TYPING).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Assigner.Typing.class), annotation.getValue(Factory.THIS_SOURCE).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Source.class), annotation.getValue(Factory.THIS_OPTIONAL).resolve((Class<? extends Boolean>)Boolean.class));
                                }
                                
                                static {
                                    final MethodList<MethodDescription.InDefinedShape> methods = TypeDescription.ForLoadedType.of(This.class).getDeclaredMethods();
                                    THIS_TYPING = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("typing")).getOnly();
                                    THIS_SOURCE = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("source")).getOnly();
                                    THIS_OPTIONAL = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("optional")).getOnly();
                                }
                            }
                        }
                        
                        @HashCodeAndEqualsPlugin.Enhance
                        public static class ForAllArguments implements OffsetMapping
                        {
                            private final TypeDescription.Generic targetComponentType;
                            @MaybeNull
                            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                            private final Assigner.Typing typing;
                            private final Source source;
                            private final boolean includeSelf;
                            private final boolean nullIfEmpty;
                            
                            public ForAllArguments(final TypeDescription.Generic targetComponentType, @MaybeNull final Assigner.Typing typing, final Source source, final boolean includeSelf, final boolean nullIfEmpty) {
                                this.targetComponentType = targetComponentType;
                                this.typing = typing;
                                this.source = source;
                                this.includeSelf = includeSelf;
                                this.nullIfEmpty = nullIfEmpty;
                            }
                            
                            public OffsetMapping.Resolved resolve(final Assigner assigner, final Assigner.Typing typing, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                                return new Resolved(this.targetComponentType, (this.typing == null) ? typing : this.typing, this.source, this.includeSelf, this.nullIfEmpty, assigner, instrumentedMethod);
                            }
                            
                            @Override
                            public boolean equals(@MaybeNull final Object o) {
                                if (this == o) {
                                    return true;
                                }
                                if (o == null) {
                                    return false;
                                }
                                if (this.getClass() != o.getClass()) {
                                    return false;
                                }
                                if (this.includeSelf != ((ForAllArguments)o).includeSelf) {
                                    return false;
                                }
                                if (this.nullIfEmpty != ((ForAllArguments)o).nullIfEmpty) {
                                    return false;
                                }
                                final Assigner.Typing typing = this.typing;
                                final Assigner.Typing typing2 = ((ForAllArguments)o).typing;
                                final Assigner.Typing typing4;
                                final Assigner.Typing typing3 = typing4 = typing;
                                if (typing2 != null) {
                                    if (typing4 != null) {
                                        if (!typing3.equals(typing2)) {
                                            return false;
                                        }
                                        return this.source.equals(((ForAllArguments)o).source) && this.targetComponentType.equals(((ForAllArguments)o).targetComponentType);
                                    }
                                }
                                else if (typing4 == null) {
                                    return this.source.equals(((ForAllArguments)o).source) && this.targetComponentType.equals(((ForAllArguments)o).targetComponentType);
                                }
                                return false;
                            }
                            
                            @Override
                            public int hashCode() {
                                final int n = (this.getClass().hashCode() * 31 + this.targetComponentType.hashCode()) * 31;
                                final Assigner.Typing typing = this.typing;
                                if (typing != null) {
                                    final int n2 = n + typing.hashCode();
                                }
                                return ((n * 31 + this.source.hashCode()) * 31 + (this.includeSelf ? 1 : 0)) * 31 + (this.nullIfEmpty ? 1 : 0);
                            }
                            
                            protected enum Factory implements OffsetMapping.Factory<AllArguments>
                            {
                                INSTANCE;
                                
                                private static final MethodDescription.InDefinedShape ALL_ARGUMENTS_TYPING;
                                private static final MethodDescription.InDefinedShape ALL_ARGUMENTS_SOURCE;
                                private static final MethodDescription.InDefinedShape ALL_ARGUMENTS_INCLUDE_SELF;
                                private static final MethodDescription.InDefinedShape ALL_ARGUMENTS_NULL_IF_EMPTY;
                                
                                public Class<AllArguments> getAnnotationType() {
                                    return AllArguments.class;
                                }
                                
                                public OffsetMapping make(final MethodDescription.InDefinedShape target, final AnnotationDescription.Loadable<AllArguments> annotation) {
                                    throw new UnsupportedOperationException("This factory does not support binding a method receiver");
                                }
                                
                                @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
                                public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<AllArguments> annotation) {
                                    if (!target.getType().isArray()) {
                                        throw new IllegalStateException("Expected array as parameter type for " + target);
                                    }
                                    return new ForAllArguments(target.getType().getComponentType(), annotation.getValue(Factory.ALL_ARGUMENTS_TYPING).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Assigner.Typing.class), annotation.getValue(Factory.ALL_ARGUMENTS_SOURCE).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Source.class), annotation.getValue(Factory.ALL_ARGUMENTS_INCLUDE_SELF).resolve((Class<? extends Boolean>)Boolean.class), annotation.getValue(Factory.ALL_ARGUMENTS_NULL_IF_EMPTY).resolve((Class<? extends Boolean>)Boolean.class));
                                }
                                
                                static {
                                    final MethodList<MethodDescription.InDefinedShape> methods = TypeDescription.ForLoadedType.of(AllArguments.class).getDeclaredMethods();
                                    ALL_ARGUMENTS_TYPING = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("typing")).getOnly();
                                    ALL_ARGUMENTS_SOURCE = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("source")).getOnly();
                                    ALL_ARGUMENTS_INCLUDE_SELF = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("includeSelf")).getOnly();
                                    ALL_ARGUMENTS_NULL_IF_EMPTY = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("nullIfEmpty")).getOnly();
                                }
                            }
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            protected static class Resolved implements OffsetMapping.Resolved
                            {
                                private final TypeDescription.Generic targetComponentType;
                                private final Assigner.Typing typing;
                                private final Source source;
                                private final boolean includeSelf;
                                private final boolean nullIfEmpty;
                                private final Assigner assigner;
                                private final MethodDescription instrumentedMethod;
                                
                                protected Resolved(final TypeDescription.Generic targetComponentType, final Assigner.Typing typing, final Source source, final boolean includeSelf, final boolean nullIfEmpty, final Assigner assigner, final MethodDescription instrumentedMethod) {
                                    this.targetComponentType = targetComponentType;
                                    this.typing = typing;
                                    this.source = source;
                                    this.includeSelf = includeSelf;
                                    this.nullIfEmpty = nullIfEmpty;
                                    this.assigner = assigner;
                                    this.instrumentedMethod = instrumentedMethod;
                                }
                                
                                public StackManipulation apply(final TypeDescription receiver, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result, final TypeDescription.Generic current, final JavaConstant.MethodHandle methodHandle, final Map<Integer, Integer> offsets, final int offset) {
                                    final List<Source.Value> values = this.source.arguments(this.includeSelf, parameters, offsets, original, this.instrumentedMethod);
                                    if (this.nullIfEmpty && values.isEmpty()) {
                                        return NullConstant.INSTANCE;
                                    }
                                    final List<StackManipulation> stackManipulations = new ArrayList<StackManipulation>();
                                    for (final Source.Value value : values) {
                                        final StackManipulation assignment = this.assigner.assign(value.getTypeDescription(), this.targetComponentType, this.typing);
                                        if (!assignment.isValid()) {
                                            throw new IllegalStateException("Cannot assign " + value.getTypeDescription() + " to " + this.targetComponentType);
                                        }
                                        stackManipulations.add(new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.of(value.getTypeDescription()).loadFrom(value.getOffset()), assignment }));
                                    }
                                    return ArrayFactory.forType(this.targetComponentType).withValues(stackManipulations);
                                }
                                
                                @Override
                                public boolean equals(@MaybeNull final Object o) {
                                    return this == o || (o != null && this.getClass() == o.getClass() && this.includeSelf == ((Resolved)o).includeSelf && this.nullIfEmpty == ((Resolved)o).nullIfEmpty && this.typing.equals(((Resolved)o).typing) && this.source.equals(((Resolved)o).source) && this.targetComponentType.equals(((Resolved)o).targetComponentType) && this.assigner.equals(((Resolved)o).assigner) && this.instrumentedMethod.equals(((Resolved)o).instrumentedMethod));
                                }
                                
                                @Override
                                public int hashCode() {
                                    return ((((((this.getClass().hashCode() * 31 + this.targetComponentType.hashCode()) * 31 + this.typing.hashCode()) * 31 + this.source.hashCode()) * 31 + (this.includeSelf ? 1 : 0)) * 31 + (this.nullIfEmpty ? 1 : 0)) * 31 + this.assigner.hashCode()) * 31 + this.instrumentedMethod.hashCode();
                                }
                            }
                        }
                        
                        @HashCodeAndEqualsPlugin.Enhance
                        public static class ForSelfCallHandle implements OffsetMapping
                        {
                            private final Source source;
                            private final boolean bound;
                            
                            public ForSelfCallHandle(final Source source, final boolean bound) {
                                this.source = source;
                                this.bound = bound;
                            }
                            
                            public Resolved resolve(final Assigner assigner, final Assigner.Typing typing, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                                return this.bound ? new Bound(this.source, instrumentedMethod) : new Unbound(this.source, instrumentedMethod);
                            }
                            
                            @Override
                            public boolean equals(@MaybeNull final Object o) {
                                return this == o || (o != null && this.getClass() == o.getClass() && this.bound == ((ForSelfCallHandle)o).bound && this.source.equals(((ForSelfCallHandle)o).source));
                            }
                            
                            @Override
                            public int hashCode() {
                                return (this.getClass().hashCode() * 31 + this.source.hashCode()) * 31 + (this.bound ? 1 : 0);
                            }
                            
                            protected enum Factory implements OffsetMapping.Factory<SelfCallHandle>
                            {
                                INSTANCE;
                                
                                private static final MethodDescription.InDefinedShape ALL_ARGUMENTS_SOURCE;
                                private static final MethodDescription.InDefinedShape ALL_ARGUMENTS_BOUND;
                                
                                public Class<SelfCallHandle> getAnnotationType() {
                                    return SelfCallHandle.class;
                                }
                                
                                public OffsetMapping make(final MethodDescription.InDefinedShape target, final AnnotationDescription.Loadable<SelfCallHandle> annotation) {
                                    throw new UnsupportedOperationException("This factory does not support binding a method receiver");
                                }
                                
                                public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<SelfCallHandle> annotation) {
                                    if (!target.getType().asErasure().isAssignableFrom(JavaType.METHOD_HANDLE.getTypeStub())) {
                                        throw new IllegalStateException("Cannot assign method handle to " + target);
                                    }
                                    return new ForSelfCallHandle(annotation.getValue(Factory.ALL_ARGUMENTS_SOURCE).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Source.class), annotation.getValue(Factory.ALL_ARGUMENTS_BOUND).resolve((Class<? extends Boolean>)Boolean.class));
                                }
                                
                                static {
                                    final MethodList<MethodDescription.InDefinedShape> methods = TypeDescription.ForLoadedType.of(SelfCallHandle.class).getDeclaredMethods();
                                    ALL_ARGUMENTS_SOURCE = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("source")).getOnly();
                                    ALL_ARGUMENTS_BOUND = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("bound")).getOnly();
                                }
                            }
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            protected static class Bound implements Resolved
                            {
                                private final Source source;
                                private final MethodDescription instrumentedMethod;
                                
                                protected Bound(final Source source, final MethodDescription instrumentedMethod) {
                                    this.source = source;
                                    this.instrumentedMethod = instrumentedMethod;
                                }
                                
                                public StackManipulation apply(final TypeDescription receiver, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result, final TypeDescription.Generic current, final JavaConstant.MethodHandle methodHandle, final Map<Integer, Integer> offsets, final int offset) {
                                    final Source.Value dispatched = this.source.self(parameters, offsets, original, this.instrumentedMethod);
                                    final List<Source.Value> values = this.source.arguments(false, parameters, offsets, original, this.instrumentedMethod);
                                    final List<StackManipulation> stackManipulations = new ArrayList<StackManipulation>(1 + (values.size() + ((dispatched == null) ? 0 : 2)) + (values.isEmpty() ? 0 : 1));
                                    stackManipulations.add(this.source.handle(methodHandle, this.instrumentedMethod).toStackManipulation());
                                    if (dispatched != null) {
                                        stackManipulations.add(MethodVariableAccess.of(dispatched.getTypeDescription()).loadFrom(dispatched.getOffset()));
                                        stackManipulations.add(MethodInvocation.invoke(new MethodDescription.Latent(JavaType.METHOD_HANDLE.getTypeStub(), new MethodDescription.Token("bindTo", 1, JavaType.METHOD_HANDLE.getTypeStub().asGenericType(), (List<? extends TypeDescription.Generic>)new TypeList.Generic.Explicit(new TypeDefinition[] { TypeDefinition.Sort.describe(Object.class) })))));
                                    }
                                    if (!values.isEmpty()) {
                                        for (final Source.Value value : values) {
                                            stackManipulations.add(MethodVariableAccess.of(value.getTypeDescription()).loadFrom(value.getOffset()));
                                        }
                                        stackManipulations.add(MethodInvocation.invoke(new MethodDescription.Latent(JavaType.METHOD_HANDLES.getTypeStub(), new MethodDescription.Token("insertArguments", 9, JavaType.METHOD_HANDLE.getTypeStub().asGenericType(), (List<? extends TypeDescription.Generic>)new TypeList.Generic.Explicit(new TypeDefinition[] { JavaType.METHOD_HANDLE.getTypeStub(), TypeDefinition.Sort.describe(Integer.TYPE), TypeDefinition.Sort.describe(Object[].class) })))));
                                    }
                                    return new StackManipulation.Compound(stackManipulations);
                                }
                                
                                @Override
                                public boolean equals(@MaybeNull final Object o) {
                                    return this == o || (o != null && this.getClass() == o.getClass() && this.source.equals(((Bound)o).source) && this.instrumentedMethod.equals(((Bound)o).instrumentedMethod));
                                }
                                
                                @Override
                                public int hashCode() {
                                    return (this.getClass().hashCode() * 31 + this.source.hashCode()) * 31 + this.instrumentedMethod.hashCode();
                                }
                            }
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            protected static class Unbound implements Resolved
                            {
                                private final Source source;
                                private final MethodDescription instrumentedMethod;
                                
                                protected Unbound(final Source source, final MethodDescription instrumentedMethod) {
                                    this.source = source;
                                    this.instrumentedMethod = instrumentedMethod;
                                }
                                
                                public StackManipulation apply(final TypeDescription receiver, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result, final TypeDescription.Generic current, final JavaConstant.MethodHandle methodHandle, final Map<Integer, Integer> offsets, final int offset) {
                                    return this.source.handle(methodHandle, this.instrumentedMethod).toStackManipulation();
                                }
                                
                                @Override
                                public boolean equals(@MaybeNull final Object o) {
                                    return this == o || (o != null && this.getClass() == o.getClass() && this.source.equals(((Unbound)o).source) && this.instrumentedMethod.equals(((Unbound)o).instrumentedMethod));
                                }
                                
                                @Override
                                public int hashCode() {
                                    return (this.getClass().hashCode() * 31 + this.source.hashCode()) * 31 + this.instrumentedMethod.hashCode();
                                }
                            }
                        }
                        
                        @HashCodeAndEqualsPlugin.Enhance
                        public abstract static class ForField implements OffsetMapping
                        {
                            private static final MethodDescription.InDefinedShape FIELD_VALUE_VALUE;
                            private static final MethodDescription.InDefinedShape FIELD_VALUE_DECLARING_TYPE;
                            private static final MethodDescription.InDefinedShape FIELD_VALUE_TYPING;
                            private final TypeDescription.Generic target;
                            @MaybeNull
                            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                            private final Assigner.Typing typing;
                            
                            protected ForField(final TypeDescription.Generic target, @MaybeNull final Assigner.Typing typing) {
                                this.target = target;
                                this.typing = typing;
                            }
                            
                            public OffsetMapping.Resolved resolve(final Assigner assigner, final Assigner.Typing typing, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                                final FieldDescription fieldDescription = this.resolve(instrumentedType, instrumentedMethod);
                                if (!fieldDescription.isStatic() && instrumentedMethod.isStatic()) {
                                    throw new IllegalStateException("Cannot access non-static field " + fieldDescription + " from static method " + instrumentedMethod);
                                }
                                final StackManipulation assignment = assigner.assign(fieldDescription.getType(), this.target, (this.typing == null) ? typing : this.typing);
                                if (!assignment.isValid()) {
                                    throw new IllegalStateException("Cannot assign " + fieldDescription + " to " + this.target);
                                }
                                return new OffsetMapping.Resolved.ForStackManipulation(new StackManipulation.Compound(new StackManipulation[] { fieldDescription.isStatic() ? StackManipulation.Trivial.INSTANCE : MethodVariableAccess.loadThis(), FieldAccess.forField(fieldDescription).read(), assignment }));
                            }
                            
                            protected abstract FieldDescription resolve(final TypeDescription p0, final MethodDescription p1);
                            
                            static {
                                final MethodList<MethodDescription.InDefinedShape> methods = TypeDescription.ForLoadedType.of(FieldValue.class).getDeclaredMethods();
                                FIELD_VALUE_VALUE = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("value")).getOnly();
                                FIELD_VALUE_DECLARING_TYPE = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("declaringType")).getOnly();
                                FIELD_VALUE_TYPING = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("typing")).getOnly();
                            }
                            
                            @Override
                            public boolean equals(@MaybeNull final Object o) {
                                if (this == o) {
                                    return true;
                                }
                                if (o == null) {
                                    return false;
                                }
                                if (this.getClass() != o.getClass()) {
                                    return false;
                                }
                                final Assigner.Typing typing = this.typing;
                                final Assigner.Typing typing2 = ((ForField)o).typing;
                                final Assigner.Typing typing4;
                                final Assigner.Typing typing3 = typing4 = typing;
                                if (typing2 != null) {
                                    if (typing4 != null) {
                                        if (!typing3.equals(typing2)) {
                                            return false;
                                        }
                                        return this.target.equals(((ForField)o).target);
                                    }
                                }
                                else if (typing4 == null) {
                                    return this.target.equals(((ForField)o).target);
                                }
                                return false;
                            }
                            
                            @Override
                            public int hashCode() {
                                final int n = (this.getClass().hashCode() * 31 + this.target.hashCode()) * 31;
                                final Assigner.Typing typing = this.typing;
                                if (typing != null) {
                                    final int n2 = n + typing.hashCode();
                                }
                                return n;
                            }
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            public abstract static class Unresolved extends ForField
                            {
                                protected static final String BEAN_PROPERTY = "";
                                private final String name;
                                
                                protected Unresolved(final TypeDescription.Generic target, final Assigner.Typing typing, final String name) {
                                    super(target, typing);
                                    this.name = name;
                                }
                                
                                @Override
                                protected FieldDescription resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                                    final FieldLocator locator = this.fieldLocator(instrumentedType);
                                    final FieldLocator.Resolution resolution = this.name.equals("") ? FieldLocator.Resolution.Simple.ofBeanAccessor(locator, instrumentedMethod) : locator.locate(this.name);
                                    if (!resolution.isResolved()) {
                                        throw new IllegalStateException("Cannot locate field named " + this.name + " for " + instrumentedType);
                                    }
                                    return resolution.getField();
                                }
                                
                                protected abstract FieldLocator fieldLocator(final TypeDescription p0);
                                
                                @Override
                                public boolean equals(@MaybeNull final Object o) {
                                    return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((Unresolved)o).name)));
                                }
                                
                                @Override
                                public int hashCode() {
                                    return super.hashCode() * 31 + this.name.hashCode();
                                }
                                
                                public static class WithImplicitType extends Unresolved
                                {
                                    protected WithImplicitType(final TypeDescription.Generic target, final AnnotationDescription.Loadable<FieldValue> annotation) {
                                        this(target, annotation.getValue(ForField.FIELD_VALUE_TYPING).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Assigner.Typing.class), annotation.getValue(ForField.FIELD_VALUE_VALUE).resolve((Class<? extends String>)String.class));
                                    }
                                    
                                    public WithImplicitType(final TypeDescription.Generic target, final Assigner.Typing typing, final String name) {
                                        super(target, typing, name);
                                    }
                                    
                                    @Override
                                    protected FieldLocator fieldLocator(final TypeDescription instrumentedType) {
                                        return new FieldLocator.ForClassHierarchy(instrumentedType);
                                    }
                                }
                                
                                @HashCodeAndEqualsPlugin.Enhance
                                public static class WithExplicitType extends Unresolved
                                {
                                    private final TypeDescription declaringType;
                                    
                                    protected WithExplicitType(final TypeDescription.Generic target, final AnnotationDescription.Loadable<FieldValue> annotation, final TypeDescription declaringType) {
                                        this(target, annotation.getValue(ForField.FIELD_VALUE_TYPING).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Assigner.Typing.class), annotation.getValue(ForField.FIELD_VALUE_VALUE).resolve((Class<? extends String>)String.class), declaringType);
                                    }
                                    
                                    public WithExplicitType(final TypeDescription.Generic target, final Assigner.Typing typing, final String name, final TypeDescription declaringType) {
                                        super(target, typing, name);
                                        this.declaringType = declaringType;
                                    }
                                    
                                    @Override
                                    protected FieldLocator fieldLocator(final TypeDescription instrumentedType) {
                                        if (!this.declaringType.represents(TargetType.class) && !instrumentedType.isAssignableTo(this.declaringType)) {
                                            throw new IllegalStateException(this.declaringType + " is no super type of " + instrumentedType);
                                        }
                                        return new FieldLocator.ForExactType(TargetType.resolve(this.declaringType, instrumentedType));
                                    }
                                    
                                    @Override
                                    public boolean equals(@MaybeNull final Object o) {
                                        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.declaringType.equals(((WithExplicitType)o).declaringType)));
                                    }
                                    
                                    @Override
                                    public int hashCode() {
                                        return super.hashCode() * 31 + this.declaringType.hashCode();
                                    }
                                }
                                
                                protected enum Factory implements OffsetMapping.Factory<FieldValue>
                                {
                                    INSTANCE;
                                    
                                    public Class<FieldValue> getAnnotationType() {
                                        return FieldValue.class;
                                    }
                                    
                                    public OffsetMapping make(final MethodDescription.InDefinedShape target, final AnnotationDescription.Loadable<FieldValue> annotation) {
                                        final TypeDescription declaringType = annotation.getValue(ForField.FIELD_VALUE_DECLARING_TYPE).resolve((Class<? extends TypeDescription>)TypeDescription.class);
                                        return declaringType.represents(Void.TYPE) ? new WithImplicitType(target.getDeclaringType().asGenericType(), annotation) : new WithExplicitType(target.getDeclaringType().asGenericType(), annotation, declaringType);
                                    }
                                    
                                    public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<FieldValue> annotation) {
                                        final TypeDescription declaringType = annotation.getValue(ForField.FIELD_VALUE_DECLARING_TYPE).resolve((Class<? extends TypeDescription>)TypeDescription.class);
                                        return declaringType.represents(Void.TYPE) ? new WithImplicitType(target.getType(), annotation) : new WithExplicitType(target.getType(), annotation, declaringType);
                                    }
                                }
                            }
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            public static class Resolved extends ForField
                            {
                                private final FieldDescription fieldDescription;
                                
                                public Resolved(final TypeDescription.Generic target, final Assigner.Typing typing, final FieldDescription fieldDescription) {
                                    super(target, typing);
                                    this.fieldDescription = fieldDescription;
                                }
                                
                                @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming declaring type for type member.")
                                @Override
                                protected FieldDescription resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                                    if (!this.fieldDescription.isStatic() && !this.fieldDescription.getDeclaringType().asErasure().isAssignableFrom(instrumentedType)) {
                                        throw new IllegalStateException(this.fieldDescription + " is no member of " + instrumentedType);
                                    }
                                    if (!this.fieldDescription.isVisibleTo(instrumentedType)) {
                                        throw new IllegalStateException("Cannot access " + this.fieldDescription + " from " + instrumentedType);
                                    }
                                    return this.fieldDescription;
                                }
                                
                                @Override
                                public boolean equals(@MaybeNull final Object o) {
                                    return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.fieldDescription.equals(((Resolved)o).fieldDescription)));
                                }
                                
                                @Override
                                public int hashCode() {
                                    return super.hashCode() * 31 + this.fieldDescription.hashCode();
                                }
                                
                                @HashCodeAndEqualsPlugin.Enhance
                                public static class Factory<T extends Annotation> extends OffsetMapping.Factory.AbstractBase<T>
                                {
                                    private final Class<T> annotationType;
                                    private final FieldDescription fieldDescription;
                                    private final Assigner.Typing typing;
                                    
                                    public Factory(final Class<T> annotationType, final FieldDescription fieldDescription) {
                                        this(annotationType, fieldDescription, Assigner.Typing.STATIC);
                                    }
                                    
                                    public Factory(final Class<T> annotationType, final FieldDescription fieldDescription, final Assigner.Typing typing) {
                                        this.annotationType = annotationType;
                                        this.fieldDescription = fieldDescription;
                                        this.typing = typing;
                                    }
                                    
                                    public Class<T> getAnnotationType() {
                                        return this.annotationType;
                                    }
                                    
                                    @Override
                                    protected OffsetMapping make(final TypeDescription.Generic target, final AnnotationDescription.Loadable<T> annotation) {
                                        return new ForField.Resolved(target, this.typing, this.fieldDescription);
                                    }
                                    
                                    @Override
                                    public boolean equals(@MaybeNull final Object o) {
                                        return this == o || (o != null && this.getClass() == o.getClass() && this.typing.equals(((Factory)o).typing) && this.annotationType.equals(((Factory)o).annotationType) && this.fieldDescription.equals(((Factory)o).fieldDescription));
                                    }
                                    
                                    @Override
                                    public int hashCode() {
                                        return ((this.getClass().hashCode() * 31 + this.annotationType.hashCode()) * 31 + this.fieldDescription.hashCode()) * 31 + this.typing.hashCode();
                                    }
                                }
                            }
                        }
                        
                        @HashCodeAndEqualsPlugin.Enhance
                        public abstract static class ForFieldHandle implements OffsetMapping
                        {
                            private final Access access;
                            
                            protected ForFieldHandle(final Access access) {
                                this.access = access;
                            }
                            
                            public OffsetMapping.Resolved resolve(final Assigner assigner, final Assigner.Typing typing, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                                final FieldDescription fieldDescription = this.resolve(instrumentedType, instrumentedMethod);
                                if (!fieldDescription.isStatic() && instrumentedMethod.isStatic()) {
                                    throw new IllegalStateException("Cannot access non-static field " + fieldDescription + " from static method " + instrumentedMethod);
                                }
                                if (fieldDescription.isStatic()) {
                                    return new OffsetMapping.Resolved.ForStackManipulation(this.access.resolve(((ByteCodeElement.TypeDependant<FieldDescription.InDefinedShape, S>)fieldDescription).asDefined()).toStackManipulation());
                                }
                                return new OffsetMapping.Resolved.ForStackManipulation(new StackManipulation.Compound(new StackManipulation[] { this.access.resolve(((ByteCodeElement.TypeDependant<FieldDescription.InDefinedShape, S>)fieldDescription).asDefined()).toStackManipulation(), MethodVariableAccess.REFERENCE.loadFrom(0), MethodInvocation.invoke(new MethodDescription.Latent(JavaType.METHOD_HANDLE.getTypeStub(), new MethodDescription.Token("bindTo", 1, JavaType.METHOD_HANDLE.getTypeStub().asGenericType(), (List<? extends TypeDescription.Generic>)new TypeList.Generic.Explicit(new TypeDefinition[] { TypeDefinition.Sort.describe(Object.class) })))) }));
                            }
                            
                            protected abstract FieldDescription resolve(final TypeDescription p0, final MethodDescription p1);
                            
                            @Override
                            public boolean equals(@MaybeNull final Object o) {
                                return this == o || (o != null && this.getClass() == o.getClass() && this.access.equals(((ForFieldHandle)o).access));
                            }
                            
                            @Override
                            public int hashCode() {
                                return this.getClass().hashCode() * 31 + this.access.hashCode();
                            }
                            
                            public enum Access
                            {
                                GETTER {
                                    @Override
                                    protected JavaConstant.MethodHandle resolve(final FieldDescription.InDefinedShape fieldDescription) {
                                        return JavaConstant.MethodHandle.ofGetter(fieldDescription);
                                    }
                                }, 
                                SETTER {
                                    @Override
                                    protected JavaConstant.MethodHandle resolve(final FieldDescription.InDefinedShape fieldDescription) {
                                        return JavaConstant.MethodHandle.ofSetter(fieldDescription);
                                    }
                                };
                                
                                protected abstract JavaConstant.MethodHandle resolve(final FieldDescription.InDefinedShape p0);
                            }
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            public abstract static class Unresolved extends ForFieldHandle
                            {
                                protected static final String BEAN_PROPERTY = "";
                                private final String name;
                                
                                public Unresolved(final Access access, final String name) {
                                    super(access);
                                    this.name = name;
                                }
                                
                                @Override
                                protected FieldDescription resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                                    final FieldLocator locator = this.fieldLocator(instrumentedType);
                                    final FieldLocator.Resolution resolution = this.name.equals("") ? FieldLocator.Resolution.Simple.ofBeanAccessor(locator, instrumentedMethod) : locator.locate(this.name);
                                    if (!resolution.isResolved()) {
                                        throw new IllegalStateException("Cannot locate field named " + this.name + " for " + instrumentedType);
                                    }
                                    return resolution.getField();
                                }
                                
                                protected abstract FieldLocator fieldLocator(final TypeDescription p0);
                                
                                @Override
                                public boolean equals(@MaybeNull final Object o) {
                                    return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((Unresolved)o).name)));
                                }
                                
                                @Override
                                public int hashCode() {
                                    return super.hashCode() * 31 + this.name.hashCode();
                                }
                                
                                public static class WithImplicitType extends Unresolved
                                {
                                    public WithImplicitType(final Access access, final String name) {
                                        super(access, name);
                                    }
                                    
                                    @Override
                                    protected FieldLocator fieldLocator(final TypeDescription instrumentedType) {
                                        return new FieldLocator.ForClassHierarchy(instrumentedType);
                                    }
                                }
                                
                                @HashCodeAndEqualsPlugin.Enhance
                                public static class WithExplicitType extends Unresolved
                                {
                                    private final TypeDescription declaringType;
                                    
                                    public WithExplicitType(final Access access, final String name, final TypeDescription declaringType) {
                                        super(access, name);
                                        this.declaringType = declaringType;
                                    }
                                    
                                    @Override
                                    protected FieldLocator fieldLocator(final TypeDescription instrumentedType) {
                                        if (!this.declaringType.represents(TargetType.class) && !instrumentedType.isAssignableTo(this.declaringType)) {
                                            throw new IllegalStateException(this.declaringType + " is no super type of " + instrumentedType);
                                        }
                                        return new FieldLocator.ForExactType(TargetType.resolve(this.declaringType, instrumentedType));
                                    }
                                    
                                    @Override
                                    public boolean equals(@MaybeNull final Object o) {
                                        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.declaringType.equals(((WithExplicitType)o).declaringType)));
                                    }
                                    
                                    @Override
                                    public int hashCode() {
                                        return super.hashCode() * 31 + this.declaringType.hashCode();
                                    }
                                }
                                
                                protected enum GetterFactory implements Factory<FieldGetterHandle>
                                {
                                    INSTANCE;
                                    
                                    private static final MethodDescription.InDefinedShape FIELD_GETTER_HANDLE_VALUE;
                                    private static final MethodDescription.InDefinedShape FIELD_GETTER_HANDLE_DECLARING_TYPE;
                                    
                                    public Class<FieldGetterHandle> getAnnotationType() {
                                        return FieldGetterHandle.class;
                                    }
                                    
                                    public OffsetMapping make(final MethodDescription.InDefinedShape target, final AnnotationDescription.Loadable<FieldGetterHandle> annotation) {
                                        throw new UnsupportedOperationException("This factory does not support binding a method receiver");
                                    }
                                    
                                    public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<FieldGetterHandle> annotation) {
                                        if (!target.getType().asErasure().isAssignableFrom(JavaType.METHOD_HANDLE.getTypeStub())) {
                                            throw new IllegalStateException("Cannot assign method handle to " + target);
                                        }
                                        final TypeDescription declaringType = annotation.getValue(GetterFactory.FIELD_GETTER_HANDLE_DECLARING_TYPE).resolve((Class<? extends TypeDescription>)TypeDescription.class);
                                        return declaringType.represents(Void.TYPE) ? new WithImplicitType(Access.GETTER, annotation.getValue(GetterFactory.FIELD_GETTER_HANDLE_VALUE).resolve((Class<? extends String>)String.class)) : new WithExplicitType(Access.GETTER, annotation.getValue(GetterFactory.FIELD_GETTER_HANDLE_VALUE).resolve((Class<? extends String>)String.class), declaringType);
                                    }
                                    
                                    static {
                                        final MethodList<MethodDescription.InDefinedShape> methods = TypeDescription.ForLoadedType.of(FieldGetterHandle.class).getDeclaredMethods();
                                        FIELD_GETTER_HANDLE_VALUE = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("value")).getOnly();
                                        FIELD_GETTER_HANDLE_DECLARING_TYPE = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("declaringType")).getOnly();
                                    }
                                }
                                
                                protected enum SetterFactory implements Factory<FieldSetterHandle>
                                {
                                    INSTANCE;
                                    
                                    private static final MethodDescription.InDefinedShape FIELD_SETTER_HANDLE_VALUE;
                                    private static final MethodDescription.InDefinedShape FIELD_SETTER_HANDLE_DECLARING_TYPE;
                                    
                                    public Class<FieldSetterHandle> getAnnotationType() {
                                        return FieldSetterHandle.class;
                                    }
                                    
                                    public OffsetMapping make(final MethodDescription.InDefinedShape target, final AnnotationDescription.Loadable<FieldSetterHandle> annotation) {
                                        throw new UnsupportedOperationException("This factory does not support binding a method receiver");
                                    }
                                    
                                    public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<FieldSetterHandle> annotation) {
                                        if (!target.getType().asErasure().isAssignableFrom(JavaType.METHOD_HANDLE.getTypeStub())) {
                                            throw new IllegalStateException("Cannot assign method handle to " + target);
                                        }
                                        final TypeDescription declaringType = annotation.getValue(SetterFactory.FIELD_SETTER_HANDLE_DECLARING_TYPE).resolve((Class<? extends TypeDescription>)TypeDescription.class);
                                        return declaringType.represents(Void.TYPE) ? new WithImplicitType(Access.SETTER, annotation.getValue(SetterFactory.FIELD_SETTER_HANDLE_VALUE).resolve((Class<? extends String>)String.class)) : new WithExplicitType(Access.SETTER, annotation.getValue(SetterFactory.FIELD_SETTER_HANDLE_VALUE).resolve((Class<? extends String>)String.class), declaringType);
                                    }
                                    
                                    static {
                                        final MethodList<MethodDescription.InDefinedShape> methods = TypeDescription.ForLoadedType.of(FieldSetterHandle.class).getDeclaredMethods();
                                        FIELD_SETTER_HANDLE_VALUE = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("value")).getOnly();
                                        FIELD_SETTER_HANDLE_DECLARING_TYPE = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("declaringType")).getOnly();
                                    }
                                }
                            }
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            public static class Resolved extends ForFieldHandle
                            {
                                private final FieldDescription fieldDescription;
                                
                                public Resolved(final Access access, final FieldDescription fieldDescription) {
                                    super(access);
                                    this.fieldDescription = fieldDescription;
                                }
                                
                                @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming declaring type for type member.")
                                @Override
                                protected FieldDescription resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                                    if (!this.fieldDescription.isStatic() && !this.fieldDescription.getDeclaringType().asErasure().isAssignableFrom(instrumentedType)) {
                                        throw new IllegalStateException(this.fieldDescription + " is no member of " + instrumentedType);
                                    }
                                    if (!this.fieldDescription.isVisibleTo(instrumentedType)) {
                                        throw new IllegalStateException("Cannot access " + this.fieldDescription + " from " + instrumentedType);
                                    }
                                    return this.fieldDescription;
                                }
                                
                                @Override
                                public boolean equals(@MaybeNull final Object o) {
                                    return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.fieldDescription.equals(((Resolved)o).fieldDescription)));
                                }
                                
                                @Override
                                public int hashCode() {
                                    return super.hashCode() * 31 + this.fieldDescription.hashCode();
                                }
                                
                                @HashCodeAndEqualsPlugin.Enhance
                                public static class Factory<T extends Annotation> implements OffsetMapping.Factory<T>
                                {
                                    private final Class<T> annotationType;
                                    private final FieldDescription fieldDescription;
                                    private final Access access;
                                    
                                    public Factory(final Class<T> annotationType, final FieldDescription fieldDescription, final Access access) {
                                        this.annotationType = annotationType;
                                        this.fieldDescription = fieldDescription;
                                        this.access = access;
                                    }
                                    
                                    public Class<T> getAnnotationType() {
                                        return this.annotationType;
                                    }
                                    
                                    public OffsetMapping make(final MethodDescription.InDefinedShape target, final AnnotationDescription.Loadable<T> annotation) {
                                        throw new UnsupportedOperationException("This factory does not support binding a method receiver");
                                    }
                                    
                                    public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<T> annotation) {
                                        if (!target.getType().asErasure().isAssignableFrom(JavaType.METHOD_HANDLE.getTypeStub())) {
                                            throw new IllegalStateException("Cannot assign method handle to " + target);
                                        }
                                        return new ForFieldHandle.Resolved(this.access, this.fieldDescription);
                                    }
                                    
                                    @Override
                                    public boolean equals(@MaybeNull final Object o) {
                                        return this == o || (o != null && this.getClass() == o.getClass() && this.access.equals(((Factory)o).access) && this.annotationType.equals(((Factory)o).annotationType) && this.fieldDescription.equals(((Factory)o).fieldDescription));
                                    }
                                    
                                    @Override
                                    public int hashCode() {
                                        return ((this.getClass().hashCode() * 31 + this.annotationType.hashCode()) * 31 + this.fieldDescription.hashCode()) * 31 + this.access.hashCode();
                                    }
                                }
                            }
                        }
                        
                        @HashCodeAndEqualsPlugin.Enhance
                        public static class ForOrigin implements OffsetMapping
                        {
                            private final Sort sort;
                            private final Source source;
                            
                            protected ForOrigin(final Sort sort, final Source source) {
                                this.sort = sort;
                                this.source = source;
                            }
                            
                            public OffsetMapping.Resolved resolve(final Assigner assigner, final Assigner.Typing typing, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                                return new Resolved(this.sort, this.source, instrumentedMethod);
                            }
                            
                            @Override
                            public boolean equals(@MaybeNull final Object o) {
                                return this == o || (o != null && this.getClass() == o.getClass() && this.sort.equals(((ForOrigin)o).sort) && this.source.equals(((ForOrigin)o).source));
                            }
                            
                            @Override
                            public int hashCode() {
                                return (this.getClass().hashCode() * 31 + this.sort.hashCode()) * 31 + this.source.hashCode();
                            }
                            
                            protected enum Sort
                            {
                                METHOD {
                                    @Override
                                    protected boolean isRepresentable(final ByteCodeElement.Member original) {
                                        return original instanceof MethodDescription && ((MethodDescription)original).isMethod();
                                    }
                                    
                                    @Override
                                    protected StackManipulation resolve(final ByteCodeElement.Member original, final List<TypeDescription> parameterTypes, final TypeDescription returnType) {
                                        return MethodConstant.of(((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)original).asDefined());
                                    }
                                }, 
                                CONSTRUCTOR {
                                    @Override
                                    protected boolean isRepresentable(final ByteCodeElement.Member original) {
                                        return original instanceof MethodDescription && ((MethodDescription)original).isConstructor();
                                    }
                                    
                                    @Override
                                    protected StackManipulation resolve(final ByteCodeElement.Member original, final List<TypeDescription> parameterTypes, final TypeDescription returnType) {
                                        return MethodConstant.of(((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)original).asDefined());
                                    }
                                }, 
                                FIELD {
                                    @Override
                                    protected boolean isRepresentable(final ByteCodeElement.Member original) {
                                        return original instanceof FieldDescription;
                                    }
                                    
                                    @Override
                                    protected StackManipulation resolve(final ByteCodeElement.Member original, final List<TypeDescription> parameterTypes, final TypeDescription returnType) {
                                        return new FieldConstant(((ByteCodeElement.TypeDependant<FieldDescription.InDefinedShape, S>)original).asDefined());
                                    }
                                }, 
                                EXECUTABLE {
                                    @Override
                                    protected boolean isRepresentable(final ByteCodeElement.Member original) {
                                        return original instanceof MethodDescription;
                                    }
                                    
                                    @Override
                                    protected StackManipulation resolve(final ByteCodeElement.Member original, final List<TypeDescription> parameterTypes, final TypeDescription returnType) {
                                        return MethodConstant.of(((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)original).asDefined());
                                    }
                                }, 
                                TYPE {
                                    @Override
                                    protected boolean isRepresentable(final ByteCodeElement.Member original) {
                                        return true;
                                    }
                                    
                                    @Override
                                    protected StackManipulation resolve(final ByteCodeElement.Member original, final List<TypeDescription> parameterTypes, final TypeDescription returnType) {
                                        return ClassConstant.of(original.getDeclaringType().asErasure());
                                    }
                                }, 
                                LOOKUP {
                                    @Override
                                    protected boolean isRepresentable(final ByteCodeElement.Member original) {
                                        return true;
                                    }
                                    
                                    @Override
                                    protected StackManipulation resolve(final ByteCodeElement.Member original, final List<TypeDescription> parameterTypes, final TypeDescription returnType) {
                                        return MethodInvocation.lookup();
                                    }
                                }, 
                                METHOD_HANDLE {
                                    @Override
                                    protected boolean isRepresentable(final ByteCodeElement.Member original) {
                                        return true;
                                    }
                                    
                                    @Override
                                    protected StackManipulation resolve(final ByteCodeElement.Member original, final List<TypeDescription> parameterTypes, final TypeDescription returnType) {
                                        JavaConstant.MethodHandle handle;
                                        if (original instanceof MethodDescription) {
                                            handle = JavaConstant.MethodHandle.of(((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)original).asDefined());
                                        }
                                        else {
                                            if (!(original instanceof FieldDescription)) {
                                                throw new IllegalStateException("Unexpected byte code element: " + original);
                                            }
                                            handle = (returnType.represents(Void.TYPE) ? JavaConstant.MethodHandle.ofSetter(((ByteCodeElement.TypeDependant<FieldDescription.InDefinedShape, S>)original).asDefined()) : JavaConstant.MethodHandle.ofGetter(((ByteCodeElement.TypeDependant<FieldDescription.InDefinedShape, S>)original).asDefined()));
                                        }
                                        return handle.toStackManipulation();
                                    }
                                }, 
                                METHOD_TYPE {
                                    @Override
                                    protected boolean isRepresentable(final ByteCodeElement.Member original) {
                                        return true;
                                    }
                                    
                                    @Override
                                    protected StackManipulation resolve(final ByteCodeElement.Member original, final List<TypeDescription> parameterTypes, final TypeDescription returnType) {
                                        return JavaConstant.MethodType.of(returnType, parameterTypes).toStackManipulation();
                                    }
                                }, 
                                STRING {
                                    @Override
                                    protected boolean isRepresentable(final ByteCodeElement.Member original) {
                                        return true;
                                    }
                                    
                                    @Override
                                    protected StackManipulation resolve(final ByteCodeElement.Member original, final List<TypeDescription> parameterTypes, final TypeDescription returnType) {
                                        return new TextConstant(original.toString());
                                    }
                                };
                                
                                protected abstract boolean isRepresentable(final ByteCodeElement.Member p0);
                                
                                protected abstract StackManipulation resolve(final ByteCodeElement.Member p0, final List<TypeDescription> p1, final TypeDescription p2);
                            }
                            
                            protected enum Factory implements OffsetMapping.Factory<Origin>
                            {
                                INSTANCE;
                                
                                private static final MethodDescription.InDefinedShape ORIGIN_TYPE;
                                
                                public Class<Origin> getAnnotationType() {
                                    return Origin.class;
                                }
                                
                                public OffsetMapping make(final MethodDescription.InDefinedShape target, final AnnotationDescription.Loadable<Origin> annotation) {
                                    throw new UnsupportedOperationException("This factory does not support binding a method receiver");
                                }
                                
                                public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<Origin> annotation) {
                                    Sort sort;
                                    if (target.getType().asErasure().represents(Class.class)) {
                                        sort = Sort.TYPE;
                                    }
                                    else if (target.getType().asErasure().represents(Method.class)) {
                                        sort = Sort.METHOD;
                                    }
                                    else if (target.getType().asErasure().represents(Constructor.class)) {
                                        sort = Sort.CONSTRUCTOR;
                                    }
                                    else if (target.getType().asErasure().represents(Field.class)) {
                                        sort = Sort.FIELD;
                                    }
                                    else if (JavaType.EXECUTABLE.getTypeStub().equals(target.getType().asErasure())) {
                                        sort = Sort.EXECUTABLE;
                                    }
                                    else if (JavaType.METHOD_HANDLE.getTypeStub().equals(target.getType().asErasure())) {
                                        sort = Sort.METHOD_HANDLE;
                                    }
                                    else if (JavaType.METHOD_TYPE.getTypeStub().equals(target.getType().asErasure())) {
                                        sort = Sort.METHOD_TYPE;
                                    }
                                    else if (JavaType.METHOD_HANDLES_LOOKUP.getTypeStub().equals(target.getType().asErasure())) {
                                        sort = Sort.LOOKUP;
                                    }
                                    else {
                                        if (!target.getType().asErasure().isAssignableFrom(String.class)) {
                                            throw new IllegalStateException("Non-supported type " + target.getType() + " for @Origin annotation");
                                        }
                                        sort = Sort.STRING;
                                    }
                                    return new ForOrigin(sort, annotation.getValue(Factory.ORIGIN_TYPE).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Source.class));
                                }
                                
                                static {
                                    ORIGIN_TYPE = (MethodDescription.InDefinedShape)TypeDescription.ForLoadedType.of(Origin.class).getDeclaredMethods().filter(ElementMatchers.named("source")).getOnly();
                                }
                            }
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            protected static class Resolved implements OffsetMapping.Resolved
                            {
                                private final Sort sort;
                                private final Source source;
                                private final MethodDescription instrumentedMethod;
                                
                                protected Resolved(final Sort sort, final Source source, final MethodDescription instrumentedMethod) {
                                    this.sort = sort;
                                    this.source = source;
                                    this.instrumentedMethod = instrumentedMethod;
                                }
                                
                                public StackManipulation apply(final TypeDescription receiver, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result, final TypeDescription.Generic current, final JavaConstant.MethodHandle methodHandle, final Map<Integer, Integer> offsets, final int offset) {
                                    if (!this.source.isRepresentable(this.sort, original, this.instrumentedMethod)) {
                                        throw new IllegalStateException("Cannot represent " + this.sort + " for " + this.source + " in " + this.instrumentedMethod);
                                    }
                                    return this.source.resolve(this.sort, original, parameters, result, this.instrumentedMethod);
                                }
                                
                                @Override
                                public boolean equals(@MaybeNull final Object o) {
                                    return this == o || (o != null && this.getClass() == o.getClass() && this.sort.equals(((Resolved)o).sort) && this.source.equals(((Resolved)o).source) && this.instrumentedMethod.equals(((Resolved)o).instrumentedMethod));
                                }
                                
                                @Override
                                public int hashCode() {
                                    return ((this.getClass().hashCode() * 31 + this.sort.hashCode()) * 31 + this.source.hashCode()) * 31 + this.instrumentedMethod.hashCode();
                                }
                            }
                        }
                        
                        @HashCodeAndEqualsPlugin.Enhance
                        public static class ForStubValue implements OffsetMapping
                        {
                            private final Source source;
                            
                            protected ForStubValue(final Source source) {
                                this.source = source;
                            }
                            
                            public OffsetMapping.Resolved resolve(final Assigner assigner, final Assigner.Typing typing, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                                return new Resolved(this.source, instrumentedMethod);
                            }
                            
                            @Override
                            public boolean equals(@MaybeNull final Object o) {
                                return this == o || (o != null && this.getClass() == o.getClass() && this.source.equals(((ForStubValue)o).source));
                            }
                            
                            @Override
                            public int hashCode() {
                                return this.getClass().hashCode() * 31 + this.source.hashCode();
                            }
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            protected static class Resolved implements OffsetMapping.Resolved
                            {
                                private final Source source;
                                private final MethodDescription instrumentedMethod;
                                
                                protected Resolved(final Source source, final MethodDescription instrumentedMethod) {
                                    this.source = source;
                                    this.instrumentedMethod = instrumentedMethod;
                                }
                                
                                public StackManipulation apply(final TypeDescription receiver, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result, final TypeDescription.Generic current, final JavaConstant.MethodHandle methodHandle, final Map<Integer, Integer> offsets, final int offset) {
                                    return DefaultValue.of(this.source.handle(methodHandle, this.instrumentedMethod).getReturnType());
                                }
                                
                                @Override
                                public boolean equals(@MaybeNull final Object o) {
                                    return this == o || (o != null && this.getClass() == o.getClass() && this.source.equals(((Resolved)o).source) && this.instrumentedMethod.equals(((Resolved)o).instrumentedMethod));
                                }
                                
                                @Override
                                public int hashCode() {
                                    return (this.getClass().hashCode() * 31 + this.source.hashCode()) * 31 + this.instrumentedMethod.hashCode();
                                }
                            }
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            protected enum Factory implements OffsetMapping.Factory<StubValue>
                            {
                                INSTANCE;
                                
                                private static final MethodDescription.InDefinedShape STUB_VALUE_SOURCE;
                                
                                public Class<StubValue> getAnnotationType() {
                                    return StubValue.class;
                                }
                                
                                public OffsetMapping make(final MethodDescription.InDefinedShape target, final AnnotationDescription.Loadable<StubValue> annotation) {
                                    throw new UnsupportedOperationException("This factory does not support binding a method receiver");
                                }
                                
                                public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<StubValue> annotation) {
                                    if (!target.getType().represents(Object.class)) {
                                        throw new IllegalStateException("Expected " + target + " to declare an Object type");
                                    }
                                    return new ForStubValue(annotation.getValue(Factory.STUB_VALUE_SOURCE).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Source.class));
                                }
                                
                                static {
                                    STUB_VALUE_SOURCE = (MethodDescription.InDefinedShape)TypeDescription.ForLoadedType.of(StubValue.class).getDeclaredMethods().filter(ElementMatchers.named("source")).getOnly();
                                }
                            }
                        }
                        
                        @HashCodeAndEqualsPlugin.Enhance
                        public static class ForCurrent implements OffsetMapping
                        {
                            private final TypeDescription.Generic targetType;
                            @MaybeNull
                            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                            private final Assigner.Typing typing;
                            
                            public ForCurrent(final TypeDescription.Generic targetType, @MaybeNull final Assigner.Typing typing) {
                                this.targetType = targetType;
                                this.typing = typing;
                            }
                            
                            public OffsetMapping.Resolved resolve(final Assigner assigner, final Assigner.Typing typing, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                                return new Resolved(this.targetType, assigner, (this.typing == null) ? typing : this.typing);
                            }
                            
                            @Override
                            public boolean equals(@MaybeNull final Object o) {
                                if (this == o) {
                                    return true;
                                }
                                if (o == null) {
                                    return false;
                                }
                                if (this.getClass() != o.getClass()) {
                                    return false;
                                }
                                final Assigner.Typing typing = this.typing;
                                final Assigner.Typing typing2 = ((ForCurrent)o).typing;
                                final Assigner.Typing typing4;
                                final Assigner.Typing typing3 = typing4 = typing;
                                if (typing2 != null) {
                                    if (typing4 != null) {
                                        if (!typing3.equals(typing2)) {
                                            return false;
                                        }
                                        return this.targetType.equals(((ForCurrent)o).targetType);
                                    }
                                }
                                else if (typing4 == null) {
                                    return this.targetType.equals(((ForCurrent)o).targetType);
                                }
                                return false;
                            }
                            
                            @Override
                            public int hashCode() {
                                final int n = (this.getClass().hashCode() * 31 + this.targetType.hashCode()) * 31;
                                final Assigner.Typing typing = this.typing;
                                if (typing != null) {
                                    final int n2 = n + typing.hashCode();
                                }
                                return n;
                            }
                            
                            protected enum Factory implements OffsetMapping.Factory<Current>
                            {
                                INSTANCE;
                                
                                private static final MethodDescription.InDefinedShape CURRENT_TYPING;
                                
                                public Class<Current> getAnnotationType() {
                                    return Current.class;
                                }
                                
                                public OffsetMapping make(final MethodDescription.InDefinedShape target, final AnnotationDescription.Loadable<Current> annotation) {
                                    return new ForCurrent(target.getDeclaringType().asGenericType(), annotation.getValue(Factory.CURRENT_TYPING).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Assigner.Typing.class));
                                }
                                
                                public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<Current> annotation) {
                                    return new ForCurrent(target.getType(), annotation.getValue(Factory.CURRENT_TYPING).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Assigner.Typing.class));
                                }
                                
                                static {
                                    CURRENT_TYPING = (MethodDescription.InDefinedShape)TypeDescription.ForLoadedType.of(Current.class).getDeclaredMethods().filter(ElementMatchers.named("typing")).getOnly();
                                }
                            }
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            protected static class Resolved implements OffsetMapping.Resolved
                            {
                                private final TypeDescription.Generic targetType;
                                private final Assigner assigner;
                                private final Assigner.Typing typing;
                                
                                public Resolved(final TypeDescription.Generic targetType, final Assigner assigner, final Assigner.Typing typing) {
                                    this.targetType = targetType;
                                    this.assigner = assigner;
                                    this.typing = typing;
                                }
                                
                                public StackManipulation apply(final TypeDescription receiver, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result, final TypeDescription.Generic current, final JavaConstant.MethodHandle methodHandle, final Map<Integer, Integer> offsets, final int offset) {
                                    final StackManipulation assignment = this.assigner.assign(current, this.targetType, this.typing);
                                    if (!assignment.isValid()) {
                                        throw new IllegalStateException("Cannot assign " + current + " to " + this.targetType);
                                    }
                                    return new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.of(current).loadFrom(offset), assignment });
                                }
                                
                                @Override
                                public boolean equals(@MaybeNull final Object o) {
                                    return this == o || (o != null && this.getClass() == o.getClass() && this.typing.equals(((Resolved)o).typing) && this.targetType.equals(((Resolved)o).targetType) && this.assigner.equals(((Resolved)o).assigner));
                                }
                                
                                @Override
                                public int hashCode() {
                                    return ((this.getClass().hashCode() * 31 + this.targetType.hashCode()) * 31 + this.assigner.hashCode()) * 31 + this.typing.hashCode();
                                }
                            }
                        }
                        
                        public interface Resolved
                        {
                            StackManipulation apply(final TypeDescription p0, final ByteCodeElement.Member p1, final TypeList.Generic p2, final TypeDescription.Generic p3, final TypeDescription.Generic p4, final JavaConstant.MethodHandle p5, final Map<Integer, Integer> p6, final int p7);
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            public static class ForStackManipulation implements Resolved
                            {
                                private final StackManipulation stackManipulation;
                                
                                public ForStackManipulation(final StackManipulation stackManipulation) {
                                    this.stackManipulation = stackManipulation;
                                }
                                
                                public StackManipulation apply(final TypeDescription receiver, final ByteCodeElement.Member original, final TypeList.Generic parameters, final TypeDescription.Generic result, final TypeDescription.Generic current, final JavaConstant.MethodHandle methodHandle, final Map<Integer, Integer> offsets, final int offset) {
                                    return this.stackManipulation;
                                }
                                
                                @Override
                                public boolean equals(@MaybeNull final Object o) {
                                    return this == o || (o != null && this.getClass() == o.getClass() && this.stackManipulation.equals(((ForStackManipulation)o).stackManipulation));
                                }
                                
                                @Override
                                public int hashCode() {
                                    return this.getClass().hashCode() * 31 + this.stackManipulation.hashCode();
                                }
                            }
                        }
                        
                        public interface Factory<T extends Annotation>
                        {
                            Class<T> getAnnotationType();
                            
                            OffsetMapping make(final MethodDescription.InDefinedShape p0, final AnnotationDescription.Loadable<T> p1);
                            
                            OffsetMapping make(final ParameterDescription.InDefinedShape p0, final AnnotationDescription.Loadable<T> p1);
                            
                            public abstract static class AbstractBase<S extends Annotation> implements Factory<S>
                            {
                                public OffsetMapping make(final MethodDescription.InDefinedShape target, final AnnotationDescription.Loadable<S> annotation) {
                                    return this.make(target.getDeclaringType().asGenericType(), annotation);
                                }
                                
                                public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<S> annotation) {
                                    return this.make(target.getType(), annotation);
                                }
                                
                                protected abstract OffsetMapping make(final TypeDescription.Generic p0, final AnnotationDescription.Loadable<S> p1);
                            }
                            
                            public abstract static class WithParameterSupportOnly<S extends Annotation> implements Factory<S>
                            {
                                public OffsetMapping make(final MethodDescription.InDefinedShape target, final AnnotationDescription.Loadable<S> annotation) {
                                    throw new UnsupportedOperationException("This factory does not support binding a method receiver");
                                }
                            }
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            public static class Simple<S extends Annotation> extends AbstractBase<S>
                            {
                                private final Class<S> annotationType;
                                private final OffsetMapping offsetMapping;
                                
                                public Simple(final Class<S> annotationType, final OffsetMapping offsetMapping) {
                                    this.annotationType = annotationType;
                                    this.offsetMapping = offsetMapping;
                                }
                                
                                public Class<S> getAnnotationType() {
                                    return this.annotationType;
                                }
                                
                                @Override
                                protected OffsetMapping make(final TypeDescription.Generic target, final AnnotationDescription.Loadable<S> annotation) {
                                    return this.offsetMapping;
                                }
                                
                                @Override
                                public boolean equals(@MaybeNull final Object o) {
                                    return this == o || (o != null && this.getClass() == o.getClass() && this.annotationType.equals(((Simple)o).annotationType) && this.offsetMapping.equals(((Simple)o).offsetMapping));
                                }
                                
                                @Override
                                public int hashCode() {
                                    return (this.getClass().hashCode() * 31 + this.annotationType.hashCode()) * 31 + this.offsetMapping.hashCode();
                                }
                            }
                        }
                    }
                }
                
                public interface Factory
                {
                    Step make(final Assigner p0, final Assigner.Typing p1, final TypeDescription p2, final MethodDescription p3);
                }
                
                public interface Resolution
                {
                    StackManipulation getStackManipulation();
                    
                    TypeDescription.Generic getResultType();
                }
            }
        }
        
        public interface Factory
        {
            Substitution make(final TypeDescription p0, final MethodDescription p1, final TypePool p2);
        }
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.PARAMETER, ElementType.METHOD, ElementType.CONSTRUCTOR })
    public @interface Current {
        Assigner.Typing typing() default Assigner.Typing.STATIC;
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.PARAMETER })
    public @interface StubValue {
        Source source() default Source.SUBSTITUTED_ELEMENT;
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.PARAMETER })
    public @interface Origin {
        Source source() default Source.SUBSTITUTED_ELEMENT;
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.PARAMETER })
    public @interface FieldSetterHandle {
        String value() default "";
        
        Class<?> declaringType() default void.class;
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.PARAMETER })
    public @interface FieldGetterHandle {
        String value() default "";
        
        Class<?> declaringType() default void.class;
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.PARAMETER, ElementType.METHOD, ElementType.CONSTRUCTOR })
    public @interface FieldValue {
        String value() default "";
        
        Class<?> declaringType() default void.class;
        
        Assigner.Typing typing() default Assigner.Typing.STATIC;
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.PARAMETER })
    public @interface SelfCallHandle {
        Source source() default Source.SUBSTITUTED_ELEMENT;
        
        boolean bound() default true;
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.PARAMETER })
    public @interface AllArguments {
        Assigner.Typing typing() default Assigner.Typing.STATIC;
        
        Source source() default Source.SUBSTITUTED_ELEMENT;
        
        boolean includeSelf() default false;
        
        boolean nullIfEmpty() default false;
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.PARAMETER, ElementType.METHOD, ElementType.CONSTRUCTOR })
    public @interface This {
        Assigner.Typing typing() default Assigner.Typing.STATIC;
        
        Source source() default Source.SUBSTITUTED_ELEMENT;
        
        boolean optional() default false;
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.PARAMETER, ElementType.METHOD, ElementType.CONSTRUCTOR })
    public @interface Argument {
        int value();
        
        Assigner.Typing typing() default Assigner.Typing.STATIC;
        
        Source source() default Source.SUBSTITUTED_ELEMENT;
        
        boolean optional() default false;
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.PARAMETER })
    public @interface Unused {
    }
    
    protected interface Replacement
    {
        Binding bind(final TypeDescription p0, final MethodDescription p1, final TypeDescription p2, final FieldDescription p3, final boolean p4);
        
        Binding bind(final TypeDescription p0, final MethodDescription p1, final TypeDescription p2, final MethodDescription p3, final InvocationType p4);
        
        public enum InvocationType
        {
            VIRTUAL, 
            SUPER, 
            OTHER;
            
            protected static InvocationType of(final int opcode, final MethodDescription methodDescription) {
                switch (opcode) {
                    case 182:
                    case 185: {
                        return InvocationType.VIRTUAL;
                    }
                    case 183: {
                        return methodDescription.isVirtual() ? InvocationType.SUPER : InvocationType.OTHER;
                    }
                    default: {
                        return InvocationType.OTHER;
                    }
                }
            }
            
            protected boolean matches(final boolean includeVirtualCalls, final boolean includeSuperCalls) {
                switch (this) {
                    case VIRTUAL: {
                        return includeVirtualCalls;
                    }
                    case SUPER: {
                        return includeSuperCalls;
                    }
                    default: {
                        return true;
                    }
                }
            }
        }
        
        public enum NoOp implements Replacement, Factory
        {
            INSTANCE;
            
            public Replacement make(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final TypePool typePool) {
                return this;
            }
            
            public Binding bind(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final TypeDescription typeDescription, final FieldDescription fieldDescription, final boolean writeAccess) {
                return Binding.Unresolved.INSTANCE;
            }
            
            public Binding bind(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final TypeDescription typeDescription, final MethodDescription methodDescription, final InvocationType invocationType) {
                return Binding.Unresolved.INSTANCE;
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForElementMatchers implements Replacement
        {
            private final ElementMatcher<? super FieldDescription> fieldMatcher;
            private final ElementMatcher<? super MethodDescription> methodMatcher;
            private final boolean matchFieldRead;
            private final boolean matchFieldWrite;
            private final boolean includeVirtualCalls;
            private final boolean includeSuperCalls;
            private final Substitution substitution;
            
            protected ForElementMatchers(final ElementMatcher<? super FieldDescription> fieldMatcher, final ElementMatcher<? super MethodDescription> methodMatcher, final boolean matchFieldRead, final boolean matchFieldWrite, final boolean includeVirtualCalls, final boolean includeSuperCalls, final Substitution substitution) {
                this.fieldMatcher = fieldMatcher;
                this.methodMatcher = methodMatcher;
                this.matchFieldRead = matchFieldRead;
                this.matchFieldWrite = matchFieldWrite;
                this.includeVirtualCalls = includeVirtualCalls;
                this.includeSuperCalls = includeSuperCalls;
                this.substitution = substitution;
            }
            
            public Binding bind(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final TypeDescription typeDescription, final FieldDescription fieldDescription, final boolean writeAccess) {
                if (writeAccess) {
                    if (!this.matchFieldWrite) {
                        return Binding.Unresolved.INSTANCE;
                    }
                }
                else if (!this.matchFieldRead) {
                    return Binding.Unresolved.INSTANCE;
                }
                if (this.fieldMatcher.matches(fieldDescription)) {
                    return new Binding.Resolved(typeDescription, fieldDescription, this.substitution);
                }
                return Binding.Unresolved.INSTANCE;
            }
            
            public Binding bind(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final TypeDescription typeDescription, final MethodDescription methodDescription, final InvocationType invocationType) {
                return (invocationType.matches(this.includeVirtualCalls, this.includeSuperCalls) && this.methodMatcher.matches(methodDescription)) ? new Binding.Resolved(typeDescription, methodDescription, this.substitution) : Binding.Unresolved.INSTANCE;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.matchFieldRead == ((ForElementMatchers)o).matchFieldRead && this.matchFieldWrite == ((ForElementMatchers)o).matchFieldWrite && this.includeVirtualCalls == ((ForElementMatchers)o).includeVirtualCalls && this.includeSuperCalls == ((ForElementMatchers)o).includeSuperCalls && this.fieldMatcher.equals(((ForElementMatchers)o).fieldMatcher) && this.methodMatcher.equals(((ForElementMatchers)o).methodMatcher) && this.substitution.equals(((ForElementMatchers)o).substitution));
            }
            
            @Override
            public int hashCode() {
                return ((((((this.getClass().hashCode() * 31 + this.fieldMatcher.hashCode()) * 31 + this.methodMatcher.hashCode()) * 31 + (this.matchFieldRead ? 1 : 0)) * 31 + (this.matchFieldWrite ? 1 : 0)) * 31 + (this.includeVirtualCalls ? 1 : 0)) * 31 + (this.includeSuperCalls ? 1 : 0)) * 31 + this.substitution.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class Factory implements Replacement.Factory
            {
                private final ElementMatcher<? super FieldDescription> fieldMatcher;
                private final ElementMatcher<? super MethodDescription> methodMatcher;
                private final boolean matchFieldRead;
                private final boolean matchFieldWrite;
                private final boolean includeVirtualCalls;
                private final boolean includeSuperCalls;
                private final Substitution.Factory substitutionFactory;
                
                protected Factory(final ElementMatcher<? super FieldDescription> fieldMatcher, final ElementMatcher<? super MethodDescription> methodMatcher, final boolean matchFieldRead, final boolean matchFieldWrite, final boolean includeVirtualCalls, final boolean includeSuperCalls, final Substitution.Factory substitutionFactory) {
                    this.fieldMatcher = fieldMatcher;
                    this.methodMatcher = methodMatcher;
                    this.matchFieldRead = matchFieldRead;
                    this.matchFieldWrite = matchFieldWrite;
                    this.includeVirtualCalls = includeVirtualCalls;
                    this.includeSuperCalls = includeSuperCalls;
                    this.substitutionFactory = substitutionFactory;
                }
                
                protected static Replacement.Factory of(final ElementMatcher<? super ByteCodeElement.Member> matcher, final Substitution.Factory factory) {
                    return new Factory(matcher, matcher, true, true, true, true, factory);
                }
                
                protected static Replacement.Factory ofField(final ElementMatcher<? super FieldDescription> matcher, final boolean matchFieldRead, final boolean matchFieldWrite, final Substitution.Factory factory) {
                    return new Factory(matcher, ElementMatchers.none(), matchFieldRead, matchFieldWrite, false, false, factory);
                }
                
                protected static Replacement.Factory ofMethod(final ElementMatcher<? super MethodDescription> matcher, final boolean includeVirtualCalls, final boolean includeSuperCalls, final Substitution.Factory factory) {
                    return new Factory(ElementMatchers.none(), matcher, false, false, includeVirtualCalls, includeSuperCalls, factory);
                }
                
                public Replacement make(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final TypePool typePool) {
                    return new ForElementMatchers(this.fieldMatcher, this.methodMatcher, this.matchFieldRead, this.matchFieldWrite, this.includeVirtualCalls, this.includeSuperCalls, this.substitutionFactory.make(instrumentedType, instrumentedMethod, typePool));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.matchFieldRead == ((Factory)o).matchFieldRead && this.matchFieldWrite == ((Factory)o).matchFieldWrite && this.includeVirtualCalls == ((Factory)o).includeVirtualCalls && this.includeSuperCalls == ((Factory)o).includeSuperCalls && this.fieldMatcher.equals(((Factory)o).fieldMatcher) && this.methodMatcher.equals(((Factory)o).methodMatcher) && this.substitutionFactory.equals(((Factory)o).substitutionFactory));
                }
                
                @Override
                public int hashCode() {
                    return ((((((this.getClass().hashCode() * 31 + this.fieldMatcher.hashCode()) * 31 + this.methodMatcher.hashCode()) * 31 + (this.matchFieldRead ? 1 : 0)) * 31 + (this.matchFieldWrite ? 1 : 0)) * 31 + (this.includeVirtualCalls ? 1 : 0)) * 31 + (this.includeSuperCalls ? 1 : 0)) * 31 + this.substitutionFactory.hashCode();
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForFirstBinding implements Replacement
        {
            private final List<? extends Replacement> replacements;
            
            protected ForFirstBinding(final List<? extends Replacement> replacements) {
                this.replacements = replacements;
            }
            
            public Binding bind(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final TypeDescription typeDescription, final FieldDescription fieldDescription, final boolean writeAccess) {
                for (final Replacement replacement : this.replacements) {
                    final Binding binding = replacement.bind(instrumentedType, instrumentedMethod, typeDescription, fieldDescription, writeAccess);
                    if (binding.isBound()) {
                        return binding;
                    }
                }
                return Binding.Unresolved.INSTANCE;
            }
            
            public Binding bind(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final TypeDescription typeDescription, final MethodDescription methodDescription, final InvocationType invocationType) {
                for (final Replacement replacement : this.replacements) {
                    final Binding binding = replacement.bind(instrumentedType, instrumentedMethod, typeDescription, methodDescription, invocationType);
                    if (binding.isBound()) {
                        return binding;
                    }
                }
                return Binding.Unresolved.INSTANCE;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.replacements.equals(((ForFirstBinding)o).replacements));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.replacements.hashCode();
            }
        }
        
        public interface Binding
        {
            boolean isBound();
            
            StackManipulation make(final TypeList.Generic p0, final TypeDescription.Generic p1, final JavaConstant.MethodHandle p2, final StackManipulation p3, final int p4);
            
            public enum Unresolved implements Binding
            {
                INSTANCE;
                
                public boolean isBound() {
                    return false;
                }
                
                public StackManipulation make(final TypeList.Generic parameters, final TypeDescription.Generic result, final JavaConstant.MethodHandle methodHandle, final StackManipulation stackManipulation, final int freeOffset) {
                    throw new IllegalStateException("Cannot resolve unresolved binding");
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Resolved implements Binding
            {
                private final TypeDescription receiver;
                private final ByteCodeElement.Member original;
                private final Substitution substitution;
                
                protected Resolved(final TypeDescription receiver, final ByteCodeElement.Member original, final Substitution substitution) {
                    this.receiver = receiver;
                    this.original = original;
                    this.substitution = substitution;
                }
                
                public boolean isBound() {
                    return true;
                }
                
                public StackManipulation make(final TypeList.Generic parameters, final TypeDescription.Generic result, final JavaConstant.MethodHandle methodHandle, final StackManipulation stackManipulation, final int freeOffset) {
                    return this.substitution.resolve(this.receiver, this.original, parameters, result, methodHandle, stackManipulation, freeOffset);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.receiver.equals(((Resolved)o).receiver) && this.original.equals(((Resolved)o).original) && this.substitution.equals(((Resolved)o).substitution));
                }
                
                @Override
                public int hashCode() {
                    return ((this.getClass().hashCode() * 31 + this.receiver.hashCode()) * 31 + this.original.hashCode()) * 31 + this.substitution.hashCode();
                }
            }
        }
        
        public interface Factory
        {
            Replacement make(final TypeDescription p0, final MethodDescription p1, final TypePool p2);
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Compound implements Factory
            {
                private final List<Factory> factories;
                
                protected Compound(final Factory... factory) {
                    this(Arrays.asList(factory));
                }
                
                protected Compound(final List<? extends Factory> factories) {
                    this.factories = new ArrayList<Factory>();
                    for (final Factory factory : factories) {
                        if (factory instanceof Compound) {
                            this.factories.addAll(((Compound)factory).factories);
                        }
                        else {
                            if (factory instanceof NoOp) {
                                continue;
                            }
                            this.factories.add(factory);
                        }
                    }
                }
                
                public Replacement make(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final TypePool typePool) {
                    final List<Replacement> replacements = new ArrayList<Replacement>();
                    for (final Factory factory : this.factories) {
                        replacements.add(factory.make(instrumentedType, instrumentedMethod, typePool));
                    }
                    return new ForFirstBinding(replacements);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.factories.equals(((Compound)o).factories));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.factories.hashCode();
                }
            }
        }
    }
    
    public interface TypePoolResolver
    {
        TypePool resolve(final TypeDescription p0, final MethodDescription p1, final TypePool p2);
        
        public enum OfImplicitPool implements TypePoolResolver
        {
            INSTANCE;
            
            public TypePool resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final TypePool typePool) {
                return typePool;
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForExplicitPool implements TypePoolResolver
        {
            private final TypePool typePool;
            
            public ForExplicitPool(final TypePool typePool) {
                this.typePool = typePool;
            }
            
            public TypePool resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final TypePool typePool) {
                return this.typePool;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.typePool.equals(((ForExplicitPool)o).typePool));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.typePool.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForClassFileLocator implements TypePoolResolver
        {
            private final ClassFileLocator classFileLocator;
            private final TypePool.Default.ReaderMode readerMode;
            
            public ForClassFileLocator(final ClassFileLocator classFileLocator) {
                this(classFileLocator, TypePool.Default.ReaderMode.FAST);
            }
            
            public ForClassFileLocator(final ClassFileLocator classFileLocator, final TypePool.Default.ReaderMode readerMode) {
                this.classFileLocator = classFileLocator;
                this.readerMode = readerMode;
            }
            
            public static TypePoolResolver of(@MaybeNull final ClassLoader classLoader) {
                return new ForClassFileLocator(ClassFileLocator.ForClassLoader.of(classLoader));
            }
            
            public TypePool resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final TypePool typePool) {
                return new TypePool.Default(new TypePool.CacheProvider.Simple(), this.classFileLocator, this.readerMode, typePool);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.readerMode.equals(((ForClassFileLocator)o).readerMode) && this.classFileLocator.equals(((ForClassFileLocator)o).classFileLocator));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.classFileLocator.hashCode()) * 31 + this.readerMode.hashCode();
            }
        }
    }
}
