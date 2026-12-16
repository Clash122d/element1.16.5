// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.asm;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ByteCodeElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.Throw;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Opcodes;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.MethodConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.Duplication;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.Addition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.SerializedConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.DefaultValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.ClassConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.collection.ArrayFactory;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.FieldAccessor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.TargetType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.NullConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.MethodGraph;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.ConstantValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaConstant;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.FieldAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.FieldLocator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.Removal;
import java.lang.annotation.Repeatable;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.RepeatedAnnotationPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.enumeration.EnumerationDescription;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.collection.ArrayAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.visitor.ExceptionTableSensitiveMethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Attribute;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackSize;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.visitor.StackAwareMethodVisitor;
import java.util.SortedMap;
import java.util.TreeMap;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.CompoundList;
import java.util.IdentityHashMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.TypePath;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.OpenedClassReader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Label;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ClassVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.AnnotationVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.InstrumentedType;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.visitor.LineNumberPrependingMethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import java.util.Iterator;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.ClassFileLocator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.SuperMethodCall;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.AlwaysNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.AsmClassReader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;

@HashCodeAndEqualsPlugin.Enhance
public class Advice implements AsmVisitorWrapper.ForDeclaredMethods.MethodVisitorWrapper, Implementation
{
    @AlwaysNull
    private static final AsmClassReader UNDEFINED;
    private static final MethodDescription.InDefinedShape SKIP_ON;
    private static final MethodDescription.InDefinedShape SKIP_ON_INDEX;
    private static final MethodDescription.InDefinedShape PREPEND_LINE_NUMBER;
    private static final MethodDescription.InDefinedShape INLINE_ENTER;
    private static final MethodDescription.InDefinedShape SUPPRESS_ENTER;
    private static final MethodDescription.InDefinedShape REPEAT_ON;
    private static final MethodDescription.InDefinedShape REPEAT_ON_INDEX;
    private static final MethodDescription.InDefinedShape ON_THROWABLE;
    private static final MethodDescription.InDefinedShape BACKUP_ARGUMENTS;
    private static final MethodDescription.InDefinedShape INLINE_EXIT;
    private static final MethodDescription.InDefinedShape SUPPRESS_EXIT;
    private final Dispatcher.Resolved.ForMethodEnter methodEnter;
    private final Dispatcher.Resolved.ForMethodExit methodExit;
    private final Assigner assigner;
    private final ExceptionHandler exceptionHandler;
    private final Implementation delegate;
    
    protected Advice(final Dispatcher.Resolved.ForMethodEnter methodEnter, final Dispatcher.Resolved.ForMethodExit methodExit) {
        this(methodEnter, methodExit, Assigner.DEFAULT, ExceptionHandler.Default.SUPPRESSING, SuperMethodCall.INSTANCE);
    }
    
    private Advice(final Dispatcher.Resolved.ForMethodEnter methodEnter, final Dispatcher.Resolved.ForMethodExit methodExit, final Assigner assigner, final ExceptionHandler exceptionHandler, final Implementation delegate) {
        this.methodEnter = methodEnter;
        this.methodExit = methodExit;
        this.assigner = assigner;
        this.exceptionHandler = exceptionHandler;
        this.delegate = delegate;
    }
    
    public static Advice to(final Class<?> advice) {
        return to(advice, ClassFileLocator.ForClassLoader.of(advice.getClassLoader()));
    }
    
    public static Advice to(final Class<?> advice, final ClassFileLocator classFileLocator) {
        return to(TypeDescription.ForLoadedType.of(advice), classFileLocator);
    }
    
    public static Advice to(final TypeDescription advice) {
        return to(advice, ClassFileLocator.NoOp.INSTANCE);
    }
    
    public static Advice to(final TypeDescription advice, final ClassFileLocator classFileLocator) {
        return to(advice, PostProcessor.NoOp.INSTANCE, classFileLocator, Collections.emptyList(), Delegator.ForRegularInvocation.Factory.INSTANCE, AsmClassReader.Factory.Default.INSTANCE);
    }
    
    protected static Advice to(final TypeDescription advice, final PostProcessor.Factory postProcessorFactory, final ClassFileLocator classFileLocator, final List<? extends OffsetMapping.Factory<?>> userFactories, final Delegator.Factory delegatorFactory, final AsmClassReader.Factory classReaderFactory) {
        Dispatcher.Unresolved methodEnter = Dispatcher.Inactive.INSTANCE;
        Dispatcher.Unresolved methodExit = Dispatcher.Inactive.INSTANCE;
        for (final MethodDescription.InDefinedShape methodDescription : advice.getDeclaredMethods()) {
            methodEnter = locate(OnMethodEnter.class, Advice.INLINE_ENTER, methodEnter, methodDescription, delegatorFactory);
            methodExit = locate(OnMethodExit.class, Advice.INLINE_EXIT, methodExit, methodDescription, delegatorFactory);
        }
        if (!methodEnter.isAlive() && !methodExit.isAlive()) {
            throw new IllegalArgumentException("No advice defined by " + advice);
        }
        try {
            final AsmClassReader classReader = (methodEnter.isBinary() || methodExit.isBinary()) ? classReaderFactory.make(classFileLocator.locate(advice.getName()).resolve()) : Advice.UNDEFINED;
            return new Advice(methodEnter.asMethodEnter(userFactories, classReader, methodExit, postProcessorFactory), methodExit.asMethodExit(userFactories, classReader, methodEnter, postProcessorFactory));
        }
        catch (final IOException exception) {
            throw new IllegalStateException("Error reading class file of " + advice, exception);
        }
    }
    
    public static Advice to(final Class<?> enterAdvice, final Class<?> exitAdvice) {
        final ClassLoader enterLoader = enterAdvice.getClassLoader();
        final ClassLoader exitLoader = exitAdvice.getClassLoader();
        return to(enterAdvice, exitAdvice, (enterLoader == exitLoader) ? ClassFileLocator.ForClassLoader.of(enterLoader) : new ClassFileLocator.Compound(new ClassFileLocator[] { ClassFileLocator.ForClassLoader.of(enterLoader), ClassFileLocator.ForClassLoader.of(exitLoader) }));
    }
    
    public static Advice to(final Class<?> enterAdvice, final Class<?> exitAdvice, final ClassFileLocator classFileLocator) {
        return to(TypeDescription.ForLoadedType.of(enterAdvice), TypeDescription.ForLoadedType.of(exitAdvice), classFileLocator);
    }
    
    public static Advice to(final TypeDescription enterAdvice, final TypeDescription exitAdvice) {
        return to(enterAdvice, exitAdvice, ClassFileLocator.NoOp.INSTANCE);
    }
    
    public static Advice to(final TypeDescription enterAdvice, final TypeDescription exitAdvice, final ClassFileLocator classFileLocator) {
        return to(enterAdvice, exitAdvice, PostProcessor.NoOp.INSTANCE, classFileLocator, Collections.emptyList(), Delegator.ForRegularInvocation.Factory.INSTANCE, AsmClassReader.Factory.Default.INSTANCE);
    }
    
    protected static Advice to(final TypeDescription enterAdvice, final TypeDescription exitAdvice, final PostProcessor.Factory postProcessorFactory, final ClassFileLocator classFileLocator, final List<? extends OffsetMapping.Factory<?>> userFactories, final Delegator.Factory delegatorFactory, final AsmClassReader.Factory classReaderFactory) {
        Dispatcher.Unresolved methodEnter = Dispatcher.Inactive.INSTANCE;
        Dispatcher.Unresolved methodExit = Dispatcher.Inactive.INSTANCE;
        for (final MethodDescription.InDefinedShape methodDescription : enterAdvice.getDeclaredMethods()) {
            methodEnter = locate(OnMethodEnter.class, Advice.INLINE_ENTER, methodEnter, methodDescription, delegatorFactory);
        }
        if (!methodEnter.isAlive()) {
            throw new IllegalArgumentException("No enter advice defined by " + enterAdvice);
        }
        for (final MethodDescription.InDefinedShape methodDescription : exitAdvice.getDeclaredMethods()) {
            methodExit = locate(OnMethodExit.class, Advice.INLINE_EXIT, methodExit, methodDescription, delegatorFactory);
        }
        if (!methodExit.isAlive()) {
            throw new IllegalArgumentException("No exit advice defined by " + exitAdvice);
        }
        try {
            return new Advice(methodEnter.asMethodEnter(userFactories, methodEnter.isBinary() ? classReaderFactory.make(classFileLocator.locate(enterAdvice.getName()).resolve()) : Advice.UNDEFINED, methodExit, postProcessorFactory), methodExit.asMethodExit(userFactories, methodExit.isBinary() ? classReaderFactory.make(classFileLocator.locate(exitAdvice.getName()).resolve()) : Advice.UNDEFINED, methodEnter, postProcessorFactory));
        }
        catch (final IOException exception) {
            throw new IllegalStateException("Error reading class file of " + enterAdvice + " or " + exitAdvice, exception);
        }
    }
    
    private static Dispatcher.Unresolved locate(final Class<? extends Annotation> type, final MethodDescription.InDefinedShape property, final Dispatcher.Unresolved dispatcher, final MethodDescription.InDefinedShape methodDescription, final Delegator.Factory delegatorFactory) {
        final AnnotationDescription annotation = methodDescription.getDeclaredAnnotations().ofType(type);
        if (annotation == null) {
            return dispatcher;
        }
        if (dispatcher.isAlive()) {
            throw new IllegalStateException("Duplicate advice for " + dispatcher + " and " + methodDescription);
        }
        if (!methodDescription.isStatic()) {
            throw new IllegalStateException("Advice for " + methodDescription + " is not static");
        }
        return ((boolean)annotation.getValue(property).resolve((Class<? extends Boolean>)Boolean.class)) ? new Dispatcher.Inlining(methodDescription) : new Dispatcher.Delegating(methodDescription, delegatorFactory);
    }
    
    public static WithCustomMapping withCustomMapping() {
        return new WithCustomMapping();
    }
    
    public AsmVisitorWrapper.ForDeclaredMethods on(final ElementMatcher<? super MethodDescription> matcher) {
        return new AsmVisitorWrapper.ForDeclaredMethods().invokable(matcher, this);
    }
    
    public MethodVisitor wrap(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final MethodVisitor methodVisitor, final Context implementationContext, final TypePool typePool, final int writerFlags, final int readerFlags) {
        return (instrumentedMethod.isAbstract() || instrumentedMethod.isNative()) ? methodVisitor : this.doWrap(instrumentedType, instrumentedMethod, methodVisitor, implementationContext, writerFlags, readerFlags);
    }
    
    protected MethodVisitor doWrap(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, MethodVisitor methodVisitor, final Context implementationContext, final int writerFlags, final int readerFlags) {
        if (this.methodEnter.isPrependLineNumber()) {
            methodVisitor = new LineNumberPrependingMethodVisitor(methodVisitor);
        }
        if (!this.methodExit.isAlive()) {
            return new AdviceVisitor.WithoutExitAdvice(methodVisitor, implementationContext, this.assigner, this.exceptionHandler.resolve(instrumentedMethod, instrumentedType), instrumentedType, instrumentedMethod, this.methodEnter, writerFlags, readerFlags);
        }
        if (this.methodExit.getThrowable().represents(NoExceptionHandler.class)) {
            return new AdviceVisitor.WithExitAdvice.WithoutExceptionHandling(methodVisitor, implementationContext, this.assigner, this.exceptionHandler.resolve(instrumentedMethod, instrumentedType), instrumentedType, instrumentedMethod, this.methodEnter, this.methodExit, writerFlags, readerFlags);
        }
        if (instrumentedMethod.isConstructor()) {
            throw new IllegalStateException("Cannot catch exception during constructor call for " + instrumentedMethod);
        }
        return new AdviceVisitor.WithExitAdvice.WithExceptionHandling(methodVisitor, implementationContext, this.assigner, this.exceptionHandler.resolve(instrumentedMethod, instrumentedType), instrumentedType, instrumentedMethod, this.methodEnter, this.methodExit, writerFlags, readerFlags, this.methodExit.getThrowable());
    }
    
    public InstrumentedType prepare(final InstrumentedType instrumentedType) {
        return this.delegate.prepare(instrumentedType);
    }
    
    public ByteCodeAppender appender(final Target implementationTarget) {
        return new Appender(this, implementationTarget, this.delegate.appender(implementationTarget));
    }
    
    public Advice withAssigner(final Assigner assigner) {
        return new Advice(this.methodEnter, this.methodExit, assigner, this.exceptionHandler, this.delegate);
    }
    
    public Advice withExceptionPrinting() {
        return this.withExceptionHandler(ExceptionHandler.Default.PRINTING);
    }
    
    public Advice withExceptionHandler(final StackManipulation exceptionHandler) {
        return this.withExceptionHandler(new ExceptionHandler.Simple(exceptionHandler));
    }
    
    public Advice withExceptionHandler(final ExceptionHandler exceptionHandler) {
        return new Advice(this.methodEnter, this.methodExit, this.assigner, exceptionHandler, this.delegate);
    }
    
    public Implementation wrap(final Implementation implementation) {
        return new Advice(this.methodEnter, this.methodExit, this.assigner, this.exceptionHandler, implementation);
    }
    
    static {
        UNDEFINED = null;
        final MethodList<MethodDescription.InDefinedShape> enter = TypeDescription.ForLoadedType.of(OnMethodEnter.class).getDeclaredMethods();
        SKIP_ON = (MethodDescription.InDefinedShape)enter.filter(ElementMatchers.named("skipOn")).getOnly();
        SKIP_ON_INDEX = (MethodDescription.InDefinedShape)enter.filter(ElementMatchers.named("skipOnIndex")).getOnly();
        PREPEND_LINE_NUMBER = (MethodDescription.InDefinedShape)enter.filter(ElementMatchers.named("prependLineNumber")).getOnly();
        INLINE_ENTER = (MethodDescription.InDefinedShape)enter.filter(ElementMatchers.named("inline")).getOnly();
        SUPPRESS_ENTER = (MethodDescription.InDefinedShape)enter.filter(ElementMatchers.named("suppress")).getOnly();
        final MethodList<MethodDescription.InDefinedShape> exit = TypeDescription.ForLoadedType.of(OnMethodExit.class).getDeclaredMethods();
        REPEAT_ON = (MethodDescription.InDefinedShape)exit.filter(ElementMatchers.named("repeatOn")).getOnly();
        REPEAT_ON_INDEX = (MethodDescription.InDefinedShape)exit.filter(ElementMatchers.named("repeatOnIndex")).getOnly();
        ON_THROWABLE = (MethodDescription.InDefinedShape)exit.filter(ElementMatchers.named("onThrowable")).getOnly();
        BACKUP_ARGUMENTS = (MethodDescription.InDefinedShape)exit.filter(ElementMatchers.named("backupArguments")).getOnly();
        INLINE_EXIT = (MethodDescription.InDefinedShape)exit.filter(ElementMatchers.named("inline")).getOnly();
        SUPPRESS_EXIT = (MethodDescription.InDefinedShape)exit.filter(ElementMatchers.named("suppress")).getOnly();
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.methodEnter.equals(((Advice)o).methodEnter) && this.methodExit.equals(((Advice)o).methodExit) && this.assigner.equals(((Advice)o).assigner) && this.exceptionHandler.equals(((Advice)o).exceptionHandler) && this.delegate.equals(((Advice)o).delegate));
    }
    
    @Override
    public int hashCode() {
        return ((((this.getClass().hashCode() * 31 + this.methodEnter.hashCode()) * 31 + this.methodExit.hashCode()) * 31 + this.assigner.hashCode()) * 31 + this.exceptionHandler.hashCode()) * 31 + this.delegate.hashCode();
    }
    
    protected interface Dispatcher
    {
        @AlwaysNull
        public static final MethodVisitor IGNORE_METHOD = null;
        @AlwaysNull
        public static final AnnotationVisitor IGNORE_ANNOTATION = null;
        
        boolean isAlive();
        
        TypeDefinition getAdviceType();
        
        public enum Inactive implements Unresolved, ForMethodEnter, ForMethodExit, Bound
        {
            INSTANCE;
            
            public boolean isAlive() {
                return false;
            }
            
            public boolean isBinary() {
                return false;
            }
            
            public TypeDescription getAdviceType() {
                return TypeDescription.ForLoadedType.of(Void.TYPE);
            }
            
            public boolean isPrependLineNumber() {
                return false;
            }
            
            public TypeDefinition getActualAdviceType() {
                return TypeDescription.ForLoadedType.of(Void.TYPE);
            }
            
            public Map<String, TypeDefinition> getNamedTypes() {
                return Collections.emptyMap();
            }
            
            public TypeDescription getThrowable() {
                return NoExceptionHandler.DESCRIPTION;
            }
            
            public ArgumentHandler.Factory getArgumentHandlerFactory() {
                return ArgumentHandler.Factory.SIMPLE;
            }
            
            public ForMethodEnter asMethodEnter(final List<? extends OffsetMapping.Factory<?>> userFactories, @MaybeNull final AsmClassReader classReader, final Unresolved methodExit, final PostProcessor.Factory postProcessorFactory) {
                return this;
            }
            
            public ForMethodExit asMethodExit(final List<? extends OffsetMapping.Factory<?>> userFactories, @MaybeNull final AsmClassReader classReader, final Unresolved methodEnter, final PostProcessor.Factory postProcessorFactory) {
                return this;
            }
            
            public void prepare() {
            }
            
            public void initialize() {
            }
            
            public void apply() {
            }
            
            public Bound bind(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final MethodVisitor methodVisitor, final Context implementationContext, final Assigner assigner, final ArgumentHandler.ForInstrumentedMethod argumentHandler, final MethodSizeHandler.ForInstrumentedMethod methodSizeHandler, final StackMapFrameHandler.ForInstrumentedMethod stackMapFrameHandler, final StackManipulation exceptionHandler, final RelocationHandler.Relocation relocation) {
                return this;
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Inlining implements Unresolved
        {
            protected final MethodDescription.InDefinedShape adviceMethod;
            private final Map<String, TypeDefinition> namedTypes;
            
            protected Inlining(final MethodDescription.InDefinedShape adviceMethod) {
                this.adviceMethod = adviceMethod;
                this.namedTypes = new HashMap<String, TypeDefinition>();
                for (final ParameterDescription parameterDescription : adviceMethod.getParameters()) {
                    final AnnotationDescription.Loadable<Local> annotationDescription = parameterDescription.getDeclaredAnnotations().ofType(Local.class);
                    if (annotationDescription != null) {
                        final String name = annotationDescription.getValue(OffsetMapping.ForLocalValue.Factory.LOCAL_VALUE).resolve((Class<? extends String>)String.class);
                        final TypeDefinition previous = this.namedTypes.put(name, parameterDescription.getType());
                        if (previous != null && !previous.equals(parameterDescription.getType())) {
                            throw new IllegalStateException("Local variable for " + name + " is defined with inconsistent types");
                        }
                        continue;
                    }
                }
            }
            
            public boolean isAlive() {
                return true;
            }
            
            public boolean isBinary() {
                return true;
            }
            
            public TypeDescription getAdviceType() {
                return this.adviceMethod.getReturnType().asErasure();
            }
            
            public Map<String, TypeDefinition> getNamedTypes() {
                return this.namedTypes;
            }
            
            public Dispatcher.Resolved.ForMethodEnter asMethodEnter(final List<? extends OffsetMapping.Factory<?>> userFactories, @MaybeNull final AsmClassReader classReader, final Unresolved methodExit, final PostProcessor.Factory postProcessorFactory) {
                if (classReader == null) {
                    throw new IllegalStateException("Class reader not expected null");
                }
                return Resolved.ForMethodEnter.of(this.adviceMethod, postProcessorFactory.make(this.adviceMethod, false), this.namedTypes, userFactories, methodExit.getAdviceType(), classReader, methodExit.isAlive());
            }
            
            public Dispatcher.Resolved.ForMethodExit asMethodExit(final List<? extends OffsetMapping.Factory<?>> userFactories, @MaybeNull final AsmClassReader classReader, final Unresolved methodEnter, final PostProcessor.Factory postProcessorFactory) {
                final Map<String, TypeDefinition> namedTypes = new HashMap<String, TypeDefinition>(methodEnter.getNamedTypes());
                final Map<String, TypeDefinition> uninitializedNamedTypes = new HashMap<String, TypeDefinition>();
                for (final Map.Entry<String, TypeDefinition> entry : this.namedTypes.entrySet()) {
                    final TypeDefinition typeDefinition = namedTypes.get(entry.getKey());
                    final TypeDefinition uninitializedTypeDefinition = uninitializedNamedTypes.get(entry.getKey());
                    if (typeDefinition == null && uninitializedTypeDefinition == null) {
                        namedTypes.put(entry.getKey(), entry.getValue());
                        uninitializedNamedTypes.put(entry.getKey(), entry.getValue());
                    }
                    else {
                        if (!((typeDefinition == null) ? uninitializedTypeDefinition : typeDefinition).equals(entry.getValue())) {
                            throw new IllegalStateException("Local variable for " + entry.getKey() + " is defined with inconsistent types");
                        }
                        continue;
                    }
                }
                return Resolved.ForMethodExit.of(this.adviceMethod, postProcessorFactory.make(this.adviceMethod, true), namedTypes, uninitializedNamedTypes, userFactories, classReader, methodEnter.getAdviceType());
            }
            
            @Override
            public String toString() {
                return "Delegate to " + this.adviceMethod;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.adviceMethod.equals(((Inlining)o).adviceMethod) && this.namedTypes.equals(((Inlining)o).namedTypes));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.adviceMethod.hashCode()) * 31 + this.namedTypes.hashCode();
            }
            
            protected abstract static class Resolved extends Dispatcher.Resolved.AbstractBase
            {
                protected final AsmClassReader classReader;
                
                protected Resolved(final MethodDescription.InDefinedShape adviceMethod, final PostProcessor postProcessor, final List<? extends OffsetMapping.Factory<?>> factories, final TypeDescription throwableType, final TypeDescription relocatableType, final int relocatableIndex, final AsmClassReader classReader) {
                    super(adviceMethod, postProcessor, factories, throwableType, relocatableType, relocatableIndex, OffsetMapping.Factory.AdviceType.INLINING);
                    this.classReader = classReader;
                }
                
                protected abstract Map<Integer, TypeDefinition> resolveInitializationTypes(final ArgumentHandler p0);
                
                protected abstract MethodVisitor apply(final MethodVisitor p0, final Context p1, final Assigner p2, final ArgumentHandler.ForInstrumentedMethod p3, final MethodSizeHandler.ForInstrumentedMethod p4, final StackMapFrameHandler.ForInstrumentedMethod p5, final TypeDescription p6, final MethodDescription p7, final SuppressionHandler.Bound p8, final RelocationHandler.Bound p9, final StackManipulation p10);
                
                protected class AdviceMethodInliner extends ClassVisitor implements Bound
                {
                    protected final TypeDescription instrumentedType;
                    protected final MethodDescription instrumentedMethod;
                    protected final MethodVisitor methodVisitor;
                    protected final Context implementationContext;
                    protected final Assigner assigner;
                    protected final ArgumentHandler.ForInstrumentedMethod argumentHandler;
                    protected final MethodSizeHandler.ForInstrumentedMethod methodSizeHandler;
                    protected final StackMapFrameHandler.ForInstrumentedMethod stackMapFrameHandler;
                    protected final SuppressionHandler.Bound suppressionHandler;
                    protected final RelocationHandler.Bound relocationHandler;
                    protected final StackManipulation exceptionHandler;
                    protected final AsmClassReader classReader;
                    protected final List<Label> labels;
                    
                    protected AdviceMethodInliner(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final MethodVisitor methodVisitor, final Context implementationContext, final Assigner assigner, final ArgumentHandler.ForInstrumentedMethod argumentHandler, final MethodSizeHandler.ForInstrumentedMethod methodSizeHandler, final StackMapFrameHandler.ForInstrumentedMethod stackMapFrameHandler, final SuppressionHandler.Bound suppressionHandler, final RelocationHandler.Bound relocationHandler, final StackManipulation exceptionHandler, final AsmClassReader classReader) {
                        super(OpenedClassReader.ASM_API);
                        this.instrumentedType = instrumentedType;
                        this.instrumentedMethod = instrumentedMethod;
                        this.methodVisitor = methodVisitor;
                        this.implementationContext = implementationContext;
                        this.assigner = assigner;
                        this.argumentHandler = argumentHandler;
                        this.methodSizeHandler = methodSizeHandler;
                        this.stackMapFrameHandler = stackMapFrameHandler;
                        this.suppressionHandler = suppressionHandler;
                        this.relocationHandler = relocationHandler;
                        this.exceptionHandler = exceptionHandler;
                        this.classReader = classReader;
                        this.labels = new ArrayList<Label>();
                    }
                    
                    public void prepare() {
                        this.classReader.accept(new ExceptionTableExtractor(), 6);
                        this.suppressionHandler.onPrepare(this.methodVisitor);
                    }
                    
                    public void initialize() {
                        for (final Map.Entry<Integer, TypeDefinition> typeDefinition : Inlining.Resolved.this.resolveInitializationTypes(this.argumentHandler).entrySet()) {
                            if (typeDefinition.getValue().represents(Boolean.TYPE) || typeDefinition.getValue().represents(Byte.TYPE) || typeDefinition.getValue().represents(Short.TYPE) || typeDefinition.getValue().represents(Character.TYPE) || typeDefinition.getValue().represents(Integer.TYPE)) {
                                this.methodVisitor.visitInsn(3);
                                this.methodVisitor.visitVarInsn(54, typeDefinition.getKey());
                            }
                            else if (typeDefinition.getValue().represents(Long.TYPE)) {
                                this.methodVisitor.visitInsn(9);
                                this.methodVisitor.visitVarInsn(55, typeDefinition.getKey());
                            }
                            else if (typeDefinition.getValue().represents(Float.TYPE)) {
                                this.methodVisitor.visitInsn(11);
                                this.methodVisitor.visitVarInsn(56, typeDefinition.getKey());
                            }
                            else if (typeDefinition.getValue().represents(Double.TYPE)) {
                                this.methodVisitor.visitInsn(14);
                                this.methodVisitor.visitVarInsn(57, typeDefinition.getKey());
                            }
                            else {
                                this.methodVisitor.visitInsn(1);
                                this.methodVisitor.visitVarInsn(58, typeDefinition.getKey());
                            }
                            this.methodSizeHandler.requireStackSize(typeDefinition.getValue().getStackSize().getSize());
                        }
                    }
                    
                    public void apply() {
                        this.classReader.accept(this, 0x2 | this.stackMapFrameHandler.getReaderHint());
                    }
                    
                    @MaybeNull
                    @Override
                    public MethodVisitor visitMethod(final int modifiers, final String internalName, final String descriptor, @MaybeNull final String signature, @MaybeNull final String[] exception) {
                        return (Inlining.Resolved.this.adviceMethod.getInternalName().equals(internalName) && Inlining.Resolved.this.adviceMethod.getDescriptor().equals(descriptor)) ? new ExceptionTableSubstitutor(Inlining.Resolved.this.apply(this.methodVisitor, this.implementationContext, this.assigner, this.argumentHandler, this.methodSizeHandler, this.stackMapFrameHandler, this.instrumentedType, this.instrumentedMethod, this.suppressionHandler, this.relocationHandler, this.exceptionHandler)) : Dispatcher.IGNORE_METHOD;
                    }
                    
                    protected class ExceptionTableExtractor extends ClassVisitor
                    {
                        protected ExceptionTableExtractor() {
                            super(OpenedClassReader.ASM_API);
                        }
                        
                        @MaybeNull
                        @Override
                        public MethodVisitor visitMethod(final int modifiers, final String internalName, final String descriptor, @MaybeNull final String signature, @MaybeNull final String[] exception) {
                            return (Inlining.Resolved.this.adviceMethod.getInternalName().equals(internalName) && Inlining.Resolved.this.adviceMethod.getDescriptor().equals(descriptor)) ? new ExceptionTableCollector(AdviceMethodInliner.this.methodVisitor) : Dispatcher.IGNORE_METHOD;
                        }
                    }
                    
                    protected class ExceptionTableCollector extends MethodVisitor
                    {
                        private final MethodVisitor methodVisitor;
                        
                        protected ExceptionTableCollector(final MethodVisitor methodVisitor) {
                            super(OpenedClassReader.ASM_API);
                            this.methodVisitor = methodVisitor;
                        }
                        
                        @Override
                        public void visitTryCatchBlock(final Label start, final Label end, final Label handler, @MaybeNull final String type) {
                            this.methodVisitor.visitTryCatchBlock(start, end, handler, type);
                            AdviceMethodInliner.this.labels.addAll(Arrays.asList(start, end, handler));
                        }
                        
                        @MaybeNull
                        @Override
                        public AnnotationVisitor visitTryCatchAnnotation(final int typeReference, @MaybeNull final TypePath typePath, final String descriptor, final boolean visible) {
                            return this.methodVisitor.visitTryCatchAnnotation(typeReference, typePath, descriptor, visible);
                        }
                    }
                    
                    protected class ExceptionTableSubstitutor extends MethodVisitor
                    {
                        private final Map<Label, Label> substitutions;
                        private int index;
                        
                        protected ExceptionTableSubstitutor(final MethodVisitor methodVisitor) {
                            super(OpenedClassReader.ASM_API, methodVisitor);
                            this.substitutions = new IdentityHashMap<Label, Label>();
                        }
                        
                        @Override
                        public void visitTryCatchBlock(final Label start, final Label end, final Label handler, final String type) {
                            this.substitutions.put(start, AdviceMethodInliner.this.labels.get(this.index++));
                            this.substitutions.put(end, AdviceMethodInliner.this.labels.get(this.index++));
                            final Label actualHandler = AdviceMethodInliner.this.labels.get(this.index++);
                            this.substitutions.put(handler, actualHandler);
                            ((CodeTranslationVisitor)this.mv).propagateHandler(actualHandler);
                        }
                        
                        @MaybeNull
                        @Override
                        public AnnotationVisitor visitTryCatchAnnotation(final int typeReference, @MaybeNull final TypePath typePath, final String descriptor, final boolean visible) {
                            return Dispatcher.IGNORE_ANNOTATION;
                        }
                        
                        @Override
                        public void visitLabel(final Label label) {
                            super.visitLabel(this.resolve(label));
                        }
                        
                        @Override
                        public void visitJumpInsn(final int opcode, final Label label) {
                            super.visitJumpInsn(opcode, this.resolve(label));
                        }
                        
                        @Override
                        public void visitTableSwitchInsn(final int minimum, final int maximum, final Label defaultOption, final Label... label) {
                            super.visitTableSwitchInsn(minimum, maximum, defaultOption, this.resolve(label));
                        }
                        
                        @Override
                        public void visitLookupSwitchInsn(final Label defaultOption, final int[] keys, final Label[] label) {
                            super.visitLookupSwitchInsn(this.resolve(defaultOption), keys, this.resolve(label));
                        }
                        
                        private Label[] resolve(final Label[] label) {
                            final Label[] resolved = new Label[label.length];
                            int index = 0;
                            for (final Label aLabel : label) {
                                resolved[index++] = this.resolve(aLabel);
                            }
                            return resolved;
                        }
                        
                        private Label resolve(final Label label) {
                            final Label substitution = this.substitutions.get(label);
                            return (substitution == null) ? label : substitution;
                        }
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected abstract static class ForMethodEnter extends Inlining.Resolved implements Dispatcher.Resolved.ForMethodEnter
                {
                    private final Map<String, TypeDefinition> namedTypes;
                    private final boolean prependLineNumber;
                    
                    @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming annotation for exit advice.")
                    protected ForMethodEnter(final MethodDescription.InDefinedShape adviceMethod, final PostProcessor postProcessor, final Map<String, TypeDefinition> namedTypes, final List<? extends OffsetMapping.Factory<?>> userFactories, final TypeDefinition exitType, final AsmClassReader classReader) {
                        super(adviceMethod, postProcessor, CompoundList.of((List<? extends OffsetMapping.Factory<?>>)Arrays.asList(OffsetMapping.ForArgument.Unresolved.Factory.INSTANCE, OffsetMapping.ForAllArguments.Factory.INSTANCE, OffsetMapping.ForThisReference.Factory.INSTANCE, OffsetMapping.ForField.Unresolved.Factory.INSTANCE, OffsetMapping.ForFieldHandle.Unresolved.ReaderFactory.INSTANCE, OffsetMapping.ForFieldHandle.Unresolved.WriterFactory.INSTANCE, OffsetMapping.ForOrigin.Factory.INSTANCE, OffsetMapping.ForSelfCallHandle.Factory.INSTANCE, OffsetMapping.ForUnusedValue.Factory.INSTANCE, OffsetMapping.ForStubValue.INSTANCE, OffsetMapping.ForThrowable.Factory.INSTANCE, OffsetMapping.ForExitValue.Factory.of(exitType), new OffsetMapping.ForLocalValue.Factory(namedTypes), new OffsetMapping.Factory.Illegal(Thrown.class), new OffsetMapping.Factory.Illegal(Enter.class), new OffsetMapping.Factory.Illegal(Return.class)), userFactories), adviceMethod.getDeclaredAnnotations().ofType(OnMethodEnter.class).getValue(Advice.SUPPRESS_ENTER).resolve((Class<? extends TypeDescription>)TypeDescription.class), adviceMethod.getDeclaredAnnotations().ofType(OnMethodEnter.class).getValue(Advice.SKIP_ON).resolve((Class<? extends TypeDescription>)TypeDescription.class), adviceMethod.getDeclaredAnnotations().ofType(OnMethodEnter.class).getValue(Advice.SKIP_ON_INDEX).resolve((Class<? extends Integer>)Integer.class), classReader);
                        this.namedTypes = namedTypes;
                        this.prependLineNumber = adviceMethod.getDeclaredAnnotations().ofType(OnMethodEnter.class).getValue(Advice.PREPEND_LINE_NUMBER).resolve((Class<? extends Boolean>)Boolean.class);
                    }
                    
                    protected static Dispatcher.Resolved.ForMethodEnter of(final MethodDescription.InDefinedShape adviceMethod, final PostProcessor postProcessor, final Map<String, TypeDefinition> namedTypes, final List<? extends OffsetMapping.Factory<?>> userFactories, final TypeDefinition exitType, final AsmClassReader classReader, final boolean methodExit) {
                        return methodExit ? new WithRetainedEnterType(adviceMethod, postProcessor, namedTypes, userFactories, exitType, classReader) : new WithDiscardedEnterType(adviceMethod, postProcessor, namedTypes, userFactories, exitType, classReader);
                    }
                    
                    @Override
                    protected Map<Integer, TypeDefinition> resolveInitializationTypes(final ArgumentHandler argumentHandler) {
                        final SortedMap<Integer, TypeDefinition> resolved = new TreeMap<Integer, TypeDefinition>();
                        for (final Map.Entry<String, TypeDefinition> entry : this.namedTypes.entrySet()) {
                            resolved.put(argumentHandler.named(entry.getKey()), entry.getValue());
                        }
                        return resolved;
                    }
                    
                    public Bound bind(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final MethodVisitor methodVisitor, final Context implementationContext, final Assigner assigner, final ArgumentHandler.ForInstrumentedMethod argumentHandler, final MethodSizeHandler.ForInstrumentedMethod methodSizeHandler, final StackMapFrameHandler.ForInstrumentedMethod stackMapFrameHandler, final StackManipulation exceptionHandler, final RelocationHandler.Relocation relocation) {
                        return new AdviceMethodInliner(instrumentedType, instrumentedMethod, methodVisitor, implementationContext, assigner, argumentHandler, methodSizeHandler, stackMapFrameHandler, this.suppressionHandler.bind(exceptionHandler), this.relocationHandler.bind(instrumentedMethod, relocation), exceptionHandler, this.classReader);
                    }
                    
                    public boolean isPrependLineNumber() {
                        return this.prependLineNumber;
                    }
                    
                    public TypeDefinition getActualAdviceType() {
                        return this.adviceMethod.getReturnType();
                    }
                    
                    public Map<String, TypeDefinition> getNamedTypes() {
                        return this.namedTypes;
                    }
                    
                    @Override
                    protected MethodVisitor apply(final MethodVisitor methodVisitor, final Context implementationContext, final Assigner assigner, final ArgumentHandler.ForInstrumentedMethod argumentHandler, final MethodSizeHandler.ForInstrumentedMethod methodSizeHandler, final StackMapFrameHandler.ForInstrumentedMethod stackMapFrameHandler, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final SuppressionHandler.Bound suppressionHandler, final RelocationHandler.Bound relocationHandler, final StackManipulation exceptionHandler) {
                        return this.doApply(methodVisitor, implementationContext, assigner, argumentHandler.bindEnter(this.adviceMethod), methodSizeHandler.bindEnter(this.adviceMethod), stackMapFrameHandler.bindEnter(this.adviceMethod), instrumentedType, instrumentedMethod, suppressionHandler, relocationHandler, exceptionHandler);
                    }
                    
                    protected MethodVisitor doApply(final MethodVisitor methodVisitor, final Context implementationContext, final Assigner assigner, final ArgumentHandler.ForAdvice argumentHandler, final MethodSizeHandler.ForAdvice methodSizeHandler, final StackMapFrameHandler.ForAdvice stackMapFrameHandler, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final SuppressionHandler.Bound suppressionHandler, final RelocationHandler.Bound relocationHandler, final StackManipulation exceptionHandler) {
                        final Map<Integer, OffsetMapping.Target> offsetMappings = new HashMap<Integer, OffsetMapping.Target>();
                        for (final Map.Entry<Integer, OffsetMapping> entry : this.offsetMappings.entrySet()) {
                            offsetMappings.put(entry.getKey(), entry.getValue().resolve(instrumentedType, instrumentedMethod, assigner, argumentHandler, OffsetMapping.Sort.ENTER));
                        }
                        return new CodeTranslationVisitor(methodVisitor, implementationContext, argumentHandler, methodSizeHandler, stackMapFrameHandler, instrumentedType, instrumentedMethod, assigner, this.adviceMethod, offsetMappings, suppressionHandler, relocationHandler, exceptionHandler, this.postProcessor, false);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.prependLineNumber == ((ForMethodEnter)o).prependLineNumber && this.namedTypes.equals(((ForMethodEnter)o).namedTypes)));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (super.hashCode() * 31 + this.namedTypes.hashCode()) * 31 + (this.prependLineNumber ? 1 : 0);
                    }
                    
                    protected static class WithRetainedEnterType extends ForMethodEnter
                    {
                        protected WithRetainedEnterType(final MethodDescription.InDefinedShape adviceMethod, final PostProcessor postProcessor, final Map<String, TypeDefinition> namedTypes, final List<? extends OffsetMapping.Factory<?>> userFactories, final TypeDefinition exitType, final AsmClassReader classReader) {
                            super(adviceMethod, postProcessor, namedTypes, userFactories, exitType, classReader);
                        }
                        
                        public TypeDefinition getAdviceType() {
                            return this.adviceMethod.getReturnType();
                        }
                    }
                    
                    protected static class WithDiscardedEnterType extends ForMethodEnter
                    {
                        protected WithDiscardedEnterType(final MethodDescription.InDefinedShape adviceMethod, final PostProcessor postProcessor, final Map<String, TypeDefinition> namedTypes, final List<? extends OffsetMapping.Factory<?>> userFactories, final TypeDefinition exitType, final AsmClassReader classReader) {
                            super(adviceMethod, postProcessor, namedTypes, userFactories, exitType, classReader);
                        }
                        
                        public TypeDefinition getAdviceType() {
                            return TypeDescription.ForLoadedType.of(Void.TYPE);
                        }
                        
                        @Override
                        protected MethodVisitor doApply(final MethodVisitor methodVisitor, final Context implementationContext, final Assigner assigner, final ArgumentHandler.ForAdvice argumentHandler, final MethodSizeHandler.ForAdvice methodSizeHandler, final StackMapFrameHandler.ForAdvice stackMapFrameHandler, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final SuppressionHandler.Bound suppressionHandler, final RelocationHandler.Bound relocationHandler, final StackManipulation exceptionHandler) {
                            methodSizeHandler.requireLocalVariableLengthPadding(this.adviceMethod.getReturnType().getStackSize().getSize());
                            return super.doApply(methodVisitor, implementationContext, assigner, argumentHandler, methodSizeHandler, stackMapFrameHandler, instrumentedType, instrumentedMethod, suppressionHandler, relocationHandler, exceptionHandler);
                        }
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected abstract static class ForMethodExit extends Inlining.Resolved implements Dispatcher.Resolved.ForMethodExit
                {
                    private final Map<String, TypeDefinition> uninitializedNamedTypes;
                    private final boolean backupArguments;
                    
                    @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming annotation for exit advice.")
                    protected ForMethodExit(final MethodDescription.InDefinedShape adviceMethod, final PostProcessor postProcessor, final Map<String, TypeDefinition> namedTypes, final Map<String, TypeDefinition> uninitializedNamedTypes, final List<? extends OffsetMapping.Factory<?>> userFactories, final AsmClassReader classReader, final TypeDefinition enterType) {
                        super(adviceMethod, postProcessor, CompoundList.of((List<? extends OffsetMapping.Factory<?>>)Arrays.asList(OffsetMapping.ForArgument.Unresolved.Factory.INSTANCE, OffsetMapping.ForAllArguments.Factory.INSTANCE, OffsetMapping.ForThisReference.Factory.INSTANCE, OffsetMapping.ForField.Unresolved.Factory.INSTANCE, OffsetMapping.ForFieldHandle.Unresolved.ReaderFactory.INSTANCE, OffsetMapping.ForFieldHandle.Unresolved.WriterFactory.INSTANCE, OffsetMapping.ForOrigin.Factory.INSTANCE, OffsetMapping.ForSelfCallHandle.Factory.INSTANCE, OffsetMapping.ForUnusedValue.Factory.INSTANCE, OffsetMapping.ForStubValue.INSTANCE, OffsetMapping.ForEnterValue.Factory.of(enterType), OffsetMapping.ForExitValue.Factory.of(adviceMethod.getReturnType()), new OffsetMapping.ForLocalValue.Factory(namedTypes), OffsetMapping.ForReturnValue.Factory.INSTANCE, OffsetMapping.ForThrowable.Factory.of(adviceMethod)), userFactories), adviceMethod.getDeclaredAnnotations().ofType(OnMethodExit.class).getValue(Advice.SUPPRESS_EXIT).resolve((Class<? extends TypeDescription>)TypeDescription.class), adviceMethod.getDeclaredAnnotations().ofType(OnMethodExit.class).getValue(Advice.REPEAT_ON).resolve((Class<? extends TypeDescription>)TypeDescription.class), adviceMethod.getDeclaredAnnotations().ofType(OnMethodExit.class).getValue(Advice.REPEAT_ON_INDEX).resolve((Class<? extends Integer>)Integer.class), classReader);
                        this.uninitializedNamedTypes = uninitializedNamedTypes;
                        this.backupArguments = adviceMethod.getDeclaredAnnotations().ofType(OnMethodExit.class).getValue(Advice.BACKUP_ARGUMENTS).resolve((Class<? extends Boolean>)Boolean.class);
                    }
                    
                    @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming annotation for exit advice.")
                    protected static Dispatcher.Resolved.ForMethodExit of(final MethodDescription.InDefinedShape adviceMethod, final PostProcessor postProcessor, final Map<String, TypeDefinition> namedTypes, final Map<String, TypeDefinition> uninitializedNamedTypes, final List<? extends OffsetMapping.Factory<?>> userFactories, final AsmClassReader classReader, final TypeDefinition enterType) {
                        final TypeDescription throwable = adviceMethod.getDeclaredAnnotations().ofType(OnMethodExit.class).getValue(Advice.ON_THROWABLE).resolve((Class<? extends TypeDescription>)TypeDescription.class);
                        return throwable.represents(NoExceptionHandler.class) ? new WithoutExceptionHandler(adviceMethod, postProcessor, namedTypes, uninitializedNamedTypes, userFactories, classReader, enterType) : new WithExceptionHandler(adviceMethod, postProcessor, namedTypes, uninitializedNamedTypes, userFactories, classReader, enterType, throwable);
                    }
                    
                    public Map<String, TypeDefinition> getNamedTypes() {
                        return this.uninitializedNamedTypes;
                    }
                    
                    @Override
                    protected Map<Integer, TypeDefinition> resolveInitializationTypes(final ArgumentHandler argumentHandler) {
                        final SortedMap<Integer, TypeDefinition> resolved = new TreeMap<Integer, TypeDefinition>();
                        for (final Map.Entry<String, TypeDefinition> entry : this.uninitializedNamedTypes.entrySet()) {
                            resolved.put(argumentHandler.named(entry.getKey()), entry.getValue());
                        }
                        if (!this.adviceMethod.getReturnType().represents(Void.TYPE)) {
                            resolved.put(argumentHandler.exit(), this.adviceMethod.getReturnType());
                        }
                        return resolved;
                    }
                    
                    @Override
                    protected MethodVisitor apply(final MethodVisitor methodVisitor, final Context implementationContext, final Assigner assigner, final ArgumentHandler.ForInstrumentedMethod argumentHandler, final MethodSizeHandler.ForInstrumentedMethod methodSizeHandler, final StackMapFrameHandler.ForInstrumentedMethod stackMapFrameHandler, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final SuppressionHandler.Bound suppressionHandler, final RelocationHandler.Bound relocationHandler, final StackManipulation exceptionHandler) {
                        return this.doApply(methodVisitor, implementationContext, assigner, argumentHandler.bindExit(this.adviceMethod, this.getThrowable().represents(NoExceptionHandler.class)), methodSizeHandler.bindExit(this.adviceMethod), stackMapFrameHandler.bindExit(this.adviceMethod), instrumentedType, instrumentedMethod, suppressionHandler, relocationHandler, exceptionHandler);
                    }
                    
                    private MethodVisitor doApply(final MethodVisitor methodVisitor, final Context implementationContext, final Assigner assigner, final ArgumentHandler.ForAdvice argumentHandler, final MethodSizeHandler.ForAdvice methodSizeHandler, final StackMapFrameHandler.ForAdvice stackMapFrameHandler, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final SuppressionHandler.Bound suppressionHandler, final RelocationHandler.Bound relocationHandler, final StackManipulation exceptionHandler) {
                        final Map<Integer, OffsetMapping.Target> offsetMappings = new HashMap<Integer, OffsetMapping.Target>();
                        for (final Map.Entry<Integer, OffsetMapping> entry : this.offsetMappings.entrySet()) {
                            offsetMappings.put(entry.getKey(), entry.getValue().resolve(instrumentedType, instrumentedMethod, assigner, argumentHandler, OffsetMapping.Sort.EXIT));
                        }
                        return new CodeTranslationVisitor(methodVisitor, implementationContext, argumentHandler, methodSizeHandler, stackMapFrameHandler, instrumentedType, instrumentedMethod, assigner, this.adviceMethod, offsetMappings, suppressionHandler, relocationHandler, exceptionHandler, this.postProcessor, true);
                    }
                    
                    public ArgumentHandler.Factory getArgumentHandlerFactory() {
                        return this.backupArguments ? ArgumentHandler.Factory.COPYING : ArgumentHandler.Factory.SIMPLE;
                    }
                    
                    public TypeDefinition getAdviceType() {
                        return this.adviceMethod.getReturnType();
                    }
                    
                    public Bound bind(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final MethodVisitor methodVisitor, final Context implementationContext, final Assigner assigner, final ArgumentHandler.ForInstrumentedMethod argumentHandler, final MethodSizeHandler.ForInstrumentedMethod methodSizeHandler, final StackMapFrameHandler.ForInstrumentedMethod stackMapFrameHandler, final StackManipulation exceptionHandler, final RelocationHandler.Relocation relocation) {
                        return new AdviceMethodInliner(instrumentedType, instrumentedMethod, methodVisitor, implementationContext, assigner, argumentHandler, methodSizeHandler, stackMapFrameHandler, this.suppressionHandler.bind(exceptionHandler), this.relocationHandler.bind(instrumentedMethod, relocation), exceptionHandler, this.classReader);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.backupArguments == ((ForMethodExit)o).backupArguments && this.uninitializedNamedTypes.equals(((ForMethodExit)o).uninitializedNamedTypes)));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (super.hashCode() * 31 + this.uninitializedNamedTypes.hashCode()) * 31 + (this.backupArguments ? 1 : 0);
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance
                    protected static class WithExceptionHandler extends ForMethodExit
                    {
                        private final TypeDescription throwable;
                        
                        protected WithExceptionHandler(final MethodDescription.InDefinedShape adviceMethod, final PostProcessor postProcessor, final Map<String, TypeDefinition> namedTypes, final Map<String, TypeDefinition> uninitializedNamedTypes, final List<? extends OffsetMapping.Factory<?>> userFactories, final AsmClassReader classReader, final TypeDefinition enterType, final TypeDescription throwable) {
                            super(adviceMethod, postProcessor, namedTypes, uninitializedNamedTypes, userFactories, classReader, enterType);
                            this.throwable = throwable;
                        }
                        
                        public TypeDescription getThrowable() {
                            return this.throwable;
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.throwable.equals(((WithExceptionHandler)o).throwable)));
                        }
                        
                        @Override
                        public int hashCode() {
                            return super.hashCode() * 31 + this.throwable.hashCode();
                        }
                    }
                    
                    protected static class WithoutExceptionHandler extends ForMethodExit
                    {
                        protected WithoutExceptionHandler(final MethodDescription.InDefinedShape adviceMethod, final PostProcessor postProcessor, final Map<String, TypeDefinition> namedTypes, final Map<String, TypeDefinition> uninitializedNamedTypes, final List<? extends OffsetMapping.Factory<?>> userFactories, final AsmClassReader classReader, final TypeDefinition enterType) {
                            super(adviceMethod, postProcessor, namedTypes, uninitializedNamedTypes, userFactories, classReader, enterType);
                        }
                        
                        public TypeDescription getThrowable() {
                            return NoExceptionHandler.DESCRIPTION;
                        }
                    }
                }
            }
            
            protected static class CodeTranslationVisitor extends MethodVisitor
            {
                protected final MethodVisitor methodVisitor;
                protected final Context implementationContext;
                protected final ArgumentHandler.ForAdvice argumentHandler;
                protected final MethodSizeHandler.ForAdvice methodSizeHandler;
                protected final StackMapFrameHandler.ForAdvice stackMapFrameHandler;
                private final TypeDescription instrumentedType;
                private final MethodDescription instrumentedMethod;
                private final Assigner assigner;
                protected final MethodDescription.InDefinedShape adviceMethod;
                private final Map<Integer, OffsetMapping.Target> offsetMappings;
                private final SuppressionHandler.Bound suppressionHandler;
                private final RelocationHandler.Bound relocationHandler;
                private final StackManipulation exceptionHandler;
                private final PostProcessor postProcessor;
                private final boolean exit;
                protected final Label endOfMethod;
                
                protected CodeTranslationVisitor(final MethodVisitor methodVisitor, final Context implementationContext, final ArgumentHandler.ForAdvice argumentHandler, final MethodSizeHandler.ForAdvice methodSizeHandler, final StackMapFrameHandler.ForAdvice stackMapFrameHandler, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final MethodDescription.InDefinedShape adviceMethod, final Map<Integer, OffsetMapping.Target> offsetMappings, final SuppressionHandler.Bound suppressionHandler, final RelocationHandler.Bound relocationHandler, final StackManipulation exceptionHandler, final PostProcessor postProcessor, final boolean exit) {
                    super(OpenedClassReader.ASM_API, StackAwareMethodVisitor.of(methodVisitor, instrumentedMethod));
                    this.methodVisitor = methodVisitor;
                    this.implementationContext = implementationContext;
                    this.argumentHandler = argumentHandler;
                    this.methodSizeHandler = methodSizeHandler;
                    this.stackMapFrameHandler = stackMapFrameHandler;
                    this.instrumentedType = instrumentedType;
                    this.instrumentedMethod = instrumentedMethod;
                    this.assigner = assigner;
                    this.adviceMethod = adviceMethod;
                    this.offsetMappings = offsetMappings;
                    this.suppressionHandler = suppressionHandler;
                    this.relocationHandler = relocationHandler;
                    this.exceptionHandler = exceptionHandler;
                    this.postProcessor = postProcessor;
                    this.exit = exit;
                    this.endOfMethod = new Label();
                }
                
                protected void propagateHandler(final Label label) {
                    ((StackAwareMethodVisitor)this.mv).register(label, Collections.singletonList(StackSize.SINGLE));
                }
                
                @Override
                public void visitParameter(final String name, final int modifiers) {
                }
                
                @Override
                public void visitAnnotableParameterCount(final int count, final boolean visible) {
                }
                
                @MaybeNull
                @Override
                public AnnotationVisitor visitAnnotationDefault() {
                    return Dispatcher.IGNORE_ANNOTATION;
                }
                
                @MaybeNull
                @Override
                public AnnotationVisitor visitAnnotation(final String descriptor, final boolean visible) {
                    return Dispatcher.IGNORE_ANNOTATION;
                }
                
                @MaybeNull
                @Override
                public AnnotationVisitor visitTypeAnnotation(final int typeReference, @MaybeNull final TypePath typePath, final String descriptor, final boolean visible) {
                    return Dispatcher.IGNORE_ANNOTATION;
                }
                
                @MaybeNull
                @Override
                public AnnotationVisitor visitParameterAnnotation(final int index, final String descriptor, final boolean visible) {
                    return Dispatcher.IGNORE_ANNOTATION;
                }
                
                @Override
                public void visitAttribute(final Attribute attribute) {
                }
                
                @Override
                public void visitCode() {
                    this.suppressionHandler.onStart(this.methodVisitor);
                }
                
                @Override
                public void visitFrame(final int type, final int localVariableLength, @MaybeNull final Object[] localVariable, final int stackSize, @MaybeNull final Object[] stack) {
                    this.stackMapFrameHandler.translateFrame(this.methodVisitor, type, localVariableLength, localVariable, stackSize, stack);
                }
                
                @Override
                public void visitVarInsn(final int opcode, final int offset) {
                    final OffsetMapping.Target target = this.offsetMappings.get(offset);
                    if (target != null) {
                        StackManipulation stackManipulation = null;
                        StackSize expectedGrowth = null;
                        switch (opcode) {
                            case 21:
                            case 23:
                            case 25: {
                                stackManipulation = target.resolveRead();
                                expectedGrowth = StackSize.SINGLE;
                                break;
                            }
                            case 22:
                            case 24: {
                                stackManipulation = target.resolveRead();
                                expectedGrowth = StackSize.DOUBLE;
                                break;
                            }
                            case 54:
                            case 55:
                            case 56:
                            case 57:
                            case 58: {
                                stackManipulation = target.resolveWrite();
                                expectedGrowth = StackSize.ZERO;
                                break;
                            }
                            default: {
                                throw new IllegalStateException("Unexpected opcode: " + opcode);
                            }
                        }
                        this.methodSizeHandler.requireStackSizePadding(stackManipulation.apply(this.mv, this.implementationContext).getMaximalSize() - expectedGrowth.getSize());
                    }
                    else {
                        this.mv.visitVarInsn(opcode, this.argumentHandler.mapped(offset));
                    }
                }
                
                @Override
                public void visitIincInsn(final int offset, final int value) {
                    final OffsetMapping.Target target = this.offsetMappings.get(offset);
                    if (target != null) {
                        this.methodSizeHandler.requireStackSizePadding(target.resolveIncrement(value).apply(this.mv, this.implementationContext).getMaximalSize());
                    }
                    else {
                        this.mv.visitIincInsn(this.argumentHandler.mapped(offset), value);
                    }
                }
                
                @Override
                public void visitInsn(final int opcode) {
                    switch (opcode) {
                        case 177: {
                            ((StackAwareMethodVisitor)this.mv).drainStack();
                            break;
                        }
                        case 172: {
                            this.methodSizeHandler.requireLocalVariableLength(((StackAwareMethodVisitor)this.mv).drainStack(54, 21, StackSize.SINGLE));
                            break;
                        }
                        case 176: {
                            this.methodSizeHandler.requireLocalVariableLength(((StackAwareMethodVisitor)this.mv).drainStack(58, 25, StackSize.SINGLE));
                            break;
                        }
                        case 174: {
                            this.methodSizeHandler.requireLocalVariableLength(((StackAwareMethodVisitor)this.mv).drainStack(56, 23, StackSize.SINGLE));
                            break;
                        }
                        case 173: {
                            this.methodSizeHandler.requireLocalVariableLength(((StackAwareMethodVisitor)this.mv).drainStack(55, 22, StackSize.DOUBLE));
                            break;
                        }
                        case 175: {
                            this.methodSizeHandler.requireLocalVariableLength(((StackAwareMethodVisitor)this.mv).drainStack(57, 24, StackSize.DOUBLE));
                            break;
                        }
                        default: {
                            this.mv.visitInsn(opcode);
                            return;
                        }
                    }
                    this.mv.visitJumpInsn(167, this.endOfMethod);
                }
                
                @Override
                public void visitEnd() {
                    this.suppressionHandler.onEnd(this.methodVisitor, this.implementationContext, this.methodSizeHandler, this.stackMapFrameHandler, this.adviceMethod.getReturnType());
                    this.methodVisitor.visitLabel(this.endOfMethod);
                    if (this.adviceMethod.getReturnType().represents(Boolean.TYPE) || this.adviceMethod.getReturnType().represents(Byte.TYPE) || this.adviceMethod.getReturnType().represents(Short.TYPE) || this.adviceMethod.getReturnType().represents(Character.TYPE) || this.adviceMethod.getReturnType().represents(Integer.TYPE)) {
                        this.stackMapFrameHandler.injectReturnFrame(this.methodVisitor);
                        this.methodVisitor.visitVarInsn(54, this.exit ? this.argumentHandler.exit() : this.argumentHandler.enter());
                    }
                    else if (this.adviceMethod.getReturnType().represents(Long.TYPE)) {
                        this.stackMapFrameHandler.injectReturnFrame(this.methodVisitor);
                        this.methodVisitor.visitVarInsn(55, this.exit ? this.argumentHandler.exit() : this.argumentHandler.enter());
                    }
                    else if (this.adviceMethod.getReturnType().represents(Float.TYPE)) {
                        this.stackMapFrameHandler.injectReturnFrame(this.methodVisitor);
                        this.methodVisitor.visitVarInsn(56, this.exit ? this.argumentHandler.exit() : this.argumentHandler.enter());
                    }
                    else if (this.adviceMethod.getReturnType().represents(Double.TYPE)) {
                        this.stackMapFrameHandler.injectReturnFrame(this.methodVisitor);
                        this.methodVisitor.visitVarInsn(57, this.exit ? this.argumentHandler.exit() : this.argumentHandler.enter());
                    }
                    else if (!this.adviceMethod.getReturnType().represents(Void.TYPE)) {
                        this.stackMapFrameHandler.injectReturnFrame(this.methodVisitor);
                        this.methodVisitor.visitVarInsn(58, this.exit ? this.argumentHandler.exit() : this.argumentHandler.enter());
                    }
                    this.methodSizeHandler.requireStackSize(this.postProcessor.resolve(this.instrumentedType, this.instrumentedMethod, this.assigner, this.argumentHandler, this.stackMapFrameHandler, this.exceptionHandler).apply(this.methodVisitor, this.implementationContext).getMaximalSize());
                    this.methodSizeHandler.requireStackSize(this.relocationHandler.apply(this.methodVisitor, this.implementationContext, this.exit ? this.argumentHandler.exit() : this.argumentHandler.enter()));
                    this.stackMapFrameHandler.injectCompletionFrame(this.methodVisitor);
                }
                
                @Override
                public void visitMaxs(final int stackSize, final int localVariableLength) {
                    this.methodSizeHandler.recordMaxima(stackSize, localVariableLength);
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Delegating implements Unresolved
        {
            protected final MethodDescription.InDefinedShape adviceMethod;
            protected final Delegator.Factory delegatorFactory;
            
            protected Delegating(final MethodDescription.InDefinedShape adviceMethod, final Delegator.Factory delegatorFactory) {
                this.adviceMethod = adviceMethod;
                this.delegatorFactory = delegatorFactory;
            }
            
            public boolean isAlive() {
                return true;
            }
            
            public boolean isBinary() {
                return false;
            }
            
            public TypeDescription getAdviceType() {
                return this.adviceMethod.getReturnType().asErasure();
            }
            
            public Map<String, TypeDefinition> getNamedTypes() {
                return Collections.emptyMap();
            }
            
            public Dispatcher.Resolved.ForMethodEnter asMethodEnter(final List<? extends OffsetMapping.Factory<?>> userFactories, @MaybeNull final AsmClassReader classReader, final Unresolved methodExit, final PostProcessor.Factory postProcessorFactory) {
                return Resolved.ForMethodEnter.of(this.adviceMethod, postProcessorFactory.make(this.adviceMethod, false), this.delegatorFactory.make(this.adviceMethod, false), userFactories, methodExit.getAdviceType(), methodExit.isAlive());
            }
            
            public Dispatcher.Resolved.ForMethodExit asMethodExit(final List<? extends OffsetMapping.Factory<?>> userFactories, @MaybeNull final AsmClassReader classReader, final Unresolved methodEnter, final PostProcessor.Factory postProcessorFactory) {
                final Map<String, TypeDefinition> namedTypes = methodEnter.getNamedTypes();
                for (final ParameterDescription parameterDescription : this.adviceMethod.getParameters()) {
                    final AnnotationDescription.Loadable<Local> annotationDescription = parameterDescription.getDeclaredAnnotations().ofType(Local.class);
                    if (annotationDescription != null) {
                        final String name = annotationDescription.getValue(OffsetMapping.ForLocalValue.Factory.LOCAL_VALUE).resolve((Class<? extends String>)String.class);
                        final TypeDefinition typeDefinition = namedTypes.get(name);
                        if (typeDefinition == null) {
                            throw new IllegalStateException(this.adviceMethod + " attempts use of undeclared local variable " + name);
                        }
                        if (!typeDefinition.equals(parameterDescription.getType())) {
                            throw new IllegalStateException(this.adviceMethod + " does not read variable " + name + " as " + typeDefinition);
                        }
                        continue;
                    }
                }
                return Resolved.ForMethodExit.of(this.adviceMethod, postProcessorFactory.make(this.adviceMethod, true), this.delegatorFactory.make(this.adviceMethod, true), namedTypes, userFactories, methodEnter.getAdviceType());
            }
            
            @Override
            public String toString() {
                return "Delegate to " + this.adviceMethod;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.adviceMethod.equals(((Delegating)o).adviceMethod) && this.delegatorFactory.equals(((Delegating)o).delegatorFactory));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.adviceMethod.hashCode()) * 31 + this.delegatorFactory.hashCode();
            }
            
            protected abstract static class Resolved extends Dispatcher.Resolved.AbstractBase
            {
                protected final Delegator delegator;
                
                protected Resolved(final MethodDescription.InDefinedShape adviceMethod, final PostProcessor postProcessor, final List<? extends OffsetMapping.Factory<?>> factories, final TypeDescription throwableType, final TypeDescription relocatableType, final int relocatableIndex, final Delegator delegator) {
                    super(adviceMethod, postProcessor, factories, throwableType, relocatableType, relocatableIndex, OffsetMapping.Factory.AdviceType.DELEGATION);
                    this.delegator = delegator;
                }
                
                public Map<String, TypeDefinition> getNamedTypes() {
                    return Collections.emptyMap();
                }
                
                public Bound bind(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final MethodVisitor methodVisitor, final Context implementationContext, final Assigner assigner, final ArgumentHandler.ForInstrumentedMethod argumentHandler, final MethodSizeHandler.ForInstrumentedMethod methodSizeHandler, final StackMapFrameHandler.ForInstrumentedMethod stackMapFrameHandler, final StackManipulation exceptionHandler, final RelocationHandler.Relocation relocation) {
                    if (!this.adviceMethod.isVisibleTo(instrumentedType)) {
                        throw new IllegalStateException(this.adviceMethod + " is not visible to " + instrumentedMethod.getDeclaringType());
                    }
                    return this.resolve(instrumentedType, instrumentedMethod, methodVisitor, implementationContext, assigner, argumentHandler, methodSizeHandler, stackMapFrameHandler, exceptionHandler, relocation);
                }
                
                protected abstract Bound resolve(final TypeDescription p0, final MethodDescription p1, final MethodVisitor p2, final Context p3, final Assigner p4, final ArgumentHandler.ForInstrumentedMethod p5, final MethodSizeHandler.ForInstrumentedMethod p6, final StackMapFrameHandler.ForInstrumentedMethod p7, final StackManipulation p8, final RelocationHandler.Relocation p9);
                
                protected abstract static class AdviceMethodWriter implements Bound
                {
                    protected final MethodDescription.InDefinedShape adviceMethod;
                    private final TypeDescription instrumentedType;
                    private final MethodDescription instrumentedMethod;
                    private final Assigner assigner;
                    private final List<OffsetMapping.Target> offsetMappings;
                    protected final MethodVisitor methodVisitor;
                    protected final Context implementationContext;
                    protected final ArgumentHandler.ForAdvice argumentHandler;
                    protected final MethodSizeHandler.ForAdvice methodSizeHandler;
                    protected final StackMapFrameHandler.ForAdvice stackMapFrameHandler;
                    private final SuppressionHandler.Bound suppressionHandler;
                    private final RelocationHandler.Bound relocationHandler;
                    private final StackManipulation exceptionHandler;
                    private final PostProcessor postProcessor;
                    private final Delegator delegator;
                    
                    protected AdviceMethodWriter(final MethodDescription.InDefinedShape adviceMethod, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final PostProcessor postProcessor, final List<OffsetMapping.Target> offsetMappings, final MethodVisitor methodVisitor, final Context implementationContext, final ArgumentHandler.ForAdvice argumentHandler, final MethodSizeHandler.ForAdvice methodSizeHandler, final StackMapFrameHandler.ForAdvice stackMapFrameHandler, final SuppressionHandler.Bound suppressionHandler, final RelocationHandler.Bound relocationHandler, final StackManipulation exceptionHandler, final Delegator delegator) {
                        this.adviceMethod = adviceMethod;
                        this.instrumentedType = instrumentedType;
                        this.instrumentedMethod = instrumentedMethod;
                        this.assigner = assigner;
                        this.postProcessor = postProcessor;
                        this.offsetMappings = offsetMappings;
                        this.methodVisitor = methodVisitor;
                        this.implementationContext = implementationContext;
                        this.argumentHandler = argumentHandler;
                        this.methodSizeHandler = methodSizeHandler;
                        this.stackMapFrameHandler = stackMapFrameHandler;
                        this.suppressionHandler = suppressionHandler;
                        this.relocationHandler = relocationHandler;
                        this.exceptionHandler = exceptionHandler;
                        this.delegator = delegator;
                    }
                    
                    public void prepare() {
                        this.suppressionHandler.onPrepare(this.methodVisitor);
                    }
                    
                    public void apply() {
                        this.suppressionHandler.onStart(this.methodVisitor);
                        int index = 0;
                        int currentStackSize = 0;
                        int maximumStackSize = 0;
                        for (final OffsetMapping.Target offsetMapping : this.offsetMappings) {
                            currentStackSize += this.adviceMethod.getParameters().get(index++).getType().getStackSize().getSize();
                            maximumStackSize = Math.max(maximumStackSize, currentStackSize + offsetMapping.resolveRead().apply(this.methodVisitor, this.implementationContext).getMaximalSize());
                        }
                        maximumStackSize = Math.max(maximumStackSize, this.delegator.apply(this.instrumentedType, this.instrumentedMethod).apply(this.methodVisitor, this.implementationContext).getMaximalSize());
                        this.suppressionHandler.onEndWithSkip(this.methodVisitor, this.implementationContext, this.methodSizeHandler, this.stackMapFrameHandler, this.adviceMethod.getReturnType());
                        if (this.adviceMethod.getReturnType().represents(Boolean.TYPE) || this.adviceMethod.getReturnType().represents(Byte.TYPE) || this.adviceMethod.getReturnType().represents(Short.TYPE) || this.adviceMethod.getReturnType().represents(Character.TYPE) || this.adviceMethod.getReturnType().represents(Integer.TYPE)) {
                            this.methodVisitor.visitVarInsn(54, this.isExitAdvice() ? this.argumentHandler.exit() : this.argumentHandler.enter());
                        }
                        else if (this.adviceMethod.getReturnType().represents(Long.TYPE)) {
                            this.methodVisitor.visitVarInsn(55, this.isExitAdvice() ? this.argumentHandler.exit() : this.argumentHandler.enter());
                        }
                        else if (this.adviceMethod.getReturnType().represents(Float.TYPE)) {
                            this.methodVisitor.visitVarInsn(56, this.isExitAdvice() ? this.argumentHandler.exit() : this.argumentHandler.enter());
                        }
                        else if (this.adviceMethod.getReturnType().represents(Double.TYPE)) {
                            this.methodVisitor.visitVarInsn(57, this.isExitAdvice() ? this.argumentHandler.exit() : this.argumentHandler.enter());
                        }
                        else if (this.adviceMethod.getReturnType().represents(Void.TYPE)) {
                            this.methodVisitor.visitInsn(0);
                        }
                        else {
                            this.methodVisitor.visitVarInsn(58, this.isExitAdvice() ? this.argumentHandler.exit() : this.argumentHandler.enter());
                        }
                        this.methodSizeHandler.requireStackSize(this.postProcessor.resolve(this.instrumentedType, this.instrumentedMethod, this.assigner, this.argumentHandler, this.stackMapFrameHandler, this.exceptionHandler).apply(this.methodVisitor, this.implementationContext).getMaximalSize());
                        this.methodSizeHandler.requireStackSize(this.relocationHandler.apply(this.methodVisitor, this.implementationContext, this.isExitAdvice() ? this.argumentHandler.exit() : this.argumentHandler.enter()));
                        this.stackMapFrameHandler.injectCompletionFrame(this.methodVisitor);
                        this.methodSizeHandler.requireStackSize(Math.max(maximumStackSize, this.adviceMethod.getReturnType().getStackSize().getSize()));
                        this.methodSizeHandler.requireLocalVariableLength(this.instrumentedMethod.getStackSize() + this.adviceMethod.getReturnType().getStackSize().getSize());
                    }
                    
                    protected abstract boolean isExitAdvice();
                    
                    protected static class ForMethodEnter extends AdviceMethodWriter
                    {
                        protected ForMethodEnter(final MethodDescription.InDefinedShape adviceMethod, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final PostProcessor postProcessor, final List<OffsetMapping.Target> offsetMappings, final MethodVisitor methodVisitor, final Context implementationContext, final ArgumentHandler.ForAdvice argumentHandler, final MethodSizeHandler.ForAdvice methodSizeHandler, final StackMapFrameHandler.ForAdvice stackMapFrameHandler, final SuppressionHandler.Bound suppressionHandler, final RelocationHandler.Bound relocationHandler, final StackManipulation exceptionHandler, final Delegator delegator) {
                            super(adviceMethod, instrumentedType, instrumentedMethod, assigner, postProcessor, offsetMappings, methodVisitor, implementationContext, argumentHandler, methodSizeHandler, stackMapFrameHandler, suppressionHandler, relocationHandler, exceptionHandler, delegator);
                        }
                        
                        public void initialize() {
                        }
                        
                        @Override
                        protected boolean isExitAdvice() {
                            return false;
                        }
                    }
                    
                    protected static class ForMethodExit extends AdviceMethodWriter
                    {
                        protected ForMethodExit(final MethodDescription.InDefinedShape adviceMethod, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final PostProcessor postProcessor, final List<OffsetMapping.Target> offsetMappings, final MethodVisitor methodVisitor, final Context implementationContext, final ArgumentHandler.ForAdvice argumentHandler, final MethodSizeHandler.ForAdvice methodSizeHandler, final StackMapFrameHandler.ForAdvice stackMapFrameHandler, final SuppressionHandler.Bound suppressionHandler, final RelocationHandler.Bound relocationHandler, final StackManipulation exceptionHandler, final Delegator delegator) {
                            super(adviceMethod, instrumentedType, instrumentedMethod, assigner, postProcessor, offsetMappings, methodVisitor, implementationContext, argumentHandler, methodSizeHandler, stackMapFrameHandler, suppressionHandler, relocationHandler, exceptionHandler, delegator);
                        }
                        
                        public void initialize() {
                            if (this.adviceMethod.getReturnType().represents(Boolean.TYPE) || this.adviceMethod.getReturnType().represents(Byte.TYPE) || this.adviceMethod.getReturnType().represents(Short.TYPE) || this.adviceMethod.getReturnType().represents(Character.TYPE) || this.adviceMethod.getReturnType().represents(Integer.TYPE)) {
                                this.methodVisitor.visitInsn(3);
                                this.methodVisitor.visitVarInsn(54, this.argumentHandler.exit());
                            }
                            else if (this.adviceMethod.getReturnType().represents(Long.TYPE)) {
                                this.methodVisitor.visitInsn(9);
                                this.methodVisitor.visitVarInsn(55, this.argumentHandler.exit());
                            }
                            else if (this.adviceMethod.getReturnType().represents(Float.TYPE)) {
                                this.methodVisitor.visitInsn(11);
                                this.methodVisitor.visitVarInsn(56, this.argumentHandler.exit());
                            }
                            else if (this.adviceMethod.getReturnType().represents(Double.TYPE)) {
                                this.methodVisitor.visitInsn(14);
                                this.methodVisitor.visitVarInsn(57, this.argumentHandler.exit());
                            }
                            else if (!this.adviceMethod.getReturnType().represents(Void.TYPE)) {
                                this.methodVisitor.visitInsn(1);
                                this.methodVisitor.visitVarInsn(58, this.argumentHandler.exit());
                            }
                            this.methodSizeHandler.requireStackSize(this.adviceMethod.getReturnType().getStackSize().getSize());
                        }
                        
                        @Override
                        protected boolean isExitAdvice() {
                            return true;
                        }
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected abstract static class ForMethodEnter extends Delegating.Resolved implements Dispatcher.Resolved.ForMethodEnter
                {
                    private final boolean prependLineNumber;
                    
                    @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming annotation for exit advice.")
                    protected ForMethodEnter(final MethodDescription.InDefinedShape adviceMethod, final PostProcessor postProcessor, final List<? extends OffsetMapping.Factory<?>> userFactories, final TypeDefinition exitType, final Delegator delegator) {
                        super(adviceMethod, postProcessor, CompoundList.of((List<? extends OffsetMapping.Factory<?>>)Arrays.asList(OffsetMapping.ForArgument.Unresolved.Factory.INSTANCE, OffsetMapping.ForAllArguments.Factory.INSTANCE, OffsetMapping.ForThisReference.Factory.INSTANCE, OffsetMapping.ForField.Unresolved.Factory.INSTANCE, OffsetMapping.ForFieldHandle.Unresolved.ReaderFactory.INSTANCE, OffsetMapping.ForFieldHandle.Unresolved.WriterFactory.INSTANCE, OffsetMapping.ForOrigin.Factory.INSTANCE, OffsetMapping.ForSelfCallHandle.Factory.INSTANCE, OffsetMapping.ForUnusedValue.Factory.INSTANCE, OffsetMapping.ForStubValue.INSTANCE, OffsetMapping.ForExitValue.Factory.of(exitType), new OffsetMapping.Factory.Illegal(Thrown.class), new OffsetMapping.Factory.Illegal(Enter.class), new OffsetMapping.Factory.Illegal(Local.class), new OffsetMapping.Factory.Illegal(Return.class)), userFactories), adviceMethod.getDeclaredAnnotations().ofType(OnMethodEnter.class).getValue(Advice.SUPPRESS_ENTER).resolve((Class<? extends TypeDescription>)TypeDescription.class), adviceMethod.getDeclaredAnnotations().ofType(OnMethodEnter.class).getValue(Advice.SKIP_ON).resolve((Class<? extends TypeDescription>)TypeDescription.class), adviceMethod.getDeclaredAnnotations().ofType(OnMethodEnter.class).getValue(Advice.SKIP_ON_INDEX).resolve((Class<? extends Integer>)Integer.class), delegator);
                        this.prependLineNumber = adviceMethod.getDeclaredAnnotations().ofType(OnMethodEnter.class).getValue(Advice.PREPEND_LINE_NUMBER).resolve((Class<? extends Boolean>)Boolean.class);
                    }
                    
                    protected static Dispatcher.Resolved.ForMethodEnter of(final MethodDescription.InDefinedShape adviceMethod, final PostProcessor postProcessor, final Delegator delegator, final List<? extends OffsetMapping.Factory<?>> userFactories, final TypeDefinition exitType, final boolean methodExit) {
                        return methodExit ? new WithRetainedEnterType(adviceMethod, postProcessor, userFactories, exitType, delegator) : new WithDiscardedEnterType(adviceMethod, postProcessor, userFactories, exitType, delegator);
                    }
                    
                    public boolean isPrependLineNumber() {
                        return this.prependLineNumber;
                    }
                    
                    public TypeDefinition getActualAdviceType() {
                        return this.adviceMethod.getReturnType();
                    }
                    
                    @Override
                    protected Bound resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final MethodVisitor methodVisitor, final Context implementationContext, final Assigner assigner, final ArgumentHandler.ForInstrumentedMethod argumentHandler, final MethodSizeHandler.ForInstrumentedMethod methodSizeHandler, final StackMapFrameHandler.ForInstrumentedMethod stackMapFrameHandler, final StackManipulation exceptionHandler, final RelocationHandler.Relocation relocation) {
                        return this.doResolve(instrumentedType, instrumentedMethod, methodVisitor, implementationContext, assigner, argumentHandler.bindEnter(this.adviceMethod), methodSizeHandler.bindEnter(this.adviceMethod), stackMapFrameHandler.bindEnter(this.adviceMethod), this.suppressionHandler.bind(exceptionHandler), this.relocationHandler.bind(instrumentedMethod, relocation), exceptionHandler);
                    }
                    
                    protected Bound doResolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final MethodVisitor methodVisitor, final Context implementationContext, final Assigner assigner, final ArgumentHandler.ForAdvice argumentHandler, final MethodSizeHandler.ForAdvice methodSizeHandler, final StackMapFrameHandler.ForAdvice stackMapFrameHandler, final SuppressionHandler.Bound suppressionHandler, final RelocationHandler.Bound relocationHandler, final StackManipulation exceptionHandler) {
                        final List<OffsetMapping.Target> offsetMappings = new ArrayList<OffsetMapping.Target>(this.offsetMappings.size());
                        for (final OffsetMapping offsetMapping : this.offsetMappings.values()) {
                            offsetMappings.add(offsetMapping.resolve(instrumentedType, instrumentedMethod, assigner, argumentHandler, OffsetMapping.Sort.ENTER));
                        }
                        return new AdviceMethodWriter.ForMethodEnter(this.adviceMethod, instrumentedType, instrumentedMethod, assigner, this.postProcessor, offsetMappings, methodVisitor, implementationContext, argumentHandler, methodSizeHandler, stackMapFrameHandler, suppressionHandler, relocationHandler, exceptionHandler, this.delegator);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.prependLineNumber == ((ForMethodEnter)o).prependLineNumber));
                    }
                    
                    @Override
                    public int hashCode() {
                        return super.hashCode() * 31 + (this.prependLineNumber ? 1 : 0);
                    }
                    
                    protected static class WithRetainedEnterType extends ForMethodEnter
                    {
                        protected WithRetainedEnterType(final MethodDescription.InDefinedShape adviceMethod, final PostProcessor postProcessor, final List<? extends OffsetMapping.Factory<?>> userFactories, final TypeDefinition exitType, final Delegator delegator) {
                            super(adviceMethod, postProcessor, userFactories, exitType, delegator);
                        }
                        
                        public TypeDefinition getAdviceType() {
                            return this.adviceMethod.getReturnType();
                        }
                    }
                    
                    protected static class WithDiscardedEnterType extends ForMethodEnter
                    {
                        protected WithDiscardedEnterType(final MethodDescription.InDefinedShape adviceMethod, final PostProcessor postProcessor, final List<? extends OffsetMapping.Factory<?>> userFactories, final TypeDefinition exitType, final Delegator delegator) {
                            super(adviceMethod, postProcessor, userFactories, exitType, delegator);
                        }
                        
                        public TypeDefinition getAdviceType() {
                            return TypeDescription.ForLoadedType.of(Void.TYPE);
                        }
                        
                        @Override
                        protected Bound doResolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final MethodVisitor methodVisitor, final Context implementationContext, final Assigner assigner, final ArgumentHandler.ForAdvice argumentHandler, final MethodSizeHandler.ForAdvice methodSizeHandler, final StackMapFrameHandler.ForAdvice stackMapFrameHandler, final SuppressionHandler.Bound suppressionHandler, final RelocationHandler.Bound relocationHandler, final StackManipulation exceptionHandler) {
                            methodSizeHandler.requireLocalVariableLengthPadding(this.adviceMethod.getReturnType().getStackSize().getSize());
                            return super.doResolve(instrumentedType, instrumentedMethod, methodVisitor, implementationContext, assigner, argumentHandler, methodSizeHandler, stackMapFrameHandler, suppressionHandler, relocationHandler, exceptionHandler);
                        }
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected abstract static class ForMethodExit extends Delegating.Resolved implements Dispatcher.Resolved.ForMethodExit
                {
                    private final boolean backupArguments;
                    
                    @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming annotation for exit advice.")
                    protected ForMethodExit(final MethodDescription.InDefinedShape adviceMethod, final PostProcessor postProcessor, final Map<String, TypeDefinition> namedTypes, final List<? extends OffsetMapping.Factory<?>> userFactories, final TypeDefinition enterType, final Delegator delegator) {
                        super(adviceMethod, postProcessor, CompoundList.of((List<? extends OffsetMapping.Factory<?>>)Arrays.asList(OffsetMapping.ForArgument.Unresolved.Factory.INSTANCE, OffsetMapping.ForAllArguments.Factory.INSTANCE, OffsetMapping.ForThisReference.Factory.INSTANCE, OffsetMapping.ForField.Unresolved.Factory.INSTANCE, OffsetMapping.ForFieldHandle.Unresolved.ReaderFactory.INSTANCE, OffsetMapping.ForFieldHandle.Unresolved.WriterFactory.INSTANCE, OffsetMapping.ForOrigin.Factory.INSTANCE, OffsetMapping.ForSelfCallHandle.Factory.INSTANCE, OffsetMapping.ForUnusedValue.Factory.INSTANCE, OffsetMapping.ForStubValue.INSTANCE, OffsetMapping.ForEnterValue.Factory.of(enterType), OffsetMapping.ForExitValue.Factory.of(adviceMethod.getReturnType()), new OffsetMapping.ForLocalValue.Factory(namedTypes), OffsetMapping.ForReturnValue.Factory.INSTANCE, OffsetMapping.ForThrowable.Factory.of(adviceMethod)), userFactories), adviceMethod.getDeclaredAnnotations().ofType(OnMethodExit.class).getValue(Advice.SUPPRESS_EXIT).resolve((Class<? extends TypeDescription>)TypeDescription.class), adviceMethod.getDeclaredAnnotations().ofType(OnMethodExit.class).getValue(Advice.REPEAT_ON).resolve((Class<? extends TypeDescription>)TypeDescription.class), adviceMethod.getDeclaredAnnotations().ofType(OnMethodExit.class).getValue(Advice.REPEAT_ON_INDEX).resolve((Class<? extends Integer>)Integer.class), delegator);
                        this.backupArguments = adviceMethod.getDeclaredAnnotations().ofType(OnMethodExit.class).getValue(Advice.BACKUP_ARGUMENTS).resolve((Class<? extends Boolean>)Boolean.class);
                    }
                    
                    @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming annotation for exit advice.")
                    protected static Dispatcher.Resolved.ForMethodExit of(final MethodDescription.InDefinedShape adviceMethod, final PostProcessor postProcessor, final Delegator delegator, final Map<String, TypeDefinition> namedTypes, final List<? extends OffsetMapping.Factory<?>> userFactories, final TypeDefinition enterType) {
                        final TypeDescription throwable = adviceMethod.getDeclaredAnnotations().ofType(OnMethodExit.class).getValue(Advice.ON_THROWABLE).resolve((Class<? extends TypeDescription>)TypeDescription.class);
                        return throwable.represents(NoExceptionHandler.class) ? new WithoutExceptionHandler(adviceMethod, postProcessor, namedTypes, userFactories, enterType, delegator) : new WithExceptionHandler(adviceMethod, postProcessor, namedTypes, userFactories, enterType, throwable, delegator);
                    }
                    
                    @Override
                    protected Bound resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final MethodVisitor methodVisitor, final Context implementationContext, final Assigner assigner, final ArgumentHandler.ForInstrumentedMethod argumentHandler, final MethodSizeHandler.ForInstrumentedMethod methodSizeHandler, final StackMapFrameHandler.ForInstrumentedMethod stackMapFrameHandler, final StackManipulation exceptionHandler, final RelocationHandler.Relocation relocation) {
                        return this.doResolve(instrumentedType, instrumentedMethod, methodVisitor, implementationContext, assigner, argumentHandler.bindExit(this.adviceMethod, this.getThrowable().represents(NoExceptionHandler.class)), methodSizeHandler.bindExit(this.adviceMethod), stackMapFrameHandler.bindExit(this.adviceMethod), this.suppressionHandler.bind(exceptionHandler), this.relocationHandler.bind(instrumentedMethod, relocation), exceptionHandler);
                    }
                    
                    private Bound doResolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final MethodVisitor methodVisitor, final Context implementationContext, final Assigner assigner, final ArgumentHandler.ForAdvice argumentHandler, final MethodSizeHandler.ForAdvice methodSizeHandler, final StackMapFrameHandler.ForAdvice stackMapFrameHandler, final SuppressionHandler.Bound suppressionHandler, final RelocationHandler.Bound relocationHandler, final StackManipulation exceptionHandler) {
                        final List<OffsetMapping.Target> offsetMappings = new ArrayList<OffsetMapping.Target>(this.offsetMappings.size());
                        for (final OffsetMapping offsetMapping : this.offsetMappings.values()) {
                            offsetMappings.add(offsetMapping.resolve(instrumentedType, instrumentedMethod, assigner, argumentHandler, OffsetMapping.Sort.EXIT));
                        }
                        return new AdviceMethodWriter.ForMethodExit(this.adviceMethod, instrumentedType, instrumentedMethod, assigner, this.postProcessor, offsetMappings, methodVisitor, implementationContext, argumentHandler, methodSizeHandler, stackMapFrameHandler, suppressionHandler, relocationHandler, exceptionHandler, this.delegator);
                    }
                    
                    public ArgumentHandler.Factory getArgumentHandlerFactory() {
                        return this.backupArguments ? ArgumentHandler.Factory.COPYING : ArgumentHandler.Factory.SIMPLE;
                    }
                    
                    public TypeDefinition getAdviceType() {
                        return this.adviceMethod.getReturnType();
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.backupArguments == ((ForMethodExit)o).backupArguments));
                    }
                    
                    @Override
                    public int hashCode() {
                        return super.hashCode() * 31 + (this.backupArguments ? 1 : 0);
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance
                    protected static class WithExceptionHandler extends ForMethodExit
                    {
                        private final TypeDescription throwable;
                        
                        protected WithExceptionHandler(final MethodDescription.InDefinedShape adviceMethod, final PostProcessor postProcessor, final Map<String, TypeDefinition> namedTypes, final List<? extends OffsetMapping.Factory<?>> userFactories, final TypeDefinition enterType, final TypeDescription throwable, final Delegator delegator) {
                            super(adviceMethod, postProcessor, namedTypes, userFactories, enterType, delegator);
                            this.throwable = throwable;
                        }
                        
                        public TypeDescription getThrowable() {
                            return this.throwable;
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.throwable.equals(((WithExceptionHandler)o).throwable)));
                        }
                        
                        @Override
                        public int hashCode() {
                            return super.hashCode() * 31 + this.throwable.hashCode();
                        }
                    }
                    
                    protected static class WithoutExceptionHandler extends ForMethodExit
                    {
                        protected WithoutExceptionHandler(final MethodDescription.InDefinedShape adviceMethod, final PostProcessor postProcessor, final Map<String, TypeDefinition> namedTypes, final List<? extends OffsetMapping.Factory<?>> userFactories, final TypeDefinition enterType, final Delegator delegator) {
                            super(adviceMethod, postProcessor, namedTypes, userFactories, enterType, delegator);
                        }
                        
                        public TypeDescription getThrowable() {
                            return NoExceptionHandler.DESCRIPTION;
                        }
                    }
                }
            }
        }
        
        public interface Unresolved extends Dispatcher
        {
            boolean isBinary();
            
            Map<String, TypeDefinition> getNamedTypes();
            
            Resolved.ForMethodEnter asMethodEnter(final List<? extends OffsetMapping.Factory<?>> p0, @MaybeNull final AsmClassReader p1, final Unresolved p2, final PostProcessor.Factory p3);
            
            Resolved.ForMethodExit asMethodExit(final List<? extends OffsetMapping.Factory<?>> p0, @MaybeNull final AsmClassReader p1, final Unresolved p2, final PostProcessor.Factory p3);
        }
        
        public interface Resolved extends Dispatcher
        {
            Map<String, TypeDefinition> getNamedTypes();
            
            Bound bind(final TypeDescription p0, final MethodDescription p1, final MethodVisitor p2, final Context p3, final Assigner p4, final ArgumentHandler.ForInstrumentedMethod p5, final MethodSizeHandler.ForInstrumentedMethod p6, final StackMapFrameHandler.ForInstrumentedMethod p7, final StackManipulation p8, final RelocationHandler.Relocation p9);
            
            @HashCodeAndEqualsPlugin.Enhance
            public abstract static class AbstractBase implements Resolved
            {
                protected final MethodDescription.InDefinedShape adviceMethod;
                protected final PostProcessor postProcessor;
                protected final Map<Integer, OffsetMapping> offsetMappings;
                protected final SuppressionHandler suppressionHandler;
                protected final RelocationHandler relocationHandler;
                
                protected AbstractBase(final MethodDescription.InDefinedShape adviceMethod, final PostProcessor postProcessor, final List<? extends OffsetMapping.Factory<?>> factories, final TypeDescription throwableType, final TypeDescription relocatableType, final int relocatableIndex, final OffsetMapping.Factory.AdviceType adviceType) {
                    this.adviceMethod = adviceMethod;
                    this.postProcessor = postProcessor;
                    final Map<TypeDescription, OffsetMapping.Factory<?>> offsetMappings = new HashMap<TypeDescription, OffsetMapping.Factory<?>>();
                    for (final OffsetMapping.Factory<?> factory : factories) {
                        offsetMappings.put(TypeDescription.ForLoadedType.of(factory.getAnnotationType()), factory);
                    }
                    this.offsetMappings = new LinkedHashMap<Integer, OffsetMapping>();
                    for (final ParameterDescription.InDefinedShape parameterDescription : adviceMethod.getParameters()) {
                        OffsetMapping offsetMapping = null;
                        for (final AnnotationDescription annotationDescription : parameterDescription.getDeclaredAnnotations()) {
                            final OffsetMapping.Factory<?> factory2 = offsetMappings.get(annotationDescription.getAnnotationType());
                            if (factory2 != null) {
                                final OffsetMapping current = factory2.make(parameterDescription, annotationDescription.prepare(factory2.getAnnotationType()), adviceType);
                                if (offsetMapping != null) {
                                    throw new IllegalStateException(parameterDescription + " is bound to both " + current + " and " + offsetMapping);
                                }
                                offsetMapping = current;
                            }
                        }
                        this.offsetMappings.put(parameterDescription.getOffset(), (offsetMapping == null) ? new OffsetMapping.ForArgument.Unresolved(parameterDescription) : offsetMapping);
                    }
                    this.suppressionHandler = SuppressionHandler.Suppressing.of(throwableType);
                    this.relocationHandler = RelocationHandler.ForType.of(relocatableType, relocatableIndex, adviceMethod.getReturnType());
                }
                
                public boolean isAlive() {
                    return true;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.adviceMethod.equals(((AbstractBase)o).adviceMethod) && this.postProcessor.equals(((AbstractBase)o).postProcessor) && this.offsetMappings.equals(((AbstractBase)o).offsetMappings) && this.suppressionHandler.equals(((AbstractBase)o).suppressionHandler) && this.relocationHandler.equals(((AbstractBase)o).relocationHandler));
                }
                
                @Override
                public int hashCode() {
                    return ((((this.getClass().hashCode() * 31 + this.adviceMethod.hashCode()) * 31 + this.postProcessor.hashCode()) * 31 + this.offsetMappings.hashCode()) * 31 + this.suppressionHandler.hashCode()) * 31 + this.relocationHandler.hashCode();
                }
            }
            
            public interface ForMethodExit extends Resolved
            {
                TypeDescription getThrowable();
                
                ArgumentHandler.Factory getArgumentHandlerFactory();
            }
            
            public interface ForMethodEnter extends Resolved
            {
                boolean isPrependLineNumber();
                
                TypeDefinition getActualAdviceType();
            }
        }
        
        public interface SuppressionHandler
        {
            Bound bind(final StackManipulation p0);
            
            public enum NoOp implements SuppressionHandler, Bound
            {
                INSTANCE;
                
                public Bound bind(final StackManipulation exceptionHandler) {
                    return this;
                }
                
                public void onPrepare(final MethodVisitor methodVisitor) {
                }
                
                public void onStart(final MethodVisitor methodVisitor) {
                }
                
                public void onEnd(final MethodVisitor methodVisitor, final Context implementationContext, final MethodSizeHandler.ForAdvice methodSizeHandler, final StackMapFrameHandler.ForAdvice stackMapFrameHandler, final TypeDefinition returnType) {
                }
                
                public void onEndWithSkip(final MethodVisitor methodVisitor, final Context implementationContext, final MethodSizeHandler.ForAdvice methodSizeHandler, final StackMapFrameHandler.ForAdvice stackMapFrameHandler, final TypeDefinition returnType) {
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Suppressing implements SuppressionHandler
            {
                private final TypeDescription suppressedType;
                
                protected Suppressing(final TypeDescription suppressedType) {
                    this.suppressedType = suppressedType;
                }
                
                protected static SuppressionHandler of(final TypeDescription suppressedType) {
                    return suppressedType.represents(NoExceptionHandler.class) ? NoOp.INSTANCE : new Suppressing(suppressedType);
                }
                
                public SuppressionHandler.Bound bind(final StackManipulation exceptionHandler) {
                    return new Bound(this.suppressedType, exceptionHandler);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.suppressedType.equals(((Suppressing)o).suppressedType));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.suppressedType.hashCode();
                }
                
                protected static class Bound implements SuppressionHandler.Bound
                {
                    private final TypeDescription suppressedType;
                    private final StackManipulation exceptionHandler;
                    private final Label startOfMethod;
                    private final Label endOfMethod;
                    
                    protected Bound(final TypeDescription suppressedType, final StackManipulation exceptionHandler) {
                        this.suppressedType = suppressedType;
                        this.exceptionHandler = exceptionHandler;
                        this.startOfMethod = new Label();
                        this.endOfMethod = new Label();
                    }
                    
                    public void onPrepare(final MethodVisitor methodVisitor) {
                        methodVisitor.visitTryCatchBlock(this.startOfMethod, this.endOfMethod, this.endOfMethod, this.suppressedType.getInternalName());
                    }
                    
                    public void onStart(final MethodVisitor methodVisitor) {
                        methodVisitor.visitLabel(this.startOfMethod);
                    }
                    
                    public void onEnd(final MethodVisitor methodVisitor, final Context implementationContext, final MethodSizeHandler.ForAdvice methodSizeHandler, final StackMapFrameHandler.ForAdvice stackMapFrameHandler, final TypeDefinition returnType) {
                        methodVisitor.visitLabel(this.endOfMethod);
                        stackMapFrameHandler.injectExceptionFrame(methodVisitor);
                        methodSizeHandler.requireStackSize(1 + this.exceptionHandler.apply(methodVisitor, implementationContext).getMaximalSize());
                        if (returnType.represents(Boolean.TYPE) || returnType.represents(Byte.TYPE) || returnType.represents(Short.TYPE) || returnType.represents(Character.TYPE) || returnType.represents(Integer.TYPE)) {
                            methodVisitor.visitInsn(3);
                        }
                        else if (returnType.represents(Long.TYPE)) {
                            methodVisitor.visitInsn(9);
                        }
                        else if (returnType.represents(Float.TYPE)) {
                            methodVisitor.visitInsn(11);
                        }
                        else if (returnType.represents(Double.TYPE)) {
                            methodVisitor.visitInsn(14);
                        }
                        else if (!returnType.represents(Void.TYPE)) {
                            methodVisitor.visitInsn(1);
                        }
                    }
                    
                    public void onEndWithSkip(final MethodVisitor methodVisitor, final Context implementationContext, final MethodSizeHandler.ForAdvice methodSizeHandler, final StackMapFrameHandler.ForAdvice stackMapFrameHandler, final TypeDefinition returnType) {
                        final Label skipExceptionHandler = new Label();
                        methodVisitor.visitJumpInsn(167, skipExceptionHandler);
                        this.onEnd(methodVisitor, implementationContext, methodSizeHandler, stackMapFrameHandler, returnType);
                        methodVisitor.visitLabel(skipExceptionHandler);
                        stackMapFrameHandler.injectReturnFrame(methodVisitor);
                    }
                }
            }
            
            public interface Bound
            {
                void onPrepare(final MethodVisitor p0);
                
                void onStart(final MethodVisitor p0);
                
                void onEnd(final MethodVisitor p0, final Context p1, final MethodSizeHandler.ForAdvice p2, final StackMapFrameHandler.ForAdvice p3, final TypeDefinition p4);
                
                void onEndWithSkip(final MethodVisitor p0, final Context p1, final MethodSizeHandler.ForAdvice p2, final StackMapFrameHandler.ForAdvice p3, final TypeDefinition p4);
            }
        }
        
        public interface RelocationHandler
        {
            Bound bind(final MethodDescription p0, final Relocation p1);
            
            public enum Disabled implements RelocationHandler, Bound
            {
                INSTANCE;
                
                public Bound bind(final MethodDescription instrumentedMethod, final Relocation relocation) {
                    return this;
                }
                
                public int apply(final MethodVisitor methodVisitor, final Context implementationContext, final int offset) {
                    return 0;
                }
            }
            
            public enum ForValue
            {
                BOOLEAN(21, 51, 154, 153, 0) {
                    @Override
                    protected void convertValue(final MethodVisitor methodVisitor) {
                    }
                }, 
                BYTE(21, 51, 154, 153, 0) {
                    @Override
                    protected void convertValue(final MethodVisitor methodVisitor) {
                    }
                }, 
                SHORT(21, 53, 154, 153, 0) {
                    @Override
                    protected void convertValue(final MethodVisitor methodVisitor) {
                    }
                }, 
                CHARACTER(21, 52, 154, 153, 0) {
                    @Override
                    protected void convertValue(final MethodVisitor methodVisitor) {
                    }
                }, 
                INTEGER(21, 46, 154, 153, 0) {
                    @Override
                    protected void convertValue(final MethodVisitor methodVisitor) {
                    }
                }, 
                LONG(22, 47, 154, 153, 0) {
                    @Override
                    protected void convertValue(final MethodVisitor methodVisitor) {
                        methodVisitor.visitInsn(136);
                    }
                }, 
                FLOAT(23, 48, 154, 153, 2) {
                    @Override
                    protected void convertValue(final MethodVisitor methodVisitor) {
                        methodVisitor.visitInsn(11);
                        methodVisitor.visitInsn(149);
                    }
                }, 
                DOUBLE(24, 49, 154, 153, 4) {
                    @Override
                    protected void convertValue(final MethodVisitor methodVisitor) {
                        methodVisitor.visitInsn(14);
                        methodVisitor.visitInsn(151);
                    }
                }, 
                REFERENCE(25, 50, 199, 198, 0) {
                    @Override
                    protected void convertValue(final MethodVisitor methodVisitor) {
                    }
                };
                
                private final int load;
                private final int arrayLoad;
                private final int defaultJump;
                private final int nonDefaultJump;
                private final int requiredSize;
                
                private ForValue(final int load, final int arrayLoad, final int defaultJump, final int nonDefaultJump, final int requiredSize) {
                    this.load = load;
                    this.arrayLoad = arrayLoad;
                    this.defaultJump = defaultJump;
                    this.nonDefaultJump = nonDefaultJump;
                    this.requiredSize = requiredSize;
                }
                
                protected static RelocationHandler of(final TypeDefinition typeDefinition, final int index, final boolean inverted) {
                    ForValue skipDispatcher;
                    if (typeDefinition.represents(Boolean.TYPE)) {
                        skipDispatcher = ForValue.BOOLEAN;
                    }
                    else if (typeDefinition.represents(Byte.TYPE)) {
                        skipDispatcher = ForValue.BYTE;
                    }
                    else if (typeDefinition.represents(Short.TYPE)) {
                        skipDispatcher = ForValue.SHORT;
                    }
                    else if (typeDefinition.represents(Character.TYPE)) {
                        skipDispatcher = ForValue.CHARACTER;
                    }
                    else if (typeDefinition.represents(Integer.TYPE)) {
                        skipDispatcher = ForValue.INTEGER;
                    }
                    else if (typeDefinition.represents(Long.TYPE)) {
                        skipDispatcher = ForValue.LONG;
                    }
                    else if (typeDefinition.represents(Float.TYPE)) {
                        skipDispatcher = ForValue.FLOAT;
                    }
                    else if (typeDefinition.represents(Double.TYPE)) {
                        skipDispatcher = ForValue.DOUBLE;
                    }
                    else {
                        if (typeDefinition.represents(Void.TYPE)) {
                            throw new IllegalStateException("Cannot skip on default value for void return type");
                        }
                        skipDispatcher = ForValue.REFERENCE;
                    }
                    return inverted ? skipDispatcher.new OfNonDefault(index) : skipDispatcher.new OfDefault(index);
                }
                
                protected abstract void convertValue(final MethodVisitor p0);
                
                @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                protected class OfDefault implements RelocationHandler
                {
                    private final int index;
                    final /* synthetic */ ForValue this$0;
                    
                    public OfDefault(final int index) {
                        this.index = index;
                    }
                    
                    public RelocationHandler.Bound bind(final MethodDescription instrumentedMethod, final Relocation relocation) {
                        return new ForValue.Bound(instrumentedMethod, relocation, this.index, false);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.index == ((OfDefault)o).index && ForValue.this.equals(((OfDefault)o).this$0));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.index) * 31 + ForValue.this.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                protected class OfNonDefault implements RelocationHandler
                {
                    private final int index;
                    final /* synthetic */ ForValue this$0;
                    
                    protected OfNonDefault(final int index) {
                        this.index = index;
                    }
                    
                    public RelocationHandler.Bound bind(final MethodDescription instrumentedMethod, final Relocation relocation) {
                        return new ForValue.Bound(instrumentedMethod, relocation, this.index, true);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.index == ((OfNonDefault)o).index && ForValue.this.equals(((OfNonDefault)o).this$0));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.index) * 31 + ForValue.this.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                protected class Bound implements RelocationHandler.Bound
                {
                    private final MethodDescription instrumentedMethod;
                    private final Relocation relocation;
                    private final int index;
                    private final boolean inverted;
                    final /* synthetic */ ForValue this$0;
                    
                    protected Bound(final MethodDescription instrumentedMethod, final Relocation relocation, final int index, final boolean inverted) {
                        this.instrumentedMethod = instrumentedMethod;
                        this.relocation = relocation;
                        this.index = index;
                        this.inverted = inverted;
                    }
                    
                    public int apply(final MethodVisitor methodVisitor, final Context implementationContext, final int offset) {
                        if (this.instrumentedMethod.isConstructor()) {
                            throw new IllegalStateException("Cannot skip code execution from constructor: " + this.instrumentedMethod);
                        }
                        final Label noSkip = new Label();
                        int size;
                        if (this.index < 0) {
                            size = ForValue.this.requiredSize;
                            methodVisitor.visitVarInsn(ForValue.this.load, offset);
                        }
                        else {
                            methodVisitor.visitVarInsn(25, offset);
                            methodVisitor.visitJumpInsn(198, noSkip);
                            methodVisitor.visitVarInsn(25, offset);
                            size = Math.max(ForValue.this.requiredSize, IntegerConstant.forValue(this.index).apply(methodVisitor, implementationContext).getMaximalSize() + 1);
                            methodVisitor.visitInsn(ForValue.this.arrayLoad);
                        }
                        ForValue.this.convertValue(methodVisitor);
                        methodVisitor.visitJumpInsn(this.inverted ? ForValue.this.nonDefaultJump : ForValue.this.defaultJump, noSkip);
                        this.relocation.apply(methodVisitor);
                        methodVisitor.visitLabel(noSkip);
                        return size;
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.index == ((Bound)o).index && this.inverted == ((Bound)o).inverted && ForValue.this.equals(((Bound)o).this$0) && this.instrumentedMethod.equals(((Bound)o).instrumentedMethod) && this.relocation.equals(((Bound)o).relocation));
                    }
                    
                    @Override
                    public int hashCode() {
                        return ((((this.getClass().hashCode() * 31 + this.instrumentedMethod.hashCode()) * 31 + this.relocation.hashCode()) * 31 + this.index) * 31 + (this.inverted ? 1 : 0)) * 31 + ForValue.this.hashCode();
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForType implements RelocationHandler
            {
                private final TypeDescription typeDescription;
                private final int index;
                
                protected ForType(final TypeDescription typeDescription, final int index) {
                    this.typeDescription = typeDescription;
                    this.index = index;
                }
                
                @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
                protected static RelocationHandler of(final TypeDescription typeDescription, final int index, final TypeDefinition returnedType) {
                    TypeDefinition targetType;
                    if (index < 0) {
                        targetType = returnedType;
                    }
                    else {
                        if (!returnedType.isArray()) {
                            throw new IllegalStateException(returnedType + " is not an array type but an index for a relocation is defined");
                        }
                        targetType = returnedType.getComponentType();
                    }
                    if (typeDescription.represents(Void.TYPE)) {
                        return Disabled.INSTANCE;
                    }
                    if (typeDescription.represents(OnDefaultValue.class)) {
                        return ForValue.of(targetType, index, false);
                    }
                    if (typeDescription.represents(OnNonDefaultValue.class)) {
                        return ForValue.of(targetType, index, true);
                    }
                    if (typeDescription.isPrimitive() || targetType.isPrimitive()) {
                        throw new IllegalStateException("Cannot relocate execution by instance type for primitive type");
                    }
                    return new ForType(typeDescription, index);
                }
                
                public RelocationHandler.Bound bind(final MethodDescription instrumentedMethod, final Relocation relocation) {
                    return new Bound(instrumentedMethod, relocation);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.index == ((ForType)o).index && this.typeDescription.equals(((ForType)o).typeDescription));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.typeDescription.hashCode()) * 31 + this.index;
                }
                
                @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                protected class Bound implements RelocationHandler.Bound
                {
                    private final MethodDescription instrumentedMethod;
                    private final Relocation relocation;
                    final /* synthetic */ ForType this$0;
                    
                    protected Bound(final MethodDescription instrumentedMethod, final Relocation relocation) {
                        this.instrumentedMethod = instrumentedMethod;
                        this.relocation = relocation;
                    }
                    
                    public int apply(final MethodVisitor methodVisitor, final Context implementationContext, final int offset) {
                        if (this.instrumentedMethod.isConstructor()) {
                            throw new IllegalStateException("Cannot skip code execution from constructor: " + this.instrumentedMethod);
                        }
                        methodVisitor.visitVarInsn(25, offset);
                        final Label noSkip = new Label();
                        int size;
                        if (ForType.this.index < 0) {
                            size = 0;
                        }
                        else {
                            methodVisitor.visitJumpInsn(198, noSkip);
                            methodVisitor.visitVarInsn(25, offset);
                            size = IntegerConstant.forValue(ForType.this.index).apply(methodVisitor, implementationContext).getMaximalSize() + 1;
                            methodVisitor.visitInsn(50);
                        }
                        methodVisitor.visitTypeInsn(193, ForType.this.typeDescription.getInternalName());
                        methodVisitor.visitJumpInsn(153, noSkip);
                        this.relocation.apply(methodVisitor);
                        methodVisitor.visitLabel(noSkip);
                        return size;
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedMethod.equals(((Bound)o).instrumentedMethod) && this.relocation.equals(((Bound)o).relocation) && ForType.this.equals(((Bound)o).this$0));
                    }
                    
                    @Override
                    public int hashCode() {
                        return ((this.getClass().hashCode() * 31 + this.instrumentedMethod.hashCode()) * 31 + this.relocation.hashCode()) * 31 + ForType.this.hashCode();
                    }
                }
            }
            
            public interface Bound
            {
                public static final int NO_REQUIRED_SIZE = 0;
                
                int apply(final MethodVisitor p0, final Context p1, final int p2);
            }
            
            public interface Relocation
            {
                void apply(final MethodVisitor p0);
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForLabel implements Relocation
                {
                    private final Label label;
                    
                    public ForLabel(final Label label) {
                        this.label = label;
                    }
                    
                    public void apply(final MethodVisitor methodVisitor) {
                        methodVisitor.visitJumpInsn(167, this.label);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.label.equals(((ForLabel)o).label));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.label.hashCode();
                    }
                }
            }
        }
        
        public interface Bound
        {
            void prepare();
            
            void initialize();
            
            void apply();
        }
    }
    
    protected abstract static class AdviceVisitor extends ExceptionTableSensitiveMethodVisitor implements Relocation
    {
        private static final int THIS_VARIABLE_INDEX = 0;
        private static final String THIS_VARIABLE_NAME = "this";
        protected final MethodDescription instrumentedMethod;
        private final Label preparationStart;
        private final Dispatcher.Bound methodEnter;
        protected final Dispatcher.Bound methodExit;
        protected final ArgumentHandler.ForInstrumentedMethod argumentHandler;
        protected final MethodSizeHandler.ForInstrumentedMethod methodSizeHandler;
        protected final StackMapFrameHandler.ForInstrumentedMethod stackMapFrameHandler;
        
        @SuppressFBWarnings(value = { "MC_OVERRIDABLE_METHOD_CALL_IN_CONSTRUCTOR" }, justification = "Self reference is not used before constructor completion.")
        protected AdviceVisitor(final MethodVisitor methodVisitor, final Context implementationContext, final Assigner assigner, final StackManipulation exceptionHandler, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Resolved.ForMethodEnter methodEnter, final Resolved.ForMethodExit methodExit, final List<? extends TypeDescription> postMethodTypes, final int writerFlags, final int readerFlags) {
            super(OpenedClassReader.ASM_API, methodVisitor);
            this.instrumentedMethod = instrumentedMethod;
            this.preparationStart = new Label();
            final SortedMap<String, TypeDefinition> namedTypes = new TreeMap<String, TypeDefinition>();
            namedTypes.putAll((Map<?, ?>)methodEnter.getNamedTypes());
            namedTypes.putAll((Map<?, ?>)methodExit.getNamedTypes());
            this.argumentHandler = methodExit.getArgumentHandlerFactory().resolve(instrumentedMethod, methodEnter.getAdviceType(), methodExit.getAdviceType(), namedTypes);
            final List<TypeDescription> initialTypes = CompoundList.of((List<? extends TypeDescription>)(methodExit.getAdviceType().represents(Void.TYPE) ? Collections.emptyList() : Collections.singletonList(methodExit.getAdviceType().asErasure())), (List<? extends TypeDescription>)this.argumentHandler.getNamedTypes());
            final List<TypeDescription> latentTypes = methodEnter.getActualAdviceType().represents(Void.TYPE) ? Collections.emptyList() : Collections.singletonList(methodEnter.getActualAdviceType().asErasure());
            final List<TypeDescription> preMethodTypes = methodEnter.getAdviceType().represents(Void.TYPE) ? Collections.emptyList() : Collections.singletonList(methodEnter.getAdviceType().asErasure());
            this.methodSizeHandler = MethodSizeHandler.Default.of(instrumentedMethod, initialTypes, preMethodTypes, postMethodTypes, this.argumentHandler.isCopyingArguments(), writerFlags);
            this.stackMapFrameHandler = StackMapFrameHandler.Default.of(instrumentedType, instrumentedMethod, initialTypes, latentTypes, preMethodTypes, postMethodTypes, methodExit.isAlive(), this.argumentHandler.isCopyingArguments(), implementationContext.getClassFileVersion(), writerFlags, readerFlags);
            this.methodEnter = methodEnter.bind(instrumentedType, instrumentedMethod, methodVisitor, implementationContext, assigner, this.argumentHandler, this.methodSizeHandler, this.stackMapFrameHandler, exceptionHandler, this);
            this.methodExit = methodExit.bind(instrumentedType, instrumentedMethod, methodVisitor, implementationContext, assigner, this.argumentHandler, this.methodSizeHandler, this.stackMapFrameHandler, exceptionHandler, new ForLabel(this.preparationStart));
        }
        
        @Override
        protected void onAfterExceptionTable() {
            this.methodEnter.prepare();
            this.onUserPrepare();
            this.methodExit.prepare();
            this.methodEnter.initialize();
            this.methodExit.initialize();
            this.stackMapFrameHandler.injectInitializationFrame(this.mv);
            this.methodEnter.apply();
            this.mv.visitLabel(this.preparationStart);
            this.methodSizeHandler.requireStackSize(this.argumentHandler.prepare(this.mv));
            this.stackMapFrameHandler.injectStartFrame(this.mv);
            this.mv.visitInsn(0);
            this.onUserStart();
        }
        
        protected abstract void onUserPrepare();
        
        protected abstract void onUserStart();
        
        @Override
        protected void onVisitVarInsn(final int opcode, final int offset) {
            this.mv.visitVarInsn(opcode, this.argumentHandler.argument(offset));
        }
        
        @Override
        protected void onVisitIincInsn(final int offset, final int increment) {
            this.mv.visitIincInsn(this.argumentHandler.argument(offset), increment);
        }
        
        public void onVisitFrame(final int type, final int localVariableLength, @MaybeNull final Object[] localVariable, final int stackSize, @MaybeNull final Object[] stack) {
            this.stackMapFrameHandler.translateFrame(this.mv, type, localVariableLength, localVariable, stackSize, stack);
        }
        
        @Override
        public void visitMaxs(final int stackSize, final int localVariableLength) {
            this.onUserEnd();
            this.mv.visitMaxs(this.methodSizeHandler.compoundStackSize(stackSize), this.methodSizeHandler.compoundLocalVariableLength(localVariableLength));
        }
        
        @Override
        public void visitLocalVariable(final String name, final String descriptor, final String signature, final Label start, final Label end, final int offset) {
            this.mv.visitLocalVariable(name, descriptor, signature, start, end, (offset == 0 && "this".equals(name)) ? offset : this.argumentHandler.argument(offset));
        }
        
        @Override
        public AnnotationVisitor visitLocalVariableAnnotation(final int typeReference, final TypePath typePath, final Label[] start, final Label[] end, final int[] offset, final String descriptor, final boolean visible) {
            final int[] translated = new int[offset.length];
            for (int index = 0; index < offset.length; ++index) {
                translated[index] = this.argumentHandler.argument(offset[index]);
            }
            return this.mv.visitLocalVariableAnnotation(typeReference, typePath, start, end, translated, descriptor, visible);
        }
        
        protected abstract void onUserEnd();
        
        protected static class WithoutExitAdvice extends AdviceVisitor
        {
            protected WithoutExitAdvice(final MethodVisitor methodVisitor, final Context implementationContext, final Assigner assigner, final StackManipulation exceptionHandler, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Resolved.ForMethodEnter methodEnter, final int writerFlags, final int readerFlags) {
                super(methodVisitor, implementationContext, assigner, exceptionHandler, instrumentedType, instrumentedMethod, methodEnter, Inactive.INSTANCE, Collections.emptyList(), writerFlags, readerFlags);
            }
            
            public void apply(final MethodVisitor methodVisitor) {
                if (this.instrumentedMethod.getReturnType().represents(Boolean.TYPE) || this.instrumentedMethod.getReturnType().represents(Byte.TYPE) || this.instrumentedMethod.getReturnType().represents(Short.TYPE) || this.instrumentedMethod.getReturnType().represents(Character.TYPE) || this.instrumentedMethod.getReturnType().represents(Integer.TYPE)) {
                    methodVisitor.visitInsn(3);
                    methodVisitor.visitInsn(172);
                }
                else if (this.instrumentedMethod.getReturnType().represents(Long.TYPE)) {
                    methodVisitor.visitInsn(9);
                    methodVisitor.visitInsn(173);
                }
                else if (this.instrumentedMethod.getReturnType().represents(Float.TYPE)) {
                    methodVisitor.visitInsn(11);
                    methodVisitor.visitInsn(174);
                }
                else if (this.instrumentedMethod.getReturnType().represents(Double.TYPE)) {
                    methodVisitor.visitInsn(14);
                    methodVisitor.visitInsn(175);
                }
                else if (this.instrumentedMethod.getReturnType().represents(Void.TYPE)) {
                    methodVisitor.visitInsn(177);
                }
                else {
                    methodVisitor.visitInsn(1);
                    methodVisitor.visitInsn(176);
                }
            }
            
            @Override
            protected void onUserPrepare() {
            }
            
            @Override
            protected void onUserStart() {
            }
            
            @Override
            protected void onUserEnd() {
            }
        }
        
        protected abstract static class WithExitAdvice extends AdviceVisitor
        {
            protected final Label returnHandler;
            
            protected WithExitAdvice(final MethodVisitor methodVisitor, final Context implementationContext, final Assigner assigner, final StackManipulation exceptionHandler, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Resolved.ForMethodEnter methodEnter, final Resolved.ForMethodExit methodExit, final List<? extends TypeDescription> postMethodTypes, final int writerFlags, final int readerFlags) {
                super(StackAwareMethodVisitor.of(methodVisitor, instrumentedMethod), implementationContext, assigner, exceptionHandler, instrumentedType, instrumentedMethod, methodEnter, methodExit, postMethodTypes, writerFlags, readerFlags);
                this.returnHandler = new Label();
            }
            
            public void apply(final MethodVisitor methodVisitor) {
                if (this.instrumentedMethod.getReturnType().represents(Boolean.TYPE) || this.instrumentedMethod.getReturnType().represents(Byte.TYPE) || this.instrumentedMethod.getReturnType().represents(Short.TYPE) || this.instrumentedMethod.getReturnType().represents(Character.TYPE) || this.instrumentedMethod.getReturnType().represents(Integer.TYPE)) {
                    methodVisitor.visitInsn(3);
                }
                else if (this.instrumentedMethod.getReturnType().represents(Long.TYPE)) {
                    methodVisitor.visitInsn(9);
                }
                else if (this.instrumentedMethod.getReturnType().represents(Float.TYPE)) {
                    methodVisitor.visitInsn(11);
                }
                else if (this.instrumentedMethod.getReturnType().represents(Double.TYPE)) {
                    methodVisitor.visitInsn(14);
                }
                else if (!this.instrumentedMethod.getReturnType().represents(Void.TYPE)) {
                    methodVisitor.visitInsn(1);
                }
                methodVisitor.visitJumpInsn(167, this.returnHandler);
            }
            
            @Override
            protected void onVisitInsn(final int opcode) {
                switch (opcode) {
                    case 177: {
                        ((StackAwareMethodVisitor)this.mv).drainStack();
                        break;
                    }
                    case 172: {
                        this.methodSizeHandler.requireLocalVariableLength(((StackAwareMethodVisitor)this.mv).drainStack(54, 21, StackSize.SINGLE));
                        break;
                    }
                    case 174: {
                        this.methodSizeHandler.requireLocalVariableLength(((StackAwareMethodVisitor)this.mv).drainStack(56, 23, StackSize.SINGLE));
                        break;
                    }
                    case 175: {
                        this.methodSizeHandler.requireLocalVariableLength(((StackAwareMethodVisitor)this.mv).drainStack(57, 24, StackSize.DOUBLE));
                        break;
                    }
                    case 173: {
                        this.methodSizeHandler.requireLocalVariableLength(((StackAwareMethodVisitor)this.mv).drainStack(55, 22, StackSize.DOUBLE));
                        break;
                    }
                    case 176: {
                        this.methodSizeHandler.requireLocalVariableLength(((StackAwareMethodVisitor)this.mv).drainStack(58, 25, StackSize.SINGLE));
                        break;
                    }
                    default: {
                        this.mv.visitInsn(opcode);
                        return;
                    }
                }
                this.mv.visitJumpInsn(167, this.returnHandler);
            }
            
            @Override
            protected void onUserEnd() {
                this.mv.visitLabel(this.returnHandler);
                this.onUserReturn();
                this.stackMapFrameHandler.injectCompletionFrame(this.mv);
                this.methodExit.apply();
                this.onExitAdviceReturn();
                if (this.instrumentedMethod.getReturnType().represents(Boolean.TYPE) || this.instrumentedMethod.getReturnType().represents(Byte.TYPE) || this.instrumentedMethod.getReturnType().represents(Short.TYPE) || this.instrumentedMethod.getReturnType().represents(Character.TYPE) || this.instrumentedMethod.getReturnType().represents(Integer.TYPE)) {
                    this.mv.visitVarInsn(21, this.argumentHandler.returned());
                    this.mv.visitInsn(172);
                }
                else if (this.instrumentedMethod.getReturnType().represents(Long.TYPE)) {
                    this.mv.visitVarInsn(22, this.argumentHandler.returned());
                    this.mv.visitInsn(173);
                }
                else if (this.instrumentedMethod.getReturnType().represents(Float.TYPE)) {
                    this.mv.visitVarInsn(23, this.argumentHandler.returned());
                    this.mv.visitInsn(174);
                }
                else if (this.instrumentedMethod.getReturnType().represents(Double.TYPE)) {
                    this.mv.visitVarInsn(24, this.argumentHandler.returned());
                    this.mv.visitInsn(175);
                }
                else if (!this.instrumentedMethod.getReturnType().represents(Void.TYPE)) {
                    this.mv.visitVarInsn(25, this.argumentHandler.returned());
                    this.mv.visitInsn(176);
                }
                else {
                    this.mv.visitInsn(177);
                }
                this.methodSizeHandler.requireStackSize(this.instrumentedMethod.getReturnType().getStackSize().getSize());
            }
            
            protected abstract void onUserReturn();
            
            protected abstract void onExitAdviceReturn();
            
            protected static class WithoutExceptionHandling extends WithExitAdvice
            {
                protected WithoutExceptionHandling(final MethodVisitor methodVisitor, final Context implementationContext, final Assigner assigner, final StackManipulation exceptionHandler, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Resolved.ForMethodEnter methodEnter, final Resolved.ForMethodExit methodExit, final int writerFlags, final int readerFlags) {
                    super(methodVisitor, implementationContext, assigner, exceptionHandler, instrumentedType, instrumentedMethod, methodEnter, methodExit, instrumentedMethod.getReturnType().represents(Void.TYPE) ? Collections.emptyList() : Collections.singletonList(instrumentedMethod.getReturnType().asErasure()), writerFlags, readerFlags);
                }
                
                @Override
                protected void onUserPrepare() {
                }
                
                @Override
                protected void onUserStart() {
                }
                
                @Override
                protected void onUserReturn() {
                    if (this.instrumentedMethod.getReturnType().represents(Boolean.TYPE) || this.instrumentedMethod.getReturnType().represents(Byte.TYPE) || this.instrumentedMethod.getReturnType().represents(Short.TYPE) || this.instrumentedMethod.getReturnType().represents(Character.TYPE) || this.instrumentedMethod.getReturnType().represents(Integer.TYPE)) {
                        this.stackMapFrameHandler.injectReturnFrame(this.mv);
                        this.mv.visitVarInsn(54, this.argumentHandler.returned());
                    }
                    else if (this.instrumentedMethod.getReturnType().represents(Long.TYPE)) {
                        this.stackMapFrameHandler.injectReturnFrame(this.mv);
                        this.mv.visitVarInsn(55, this.argumentHandler.returned());
                    }
                    else if (this.instrumentedMethod.getReturnType().represents(Float.TYPE)) {
                        this.stackMapFrameHandler.injectReturnFrame(this.mv);
                        this.mv.visitVarInsn(56, this.argumentHandler.returned());
                    }
                    else if (this.instrumentedMethod.getReturnType().represents(Double.TYPE)) {
                        this.stackMapFrameHandler.injectReturnFrame(this.mv);
                        this.mv.visitVarInsn(57, this.argumentHandler.returned());
                    }
                    else if (!this.instrumentedMethod.getReturnType().represents(Void.TYPE)) {
                        this.stackMapFrameHandler.injectReturnFrame(this.mv);
                        this.mv.visitVarInsn(58, this.argumentHandler.returned());
                    }
                }
                
                @Override
                protected void onExitAdviceReturn() {
                }
            }
            
            protected static class WithExceptionHandling extends WithExitAdvice
            {
                private final TypeDescription throwable;
                private final Label exceptionHandler;
                protected final Label userStart;
                
                protected WithExceptionHandling(final MethodVisitor methodVisitor, final Context implementationContext, final Assigner assigner, final StackManipulation exceptionHandler, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Resolved.ForMethodEnter methodEnter, final Resolved.ForMethodExit methodExit, final int writerFlags, final int readerFlags, final TypeDescription throwable) {
                    super(methodVisitor, implementationContext, assigner, exceptionHandler, instrumentedType, instrumentedMethod, methodEnter, methodExit, instrumentedMethod.getReturnType().represents(Void.TYPE) ? Collections.singletonList(TypeDescription.ForLoadedType.of(Throwable.class)) : Arrays.asList(instrumentedMethod.getReturnType().asErasure(), TypeDescription.ForLoadedType.of(Throwable.class)), writerFlags, readerFlags);
                    this.throwable = throwable;
                    this.exceptionHandler = new Label();
                    this.userStart = new Label();
                }
                
                @Override
                protected void onUserPrepare() {
                    this.mv.visitTryCatchBlock(this.userStart, this.returnHandler, this.exceptionHandler, this.throwable.getInternalName());
                }
                
                @Override
                protected void onUserStart() {
                    this.mv.visitLabel(this.userStart);
                }
                
                @Override
                protected void onUserReturn() {
                    this.stackMapFrameHandler.injectReturnFrame(this.mv);
                    if (this.instrumentedMethod.getReturnType().represents(Boolean.TYPE) || this.instrumentedMethod.getReturnType().represents(Byte.TYPE) || this.instrumentedMethod.getReturnType().represents(Short.TYPE) || this.instrumentedMethod.getReturnType().represents(Character.TYPE) || this.instrumentedMethod.getReturnType().represents(Integer.TYPE)) {
                        this.mv.visitVarInsn(54, this.argumentHandler.returned());
                    }
                    else if (this.instrumentedMethod.getReturnType().represents(Long.TYPE)) {
                        this.mv.visitVarInsn(55, this.argumentHandler.returned());
                    }
                    else if (this.instrumentedMethod.getReturnType().represents(Float.TYPE)) {
                        this.mv.visitVarInsn(56, this.argumentHandler.returned());
                    }
                    else if (this.instrumentedMethod.getReturnType().represents(Double.TYPE)) {
                        this.mv.visitVarInsn(57, this.argumentHandler.returned());
                    }
                    else if (!this.instrumentedMethod.getReturnType().represents(Void.TYPE)) {
                        this.mv.visitVarInsn(58, this.argumentHandler.returned());
                    }
                    this.mv.visitInsn(1);
                    this.mv.visitVarInsn(58, this.argumentHandler.thrown());
                    final Label endOfHandler = new Label();
                    this.mv.visitJumpInsn(167, endOfHandler);
                    this.mv.visitLabel(this.exceptionHandler);
                    this.stackMapFrameHandler.injectExceptionFrame(this.mv);
                    this.mv.visitVarInsn(58, this.argumentHandler.thrown());
                    if (this.instrumentedMethod.getReturnType().represents(Boolean.TYPE) || this.instrumentedMethod.getReturnType().represents(Byte.TYPE) || this.instrumentedMethod.getReturnType().represents(Short.TYPE) || this.instrumentedMethod.getReturnType().represents(Character.TYPE) || this.instrumentedMethod.getReturnType().represents(Integer.TYPE)) {
                        this.mv.visitInsn(3);
                        this.mv.visitVarInsn(54, this.argumentHandler.returned());
                    }
                    else if (this.instrumentedMethod.getReturnType().represents(Long.TYPE)) {
                        this.mv.visitInsn(9);
                        this.mv.visitVarInsn(55, this.argumentHandler.returned());
                    }
                    else if (this.instrumentedMethod.getReturnType().represents(Float.TYPE)) {
                        this.mv.visitInsn(11);
                        this.mv.visitVarInsn(56, this.argumentHandler.returned());
                    }
                    else if (this.instrumentedMethod.getReturnType().represents(Double.TYPE)) {
                        this.mv.visitInsn(14);
                        this.mv.visitVarInsn(57, this.argumentHandler.returned());
                    }
                    else if (!this.instrumentedMethod.getReturnType().represents(Void.TYPE)) {
                        this.mv.visitInsn(1);
                        this.mv.visitVarInsn(58, this.argumentHandler.returned());
                    }
                    this.mv.visitLabel(endOfHandler);
                    this.methodSizeHandler.requireStackSize(StackSize.SINGLE.getSize());
                }
                
                @Override
                protected void onExitAdviceReturn() {
                    this.mv.visitVarInsn(25, this.argumentHandler.thrown());
                    final Label endOfHandler = new Label();
                    this.mv.visitJumpInsn(198, endOfHandler);
                    this.mv.visitVarInsn(25, this.argumentHandler.thrown());
                    this.mv.visitInsn(191);
                    this.mv.visitLabel(endOfHandler);
                    this.stackMapFrameHandler.injectPostCompletionFrame(this.mv);
                }
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class Appender implements ByteCodeAppender
    {
        private final Advice advice;
        private final Target implementationTarget;
        private final ByteCodeAppender delegate;
        
        protected Appender(final Advice advice, final Target implementationTarget, final ByteCodeAppender delegate) {
            this.advice = advice;
            this.implementationTarget = implementationTarget;
            this.delegate = delegate;
        }
        
        public Size apply(MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
            final EmulatingMethodVisitor emulatingMethodVisitor = new EmulatingMethodVisitor(methodVisitor, this.delegate);
            methodVisitor = this.advice.doWrap(this.implementationTarget.getInstrumentedType(), instrumentedMethod, emulatingMethodVisitor, implementationContext, 0, 0);
            return emulatingMethodVisitor.resolve(methodVisitor, implementationContext, instrumentedMethod);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.advice.equals(((Appender)o).advice) && this.implementationTarget.equals(((Appender)o).implementationTarget) && this.delegate.equals(((Appender)o).delegate));
        }
        
        @Override
        public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.advice.hashCode()) * 31 + this.implementationTarget.hashCode()) * 31 + this.delegate.hashCode();
        }
        
        protected static class EmulatingMethodVisitor extends MethodVisitor
        {
            private final ByteCodeAppender delegate;
            private int stackSize;
            private int localVariableLength;
            
            protected EmulatingMethodVisitor(final MethodVisitor methodVisitor, final ByteCodeAppender delegate) {
                super(OpenedClassReader.ASM_API, methodVisitor);
                this.delegate = delegate;
            }
            
            protected Size resolve(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
                methodVisitor.visitCode();
                final Size size = this.delegate.apply(methodVisitor, implementationContext, instrumentedMethod);
                methodVisitor.visitMaxs(size.getOperandStackSize(), size.getLocalVariableSize());
                methodVisitor.visitEnd();
                return new Size(this.stackSize, this.localVariableLength);
            }
            
            @Override
            public void visitCode() {
            }
            
            @Override
            public void visitMaxs(final int stackSize, final int localVariableLength) {
                this.stackSize = stackSize;
                this.localVariableLength = localVariableLength;
            }
            
            @Override
            public void visitEnd() {
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public abstract static class AssignReturned implements PostProcessor
    {
        public static final int NO_INDEX = -1;
        protected final TypeDescription.Generic type;
        protected final ExceptionHandler.Factory exceptionHandlerFactory;
        protected final boolean exit;
        protected final boolean skipOnDefaultValue;
        
        protected AssignReturned(final TypeDescription.Generic type, final ExceptionHandler.Factory exceptionHandlerFactory, final boolean exit, final boolean skipOnDefaultValue) {
            this.type = type;
            this.exceptionHandlerFactory = exceptionHandlerFactory;
            this.exit = exit;
            this.skipOnDefaultValue = skipOnDefaultValue;
        }
        
        public StackManipulation resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final ArgumentHandler argumentHandler, final StackMapFrameHandler.ForPostProcessor stackMapFrameHandler, final StackManipulation exceptionHandler) {
            final List<StackManipulation> stackManipulations = new ArrayList<StackManipulation>(this.getHandlers().size());
            for (final Handler handler : this.getHandlers()) {
                stackManipulations.add(handler.resolve(instrumentedType, instrumentedMethod, assigner, argumentHandler, this.getType(), this.toLoadInstruction(handler, this.exit ? argumentHandler.exit() : argumentHandler.enter())));
            }
            final StackManipulation stackManipulation = this.exceptionHandlerFactory.wrap(new StackManipulation.Compound(stackManipulations), exceptionHandler, stackMapFrameHandler);
            return this.skipOnDefaultValue ? DefaultValueSkip.of(stackManipulation, stackMapFrameHandler, this.exit ? argumentHandler.exit() : argumentHandler.enter(), this.type) : stackManipulation;
        }
        
        protected abstract TypeDescription.Generic getType();
        
        protected abstract Collection<Handler> getHandlers();
        
        protected abstract StackManipulation toLoadInstruction(final Handler p0, final int p1);
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.exit == ((AssignReturned)o).exit && this.skipOnDefaultValue == ((AssignReturned)o).skipOnDefaultValue && this.type.equals(((AssignReturned)o).type) && this.exceptionHandlerFactory.equals(((AssignReturned)o).exceptionHandlerFactory));
        }
        
        @Override
        public int hashCode() {
            return (((this.getClass().hashCode() * 31 + this.type.hashCode()) * 31 + this.exceptionHandlerFactory.hashCode()) * 31 + (this.exit ? 1 : 0)) * 31 + (this.skipOnDefaultValue ? 1 : 0);
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class ForArray extends AssignReturned
        {
            private final Map<Handler, Integer> handlers;
            
            protected ForArray(final TypeDescription.Generic type, final ExceptionHandler.Factory exceptionHandlerFactory, final boolean exit, final Collection<List<Handler>> handlers) {
                super(type, exceptionHandlerFactory, exit, true);
                this.handlers = new LinkedHashMap<Handler, Integer>();
                for (final List<Handler> collection : handlers) {
                    for (final Handler handler : collection) {
                        final int index = handler.getIndex();
                        if (index <= -1) {
                            throw new IllegalStateException("Handler on array requires positive index for " + handler);
                        }
                        this.handlers.put(handler, index);
                    }
                }
            }
            
            @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
            @Override
            protected TypeDescription.Generic getType() {
                return this.type.getComponentType();
            }
            
            @Override
            protected Collection<Handler> getHandlers() {
                return this.handlers.keySet();
            }
            
            @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
            @Override
            protected StackManipulation toLoadInstruction(final Handler handler, final int offset) {
                return new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.REFERENCE.loadFrom(offset), IntegerConstant.forValue(this.handlers.get(handler)), ArrayAccess.of(this.type.getComponentType()).load() });
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.handlers.equals(((ForArray)o).handlers)));
            }
            
            @Override
            public int hashCode() {
                return super.hashCode() * 31 + this.handlers.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class ForScalar extends AssignReturned
        {
            private final List<Handler> handlers;
            
            protected ForScalar(final TypeDescription.Generic type, final ExceptionHandler.Factory exceptionHandlerFactory, final boolean exit, final boolean skipOnDefaultValue, final Collection<List<Handler>> handlers) {
                super(type, exceptionHandlerFactory, exit, skipOnDefaultValue);
                this.handlers = new ArrayList<Handler>();
                for (final List<Handler> collection : handlers) {
                    for (final Handler handler : collection) {
                        final int index = handler.getIndex();
                        if (index > -1) {
                            throw new IllegalStateException("Handler on array requires negative index for " + handler);
                        }
                        this.handlers.add(handler);
                    }
                }
            }
            
            @Override
            protected TypeDescription.Generic getType() {
                return this.type;
            }
            
            @Override
            protected Collection<Handler> getHandlers() {
                return this.handlers;
            }
            
            @Override
            protected StackManipulation toLoadInstruction(final Handler handler, final int offset) {
                return MethodVariableAccess.of(this.type).loadFrom(offset);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.handlers.equals(((ForScalar)o).handlers)));
            }
            
            @Override
            public int hashCode() {
                return super.hashCode() * 31 + this.handlers.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class DefaultValueSkip implements StackManipulation
        {
            private final StackManipulation stackManipulation;
            private final StackMapFrameHandler.ForPostProcessor stackMapFrameHandler;
            private final int offset;
            private final Dispatcher dispatcher;
            
            protected DefaultValueSkip(final StackManipulation stackManipulation, final StackMapFrameHandler.ForPostProcessor stackMapFrameHandler, final int offset, final Dispatcher dispatcher) {
                this.stackManipulation = stackManipulation;
                this.stackMapFrameHandler = stackMapFrameHandler;
                this.offset = offset;
                this.dispatcher = dispatcher;
            }
            
            protected static StackManipulation of(final StackManipulation stackManipulation, final StackMapFrameHandler.ForPostProcessor stackMapFrameHandler, final int offset, final TypeDefinition typeDefinition) {
                Dispatcher dispatcher;
                if (typeDefinition.isPrimitive()) {
                    if (typeDefinition.represents(Boolean.TYPE) || typeDefinition.represents(Byte.TYPE) || typeDefinition.represents(Short.TYPE) || typeDefinition.represents(Character.TYPE) || typeDefinition.represents(Integer.TYPE)) {
                        dispatcher = Dispatcher.INTEGER;
                    }
                    else if (typeDefinition.represents(Long.TYPE)) {
                        dispatcher = Dispatcher.LONG;
                    }
                    else if (typeDefinition.represents(Float.TYPE)) {
                        dispatcher = Dispatcher.FLOAT;
                    }
                    else {
                        if (!typeDefinition.represents(Double.TYPE)) {
                            throw new IllegalArgumentException("Cannot apply skip for " + typeDefinition);
                        }
                        dispatcher = Dispatcher.DOUBLE;
                    }
                }
                else {
                    dispatcher = Dispatcher.REFERENCE;
                }
                return new DefaultValueSkip(stackManipulation, stackMapFrameHandler, offset, dispatcher);
            }
            
            public boolean isValid() {
                return this.stackManipulation.isValid();
            }
            
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                final Label label = new Label();
                final Size size = this.dispatcher.apply(methodVisitor, this.offset, label).aggregate(this.stackManipulation.apply(methodVisitor, implementationContext));
                methodVisitor.visitInsn(0);
                methodVisitor.visitLabel(label);
                this.stackMapFrameHandler.injectIntermediateFrame(methodVisitor, Collections.emptyList());
                methodVisitor.visitInsn(0);
                return size;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.offset == ((DefaultValueSkip)o).offset && this.dispatcher.equals(((DefaultValueSkip)o).dispatcher) && this.stackManipulation.equals(((DefaultValueSkip)o).stackManipulation) && this.stackMapFrameHandler.equals(((DefaultValueSkip)o).stackMapFrameHandler));
            }
            
            @Override
            public int hashCode() {
                return (((this.getClass().hashCode() * 31 + this.stackManipulation.hashCode()) * 31 + this.stackMapFrameHandler.hashCode()) * 31 + this.offset) * 31 + this.dispatcher.hashCode();
            }
            
            protected enum Dispatcher
            {
                INTEGER {
                    @Override
                    protected Size apply(final MethodVisitor methodVisitor, final int offset, final Label label) {
                        methodVisitor.visitVarInsn(21, offset);
                        methodVisitor.visitJumpInsn(153, label);
                        return new Size(0, 1);
                    }
                }, 
                LONG {
                    @Override
                    protected Size apply(final MethodVisitor methodVisitor, final int offset, final Label label) {
                        methodVisitor.visitVarInsn(22, offset);
                        methodVisitor.visitInsn(9);
                        methodVisitor.visitInsn(148);
                        methodVisitor.visitJumpInsn(153, label);
                        return new Size(0, 4);
                    }
                }, 
                FLOAT {
                    @Override
                    protected Size apply(final MethodVisitor methodVisitor, final int offset, final Label label) {
                        methodVisitor.visitVarInsn(23, offset);
                        methodVisitor.visitInsn(11);
                        methodVisitor.visitInsn(149);
                        methodVisitor.visitJumpInsn(153, label);
                        return new Size(0, 2);
                    }
                }, 
                DOUBLE {
                    @Override
                    protected Size apply(final MethodVisitor methodVisitor, final int offset, final Label label) {
                        methodVisitor.visitVarInsn(24, offset);
                        methodVisitor.visitInsn(14);
                        methodVisitor.visitInsn(151);
                        methodVisitor.visitJumpInsn(153, label);
                        return new Size(0, 4);
                    }
                }, 
                REFERENCE {
                    @Override
                    protected Size apply(final MethodVisitor methodVisitor, final int offset, final Label label) {
                        methodVisitor.visitVarInsn(25, offset);
                        methodVisitor.visitJumpInsn(198, label);
                        return new Size(0, 2);
                    }
                };
                
                protected abstract Size apply(final MethodVisitor p0, final int p1, final Label p2);
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class ExceptionHandler implements StackManipulation
        {
            private final StackManipulation stackManipulation;
            private final StackManipulation exceptionHandler;
            private final TypeDescription exceptionType;
            private final StackMapFrameHandler.ForPostProcessor stackMapFrameHandler;
            
            protected ExceptionHandler(final StackManipulation stackManipulation, final StackManipulation exceptionHandler, final TypeDescription exceptionType, final StackMapFrameHandler.ForPostProcessor stackMapFrameHandler) {
                this.stackManipulation = stackManipulation;
                this.exceptionHandler = exceptionHandler;
                this.exceptionType = exceptionType;
                this.stackMapFrameHandler = stackMapFrameHandler;
            }
            
            public boolean isValid() {
                return this.stackManipulation.isValid() && this.exceptionHandler.isValid();
            }
            
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                final Label start = new Label();
                final Label handler = new Label();
                final Label end = new Label();
                methodVisitor.visitTryCatchBlock(start, handler, handler, this.exceptionType.getInternalName());
                methodVisitor.visitLabel(start);
                Size size = this.stackManipulation.apply(methodVisitor, implementationContext);
                methodVisitor.visitJumpInsn(167, end);
                methodVisitor.visitLabel(handler);
                this.stackMapFrameHandler.injectIntermediateFrame(methodVisitor, Collections.singletonList(this.exceptionType));
                size = this.exceptionHandler.apply(methodVisitor, implementationContext).aggregate(size);
                methodVisitor.visitLabel(end);
                this.stackMapFrameHandler.injectIntermediateFrame(methodVisitor, Collections.emptyList());
                return size;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.stackManipulation.equals(((ExceptionHandler)o).stackManipulation) && this.exceptionHandler.equals(((ExceptionHandler)o).exceptionHandler) && this.exceptionType.equals(((ExceptionHandler)o).exceptionType) && this.stackMapFrameHandler.equals(((ExceptionHandler)o).stackMapFrameHandler));
            }
            
            @Override
            public int hashCode() {
                return (((this.getClass().hashCode() * 31 + this.stackManipulation.hashCode()) * 31 + this.exceptionHandler.hashCode()) * 31 + this.exceptionType.hashCode()) * 31 + this.stackMapFrameHandler.hashCode();
            }
            
            public interface Factory
            {
                StackManipulation wrap(final StackManipulation p0, final StackManipulation p1, final StackMapFrameHandler.ForPostProcessor p2);
                
                public enum NoOp implements Factory
                {
                    INSTANCE;
                    
                    public StackManipulation wrap(final StackManipulation stackManipulation, final StackManipulation exceptionHandler, final StackMapFrameHandler.ForPostProcessor stackMapFrameHandler) {
                        return stackManipulation;
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class Enabled implements Factory
                {
                    private final TypeDescription exceptionType;
                    
                    protected Enabled(final TypeDescription exceptionType) {
                        this.exceptionType = exceptionType;
                    }
                    
                    public StackManipulation wrap(final StackManipulation stackManipulation, final StackManipulation exceptionHandler, final StackMapFrameHandler.ForPostProcessor stackMapFrameHandler) {
                        return new ExceptionHandler(stackManipulation, exceptionHandler, this.exceptionType, stackMapFrameHandler);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.exceptionType.equals(((Enabled)o).exceptionType));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.exceptionType.hashCode();
                    }
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Factory implements PostProcessor.Factory
        {
            private static final MethodDescription.InDefinedShape SKIP_ON_DEFAULT_VALUE;
            private final List<? extends Handler.Factory<?>> factories;
            private final AssignReturned.ExceptionHandler.Factory exceptionHandlerFactory;
            
            public Factory() {
                this((List<? extends Handler.Factory<?>>)Arrays.asList(ToArguments.Handler.Factory.INSTANCE, ToAllArguments.Handler.Factory.INSTANCE, ToThis.Handler.Factory.INSTANCE, ToFields.Handler.Factory.INSTANCE, ToReturned.Handler.Factory.INSTANCE, ToThrown.Handler.Factory.INSTANCE), AssignReturned.ExceptionHandler.Factory.NoOp.INSTANCE);
            }
            
            protected Factory(final List<? extends Handler.Factory<?>> factories, final AssignReturned.ExceptionHandler.Factory exceptionHandlerFactory) {
                this.factories = factories;
                this.exceptionHandlerFactory = exceptionHandlerFactory;
            }
            
            public Factory with(final Class<? extends Annotation> type, final Handler... handler) {
                return this.with(type, Arrays.asList(handler));
            }
            
            public Factory with(final Class<? extends Annotation> type, final List<Handler> handlers) {
                return this.with(new Handler.Factory.Simple<Object>(type, handlers));
            }
            
            public Factory with(final Handler.Factory<?> factory) {
                return new Factory(CompoundList.of(this.factories, factory), this.exceptionHandlerFactory);
            }
            
            public PostProcessor.Factory withSuppressed(final Class<? extends Throwable> exceptionType) {
                return this.withSuppressed(TypeDescription.ForLoadedType.of(exceptionType));
            }
            
            public PostProcessor.Factory withSuppressed(final TypeDescription exceptionType) {
                if (!exceptionType.isAssignableTo(Throwable.class)) {
                    throw new IllegalArgumentException(exceptionType + " is not a throwable type");
                }
                return new Factory(this.factories, new AssignReturned.ExceptionHandler.Factory.Enabled(exceptionType));
            }
            
            public PostProcessor make(final MethodDescription.InDefinedShape advice, final boolean exit) {
                if (advice.getReturnType().represents(Void.TYPE)) {
                    return PostProcessor.NoOp.INSTANCE;
                }
                final Map<String, Handler.Factory<?>> factories = new HashMap<String, Handler.Factory<?>>();
                for (final Handler.Factory<?> factory : this.factories) {
                    if (factories.put(factory.getAnnotationType().getName(), factory) != null) {
                        throw new IllegalStateException("Duplicate registration of handler for " + factory.getAnnotationType());
                    }
                }
                final Map<Class<?>, List<Handler>> handlers = new LinkedHashMap<Class<?>, List<Handler>>();
                boolean scalar = false;
                boolean skipOnDefaultValue = true;
                for (final AnnotationDescription annotation : advice.getDeclaredAnnotations()) {
                    if (annotation.getAnnotationType().represents(AsScalar.class)) {
                        scalar = true;
                        skipOnDefaultValue = annotation.getValue(Factory.SKIP_ON_DEFAULT_VALUE).resolve((Class<? extends Boolean>)Boolean.class);
                    }
                    else {
                        final Handler.Factory<?> factory2 = factories.get(annotation.getAnnotationType().getName());
                        if (factory2 != null && handlers.put(factory2.getAnnotationType(), factory2.make(advice, exit, annotation.prepare(factory2.getAnnotationType()))) != null) {
                            throw new IllegalStateException("Duplicate handler registration for " + annotation.getAnnotationType());
                        }
                        continue;
                    }
                }
                if (handlers.isEmpty()) {
                    return PostProcessor.NoOp.INSTANCE;
                }
                return (!scalar && advice.getReturnType().isArray()) ? new ForArray(advice.getReturnType(), this.exceptionHandlerFactory, exit, handlers.values()) : new ForScalar(advice.getReturnType(), this.exceptionHandlerFactory, exit, skipOnDefaultValue, handlers.values());
            }
            
            static {
                SKIP_ON_DEFAULT_VALUE = (MethodDescription.InDefinedShape)TypeDescription.ForLoadedType.of(AsScalar.class).getDeclaredMethods().filter(ElementMatchers.named("skipOnDefaultValue")).getOnly();
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.factories.equals(((Factory)o).factories) && this.exceptionHandlerFactory.equals(((Factory)o).exceptionHandlerFactory));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.factories.hashCode()) * 31 + this.exceptionHandlerFactory.hashCode();
            }
        }
        
        public interface Handler
        {
            int getIndex();
            
            StackManipulation resolve(final TypeDescription p0, final MethodDescription p1, final Assigner p2, final ArgumentHandler p3, final TypeDescription.Generic p4, final StackManipulation p5);
            
            public interface Factory<T extends Annotation>
            {
                Class<T> getAnnotationType();
                
                List<Handler> make(final MethodDescription.InDefinedShape p0, final boolean p1, final AnnotationDescription.Loadable<? extends T> p2);
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class Simple<S extends Annotation> implements Factory<S>
                {
                    private final Class<S> type;
                    private final List<Handler> handlers;
                    
                    public Simple(final Class<S> type, final List<Handler> handlers) {
                        this.type = type;
                        this.handlers = handlers;
                    }
                    
                    public Class<S> getAnnotationType() {
                        return this.type;
                    }
                    
                    public List<Handler> make(final MethodDescription.InDefinedShape advice, final boolean exit, final AnnotationDescription.Loadable<? extends S> annotation) {
                        return this.handlers;
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.type.equals(((Simple)o).type) && this.handlers.equals(((Simple)o).handlers));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.type.hashCode()) * 31 + this.handlers.hashCode();
                    }
                }
            }
        }
        
        @Documented
        @Retention(RetentionPolicy.RUNTIME)
        @java.lang.annotation.Target({ ElementType.METHOD })
        public @interface AsScalar {
            boolean skipOnDefaultValue() default true;
        }
        
        @Documented
        @Retention(RetentionPolicy.RUNTIME)
        @java.lang.annotation.Target({ ElementType.METHOD })
        public @interface ToArguments {
            ToArgument[] value();
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Handler implements AssignReturned.Handler
            {
                private final int value;
                private final int index;
                private final Assigner.Typing typing;
                
                protected Handler(final int value, final int index, final Assigner.Typing typing) {
                    this.value = value;
                    this.index = index;
                    this.typing = typing;
                }
                
                public int getIndex() {
                    return this.index;
                }
                
                public StackManipulation resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final ArgumentHandler argumentHandler, final TypeDescription.Generic type, final StackManipulation value) {
                    if (instrumentedMethod.getParameters().size() < this.value) {
                        throw new IllegalStateException(instrumentedMethod + " declares less then " + this.value + " parameters");
                    }
                    final StackManipulation assignment = assigner.assign(type, instrumentedMethod.getParameters().get(this.value).getType(), this.typing);
                    if (!assignment.isValid()) {
                        throw new IllegalStateException("Cannot assign " + type + " to " + instrumentedMethod.getParameters().get(this.value).getType());
                    }
                    return new StackManipulation.Compound(new StackManipulation[] { value, assignment, MethodVariableAccess.of(instrumentedMethod.getParameters().get(this.value).getType()).storeAt(argumentHandler.argument(instrumentedMethod.getParameters().get(this.value).getOffset())) });
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.value == ((Handler)o).value && this.index == ((Handler)o).index && this.typing.equals(((Handler)o).typing));
                }
                
                @Override
                public int hashCode() {
                    return ((this.getClass().hashCode() * 31 + this.value) * 31 + this.index) * 31 + this.typing.hashCode();
                }
                
                public enum Factory implements AssignReturned.Handler.Factory<ToArguments>
                {
                    INSTANCE;
                    
                    private static final MethodDescription.InDefinedShape TO_ARGUMENTS_VALUE;
                    private static final MethodDescription.InDefinedShape TO_ARGUMENT_VALUE;
                    private static final MethodDescription.InDefinedShape TO_ARGUMENT_INDEX;
                    private static final MethodDescription.InDefinedShape TO_ARGUMENT_TYPING;
                    
                    public Class<ToArguments> getAnnotationType() {
                        return ToArguments.class;
                    }
                    
                    public List<AssignReturned.Handler> make(final MethodDescription.InDefinedShape advice, final boolean exit, final AnnotationDescription.Loadable<? extends ToArguments> annotation) {
                        final List<AssignReturned.Handler> handlers = new ArrayList<AssignReturned.Handler>();
                        for (final AnnotationDescription argument : annotation.getValue(Factory.TO_ARGUMENTS_VALUE).resolve((Class<? extends AnnotationDescription[]>)AnnotationDescription[].class)) {
                            final int value = argument.getValue(Factory.TO_ARGUMENT_VALUE).resolve((Class<? extends Integer>)Integer.class);
                            if (value < 0) {
                                throw new IllegalStateException("An argument cannot have a negative index for " + advice);
                            }
                            handlers.add(new ToArguments.Handler(value, argument.getValue(Factory.TO_ARGUMENT_INDEX).resolve((Class<? extends Integer>)Integer.class), argument.getValue(Factory.TO_ARGUMENT_TYPING).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Assigner.Typing.class)));
                        }
                        return handlers;
                    }
                    
                    static {
                        TO_ARGUMENTS_VALUE = (MethodDescription.InDefinedShape)TypeDescription.ForLoadedType.of(ToArguments.class).getDeclaredMethods().filter(ElementMatchers.named("value")).getOnly();
                        final MethodList<MethodDescription.InDefinedShape> methods = TypeDescription.ForLoadedType.of(ToArgument.class).getDeclaredMethods();
                        TO_ARGUMENT_VALUE = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("value")).getOnly();
                        TO_ARGUMENT_INDEX = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("index")).getOnly();
                        TO_ARGUMENT_TYPING = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("typing")).getOnly();
                    }
                }
            }
            
            @java.lang.annotation.Target({})
            @RepeatedAnnotationPlugin.Enhance(ToArguments.class)
            @Repeatable(ToArguments.class)
            public @interface ToArgument {
                int value();
                
                int index() default -1;
                
                Assigner.Typing typing() default Assigner.Typing.STATIC;
            }
        }
        
        @Documented
        @Retention(RetentionPolicy.RUNTIME)
        @java.lang.annotation.Target({ ElementType.METHOD })
        public @interface ToAllArguments {
            int index() default -1;
            
            Assigner.Typing typing() default Assigner.Typing.STATIC;
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Handler implements AssignReturned.Handler
            {
                private final int index;
                private final Assigner.Typing typing;
                
                protected Handler(final int index, final Assigner.Typing typing) {
                    this.index = index;
                    this.typing = typing;
                }
                
                public int getIndex() {
                    return this.index;
                }
                
                @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
                public StackManipulation resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final ArgumentHandler argumentHandler, TypeDescription.Generic type, StackManipulation value) {
                    final List<StackManipulation> stackManipulations = new ArrayList<StackManipulation>(instrumentedMethod.getParameters().size());
                    if (!type.isArray()) {
                        final StackManipulation assignment = assigner.assign(type, TypeDefinition.Sort.describe(Object[].class), this.typing);
                        if (!assignment.isValid()) {
                            throw new IllegalStateException("Cannot assign " + type + " to " + Object[].class);
                        }
                        type = TypeDefinition.Sort.describe(Object[].class);
                        value = new StackManipulation.Compound(new StackManipulation[] { value, assignment });
                    }
                    for (final ParameterDescription parameterDescription : instrumentedMethod.getParameters()) {
                        final StackManipulation assignment2 = assigner.assign(type.getComponentType(), parameterDescription.getType(), this.typing);
                        if (!assignment2.isValid()) {
                            throw new IllegalStateException("Cannot assign " + type.getComponentType() + " to " + parameterDescription);
                        }
                        stackManipulations.add(new StackManipulation.Compound(new StackManipulation[] { assignment2, MethodVariableAccess.of(parameterDescription.getType()).storeAt(argumentHandler.argument(parameterDescription.getOffset())) }));
                    }
                    return new StackManipulation.Compound(new StackManipulation[] { value, ArrayAccess.of(type.getComponentType()).forEach(stackManipulations), Removal.SINGLE });
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.index == ((Handler)o).index && this.typing.equals(((Handler)o).typing));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.index) * 31 + this.typing.hashCode();
                }
                
                public enum Factory implements AssignReturned.Handler.Factory<ToAllArguments>
                {
                    INSTANCE;
                    
                    private static final MethodDescription.InDefinedShape TO_ALL_ARGUMENTS_INDEX;
                    private static final MethodDescription.InDefinedShape TO_ALL_ARGUMENTS_TYPING;
                    
                    public Class<ToAllArguments> getAnnotationType() {
                        return ToAllArguments.class;
                    }
                    
                    public List<AssignReturned.Handler> make(final MethodDescription.InDefinedShape advice, final boolean exit, final AnnotationDescription.Loadable<? extends ToAllArguments> annotation) {
                        return (List<AssignReturned.Handler>)Collections.singletonList(new ToAllArguments.Handler(annotation.getValue(Factory.TO_ALL_ARGUMENTS_INDEX).resolve((Class<? extends Integer>)Integer.class), annotation.getValue(Factory.TO_ALL_ARGUMENTS_TYPING).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Assigner.Typing.class)));
                    }
                    
                    static {
                        final MethodList<MethodDescription.InDefinedShape> methods = TypeDescription.ForLoadedType.of(ToAllArguments.class).getDeclaredMethods();
                        TO_ALL_ARGUMENTS_INDEX = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("index")).getOnly();
                        TO_ALL_ARGUMENTS_TYPING = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("typing")).getOnly();
                    }
                }
            }
        }
        
        @Documented
        @Retention(RetentionPolicy.RUNTIME)
        @java.lang.annotation.Target({ ElementType.METHOD })
        public @interface ToThis {
            int index() default -1;
            
            Assigner.Typing typing() default Assigner.Typing.STATIC;
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Handler implements AssignReturned.Handler
            {
                private final int index;
                private final Assigner.Typing typing;
                private final boolean exit;
                
                protected Handler(final int index, final Assigner.Typing typing, final boolean exit) {
                    this.index = index;
                    this.typing = typing;
                    this.exit = exit;
                }
                
                public int getIndex() {
                    return this.index;
                }
                
                public StackManipulation resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final ArgumentHandler argumentHandler, final TypeDescription.Generic type, final StackManipulation value) {
                    if (instrumentedMethod.isStatic()) {
                        throw new IllegalStateException("Cannot assign this reference for static method " + instrumentedMethod);
                    }
                    if (!this.exit && instrumentedMethod.isConstructor()) {
                        throw new IllegalStateException("Cannot assign this reference in constructor prior to initialization for " + instrumentedMethod);
                    }
                    final StackManipulation assignment = assigner.assign(type, instrumentedType.asGenericType(), this.typing);
                    if (!assignment.isValid()) {
                        throw new IllegalStateException("Cannot assign " + type + " to " + instrumentedType);
                    }
                    return new StackManipulation.Compound(new StackManipulation[] { value, assignment, MethodVariableAccess.REFERENCE.storeAt(argumentHandler.argument(0)) });
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.index == ((Handler)o).index && this.exit == ((Handler)o).exit && this.typing.equals(((Handler)o).typing));
                }
                
                @Override
                public int hashCode() {
                    return ((this.getClass().hashCode() * 31 + this.index) * 31 + this.typing.hashCode()) * 31 + (this.exit ? 1 : 0);
                }
                
                public enum Factory implements AssignReturned.Handler.Factory<ToThis>
                {
                    INSTANCE;
                    
                    private static final MethodDescription.InDefinedShape TO_THIS_INDEX;
                    private static final MethodDescription.InDefinedShape TO_THIS_TYPING;
                    
                    public Class<ToThis> getAnnotationType() {
                        return ToThis.class;
                    }
                    
                    public List<AssignReturned.Handler> make(final MethodDescription.InDefinedShape advice, final boolean exit, final AnnotationDescription.Loadable<? extends ToThis> annotation) {
                        return (List<AssignReturned.Handler>)Collections.singletonList(new ToThis.Handler(annotation.getValue(Factory.TO_THIS_INDEX).resolve((Class<? extends Integer>)Integer.class), annotation.getValue(Factory.TO_THIS_TYPING).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Assigner.Typing.class), exit));
                    }
                    
                    static {
                        final MethodList<MethodDescription.InDefinedShape> methods = TypeDescription.ForLoadedType.of(ToThis.class).getDeclaredMethods();
                        TO_THIS_INDEX = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("index")).getOnly();
                        TO_THIS_TYPING = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("typing")).getOnly();
                    }
                }
            }
        }
        
        @Documented
        @Retention(RetentionPolicy.RUNTIME)
        @java.lang.annotation.Target({ ElementType.METHOD })
        public @interface ToFields {
            ToField[] value();
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Handler implements AssignReturned.Handler
            {
                private final int index;
                private final String name;
                private final TypeDescription declaringType;
                private final Assigner.Typing typing;
                
                protected Handler(final int index, final String name, final TypeDescription declaringType, final Assigner.Typing typing) {
                    this.index = index;
                    this.name = name;
                    this.declaringType = declaringType;
                    this.typing = typing;
                }
                
                public int getIndex() {
                    return this.index;
                }
                
                @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
                public StackManipulation resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final ArgumentHandler argumentHandler, final TypeDescription.Generic type, StackManipulation value) {
                    final FieldLocator locator = this.declaringType.represents(Void.TYPE) ? new FieldLocator.ForClassHierarchy(instrumentedType) : new FieldLocator.ForExactType(this.declaringType);
                    final FieldLocator.Resolution resolution = this.name.equals("") ? FieldLocator.Resolution.Simple.ofBeanAccessor(locator, instrumentedMethod) : locator.locate(this.name);
                    if (!resolution.isResolved()) {
                        throw new IllegalStateException("Cannot resolve field " + this.name + " for " + instrumentedType);
                    }
                    if (!resolution.getField().isVisibleTo(instrumentedType)) {
                        throw new IllegalStateException(resolution.getField() + " is not visible to " + instrumentedType);
                    }
                    StackManipulation stackManipulation;
                    if (resolution.getField().isStatic()) {
                        stackManipulation = StackManipulation.Trivial.INSTANCE;
                    }
                    else {
                        if (instrumentedMethod.isStatic()) {
                            throw new IllegalStateException("Cannot access member field " + resolution.getField() + " from static " + instrumentedMethod);
                        }
                        if (!instrumentedType.isAssignableTo(resolution.getField().getDeclaringType().asErasure())) {
                            throw new IllegalStateException(instrumentedType + " does not define " + resolution.getField());
                        }
                        stackManipulation = MethodVariableAccess.loadThis();
                    }
                    final StackManipulation assignment = assigner.assign(type, resolution.getField().getType(), this.typing);
                    if (!assignment.isValid()) {
                        throw new IllegalStateException("Cannot assign " + type + " to " + resolution.getField());
                    }
                    return new StackManipulation.Compound(new StackManipulation[] { stackManipulation, value, assignment, FieldAccess.forField(resolution.getField()).write() });
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.index == ((Handler)o).index && this.typing.equals(((Handler)o).typing) && this.name.equals(((Handler)o).name) && this.declaringType.equals(((Handler)o).declaringType));
                }
                
                @Override
                public int hashCode() {
                    return (((this.getClass().hashCode() * 31 + this.index) * 31 + this.name.hashCode()) * 31 + this.declaringType.hashCode()) * 31 + this.typing.hashCode();
                }
                
                public enum Factory implements AssignReturned.Handler.Factory<ToFields>
                {
                    INSTANCE;
                    
                    private static final MethodDescription.InDefinedShape TO_FIELDS_VALUE;
                    private static final MethodDescription.InDefinedShape TO_FIELD_VALUE;
                    private static final MethodDescription.InDefinedShape TO_FIELD_INDEX;
                    private static final MethodDescription.InDefinedShape TO_FIELD_DECLARING_TYPE;
                    private static final MethodDescription.InDefinedShape TO_FIELD_TYPING;
                    
                    public Class<ToFields> getAnnotationType() {
                        return ToFields.class;
                    }
                    
                    public List<AssignReturned.Handler> make(final MethodDescription.InDefinedShape advice, final boolean exit, final AnnotationDescription.Loadable<? extends ToFields> annotation) {
                        final List<AssignReturned.Handler> handlers = new ArrayList<AssignReturned.Handler>();
                        for (final AnnotationDescription field : annotation.getValue(Factory.TO_FIELDS_VALUE).resolve((Class<? extends AnnotationDescription[]>)AnnotationDescription[].class)) {
                            handlers.add(new ToFields.Handler(field.getValue(Factory.TO_FIELD_INDEX).resolve((Class<? extends Integer>)Integer.class), field.getValue(Factory.TO_FIELD_VALUE).resolve((Class<? extends String>)String.class), field.getValue(Factory.TO_FIELD_DECLARING_TYPE).resolve((Class<? extends TypeDescription>)TypeDescription.class), field.getValue(Factory.TO_FIELD_TYPING).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Assigner.Typing.class)));
                        }
                        return handlers;
                    }
                    
                    static {
                        TO_FIELDS_VALUE = (MethodDescription.InDefinedShape)TypeDescription.ForLoadedType.of(ToFields.class).getDeclaredMethods().filter(ElementMatchers.named("value")).getOnly();
                        final MethodList<MethodDescription.InDefinedShape> methods = TypeDescription.ForLoadedType.of(ToField.class).getDeclaredMethods();
                        TO_FIELD_VALUE = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("value")).getOnly();
                        TO_FIELD_INDEX = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("index")).getOnly();
                        TO_FIELD_DECLARING_TYPE = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("declaringType")).getOnly();
                        TO_FIELD_TYPING = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("typing")).getOnly();
                    }
                }
            }
            
            @java.lang.annotation.Target({})
            @RepeatedAnnotationPlugin.Enhance(ToFields.class)
            @Repeatable(ToFields.class)
            public @interface ToField {
                String value() default "";
                
                Class<?> declaringType() default void.class;
                
                int index() default -1;
                
                Assigner.Typing typing() default Assigner.Typing.STATIC;
            }
        }
        
        @Documented
        @Retention(RetentionPolicy.RUNTIME)
        @java.lang.annotation.Target({ ElementType.METHOD })
        public @interface ToReturned {
            int index() default -1;
            
            Assigner.Typing typing() default Assigner.Typing.STATIC;
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Handler implements AssignReturned.Handler
            {
                private final int index;
                private final Assigner.Typing typing;
                
                protected Handler(final int index, final Assigner.Typing typing) {
                    this.index = index;
                    this.typing = typing;
                }
                
                public int getIndex() {
                    return this.index;
                }
                
                public StackManipulation resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final ArgumentHandler argumentHandler, final TypeDescription.Generic type, final StackManipulation value) {
                    if (instrumentedMethod.getReturnType().represents(Void.TYPE)) {
                        return StackManipulation.Trivial.INSTANCE;
                    }
                    final StackManipulation assignment = assigner.assign(type, instrumentedMethod.getReturnType(), this.typing);
                    if (!assignment.isValid()) {
                        throw new IllegalStateException("Cannot assign " + type + " to " + instrumentedMethod.getReturnType());
                    }
                    return new StackManipulation.Compound(new StackManipulation[] { value, assignment, MethodVariableAccess.of(instrumentedMethod.getReturnType()).storeAt(argumentHandler.returned()) });
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.index == ((Handler)o).index && this.typing.equals(((Handler)o).typing));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.index) * 31 + this.typing.hashCode();
                }
                
                public enum Factory implements AssignReturned.Handler.Factory<ToReturned>
                {
                    INSTANCE;
                    
                    private static final MethodDescription.InDefinedShape TO_RETURNED_INDEX;
                    private static final MethodDescription.InDefinedShape TO_RETURNED_TYPING;
                    
                    public Class<ToReturned> getAnnotationType() {
                        return ToReturned.class;
                    }
                    
                    public List<AssignReturned.Handler> make(final MethodDescription.InDefinedShape advice, final boolean exit, final AnnotationDescription.Loadable<? extends ToReturned> annotation) {
                        if (!exit) {
                            throw new IllegalStateException("Cannot write returned value from enter advice " + advice);
                        }
                        return (List<AssignReturned.Handler>)Collections.singletonList(new ToReturned.Handler(annotation.getValue(Factory.TO_RETURNED_INDEX).resolve((Class<? extends Integer>)Integer.class), annotation.getValue(Factory.TO_RETURNED_TYPING).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Assigner.Typing.class)));
                    }
                    
                    static {
                        final MethodList<MethodDescription.InDefinedShape> methods = TypeDescription.ForLoadedType.of(ToReturned.class).getDeclaredMethods();
                        TO_RETURNED_INDEX = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("index")).getOnly();
                        TO_RETURNED_TYPING = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("typing")).getOnly();
                    }
                }
            }
        }
        
        @Documented
        @Retention(RetentionPolicy.RUNTIME)
        @java.lang.annotation.Target({ ElementType.METHOD })
        public @interface ToThrown {
            int index() default -1;
            
            Assigner.Typing typing() default Assigner.Typing.STATIC;
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Handler implements AssignReturned.Handler
            {
                private final int index;
                private final Assigner.Typing typing;
                
                protected Handler(final int index, final Assigner.Typing typing) {
                    this.index = index;
                    this.typing = typing;
                }
                
                public int getIndex() {
                    return this.index;
                }
                
                public StackManipulation resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final ArgumentHandler argumentHandler, final TypeDescription.Generic type, final StackManipulation value) {
                    final StackManipulation assignment = assigner.assign(type, TypeDefinition.Sort.describe(Throwable.class), this.typing);
                    if (!assignment.isValid()) {
                        throw new IllegalStateException("Cannot assign " + type + " to " + Throwable.class.getName());
                    }
                    return new StackManipulation.Compound(new StackManipulation[] { value, assignment, MethodVariableAccess.REFERENCE.storeAt(argumentHandler.thrown()) });
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.index == ((Handler)o).index && this.typing.equals(((Handler)o).typing));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.index) * 31 + this.typing.hashCode();
                }
                
                public enum Factory implements AssignReturned.Handler.Factory<ToThrown>
                {
                    INSTANCE;
                    
                    private static final MethodDescription.InDefinedShape TO_THROWN_INDEX;
                    private static final MethodDescription.InDefinedShape TO_THROWN_TYPING;
                    
                    public Class<ToThrown> getAnnotationType() {
                        return ToThrown.class;
                    }
                    
                    @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming annotation for exit advice.")
                    public List<AssignReturned.Handler> make(final MethodDescription.InDefinedShape advice, final boolean exit, final AnnotationDescription.Loadable<? extends ToThrown> annotation) {
                        if (!exit) {
                            throw new IllegalStateException("Cannot assign thrown value from enter advice " + advice);
                        }
                        if (advice.getDeclaredAnnotations().ofType(OnMethodExit.class).getValue(Advice.ON_THROWABLE).resolve((Class<? extends TypeDescription>)TypeDescription.class).represents(NoExceptionHandler.class)) {
                            throw new IllegalStateException("Cannot assign thrown value for non-catching exit advice " + advice);
                        }
                        return (List<AssignReturned.Handler>)Collections.singletonList(new ToThrown.Handler(annotation.getValue(Factory.TO_THROWN_INDEX).resolve((Class<? extends Integer>)Integer.class), annotation.getValue(Factory.TO_THROWN_TYPING).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Assigner.Typing.class)));
                    }
                    
                    static {
                        final MethodList<MethodDescription.InDefinedShape> methods = TypeDescription.ForLoadedType.of(ToThrown.class).getDeclaredMethods();
                        TO_THROWN_INDEX = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("index")).getOnly();
                        TO_THROWN_TYPING = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("typing")).getOnly();
                    }
                }
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class WithCustomMapping
    {
        private final PostProcessor.Factory postProcessorFactory;
        private final Delegator.Factory delegatorFactory;
        private final AsmClassReader.Factory classReaderFactory;
        private final Map<Class<? extends Annotation>, OffsetMapping.Factory<?>> offsetMappings;
        
        protected WithCustomMapping() {
            this(PostProcessor.NoOp.INSTANCE, Collections.emptyMap(), Delegator.ForRegularInvocation.Factory.INSTANCE, AsmClassReader.Factory.Default.INSTANCE);
        }
        
        protected WithCustomMapping(final PostProcessor.Factory postProcessorFactory, final Map<Class<? extends Annotation>, OffsetMapping.Factory<?>> offsetMappings, final Delegator.Factory delegatorFactory, final AsmClassReader.Factory classReaderFactory) {
            this.postProcessorFactory = postProcessorFactory;
            this.offsetMappings = offsetMappings;
            this.delegatorFactory = delegatorFactory;
            this.classReaderFactory = classReaderFactory;
        }
        
        public <T extends Annotation> WithCustomMapping bind(final Class<T> type, @MaybeNull final Object value) {
            return this.bind(OffsetMapping.ForStackManipulation.Factory.of(type, value));
        }
        
        public <T extends Annotation> WithCustomMapping bind(final Class<T> type, final Field field) {
            return this.bind(type, new FieldDescription.ForLoadedField(field));
        }
        
        public <T extends Annotation> WithCustomMapping bind(final Class<T> type, final FieldDescription fieldDescription) {
            return this.bind(new OffsetMapping.ForField.Resolved.Factory<Object>(type, fieldDescription));
        }
        
        public <T extends Annotation> WithCustomMapping bind(final Class<T> type, final Method method, final int index) {
            if (index < 0) {
                throw new IllegalArgumentException("A parameter cannot be negative: " + index);
            }
            if (method.getParameterTypes().length <= index) {
                throw new IllegalArgumentException(method + " does not declare a parameter with index " + index);
            }
            return this.bind(type, new MethodDescription.ForLoadedMethod(method).getParameters().get(index));
        }
        
        public <T extends Annotation> WithCustomMapping bind(final Class<T> type, final Constructor<?> constructor, final int index) {
            if (index < 0) {
                throw new IllegalArgumentException("A parameter cannot be negative: " + index);
            }
            if (constructor.getParameterTypes().length <= index) {
                throw new IllegalArgumentException(constructor + " does not declare a parameter with index " + index);
            }
            return this.bind(type, new MethodDescription.ForLoadedConstructor(constructor).getParameters().get(index));
        }
        
        public <T extends Annotation> WithCustomMapping bind(final Class<T> type, final ParameterDescription parameterDescription) {
            return this.bind(new OffsetMapping.ForArgument.Resolved.Factory<Object>(type, parameterDescription));
        }
        
        public <T extends Annotation> WithCustomMapping bind(final Class<T> type, final Class<?> value) {
            return this.bind(type, TypeDescription.ForLoadedType.of(value));
        }
        
        public <T extends Annotation> WithCustomMapping bind(final Class<T> type, final TypeDescription value) {
            return this.bind(new OffsetMapping.ForStackManipulation.Factory<Object>(type, value));
        }
        
        public <T extends Annotation> WithCustomMapping bind(final Class<T> type, final Enum<?> value) {
            return this.bind(type, new EnumerationDescription.ForLoadedEnumeration(value));
        }
        
        public <T extends Annotation> WithCustomMapping bind(final Class<T> type, final EnumerationDescription value) {
            return this.bind(new OffsetMapping.ForStackManipulation.Factory<Object>(type, value));
        }
        
        public <T extends Annotation> WithCustomMapping bindSerialized(final Class<T> type, final Serializable value) {
            return this.bindSerialized(type, value, (Class<? super Serializable>)value.getClass());
        }
        
        public <T extends Annotation, S extends Serializable> WithCustomMapping bindSerialized(final Class<T> type, final S value, final Class<? super S> targetType) {
            return this.bind(OffsetMapping.ForSerializedValue.Factory.of(type, value, targetType));
        }
        
        public <T extends Annotation> WithCustomMapping bindProperty(final Class<T> type, final String property) {
            return this.bind(OffsetMapping.ForStackManipulation.OfAnnotationProperty.of(type, property));
        }
        
        public <T extends Annotation> WithCustomMapping bind(final Class<T> type, final JavaConstant constant) {
            return this.bind(type, (ConstantValue)constant);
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
            return new WithCustomMapping(this.postProcessorFactory, offsetMappings, this.delegatorFactory, this.classReaderFactory);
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
        
        public WithCustomMapping bootstrap(final Method method, final BootstrapArgumentResolver.Factory resolver) {
            return this.bootstrap(new MethodDescription.ForLoadedMethod(method), resolver);
        }
        
        public WithCustomMapping bootstrap(final MethodDescription.InDefinedShape bootstrap) {
            return this.bootstrap(bootstrap, BootstrapArgumentResolver.ForDefaultValues.Factory.INSTANCE);
        }
        
        public WithCustomMapping bootstrap(final MethodDescription.InDefinedShape bootstrap, final BootstrapArgumentResolver.Factory resolverFactory) {
            return new WithCustomMapping(this.postProcessorFactory, this.offsetMappings, Delegator.ForDynamicInvocation.of(bootstrap, resolverFactory), this.classReaderFactory);
        }
        
        public WithCustomMapping with(final PostProcessor.Factory postProcessorFactory) {
            return new WithCustomMapping(new PostProcessor.Factory.Compound(new PostProcessor.Factory[] { this.postProcessorFactory, postProcessorFactory }), this.offsetMappings, this.delegatorFactory, this.classReaderFactory);
        }
        
        public WithCustomMapping with(final AsmClassReader.Factory classReaderFactory) {
            return new WithCustomMapping(this.postProcessorFactory, this.offsetMappings, this.delegatorFactory, classReaderFactory);
        }
        
        public Advice to(final Class<?> advice) {
            return this.to(advice, ClassFileLocator.ForClassLoader.of(advice.getClassLoader()));
        }
        
        public Advice to(final Class<?> advice, final ClassFileLocator classFileLocator) {
            return this.to(TypeDescription.ForLoadedType.of(advice), classFileLocator);
        }
        
        public Advice to(final TypeDescription advice, final ClassFileLocator classFileLocator) {
            return Advice.to(advice, this.postProcessorFactory, classFileLocator, new ArrayList<OffsetMapping.Factory<?>>(this.offsetMappings.values()), this.delegatorFactory, this.classReaderFactory);
        }
        
        public Advice to(final Class<?> enterAdvice, final Class<?> exitAdvice) {
            final ClassLoader enterLoader = enterAdvice.getClassLoader();
            final ClassLoader exitLoader = exitAdvice.getClassLoader();
            return this.to(enterAdvice, exitAdvice, (enterLoader == exitLoader) ? ClassFileLocator.ForClassLoader.of(enterLoader) : new ClassFileLocator.Compound(new ClassFileLocator[] { ClassFileLocator.ForClassLoader.of(enterLoader), ClassFileLocator.ForClassLoader.of(exitLoader) }));
        }
        
        public Advice to(final Class<?> enterAdvice, final Class<?> exitAdvice, final ClassFileLocator classFileLocator) {
            return this.to(TypeDescription.ForLoadedType.of(enterAdvice), TypeDescription.ForLoadedType.of(exitAdvice), classFileLocator);
        }
        
        public Advice to(final TypeDescription enterAdvice, final TypeDescription exitAdvice) {
            return this.to(enterAdvice, exitAdvice, ClassFileLocator.NoOp.INSTANCE);
        }
        
        public Advice to(final TypeDescription enterAdvice, final TypeDescription exitAdvice, final ClassFileLocator classFileLocator) {
            return Advice.to(enterAdvice, exitAdvice, this.postProcessorFactory, classFileLocator, new ArrayList<OffsetMapping.Factory<?>>(this.offsetMappings.values()), this.delegatorFactory, this.classReaderFactory);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.postProcessorFactory.equals(((WithCustomMapping)o).postProcessorFactory) && this.delegatorFactory.equals(((WithCustomMapping)o).delegatorFactory) && this.classReaderFactory.equals(((WithCustomMapping)o).classReaderFactory) && this.offsetMappings.equals(((WithCustomMapping)o).offsetMappings));
        }
        
        @Override
        public int hashCode() {
            return (((this.getClass().hashCode() * 31 + this.postProcessorFactory.hashCode()) * 31 + this.delegatorFactory.hashCode()) * 31 + this.classReaderFactory.hashCode()) * 31 + this.offsetMappings.hashCode();
        }
    }
    
    private static class NoExceptionHandler extends Throwable
    {
        private static final long serialVersionUID = 1L;
        private static final TypeDescription DESCRIPTION;
        
        private NoExceptionHandler() {
            throw new UnsupportedOperationException("This class only serves as a marker type and should not be instantiated");
        }
        
        static {
            DESCRIPTION = TypeDescription.ForLoadedType.of(NoExceptionHandler.class);
        }
    }
    
    public static final class OnDefaultValue
    {
        private OnDefaultValue() {
            throw new UnsupportedOperationException("This class only serves as a marker type and should not be instantiated");
        }
    }
    
    public static final class OnNonDefaultValue
    {
        private OnNonDefaultValue() {
            throw new UnsupportedOperationException("This class only serves as a marker type and should not be instantiated");
        }
    }
    
    public interface OffsetMapping
    {
        Target resolve(final TypeDescription p0, final MethodDescription p1, final Assigner p2, final ArgumentHandler p3, final Sort p4);
        
        public enum Sort
        {
            ENTER {
                @Override
                public boolean isPremature(final MethodDescription methodDescription) {
                    return methodDescription.isConstructor();
                }
            }, 
            EXIT {
                @Override
                public boolean isPremature(final MethodDescription methodDescription) {
                    return false;
                }
            };
            
            public abstract boolean isPremature(final MethodDescription p0);
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public abstract static class ForArgument implements OffsetMapping
        {
            protected final TypeDescription.Generic target;
            protected final boolean readOnly;
            private final Assigner.Typing typing;
            
            protected ForArgument(final TypeDescription.Generic target, final boolean readOnly, final Assigner.Typing typing) {
                this.target = target;
                this.readOnly = readOnly;
                this.typing = typing;
            }
            
            public Target resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final ArgumentHandler argumentHandler, final Sort sort) {
                final ParameterDescription parameterDescription = this.resolve(instrumentedMethod);
                final StackManipulation readAssignment = assigner.assign(parameterDescription.getType(), this.target, this.typing);
                if (!readAssignment.isValid()) {
                    throw new IllegalStateException("Cannot assign " + parameterDescription + " to " + this.target);
                }
                if (this.readOnly) {
                    return new Target.ForVariable.ReadOnly(parameterDescription.getType(), argumentHandler.argument(parameterDescription.getOffset()), readAssignment);
                }
                final StackManipulation writeAssignment = assigner.assign(this.target, parameterDescription.getType(), this.typing);
                if (!writeAssignment.isValid()) {
                    throw new IllegalStateException("Cannot assign " + parameterDescription + " to " + this.target);
                }
                return new Target.ForVariable.ReadWrite(parameterDescription.getType(), argumentHandler.argument(parameterDescription.getOffset()), readAssignment, writeAssignment);
            }
            
            protected abstract ParameterDescription resolve(final MethodDescription p0);
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.readOnly == ((ForArgument)o).readOnly && this.typing.equals(((ForArgument)o).typing) && this.target.equals(((ForArgument)o).target));
            }
            
            @Override
            public int hashCode() {
                return ((this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + (this.readOnly ? 1 : 0)) * 31 + this.typing.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Unresolved extends ForArgument
            {
                private final int index;
                private final boolean optional;
                
                protected Unresolved(final TypeDescription.Generic target, final AnnotationDescription.Loadable<Argument> annotation) {
                    this(target, annotation.getValue(Factory.ARGUMENT_READ_ONLY).resolve((Class<? extends Boolean>)Boolean.class), annotation.getValue(Factory.ARGUMENT_TYPING).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Assigner.Typing.class), annotation.getValue(Factory.ARGUMENT_VALUE).resolve((Class<? extends Integer>)Integer.class), annotation.getValue(Factory.ARGUMENT_OPTIONAL).resolve((Class<? extends Boolean>)Boolean.class));
                }
                
                protected Unresolved(final ParameterDescription parameterDescription) {
                    this(parameterDescription.getType(), true, Assigner.Typing.STATIC, parameterDescription.getIndex());
                }
                
                public Unresolved(final TypeDescription.Generic target, final boolean readOnly, final Assigner.Typing typing, final int index) {
                    this(target, readOnly, typing, index, false);
                }
                
                public Unresolved(final TypeDescription.Generic target, final boolean readOnly, final Assigner.Typing typing, final int index, final boolean optional) {
                    super(target, readOnly, typing);
                    this.index = index;
                    this.optional = optional;
                }
                
                @Override
                protected ParameterDescription resolve(final MethodDescription instrumentedMethod) {
                    final ParameterList<?> parameters = instrumentedMethod.getParameters();
                    if (parameters.size() <= this.index) {
                        throw new IllegalStateException(instrumentedMethod + " does not define an index " + this.index);
                    }
                    return parameters.get(this.index);
                }
                
                @Override
                public Target resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final ArgumentHandler argumentHandler, final Sort sort) {
                    if (this.optional && instrumentedMethod.getParameters().size() <= this.index) {
                        return this.readOnly ? new Target.ForDefaultValue.ReadOnly(this.target) : new Target.ForDefaultValue.ReadWrite(this.target);
                    }
                    return super.resolve(instrumentedType, instrumentedMethod, assigner, argumentHandler, sort);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.index == ((Unresolved)o).index && this.optional == ((Unresolved)o).optional));
                }
                
                @Override
                public int hashCode() {
                    return (super.hashCode() * 31 + this.index) * 31 + (this.optional ? 1 : 0);
                }
                
                protected enum Factory implements OffsetMapping.Factory<Argument>
                {
                    INSTANCE;
                    
                    private static final MethodDescription.InDefinedShape ARGUMENT_VALUE;
                    private static final MethodDescription.InDefinedShape ARGUMENT_READ_ONLY;
                    private static final MethodDescription.InDefinedShape ARGUMENT_TYPING;
                    private static final MethodDescription.InDefinedShape ARGUMENT_OPTIONAL;
                    
                    public Class<Argument> getAnnotationType() {
                        return Argument.class;
                    }
                    
                    public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<Argument> annotation, final AdviceType adviceType) {
                        if (adviceType.isDelegation() && !annotation.getValue(Factory.ARGUMENT_READ_ONLY).resolve((Class<? extends Boolean>)Boolean.class)) {
                            throw new IllegalStateException("Cannot define writable field access for " + target + " when using delegation");
                        }
                        return new Unresolved(target.getType(), annotation);
                    }
                    
                    static {
                        final MethodList<MethodDescription.InDefinedShape> methods = TypeDescription.ForLoadedType.of(Argument.class).getDeclaredMethods();
                        ARGUMENT_VALUE = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("value")).getOnly();
                        ARGUMENT_READ_ONLY = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("readOnly")).getOnly();
                        ARGUMENT_TYPING = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("typing")).getOnly();
                        ARGUMENT_OPTIONAL = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("optional")).getOnly();
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Resolved extends ForArgument
            {
                private final ParameterDescription parameterDescription;
                
                public Resolved(final TypeDescription.Generic target, final boolean readOnly, final Assigner.Typing typing, final ParameterDescription parameterDescription) {
                    super(target, readOnly, typing);
                    this.parameterDescription = parameterDescription;
                }
                
                @Override
                protected ParameterDescription resolve(final MethodDescription instrumentedMethod) {
                    if (!this.parameterDescription.getDeclaringMethod().equals(instrumentedMethod)) {
                        throw new IllegalStateException(this.parameterDescription + " is not a parameter of " + instrumentedMethod);
                    }
                    return this.parameterDescription;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.parameterDescription.equals(((Resolved)o).parameterDescription)));
                }
                
                @Override
                public int hashCode() {
                    return super.hashCode() * 31 + this.parameterDescription.hashCode();
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class Factory<T extends Annotation> implements OffsetMapping.Factory<T>
                {
                    private final Class<T> annotationType;
                    private final ParameterDescription parameterDescription;
                    private final boolean readOnly;
                    private final Assigner.Typing typing;
                    
                    public Factory(final Class<T> annotationType, final ParameterDescription parameterDescription) {
                        this(annotationType, parameterDescription, true, Assigner.Typing.STATIC);
                    }
                    
                    public Factory(final Class<T> annotationType, final ParameterDescription parameterDescription, final boolean readOnly, final Assigner.Typing typing) {
                        this.annotationType = annotationType;
                        this.parameterDescription = parameterDescription;
                        this.readOnly = readOnly;
                        this.typing = typing;
                    }
                    
                    public Class<T> getAnnotationType() {
                        return this.annotationType;
                    }
                    
                    public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<T> annotation, final AdviceType adviceType) {
                        return new Resolved(target.getType(), this.readOnly, this.typing, this.parameterDescription);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.readOnly == ((Factory)o).readOnly && this.typing.equals(((Factory)o).typing) && this.annotationType.equals(((Factory)o).annotationType) && this.parameterDescription.equals(((Factory)o).parameterDescription));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (((this.getClass().hashCode() * 31 + this.annotationType.hashCode()) * 31 + this.parameterDescription.hashCode()) * 31 + (this.readOnly ? 1 : 0)) * 31 + this.typing.hashCode();
                    }
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForThisReference implements OffsetMapping
        {
            private final TypeDescription.Generic target;
            private final boolean readOnly;
            private final Assigner.Typing typing;
            private final boolean optional;
            
            protected ForThisReference(final TypeDescription.Generic target, final AnnotationDescription.Loadable<This> annotation) {
                this(target, annotation.getValue(Factory.THIS_READ_ONLY).resolve((Class<? extends Boolean>)Boolean.class), annotation.getValue(Factory.THIS_TYPING).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Assigner.Typing.class), annotation.getValue(Factory.THIS_OPTIONAL).resolve((Class<? extends Boolean>)Boolean.class));
            }
            
            public ForThisReference(final TypeDescription.Generic target, final boolean readOnly, final Assigner.Typing typing, final boolean optional) {
                this.target = target;
                this.readOnly = readOnly;
                this.typing = typing;
                this.optional = optional;
            }
            
            public Target resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final ArgumentHandler argumentHandler, final Sort sort) {
                if (instrumentedMethod.isStatic() || sort.isPremature(instrumentedMethod)) {
                    if (this.optional) {
                        return this.readOnly ? new Target.ForDefaultValue.ReadOnly(instrumentedType) : new Target.ForDefaultValue.ReadWrite(instrumentedType);
                    }
                    throw new IllegalStateException("Cannot map this reference for static method or constructor start: " + instrumentedMethod);
                }
                else {
                    final StackManipulation readAssignment = assigner.assign(instrumentedType.asGenericType(), this.target, this.typing);
                    if (!readAssignment.isValid()) {
                        throw new IllegalStateException("Cannot assign " + instrumentedType + " to " + this.target);
                    }
                    if (this.readOnly) {
                        return new Target.ForVariable.ReadOnly(instrumentedType.asGenericType(), argumentHandler.argument(0), readAssignment);
                    }
                    final StackManipulation writeAssignment = assigner.assign(this.target, instrumentedType.asGenericType(), this.typing);
                    if (!writeAssignment.isValid()) {
                        throw new IllegalStateException("Cannot assign " + this.target + " to " + instrumentedType);
                    }
                    return new Target.ForVariable.ReadWrite(instrumentedType.asGenericType(), argumentHandler.argument(0), readAssignment, writeAssignment);
                }
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.readOnly == ((ForThisReference)o).readOnly && this.optional == ((ForThisReference)o).optional && this.typing.equals(((ForThisReference)o).typing) && this.target.equals(((ForThisReference)o).target));
            }
            
            @Override
            public int hashCode() {
                return (((this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + (this.readOnly ? 1 : 0)) * 31 + this.typing.hashCode()) * 31 + (this.optional ? 1 : 0);
            }
            
            protected enum Factory implements OffsetMapping.Factory<This>
            {
                INSTANCE;
                
                private static final MethodDescription.InDefinedShape THIS_READ_ONLY;
                private static final MethodDescription.InDefinedShape THIS_TYPING;
                private static final MethodDescription.InDefinedShape THIS_OPTIONAL;
                
                public Class<This> getAnnotationType() {
                    return This.class;
                }
                
                public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<This> annotation, final AdviceType adviceType) {
                    if (adviceType.isDelegation() && !annotation.getValue(Factory.THIS_READ_ONLY).resolve((Class<? extends Boolean>)Boolean.class)) {
                        throw new IllegalStateException("Cannot write to this reference for " + target + " in read-only context");
                    }
                    return new ForThisReference(target.getType(), annotation);
                }
                
                static {
                    final MethodList<MethodDescription.InDefinedShape> methods = TypeDescription.ForLoadedType.of(This.class).getDeclaredMethods();
                    THIS_READ_ONLY = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("readOnly")).getOnly();
                    THIS_TYPING = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("typing")).getOnly();
                    THIS_OPTIONAL = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("optional")).getOnly();
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForAllArguments implements OffsetMapping
        {
            private final TypeDescription.Generic target;
            private final boolean readOnly;
            private final Assigner.Typing typing;
            private final boolean includeSelf;
            private final boolean nullIfEmpty;
            
            protected ForAllArguments(final TypeDescription.Generic target, final AnnotationDescription.Loadable<AllArguments> annotation) {
                this(target, annotation.getValue(Factory.ALL_ARGUMENTS_READ_ONLY).resolve((Class<? extends Boolean>)Boolean.class), annotation.getValue(Factory.ALL_ARGUMENTS_TYPING).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Assigner.Typing.class), annotation.getValue(Factory.ALL_ARGUMENTS_INCLUDE_SELF).resolve((Class<? extends Boolean>)Boolean.class), annotation.getValue(Factory.ALL_ARGUMENTS_NULL_IF_EMPTY).resolve((Class<? extends Boolean>)Boolean.class));
            }
            
            public ForAllArguments(final TypeDescription.Generic target, final boolean readOnly, final Assigner.Typing typing, final boolean includeSelf, final boolean nullIfEmpty) {
                this.target = target;
                this.readOnly = readOnly;
                this.typing = typing;
                this.includeSelf = includeSelf;
                this.nullIfEmpty = nullIfEmpty;
            }
            
            public Target resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final ArgumentHandler argumentHandler, final Sort sort) {
                if (this.nullIfEmpty && instrumentedMethod.getParameters().isEmpty() && (!this.includeSelf || instrumentedMethod.isStatic())) {
                    return this.readOnly ? new Target.ForStackManipulation(NullConstant.INSTANCE) : new Target.ForStackManipulation.Writable(NullConstant.INSTANCE, Removal.SINGLE);
                }
                final List<StackManipulation> reads = new ArrayList<StackManipulation>(((this.includeSelf && !instrumentedMethod.isStatic()) ? 1 : 0) + instrumentedMethod.getParameters().size());
                if (this.includeSelf && !instrumentedMethod.isStatic()) {
                    if (sort.isPremature(instrumentedMethod) && instrumentedMethod.isConstructor()) {
                        throw new IllegalStateException("Cannot include self in all arguments array from " + instrumentedMethod);
                    }
                    final StackManipulation assignment = assigner.assign(instrumentedMethod.getDeclaringType().asGenericType(), this.target, this.typing);
                    if (!assignment.isValid()) {
                        throw new IllegalStateException("Cannot assign " + instrumentedMethod.getDeclaringType() + " to " + this.target);
                    }
                    reads.add(new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.REFERENCE.loadFrom(argumentHandler.argument(0)), assignment }));
                }
                for (final ParameterDescription parameterDescription : instrumentedMethod.getParameters()) {
                    final StackManipulation assignment2 = assigner.assign(parameterDescription.getType(), this.target, this.typing);
                    if (!assignment2.isValid()) {
                        throw new IllegalStateException("Cannot assign " + parameterDescription + " to " + this.target);
                    }
                    reads.add(new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.of(parameterDescription.getType()).loadFrom(argumentHandler.argument(parameterDescription.getOffset())), assignment2 }));
                }
                if (this.readOnly) {
                    return new Target.ForArray.ReadOnly(this.target, reads);
                }
                final List<StackManipulation> writes = new ArrayList<StackManipulation>(2 * (((this.includeSelf && !instrumentedMethod.isStatic()) ? 1 : 0) + instrumentedMethod.getParameters().size()));
                if (this.includeSelf && !instrumentedMethod.isStatic()) {
                    final StackManipulation assignment3 = assigner.assign(this.target, instrumentedMethod.getDeclaringType().asGenericType(), this.typing);
                    if (!assignment3.isValid()) {
                        throw new IllegalStateException("Cannot assign " + this.target + " to " + instrumentedMethod.getDeclaringType());
                    }
                    writes.add(new StackManipulation.Compound(new StackManipulation[] { assignment3, MethodVariableAccess.REFERENCE.storeAt(argumentHandler.argument(0)) }));
                }
                for (final ParameterDescription parameterDescription2 : instrumentedMethod.getParameters()) {
                    final StackManipulation assignment4 = assigner.assign(this.target, parameterDescription2.getType(), this.typing);
                    if (!assignment4.isValid()) {
                        throw new IllegalStateException("Cannot assign " + this.target + " to " + parameterDescription2);
                    }
                    writes.add(new StackManipulation.Compound(new StackManipulation[] { assignment4, MethodVariableAccess.of(parameterDescription2.getType()).storeAt(argumentHandler.argument(parameterDescription2.getOffset())) }));
                }
                return new Target.ForArray.ReadWrite(this.target, reads, writes);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.readOnly == ((ForAllArguments)o).readOnly && this.includeSelf == ((ForAllArguments)o).includeSelf && this.nullIfEmpty == ((ForAllArguments)o).nullIfEmpty && this.typing.equals(((ForAllArguments)o).typing) && this.target.equals(((ForAllArguments)o).target));
            }
            
            @Override
            public int hashCode() {
                return ((((this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + (this.readOnly ? 1 : 0)) * 31 + this.typing.hashCode()) * 31 + (this.includeSelf ? 1 : 0)) * 31 + (this.nullIfEmpty ? 1 : 0);
            }
            
            protected enum Factory implements OffsetMapping.Factory<AllArguments>
            {
                INSTANCE;
                
                private static final MethodDescription.InDefinedShape ALL_ARGUMENTS_READ_ONLY;
                private static final MethodDescription.InDefinedShape ALL_ARGUMENTS_TYPING;
                private static final MethodDescription.InDefinedShape ALL_ARGUMENTS_INCLUDE_SELF;
                private static final MethodDescription.InDefinedShape ALL_ARGUMENTS_NULL_IF_EMPTY;
                
                public Class<AllArguments> getAnnotationType() {
                    return AllArguments.class;
                }
                
                @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
                public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<AllArguments> annotation, final AdviceType adviceType) {
                    if (!target.getType().represents(Object.class) && !target.getType().isArray()) {
                        throw new IllegalStateException("Cannot use AllArguments annotation on a non-array type");
                    }
                    if (adviceType.isDelegation() && !annotation.getValue(Factory.ALL_ARGUMENTS_READ_ONLY).resolve((Class<? extends Boolean>)Boolean.class)) {
                        throw new IllegalStateException("Cannot define writable field access for " + target);
                    }
                    return new ForAllArguments(target.getType().represents(Object.class) ? TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class) : target.getType().getComponentType(), annotation);
                }
                
                static {
                    final MethodList<MethodDescription.InDefinedShape> methods = TypeDescription.ForLoadedType.of(AllArguments.class).getDeclaredMethods();
                    ALL_ARGUMENTS_READ_ONLY = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("readOnly")).getOnly();
                    ALL_ARGUMENTS_TYPING = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("typing")).getOnly();
                    ALL_ARGUMENTS_INCLUDE_SELF = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("includeSelf")).getOnly();
                    ALL_ARGUMENTS_NULL_IF_EMPTY = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("nullIfEmpty")).getOnly();
                }
            }
        }
        
        public enum ForInstrumentedType implements OffsetMapping
        {
            INSTANCE;
            
            public Target resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final ArgumentHandler argumentHandler, final Sort sort) {
                return Target.ForStackManipulation.of(instrumentedType);
            }
        }
        
        public enum ForInstrumentedMethod implements OffsetMapping
        {
            METHOD {
                @Override
                protected boolean isRepresentable(final MethodDescription instrumentedMethod) {
                    return instrumentedMethod.isMethod();
                }
                
                @Override
                protected Target resolve(final MethodDescription.InDefinedShape methodDescription) {
                    return Target.ForStackManipulation.of(methodDescription);
                }
            }, 
            CONSTRUCTOR {
                @Override
                protected boolean isRepresentable(final MethodDescription instrumentedMethod) {
                    return instrumentedMethod.isConstructor();
                }
                
                @Override
                protected Target resolve(final MethodDescription.InDefinedShape methodDescription) {
                    return Target.ForStackManipulation.of(methodDescription);
                }
            }, 
            EXECUTABLE {
                @Override
                protected boolean isRepresentable(final MethodDescription instrumentedMethod) {
                    return true;
                }
                
                @Override
                protected Target resolve(final MethodDescription.InDefinedShape methodDescription) {
                    return Target.ForStackManipulation.of(methodDescription);
                }
            }, 
            METHOD_HANDLE {
                @Override
                protected boolean isRepresentable(final MethodDescription instrumentedMethod) {
                    return true;
                }
                
                @Override
                protected Target resolve(final MethodDescription.InDefinedShape methodDescription) {
                    return new Target.ForStackManipulation(JavaConstant.MethodHandle.of(methodDescription).toStackManipulation());
                }
            }, 
            METHOD_TYPE {
                @Override
                protected boolean isRepresentable(final MethodDescription instrumentedMethod) {
                    return true;
                }
                
                @Override
                protected Target resolve(final MethodDescription.InDefinedShape methodDescription) {
                    return new Target.ForStackManipulation(JavaConstant.MethodType.of(methodDescription).toStackManipulation());
                }
            };
            
            public Target resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final ArgumentHandler argumentHandler, final Sort sort) {
                if (!this.isRepresentable(instrumentedMethod)) {
                    throw new IllegalStateException("Cannot represent " + instrumentedMethod + " as the specified constant");
                }
                return this.resolve(((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)instrumentedMethod).asDefined());
            }
            
            protected abstract boolean isRepresentable(final MethodDescription p0);
            
            protected abstract Target resolve(final MethodDescription.InDefinedShape p0);
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public abstract static class ForField implements OffsetMapping
        {
            private static final MethodDescription.InDefinedShape FIELD_VALUE;
            private static final MethodDescription.InDefinedShape FIELD_DECLARING_TYPE;
            private static final MethodDescription.InDefinedShape FIELD_READ_ONLY;
            private static final MethodDescription.InDefinedShape FIELD_TYPING;
            private final TypeDescription.Generic target;
            private final boolean readOnly;
            private final Assigner.Typing typing;
            
            protected ForField(final TypeDescription.Generic target, final boolean readOnly, final Assigner.Typing typing) {
                this.target = target;
                this.readOnly = readOnly;
                this.typing = typing;
            }
            
            public Target resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final ArgumentHandler argumentHandler, final Sort sort) {
                final FieldDescription fieldDescription = this.resolve(instrumentedType, instrumentedMethod);
                if (!fieldDescription.isStatic() && instrumentedMethod.isStatic()) {
                    throw new IllegalStateException("Cannot access non-static field " + fieldDescription + " from static method " + instrumentedMethod);
                }
                if (sort.isPremature(instrumentedMethod) && !fieldDescription.isStatic()) {
                    if (this.readOnly) {
                        throw new IllegalStateException("Cannot read " + fieldDescription + " before super constructor call");
                    }
                    final StackManipulation writeAssignment = assigner.assign(this.target, fieldDescription.getType(), this.typing);
                    if (!writeAssignment.isValid()) {
                        throw new IllegalStateException("Cannot assign " + this.target + " to " + fieldDescription);
                    }
                    return new Target.ForField.WriteOnly(((ByteCodeElement.TypeDependant<FieldDescription, S>)fieldDescription).asDefined(), writeAssignment);
                }
                else {
                    final StackManipulation readAssignment = assigner.assign(fieldDescription.getType(), this.target, this.typing);
                    if (!readAssignment.isValid()) {
                        throw new IllegalStateException("Cannot assign " + fieldDescription + " to " + this.target);
                    }
                    if (this.readOnly) {
                        return new Target.ForField.ReadOnly(fieldDescription, readAssignment);
                    }
                    final StackManipulation writeAssignment2 = assigner.assign(this.target, fieldDescription.getType(), this.typing);
                    if (!writeAssignment2.isValid()) {
                        throw new IllegalStateException("Cannot assign " + this.target + " to " + fieldDescription);
                    }
                    return new Target.ForField.ReadWrite(((ByteCodeElement.TypeDependant<FieldDescription, S>)fieldDescription).asDefined(), readAssignment, writeAssignment2);
                }
            }
            
            protected abstract FieldDescription resolve(final TypeDescription p0, final MethodDescription p1);
            
            static {
                final MethodList<MethodDescription.InDefinedShape> methods = TypeDescription.ForLoadedType.of(FieldValue.class).getDeclaredMethods();
                FIELD_VALUE = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("value")).getOnly();
                FIELD_DECLARING_TYPE = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("declaringType")).getOnly();
                FIELD_READ_ONLY = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("readOnly")).getOnly();
                FIELD_TYPING = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("typing")).getOnly();
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.readOnly == ((ForField)o).readOnly && this.typing.equals(((ForField)o).typing) && this.target.equals(((ForField)o).target));
            }
            
            @Override
            public int hashCode() {
                return ((this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + (this.readOnly ? 1 : 0)) * 31 + this.typing.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public abstract static class Unresolved extends ForField
            {
                protected static final String BEAN_PROPERTY = "";
                private final String name;
                
                protected Unresolved(final TypeDescription.Generic target, final boolean readOnly, final Assigner.Typing typing, final String name) {
                    super(target, readOnly, typing);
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
                        this(target, annotation.getValue(ForField.FIELD_READ_ONLY).resolve((Class<? extends Boolean>)Boolean.class), annotation.getValue(ForField.FIELD_TYPING).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Assigner.Typing.class), annotation.getValue(ForField.FIELD_VALUE).resolve((Class<? extends String>)String.class));
                    }
                    
                    public WithImplicitType(final TypeDescription.Generic target, final boolean readOnly, final Assigner.Typing typing, final String name) {
                        super(target, readOnly, typing, name);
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
                        this(target, annotation.getValue(ForField.FIELD_READ_ONLY).resolve((Class<? extends Boolean>)Boolean.class), annotation.getValue(ForField.FIELD_TYPING).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Assigner.Typing.class), annotation.getValue(ForField.FIELD_VALUE).resolve((Class<? extends String>)String.class), declaringType);
                    }
                    
                    public WithExplicitType(final TypeDescription.Generic target, final boolean readOnly, final Assigner.Typing typing, final String name, final TypeDescription declaringType) {
                        super(target, readOnly, typing, name);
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
                    
                    public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<FieldValue> annotation, final AdviceType adviceType) {
                        if (adviceType.isDelegation() && !annotation.getValue(ForField.FIELD_READ_ONLY).resolve((Class<? extends Boolean>)Boolean.class)) {
                            throw new IllegalStateException("Cannot write to field for " + target + " in read-only context");
                        }
                        final TypeDescription declaringType = annotation.getValue(ForField.FIELD_DECLARING_TYPE).resolve((Class<? extends TypeDescription>)TypeDescription.class);
                        return declaringType.represents(Void.TYPE) ? new WithImplicitType(target.getType(), annotation) : new WithExplicitType(target.getType(), annotation, declaringType);
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Resolved extends ForField
            {
                private final FieldDescription fieldDescription;
                
                public Resolved(final TypeDescription.Generic target, final boolean readOnly, final Assigner.Typing typing, final FieldDescription fieldDescription) {
                    super(target, readOnly, typing);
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
                    private final boolean readOnly;
                    private final Assigner.Typing typing;
                    
                    public Factory(final Class<T> annotationType, final FieldDescription fieldDescription) {
                        this(annotationType, fieldDescription, true, Assigner.Typing.STATIC);
                    }
                    
                    public Factory(final Class<T> annotationType, final FieldDescription fieldDescription, final boolean readOnly, final Assigner.Typing typing) {
                        this.annotationType = annotationType;
                        this.fieldDescription = fieldDescription;
                        this.readOnly = readOnly;
                        this.typing = typing;
                    }
                    
                    public Class<T> getAnnotationType() {
                        return this.annotationType;
                    }
                    
                    public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<T> annotation, final AdviceType adviceType) {
                        return new Resolved(target.getType(), this.readOnly, this.typing, this.fieldDescription);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.readOnly == ((Factory)o).readOnly && this.typing.equals(((Factory)o).typing) && this.annotationType.equals(((Factory)o).annotationType) && this.fieldDescription.equals(((Factory)o).fieldDescription));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (((this.getClass().hashCode() * 31 + this.annotationType.hashCode()) * 31 + this.fieldDescription.hashCode()) * 31 + (this.readOnly ? 1 : 0)) * 31 + this.typing.hashCode();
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
            
            public Target resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final ArgumentHandler argumentHandler, final Sort sort) {
                final FieldDescription fieldDescription = this.resolve(instrumentedType, instrumentedMethod);
                if (!fieldDescription.isStatic() && instrumentedMethod.isStatic()) {
                    throw new IllegalStateException("Cannot access non-static field " + fieldDescription + " from static method " + instrumentedMethod);
                }
                if (sort.isPremature(instrumentedMethod) && !fieldDescription.isStatic()) {
                    throw new IllegalStateException("Cannot access " + fieldDescription + " before super constructor call");
                }
                if (fieldDescription.isStatic()) {
                    return new Target.ForStackManipulation(this.access.resolve(((ByteCodeElement.TypeDependant<FieldDescription.InDefinedShape, S>)fieldDescription).asDefined()).toStackManipulation());
                }
                return new Target.ForStackManipulation(new StackManipulation.Compound(new StackManipulation[] { this.access.resolve(((ByteCodeElement.TypeDependant<FieldDescription.InDefinedShape, S>)fieldDescription).asDefined()).toStackManipulation(), MethodVariableAccess.REFERENCE.loadFrom(argumentHandler.argument(0)), MethodInvocation.invoke(new MethodDescription.Latent(JavaType.METHOD_HANDLE.getTypeStub(), new MethodDescription.Token("bindTo", 1, JavaType.METHOD_HANDLE.getTypeStub().asGenericType(), (List<? extends TypeDescription.Generic>)new TypeList.Generic.Explicit(new TypeDefinition[] { TypeDefinition.Sort.describe(Object.class) })))) }));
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
                
                protected enum ReaderFactory implements Factory<FieldGetterHandle>
                {
                    INSTANCE;
                    
                    private static final MethodDescription.InDefinedShape FIELD_GETTER_HANDLE_VALUE;
                    private static final MethodDescription.InDefinedShape FIELD_GETTER_HANDLE_DECLARING_TYPE;
                    
                    public Class<FieldGetterHandle> getAnnotationType() {
                        return FieldGetterHandle.class;
                    }
                    
                    public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<FieldGetterHandle> annotation, final AdviceType adviceType) {
                        if (!target.getType().asErasure().isAssignableFrom(JavaType.METHOD_HANDLE.getTypeStub())) {
                            throw new IllegalStateException("Cannot assign method handle to " + target);
                        }
                        final TypeDescription declaringType = annotation.getValue(ReaderFactory.FIELD_GETTER_HANDLE_DECLARING_TYPE).resolve((Class<? extends TypeDescription>)TypeDescription.class);
                        return declaringType.represents(Void.TYPE) ? new WithImplicitType(Access.GETTER, annotation.getValue(ReaderFactory.FIELD_GETTER_HANDLE_VALUE).resolve((Class<? extends String>)String.class)) : new WithExplicitType(Access.GETTER, annotation.getValue(ReaderFactory.FIELD_GETTER_HANDLE_VALUE).resolve((Class<? extends String>)String.class), declaringType);
                    }
                    
                    static {
                        final MethodList<MethodDescription.InDefinedShape> methods = TypeDescription.ForLoadedType.of(FieldGetterHandle.class).getDeclaredMethods();
                        FIELD_GETTER_HANDLE_VALUE = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("value")).getOnly();
                        FIELD_GETTER_HANDLE_DECLARING_TYPE = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("declaringType")).getOnly();
                    }
                }
                
                protected enum WriterFactory implements Factory<FieldSetterHandle>
                {
                    INSTANCE;
                    
                    private static final MethodDescription.InDefinedShape FIELD_SETTER_HANDLE_VALUE;
                    private static final MethodDescription.InDefinedShape FIELD_SETTER_HANDLE_DECLARING_TYPE;
                    
                    public Class<FieldSetterHandle> getAnnotationType() {
                        return FieldSetterHandle.class;
                    }
                    
                    public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<FieldSetterHandle> annotation, final AdviceType adviceType) {
                        if (!target.getType().asErasure().isAssignableFrom(JavaType.METHOD_HANDLE.getTypeStub())) {
                            throw new IllegalStateException("Cannot assign method handle to " + target);
                        }
                        final TypeDescription declaringType = annotation.getValue(WriterFactory.FIELD_SETTER_HANDLE_DECLARING_TYPE).resolve((Class<? extends TypeDescription>)TypeDescription.class);
                        return declaringType.represents(Void.TYPE) ? new WithImplicitType(Access.SETTER, annotation.getValue(WriterFactory.FIELD_SETTER_HANDLE_VALUE).resolve((Class<? extends String>)String.class)) : new WithExplicitType(Access.SETTER, annotation.getValue(WriterFactory.FIELD_SETTER_HANDLE_VALUE).resolve((Class<? extends String>)String.class), declaringType);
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
                    
                    public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<T> annotation, final AdviceType adviceType) {
                        if (!target.getType().asErasure().isAssignableFrom(JavaType.METHOD_HANDLE.getTypeStub())) {
                            throw new IllegalStateException("Cannot assign method handle to " + target);
                        }
                        return new Resolved(this.access, this.fieldDescription);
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
            private static final char DELIMITER = '#';
            private static final char ESCAPE = '\\';
            private final List<Renderer> renderers;
            
            public ForOrigin(final List<Renderer> renderers) {
                this.renderers = renderers;
            }
            
            public static OffsetMapping parse(final String pattern) {
                if (pattern.equals("")) {
                    return new ForOrigin((List<Renderer>)Collections.singletonList(Renderer.ForStringRepresentation.INSTANCE));
                }
                final List<Renderer> renderers = new ArrayList<Renderer>(pattern.length());
                int from = 0;
                for (int to = pattern.indexOf(35); to != -1; to = pattern.indexOf(35, from)) {
                    if (to != 0 && pattern.charAt(to - 1) == '\\' && (to == 1 || pattern.charAt(to - 2) != '\\')) {
                        renderers.add(new Renderer.ForConstantValue(pattern.substring(from, Math.max(0, to - 1)) + '#'));
                        from = to + 1;
                    }
                    else {
                        if (pattern.length() == to + 1) {
                            throw new IllegalStateException("Missing sort descriptor for " + pattern + " at index " + to);
                        }
                        renderers.add(new Renderer.ForConstantValue(pattern.substring(from, to).replace("\\\\", "\\")));
                        switch (pattern.charAt(to + 1)) {
                            case 'm': {
                                renderers.add(Renderer.ForMethodName.INSTANCE);
                                break;
                            }
                            case 't': {
                                renderers.add(Renderer.ForTypeName.INSTANCE);
                                break;
                            }
                            case 'd': {
                                renderers.add(Renderer.ForDescriptor.INSTANCE);
                                break;
                            }
                            case 'r': {
                                renderers.add(Renderer.ForReturnTypeName.INSTANCE);
                                break;
                            }
                            case 's': {
                                renderers.add(Renderer.ForJavaSignature.INSTANCE);
                                break;
                            }
                            case 'p': {
                                renderers.add(Renderer.ForPropertyName.INSTANCE);
                                break;
                            }
                            default: {
                                throw new IllegalStateException("Illegal sort descriptor " + pattern.charAt(to + 1) + " for " + pattern);
                            }
                        }
                        from = to + 2;
                    }
                }
                renderers.add(new Renderer.ForConstantValue(pattern.substring(from)));
                return new ForOrigin(renderers);
            }
            
            public Target resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final ArgumentHandler argumentHandler, final Sort sort) {
                final StringBuilder stringBuilder = new StringBuilder();
                for (final Renderer renderer : this.renderers) {
                    stringBuilder.append(renderer.apply(instrumentedType, instrumentedMethod));
                }
                return Target.ForStackManipulation.of(stringBuilder.toString());
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.renderers.equals(((ForOrigin)o).renderers));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.renderers.hashCode();
            }
            
            protected enum Factory implements OffsetMapping.Factory<Origin>
            {
                INSTANCE;
                
                private static final MethodDescription.InDefinedShape ORIGIN_VALUE;
                
                public Class<Origin> getAnnotationType() {
                    return Origin.class;
                }
                
                public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<Origin> annotation, final AdviceType adviceType) {
                    if (target.getType().asErasure().represents(Class.class)) {
                        return ForInstrumentedType.INSTANCE;
                    }
                    if (target.getType().asErasure().represents(Method.class)) {
                        return ForInstrumentedMethod.METHOD;
                    }
                    if (target.getType().asErasure().represents(Constructor.class)) {
                        return ForInstrumentedMethod.CONSTRUCTOR;
                    }
                    if (JavaType.EXECUTABLE.getTypeStub().equals(target.getType().asErasure())) {
                        return ForInstrumentedMethod.EXECUTABLE;
                    }
                    if (JavaType.METHOD_HANDLE.getTypeStub().equals(target.getType().asErasure())) {
                        return ForInstrumentedMethod.METHOD_HANDLE;
                    }
                    if (JavaType.METHOD_TYPE.getTypeStub().equals(target.getType().asErasure())) {
                        return ForInstrumentedMethod.METHOD_TYPE;
                    }
                    if (JavaType.METHOD_HANDLES_LOOKUP.getTypeStub().equals(target.getType().asErasure())) {
                        return new ForStackManipulation(MethodInvocation.lookup(), JavaType.METHOD_HANDLES_LOOKUP.getTypeStub().asGenericType(), target.getType(), Assigner.Typing.STATIC);
                    }
                    if (target.getType().asErasure().isAssignableFrom(String.class)) {
                        return ForOrigin.parse(annotation.getValue(Factory.ORIGIN_VALUE).resolve((Class<? extends String>)String.class));
                    }
                    throw new IllegalStateException("Non-supported type " + target.getType() + " for @Origin annotation");
                }
                
                static {
                    ORIGIN_VALUE = (MethodDescription.InDefinedShape)TypeDescription.ForLoadedType.of(Origin.class).getDeclaredMethods().filter(ElementMatchers.named("value")).getOnly();
                }
            }
            
            public interface Renderer
            {
                String apply(final TypeDescription p0, final MethodDescription p1);
                
                public enum ForMethodName implements Renderer
                {
                    INSTANCE;
                    
                    public static final char SYMBOL = 'm';
                    
                    public String apply(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                        return instrumentedMethod.getInternalName();
                    }
                }
                
                public enum ForTypeName implements Renderer
                {
                    INSTANCE;
                    
                    public static final char SYMBOL = 't';
                    
                    public String apply(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                        return instrumentedType.getName();
                    }
                }
                
                public enum ForDescriptor implements Renderer
                {
                    INSTANCE;
                    
                    public static final char SYMBOL = 'd';
                    
                    public String apply(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                        return instrumentedMethod.getDescriptor();
                    }
                }
                
                public enum ForJavaSignature implements Renderer
                {
                    INSTANCE;
                    
                    public static final char SYMBOL = 's';
                    
                    public String apply(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                        final StringBuilder stringBuilder = new StringBuilder("(");
                        boolean comma = false;
                        for (final TypeDescription typeDescription : instrumentedMethod.getParameters().asTypeList().asErasures()) {
                            if (comma) {
                                stringBuilder.append(',');
                            }
                            else {
                                comma = true;
                            }
                            stringBuilder.append(typeDescription.getName());
                        }
                        return stringBuilder.append(')').toString();
                    }
                }
                
                public enum ForReturnTypeName implements Renderer
                {
                    INSTANCE;
                    
                    public static final char SYMBOL = 'r';
                    
                    public String apply(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                        return instrumentedMethod.getReturnType().asErasure().getName();
                    }
                }
                
                public enum ForStringRepresentation implements Renderer
                {
                    INSTANCE;
                    
                    public String apply(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                        return instrumentedMethod.toString();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForConstantValue implements Renderer
                {
                    private final String value;
                    
                    public ForConstantValue(final String value) {
                        this.value = value;
                    }
                    
                    public String apply(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                        return this.value;
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.value.equals(((ForConstantValue)o).value));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.value.hashCode();
                    }
                }
                
                public enum ForPropertyName implements Renderer
                {
                    INSTANCE;
                    
                    public static final char SYMBOL = 'p';
                    
                    public String apply(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                        return FieldAccessor.FieldNameExtractor.ForBeanProperty.INSTANCE.resolve(instrumentedMethod);
                    }
                }
            }
        }
        
        public enum ForSelfCallHandle implements OffsetMapping
        {
            BOUND {
                @Override
                protected StackManipulation decorate(final MethodDescription methodDescription, final StackManipulation stackManipulation) {
                    final List<StackManipulation> stackManipulations = new ArrayList<StackManipulation>(1 + (methodDescription.isStatic() ? 0 : 2) + methodDescription.getParameters().size() * 3);
                    stackManipulations.add(stackManipulation);
                    if (!methodDescription.isStatic()) {
                        stackManipulations.add(MethodVariableAccess.loadThis());
                        stackManipulations.add(MethodInvocation.invoke(new MethodDescription.Latent(JavaType.METHOD_HANDLE.getTypeStub(), new MethodDescription.Token("bindTo", 1, JavaType.METHOD_HANDLE.getTypeStub().asGenericType(), (List<? extends TypeDescription.Generic>)new TypeList.Generic.Explicit(new TypeDefinition[] { TypeDefinition.Sort.describe(Object.class) })))));
                    }
                    if (!methodDescription.getParameters().isEmpty()) {
                        final List<StackManipulation> values = new ArrayList<StackManipulation>(methodDescription.getParameters().size());
                        for (final ParameterDescription parameterDescription : methodDescription.getParameters()) {
                            values.add(parameterDescription.getType().isPrimitive() ? new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.load(parameterDescription), Assigner.DEFAULT.assign(parameterDescription.getType(), parameterDescription.getType().asErasure().asBoxed().asGenericType(), Assigner.Typing.STATIC) }) : MethodVariableAccess.load(parameterDescription));
                        }
                        stackManipulations.add(IntegerConstant.forValue(0));
                        stackManipulations.add(ArrayFactory.forType(TypeDescription.ForLoadedType.of(Object.class).asGenericType()).withValues(values));
                        stackManipulations.add(MethodInvocation.invoke(new MethodDescription.Latent(JavaType.METHOD_HANDLES.getTypeStub(), new MethodDescription.Token("insertArguments", 9, JavaType.METHOD_HANDLE.getTypeStub().asGenericType(), (List<? extends TypeDescription.Generic>)new TypeList.Generic.Explicit(new TypeDefinition[] { JavaType.METHOD_HANDLE.getTypeStub(), TypeDefinition.Sort.describe(Integer.TYPE), TypeDefinition.Sort.describe(Object[].class) })))));
                    }
                    return new StackManipulation.Compound(stackManipulations);
                }
            }, 
            UNBOUND {
                @Override
                protected StackManipulation decorate(final MethodDescription methodDescription, final StackManipulation stackManipulation) {
                    return stackManipulation;
                }
            };
            
            public Target resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final ArgumentHandler argumentHandler, final Sort sort) {
                if (!instrumentedMethod.isMethod()) {
                    throw new IllegalStateException();
                }
                final StackManipulation stackManipulation = (instrumentedMethod.isStatic() ? JavaConstant.MethodHandle.of(((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)instrumentedMethod).asDefined()) : JavaConstant.MethodHandle.ofSpecial(((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)instrumentedMethod).asDefined(), instrumentedType)).toStackManipulation();
                return new Target.ForStackManipulation(this.decorate(instrumentedMethod, stackManipulation));
            }
            
            protected abstract StackManipulation decorate(final MethodDescription p0, final StackManipulation p1);
            
            protected enum Factory implements OffsetMapping.Factory<SelfCallHandle>
            {
                INSTANCE;
                
                private static final MethodDescription.InDefinedShape SELF_CALL_HANDLE_BOUND;
                
                public Class<SelfCallHandle> getAnnotationType() {
                    return SelfCallHandle.class;
                }
                
                public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<SelfCallHandle> annotation, final AdviceType adviceType) {
                    if (!target.getType().asErasure().isAssignableFrom(JavaType.METHOD_HANDLE.getTypeStub())) {
                        throw new IllegalStateException("Cannot assign a MethodHandle to " + target);
                    }
                    return annotation.getValue(Factory.SELF_CALL_HANDLE_BOUND).resolve((Class<? extends Boolean>)Boolean.class) ? ForSelfCallHandle.BOUND : ForSelfCallHandle.UNBOUND;
                }
                
                static {
                    SELF_CALL_HANDLE_BOUND = (MethodDescription.InDefinedShape)TypeDescription.ForLoadedType.of(SelfCallHandle.class).getDeclaredMethods().filter(ElementMatchers.named("bound")).getOnly();
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForUnusedValue implements OffsetMapping
        {
            private final TypeDefinition target;
            
            public ForUnusedValue(final TypeDefinition target) {
                this.target = target;
            }
            
            public Target resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final ArgumentHandler argumentHandler, final Sort sort) {
                return new Target.ForDefaultValue.ReadWrite(this.target);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.target.equals(((ForUnusedValue)o).target));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.target.hashCode();
            }
            
            protected enum Factory implements OffsetMapping.Factory<Unused>
            {
                INSTANCE;
                
                public Class<Unused> getAnnotationType() {
                    return Unused.class;
                }
                
                public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<Unused> annotation, final AdviceType adviceType) {
                    return new ForUnusedValue(target.getType());
                }
            }
        }
        
        public enum ForStubValue implements OffsetMapping, Factory<StubValue>
        {
            INSTANCE;
            
            public Target resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final ArgumentHandler argumentHandler, final Sort sort) {
                return new Target.ForDefaultValue.ReadOnly(instrumentedMethod.getReturnType(), assigner.assign(instrumentedMethod.getReturnType(), TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class), Assigner.Typing.DYNAMIC));
            }
            
            public Class<StubValue> getAnnotationType() {
                return StubValue.class;
            }
            
            public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<StubValue> annotation, final AdviceType adviceType) {
                if (!target.getType().represents(Object.class)) {
                    throw new IllegalStateException("Cannot use StubValue on non-Object parameter type " + target);
                }
                return this;
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForEnterValue implements OffsetMapping
        {
            private final TypeDescription.Generic target;
            private final TypeDescription.Generic enterType;
            private final boolean readOnly;
            private final Assigner.Typing typing;
            
            protected ForEnterValue(final TypeDescription.Generic target, final TypeDescription.Generic enterType, final AnnotationDescription.Loadable<Enter> annotation) {
                this(target, enterType, annotation.getValue(Factory.ENTER_READ_ONLY).resolve((Class<? extends Boolean>)Boolean.class), annotation.getValue(Factory.ENTER_TYPING).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Assigner.Typing.class));
            }
            
            public ForEnterValue(final TypeDescription.Generic target, final TypeDescription.Generic enterType, final boolean readOnly, final Assigner.Typing typing) {
                this.target = target;
                this.enterType = enterType;
                this.readOnly = readOnly;
                this.typing = typing;
            }
            
            public Target resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final ArgumentHandler argumentHandler, final Sort sort) {
                final StackManipulation readAssignment = assigner.assign(this.enterType, this.target, this.typing);
                if (!readAssignment.isValid()) {
                    throw new IllegalStateException("Cannot assign " + this.enterType + " to " + this.target);
                }
                if (this.readOnly) {
                    return new Target.ForVariable.ReadOnly(this.target, argumentHandler.enter(), readAssignment);
                }
                final StackManipulation writeAssignment = assigner.assign(this.target, this.enterType, this.typing);
                if (!writeAssignment.isValid()) {
                    throw new IllegalStateException("Cannot assign " + this.target + " to " + this.enterType);
                }
                return new Target.ForVariable.ReadWrite(this.target, argumentHandler.enter(), readAssignment, writeAssignment);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.readOnly == ((ForEnterValue)o).readOnly && this.typing.equals(((ForEnterValue)o).typing) && this.target.equals(((ForEnterValue)o).target) && this.enterType.equals(((ForEnterValue)o).enterType));
            }
            
            @Override
            public int hashCode() {
                return (((this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.enterType.hashCode()) * 31 + (this.readOnly ? 1 : 0)) * 31 + this.typing.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class Factory implements OffsetMapping.Factory<Enter>
            {
                private static final MethodDescription.InDefinedShape ENTER_READ_ONLY;
                private static final MethodDescription.InDefinedShape ENTER_TYPING;
                private final TypeDefinition enterType;
                
                protected Factory(final TypeDefinition enterType) {
                    this.enterType = enterType;
                }
                
                protected static OffsetMapping.Factory<Enter> of(final TypeDefinition typeDefinition) {
                    return (OffsetMapping.Factory<Enter>)(typeDefinition.represents(Void.TYPE) ? new Illegal<Enter>((Class<Annotation>)Enter.class) : new Factory(typeDefinition));
                }
                
                public Class<Enter> getAnnotationType() {
                    return Enter.class;
                }
                
                public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<Enter> annotation, final AdviceType adviceType) {
                    if (adviceType.isDelegation() && !annotation.getValue(Factory.ENTER_READ_ONLY).resolve((Class<? extends Boolean>)Boolean.class)) {
                        throw new IllegalStateException("Cannot use writable " + target + " on read-only parameter");
                    }
                    return new ForEnterValue(target.getType(), this.enterType.asGenericType(), annotation);
                }
                
                static {
                    final MethodList<MethodDescription.InDefinedShape> methods = TypeDescription.ForLoadedType.of(Enter.class).getDeclaredMethods();
                    ENTER_READ_ONLY = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("readOnly")).getOnly();
                    ENTER_TYPING = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("typing")).getOnly();
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.enterType.equals(((Factory)o).enterType));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.enterType.hashCode();
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForExitValue implements OffsetMapping
        {
            private final TypeDescription.Generic target;
            private final TypeDescription.Generic exitType;
            private final boolean readOnly;
            private final Assigner.Typing typing;
            
            protected ForExitValue(final TypeDescription.Generic target, final TypeDescription.Generic exitType, final AnnotationDescription.Loadable<Exit> annotation) {
                this(target, exitType, annotation.getValue(Factory.EXIT_READ_ONLY).resolve((Class<? extends Boolean>)Boolean.class), annotation.getValue(Factory.EXIT_TYPING).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Assigner.Typing.class));
            }
            
            public ForExitValue(final TypeDescription.Generic target, final TypeDescription.Generic exitType, final boolean readOnly, final Assigner.Typing typing) {
                this.target = target;
                this.exitType = exitType;
                this.readOnly = readOnly;
                this.typing = typing;
            }
            
            public Target resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final ArgumentHandler argumentHandler, final Sort sort) {
                final StackManipulation readAssignment = assigner.assign(this.exitType, this.target, this.typing);
                if (!readAssignment.isValid()) {
                    throw new IllegalStateException("Cannot assign " + this.exitType + " to " + this.target);
                }
                if (this.readOnly) {
                    return new Target.ForVariable.ReadOnly(this.target, argumentHandler.exit(), readAssignment);
                }
                final StackManipulation writeAssignment = assigner.assign(this.target, this.exitType, this.typing);
                if (!writeAssignment.isValid()) {
                    throw new IllegalStateException("Cannot assign " + this.target + " to " + this.exitType);
                }
                return new Target.ForVariable.ReadWrite(this.target, argumentHandler.exit(), readAssignment, writeAssignment);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.readOnly == ((ForExitValue)o).readOnly && this.typing.equals(((ForExitValue)o).typing) && this.target.equals(((ForExitValue)o).target) && this.exitType.equals(((ForExitValue)o).exitType));
            }
            
            @Override
            public int hashCode() {
                return (((this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.exitType.hashCode()) * 31 + (this.readOnly ? 1 : 0)) * 31 + this.typing.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class Factory implements OffsetMapping.Factory<Exit>
            {
                private static final MethodDescription.InDefinedShape EXIT_READ_ONLY;
                private static final MethodDescription.InDefinedShape EXIT_TYPING;
                private final TypeDefinition exitType;
                
                protected Factory(final TypeDefinition exitType) {
                    this.exitType = exitType;
                }
                
                protected static OffsetMapping.Factory<Exit> of(final TypeDefinition typeDefinition) {
                    return (OffsetMapping.Factory<Exit>)(typeDefinition.represents(Void.TYPE) ? new Illegal<Exit>((Class<Annotation>)Exit.class) : new Factory(typeDefinition));
                }
                
                public Class<Exit> getAnnotationType() {
                    return Exit.class;
                }
                
                public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<Exit> annotation, final AdviceType adviceType) {
                    if (adviceType.isDelegation() && !annotation.getValue(Factory.EXIT_READ_ONLY).resolve((Class<? extends Boolean>)Boolean.class)) {
                        throw new IllegalStateException("Cannot use writable " + target + " on read-only parameter");
                    }
                    return new ForExitValue(target.getType(), this.exitType.asGenericType(), annotation);
                }
                
                static {
                    final MethodList<MethodDescription.InDefinedShape> methods = TypeDescription.ForLoadedType.of(Exit.class).getDeclaredMethods();
                    EXIT_READ_ONLY = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("readOnly")).getOnly();
                    EXIT_TYPING = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("typing")).getOnly();
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.exitType.equals(((Factory)o).exitType));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.exitType.hashCode();
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForLocalValue implements OffsetMapping
        {
            private final TypeDescription.Generic target;
            private final TypeDescription.Generic localType;
            private final String name;
            
            public ForLocalValue(final TypeDescription.Generic target, final TypeDescription.Generic localType, final String name) {
                this.target = target;
                this.localType = localType;
                this.name = name;
            }
            
            public Target resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final ArgumentHandler argumentHandler, final Sort sort) {
                final StackManipulation readAssignment = assigner.assign(this.localType, this.target, Assigner.Typing.STATIC);
                final StackManipulation writeAssignment = assigner.assign(this.target, this.localType, Assigner.Typing.STATIC);
                if (!readAssignment.isValid() || !writeAssignment.isValid()) {
                    throw new IllegalStateException("Cannot assign " + this.localType + " to " + this.target);
                }
                return new Target.ForVariable.ReadWrite(this.target, argumentHandler.named(this.name), readAssignment, writeAssignment);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((ForLocalValue)o).name) && this.target.equals(((ForLocalValue)o).target) && this.localType.equals(((ForLocalValue)o).localType));
            }
            
            @Override
            public int hashCode() {
                return ((this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.localType.hashCode()) * 31 + this.name.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class Factory implements OffsetMapping.Factory<Local>
            {
                protected static final MethodDescription.InDefinedShape LOCAL_VALUE;
                private final Map<String, TypeDefinition> namedTypes;
                
                protected Factory(final Map<String, TypeDefinition> namedTypes) {
                    this.namedTypes = namedTypes;
                }
                
                public Class<Local> getAnnotationType() {
                    return Local.class;
                }
                
                public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<Local> annotation, final AdviceType adviceType) {
                    final String name = annotation.getValue(Factory.LOCAL_VALUE).resolve((Class<? extends String>)String.class);
                    final TypeDefinition namedType = this.namedTypes.get(name);
                    if (namedType == null) {
                        throw new IllegalStateException("Named local variable is unknown: " + name);
                    }
                    return new ForLocalValue(target.getType(), namedType.asGenericType(), name);
                }
                
                static {
                    LOCAL_VALUE = (MethodDescription.InDefinedShape)TypeDescription.ForLoadedType.of(Local.class).getDeclaredMethods().filter(ElementMatchers.named("value")).getOnly();
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.namedTypes.equals(((Factory)o).namedTypes));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.namedTypes.hashCode();
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForReturnValue implements OffsetMapping
        {
            private final TypeDescription.Generic target;
            private final boolean readOnly;
            private final Assigner.Typing typing;
            
            protected ForReturnValue(final TypeDescription.Generic target, final AnnotationDescription.Loadable<Return> annotation) {
                this(target, annotation.getValue(Factory.RETURN_READ_ONLY).resolve((Class<? extends Boolean>)Boolean.class), annotation.getValue(Factory.RETURN_TYPING).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Assigner.Typing.class));
            }
            
            public ForReturnValue(final TypeDescription.Generic target, final boolean readOnly, final Assigner.Typing typing) {
                this.target = target;
                this.readOnly = readOnly;
                this.typing = typing;
            }
            
            public Target resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final ArgumentHandler argumentHandler, final Sort sort) {
                final StackManipulation readAssignment = assigner.assign(instrumentedMethod.getReturnType(), this.target, this.typing);
                if (!readAssignment.isValid()) {
                    throw new IllegalStateException("Cannot assign " + instrumentedMethod.getReturnType() + " to " + this.target);
                }
                if (this.readOnly) {
                    return instrumentedMethod.getReturnType().represents(Void.TYPE) ? new Target.ForDefaultValue.ReadOnly(this.target) : new Target.ForVariable.ReadOnly(instrumentedMethod.getReturnType(), argumentHandler.returned(), readAssignment);
                }
                final StackManipulation writeAssignment = assigner.assign(this.target, instrumentedMethod.getReturnType(), this.typing);
                if (!writeAssignment.isValid()) {
                    throw new IllegalStateException("Cannot assign " + this.target + " to " + instrumentedMethod.getReturnType());
                }
                return instrumentedMethod.getReturnType().represents(Void.TYPE) ? new Target.ForDefaultValue.ReadWrite(this.target) : new Target.ForVariable.ReadWrite(instrumentedMethod.getReturnType(), argumentHandler.returned(), readAssignment, writeAssignment);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.readOnly == ((ForReturnValue)o).readOnly && this.typing.equals(((ForReturnValue)o).typing) && this.target.equals(((ForReturnValue)o).target));
            }
            
            @Override
            public int hashCode() {
                return ((this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + (this.readOnly ? 1 : 0)) * 31 + this.typing.hashCode();
            }
            
            protected enum Factory implements OffsetMapping.Factory<Return>
            {
                INSTANCE;
                
                private static final MethodDescription.InDefinedShape RETURN_READ_ONLY;
                private static final MethodDescription.InDefinedShape RETURN_TYPING;
                
                public Class<Return> getAnnotationType() {
                    return Return.class;
                }
                
                public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<Return> annotation, final AdviceType adviceType) {
                    if (adviceType.isDelegation() && !annotation.getValue(Factory.RETURN_READ_ONLY).resolve((Class<? extends Boolean>)Boolean.class)) {
                        throw new IllegalStateException("Cannot write return value for " + target + " in read-only context");
                    }
                    return new ForReturnValue(target.getType(), annotation);
                }
                
                static {
                    final MethodList<MethodDescription.InDefinedShape> methods = TypeDescription.ForLoadedType.of(Return.class).getDeclaredMethods();
                    RETURN_READ_ONLY = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("readOnly")).getOnly();
                    RETURN_TYPING = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("typing")).getOnly();
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForThrowable implements OffsetMapping
        {
            private final TypeDescription.Generic target;
            private final boolean readOnly;
            private final Assigner.Typing typing;
            
            protected ForThrowable(final TypeDescription.Generic target, final AnnotationDescription.Loadable<Thrown> annotation) {
                this(target, annotation.getValue(Factory.THROWN_READ_ONLY).resolve((Class<? extends Boolean>)Boolean.class), annotation.getValue(Factory.THROWN_TYPING).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Assigner.Typing.class));
            }
            
            public ForThrowable(final TypeDescription.Generic target, final boolean readOnly, final Assigner.Typing typing) {
                this.target = target;
                this.readOnly = readOnly;
                this.typing = typing;
            }
            
            public Target resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final ArgumentHandler argumentHandler, final Sort sort) {
                final StackManipulation readAssignment = assigner.assign(TypeDescription.ForLoadedType.of(Throwable.class).asGenericType(), this.target, this.typing);
                if (!readAssignment.isValid()) {
                    throw new IllegalStateException("Cannot assign Throwable to " + this.target);
                }
                if (this.readOnly) {
                    return new Target.ForVariable.ReadOnly(TypeDescription.ForLoadedType.of(Throwable.class), argumentHandler.thrown(), readAssignment);
                }
                final StackManipulation writeAssignment = assigner.assign(this.target, TypeDescription.ForLoadedType.of(Throwable.class).asGenericType(), this.typing);
                if (!writeAssignment.isValid()) {
                    throw new IllegalStateException("Cannot assign " + this.target + " to Throwable");
                }
                return new Target.ForVariable.ReadWrite(TypeDescription.ForLoadedType.of(Throwable.class), argumentHandler.thrown(), readAssignment, writeAssignment);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.readOnly == ((ForThrowable)o).readOnly && this.typing.equals(((ForThrowable)o).typing) && this.target.equals(((ForThrowable)o).target));
            }
            
            @Override
            public int hashCode() {
                return ((this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + (this.readOnly ? 1 : 0)) * 31 + this.typing.hashCode();
            }
            
            protected enum Factory implements OffsetMapping.Factory<Thrown>
            {
                INSTANCE;
                
                private static final MethodDescription.InDefinedShape THROWN_READ_ONLY;
                private static final MethodDescription.InDefinedShape THROWN_TYPING;
                
                @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming annotation for exit advice.")
                protected static OffsetMapping.Factory<?> of(final MethodDescription.InDefinedShape adviceMethod) {
                    return (OffsetMapping.Factory<?>)(adviceMethod.getDeclaredAnnotations().ofType(OnMethodExit.class).getValue(Advice.ON_THROWABLE).resolve((Class<? extends TypeDescription>)TypeDescription.class).represents(NoExceptionHandler.class) ? new Illegal<Object>((Class<Annotation>)Thrown.class) : Factory.INSTANCE);
                }
                
                public Class<Thrown> getAnnotationType() {
                    return Thrown.class;
                }
                
                public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<Thrown> annotation, final AdviceType adviceType) {
                    if (adviceType.isDelegation() && !annotation.getValue(Factory.THROWN_READ_ONLY).resolve((Class<? extends Boolean>)Boolean.class)) {
                        throw new IllegalStateException("Cannot use writable " + target + " on read-only parameter");
                    }
                    return new ForThrowable(target.getType(), annotation);
                }
                
                static {
                    final MethodList<MethodDescription.InDefinedShape> methods = TypeDescription.ForLoadedType.of(Thrown.class).getDeclaredMethods();
                    THROWN_READ_ONLY = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("readOnly")).getOnly();
                    THROWN_TYPING = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("typing")).getOnly();
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForStackManipulation implements OffsetMapping
        {
            private final StackManipulation stackManipulation;
            private final TypeDescription.Generic typeDescription;
            private final TypeDescription.Generic targetType;
            private final Assigner.Typing typing;
            
            public ForStackManipulation(final StackManipulation stackManipulation, final TypeDescription.Generic typeDescription, final TypeDescription.Generic targetType, final Assigner.Typing typing) {
                this.stackManipulation = stackManipulation;
                this.typeDescription = typeDescription;
                this.targetType = targetType;
                this.typing = typing;
            }
            
            public Target resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final ArgumentHandler argumentHandler, final Sort sort) {
                final StackManipulation assignment = assigner.assign(this.typeDescription, this.targetType, this.typing);
                if (!assignment.isValid()) {
                    throw new IllegalStateException("Cannot assign " + this.typeDescription + " to " + this.targetType);
                }
                return new Target.ForStackManipulation(new StackManipulation.Compound(new StackManipulation[] { this.stackManipulation, assignment }));
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.typing.equals(((ForStackManipulation)o).typing) && this.stackManipulation.equals(((ForStackManipulation)o).stackManipulation) && this.typeDescription.equals(((ForStackManipulation)o).typeDescription) && this.targetType.equals(((ForStackManipulation)o).targetType));
            }
            
            @Override
            public int hashCode() {
                return (((this.getClass().hashCode() * 31 + this.stackManipulation.hashCode()) * 31 + this.typeDescription.hashCode()) * 31 + this.targetType.hashCode()) * 31 + this.typing.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Factory<T extends Annotation> implements OffsetMapping.Factory<T>
            {
                private final Class<T> annotationType;
                private final StackManipulation stackManipulation;
                private final TypeDescription.Generic typeDescription;
                
                public Factory(final Class<T> annotationType, final TypeDescription typeDescription) {
                    this(annotationType, ClassConstant.of(typeDescription), TypeDescription.ForLoadedType.of(Class.class).asGenericType());
                }
                
                public Factory(final Class<T> annotationType, final EnumerationDescription enumerationDescription) {
                    this(annotationType, FieldAccess.forEnumeration(enumerationDescription), enumerationDescription.getEnumerationType().asGenericType());
                }
                
                public Factory(final Class<T> annotationType, final ConstantValue constant) {
                    this(annotationType, constant.toStackManipulation(), constant.getTypeDescription().asGenericType());
                }
                
                public Factory(final Class<T> annotationType, final StackManipulation stackManipulation, final TypeDescription.Generic typeDescription) {
                    this.annotationType = annotationType;
                    this.stackManipulation = stackManipulation;
                    this.typeDescription = typeDescription;
                }
                
                public static <S extends Annotation> OffsetMapping.Factory<S> of(final Class<S> annotationType, @MaybeNull final Object value) {
                    return (OffsetMapping.Factory<S>)((value == null) ? new OfDefaultValue<S>((Class<Annotation>)annotationType) : new Factory<S>((Class<Annotation>)annotationType, ConstantValue.Simple.wrap(value)));
                }
                
                public Class<T> getAnnotationType() {
                    return this.annotationType;
                }
                
                public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<T> annotation, final AdviceType adviceType) {
                    return new ForStackManipulation(this.stackManipulation, this.typeDescription, target.getType(), Assigner.Typing.STATIC);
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
                
                public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<T> annotation, final AdviceType adviceType) {
                    return new ForStackManipulation(DefaultValue.of(target.getType()), target.getType(), target.getType(), Assigner.Typing.STATIC);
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
            public static class OfAnnotationProperty<T extends Annotation> implements OffsetMapping.Factory<T>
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
                
                public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<T> annotation, final AdviceType adviceType) {
                    final ConstantValue value = ConstantValue.Simple.wrapOrNull(annotation.getValue(this.property).resolve());
                    if (value == null) {
                        throw new IllegalStateException("Property does not represent a constant value: " + this.property);
                    }
                    return new ForStackManipulation(value.toStackManipulation(), value.getTypeDescription().asGenericType(), target.getType(), Assigner.Typing.STATIC);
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
            public static class OfDynamicInvocation<T extends Annotation> implements OffsetMapping.Factory<T>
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
                
                public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<T> annotation, final AdviceType adviceType) {
                    if (!target.getType().isInterface()) {
                        throw new IllegalArgumentException(target.getType() + " is not an interface");
                    }
                    if (!target.getType().getInterfaces().isEmpty()) {
                        throw new IllegalArgumentException(target.getType() + " must not extend other interfaces");
                    }
                    if (!target.getType().isPublic()) {
                        throw new IllegalArgumentException(target.getType() + " is mot public");
                    }
                    final MethodList<?> methodCandidates = target.getType().getDeclaredMethods().filter(ElementMatchers.isAbstract());
                    if (methodCandidates.size() != 1) {
                        throw new IllegalArgumentException(target.getType() + " must declare exactly one abstract method");
                    }
                    return new ForStackManipulation(MethodInvocation.invoke(this.bootstrapMethod).dynamic(methodCandidates.getOnly().getInternalName(), target.getType().asErasure(), Collections.emptyList(), this.arguments), target.getType(), target.getType(), Assigner.Typing.STATIC);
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
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForSerializedValue implements OffsetMapping
        {
            private final TypeDescription.Generic target;
            private final TypeDescription typeDescription;
            private final StackManipulation deserialization;
            
            public ForSerializedValue(final TypeDescription.Generic target, final TypeDescription typeDescription, final StackManipulation deserialization) {
                this.target = target;
                this.typeDescription = typeDescription;
                this.deserialization = deserialization;
            }
            
            public Target resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final ArgumentHandler argumentHandler, final Sort sort) {
                final StackManipulation assignment = assigner.assign(this.typeDescription.asGenericType(), this.target, Assigner.Typing.DYNAMIC);
                if (!assignment.isValid()) {
                    throw new IllegalStateException("Cannot assign " + this.typeDescription + " to " + this.target);
                }
                return new Target.ForStackManipulation(new StackManipulation.Compound(new StackManipulation[] { this.deserialization, assignment }));
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.target.equals(((ForSerializedValue)o).target) && this.typeDescription.equals(((ForSerializedValue)o).typeDescription) && this.deserialization.equals(((ForSerializedValue)o).deserialization));
            }
            
            @Override
            public int hashCode() {
                return ((this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.typeDescription.hashCode()) * 31 + this.deserialization.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Factory<T extends Annotation> implements OffsetMapping.Factory<T>
            {
                private final Class<T> annotationType;
                private final TypeDescription typeDescription;
                private final StackManipulation deserialization;
                
                protected Factory(final Class<T> annotationType, final TypeDescription typeDescription, final StackManipulation deserialization) {
                    this.annotationType = annotationType;
                    this.typeDescription = typeDescription;
                    this.deserialization = deserialization;
                }
                
                public static <S extends Annotation, U extends Serializable> OffsetMapping.Factory<S> of(final Class<S> annotationType, final U target, final Class<? super U> targetType) {
                    if (!targetType.isInstance(target)) {
                        throw new IllegalArgumentException(target + " is no instance of " + targetType);
                    }
                    return new Factory<S>(annotationType, TypeDescription.ForLoadedType.of(targetType), SerializedConstant.of(target));
                }
                
                public Class<T> getAnnotationType() {
                    return this.annotationType;
                }
                
                public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<T> annotation, final AdviceType adviceType) {
                    return new ForSerializedValue(target.getType(), this.typeDescription, this.deserialization);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.annotationType.equals(((Factory)o).annotationType) && this.typeDescription.equals(((Factory)o).typeDescription) && this.deserialization.equals(((Factory)o).deserialization));
                }
                
                @Override
                public int hashCode() {
                    return ((this.getClass().hashCode() * 31 + this.annotationType.hashCode()) * 31 + this.typeDescription.hashCode()) * 31 + this.deserialization.hashCode();
                }
            }
        }
        
        public interface Factory<T extends Annotation>
        {
            Class<T> getAnnotationType();
            
            OffsetMapping make(final ParameterDescription.InDefinedShape p0, final AnnotationDescription.Loadable<T> p1, final AdviceType p2);
            
            public enum AdviceType
            {
                DELEGATION(true), 
                INLINING(false);
                
                private final boolean delegation;
                
                private AdviceType(final boolean delegation) {
                    this.delegation = delegation;
                }
                
                public boolean isDelegation() {
                    return this.delegation;
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Simple<T extends Annotation> implements Factory<T>
            {
                private final Class<T> annotationType;
                private final OffsetMapping offsetMapping;
                
                public Simple(final Class<T> annotationType, final OffsetMapping offsetMapping) {
                    this.annotationType = annotationType;
                    this.offsetMapping = offsetMapping;
                }
                
                public Class<T> getAnnotationType() {
                    return this.annotationType;
                }
                
                public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<T> annotation, final AdviceType adviceType) {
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
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Illegal<T extends Annotation> implements Factory<T>
            {
                private final Class<T> annotationType;
                
                public Illegal(final Class<T> annotationType) {
                    this.annotationType = annotationType;
                }
                
                public Class<T> getAnnotationType() {
                    return this.annotationType;
                }
                
                public OffsetMapping make(final ParameterDescription.InDefinedShape target, final AnnotationDescription.Loadable<T> annotation, final AdviceType adviceType) {
                    throw new IllegalStateException("Usage of " + this.annotationType + " is not allowed on " + target);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.annotationType.equals(((Illegal)o).annotationType));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.annotationType.hashCode();
                }
            }
        }
        
        public interface Target
        {
            StackManipulation resolveRead();
            
            StackManipulation resolveWrite();
            
            StackManipulation resolveIncrement(final int p0);
            
            public abstract static class AbstractReadOnlyAdapter implements Target
            {
                public StackManipulation resolveWrite() {
                    throw new IllegalStateException("Cannot write to read-only value");
                }
                
                public StackManipulation resolveIncrement(final int value) {
                    throw new IllegalStateException("Cannot write to read-only value");
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public abstract static class ForDefaultValue implements Target
            {
                protected final TypeDefinition typeDefinition;
                protected final StackManipulation readAssignment;
                
                protected ForDefaultValue(final TypeDefinition typeDefinition, final StackManipulation readAssignment) {
                    this.typeDefinition = typeDefinition;
                    this.readAssignment = readAssignment;
                }
                
                public StackManipulation resolveRead() {
                    return new StackManipulation.Compound(new StackManipulation[] { DefaultValue.of(this.typeDefinition), this.readAssignment });
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.typeDefinition.equals(((ForDefaultValue)o).typeDefinition) && this.readAssignment.equals(((ForDefaultValue)o).readAssignment));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.typeDefinition.hashCode()) * 31 + this.readAssignment.hashCode();
                }
                
                public static class ReadOnly extends ForDefaultValue
                {
                    public ReadOnly(final TypeDefinition typeDefinition) {
                        this(typeDefinition, StackManipulation.Trivial.INSTANCE);
                    }
                    
                    public ReadOnly(final TypeDefinition typeDefinition, final StackManipulation readAssignment) {
                        super(typeDefinition, readAssignment);
                    }
                    
                    public StackManipulation resolveWrite() {
                        throw new IllegalStateException("Cannot write to read-only default value");
                    }
                    
                    public StackManipulation resolveIncrement(final int value) {
                        throw new IllegalStateException("Cannot write to read-only default value");
                    }
                }
                
                public static class ReadWrite extends ForDefaultValue
                {
                    public ReadWrite(final TypeDefinition typeDefinition) {
                        this(typeDefinition, StackManipulation.Trivial.INSTANCE);
                    }
                    
                    public ReadWrite(final TypeDefinition typeDefinition, final StackManipulation readAssignment) {
                        super(typeDefinition, readAssignment);
                    }
                    
                    public StackManipulation resolveWrite() {
                        return Removal.of(this.typeDefinition);
                    }
                    
                    public StackManipulation resolveIncrement(final int value) {
                        return StackManipulation.Trivial.INSTANCE;
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public abstract static class ForVariable implements Target
            {
                protected final TypeDefinition typeDefinition;
                protected final int offset;
                protected final StackManipulation readAssignment;
                
                protected ForVariable(final TypeDefinition typeDefinition, final int offset, final StackManipulation readAssignment) {
                    this.typeDefinition = typeDefinition;
                    this.offset = offset;
                    this.readAssignment = readAssignment;
                }
                
                public StackManipulation resolveRead() {
                    return new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.of(this.typeDefinition).loadFrom(this.offset), this.readAssignment });
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.offset == ((ForVariable)o).offset && this.typeDefinition.equals(((ForVariable)o).typeDefinition) && this.readAssignment.equals(((ForVariable)o).readAssignment));
                }
                
                @Override
                public int hashCode() {
                    return ((this.getClass().hashCode() * 31 + this.typeDefinition.hashCode()) * 31 + this.offset) * 31 + this.readAssignment.hashCode();
                }
                
                public static class ReadOnly extends ForVariable
                {
                    public ReadOnly(final TypeDefinition typeDefinition, final int offset) {
                        this(typeDefinition, offset, StackManipulation.Trivial.INSTANCE);
                    }
                    
                    public ReadOnly(final TypeDefinition typeDefinition, final int offset, final StackManipulation readAssignment) {
                        super(typeDefinition, offset, readAssignment);
                    }
                    
                    public StackManipulation resolveWrite() {
                        throw new IllegalStateException("Cannot write to read-only parameter " + this.typeDefinition + " at " + this.offset);
                    }
                    
                    public StackManipulation resolveIncrement(final int value) {
                        throw new IllegalStateException("Cannot write to read-only variable " + this.typeDefinition + " at " + this.offset);
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ReadWrite extends ForVariable
                {
                    private final StackManipulation writeAssignment;
                    
                    public ReadWrite(final TypeDefinition typeDefinition, final int offset) {
                        this(typeDefinition, offset, StackManipulation.Trivial.INSTANCE, StackManipulation.Trivial.INSTANCE);
                    }
                    
                    public ReadWrite(final TypeDefinition typeDefinition, final int offset, final StackManipulation readAssignment, final StackManipulation writeAssignment) {
                        super(typeDefinition, offset, readAssignment);
                        this.writeAssignment = writeAssignment;
                    }
                    
                    public StackManipulation resolveWrite() {
                        return new StackManipulation.Compound(new StackManipulation[] { this.writeAssignment, MethodVariableAccess.of(this.typeDefinition).storeAt(this.offset) });
                    }
                    
                    public StackManipulation resolveIncrement(final int value) {
                        return this.typeDefinition.represents(Integer.TYPE) ? MethodVariableAccess.of(this.typeDefinition).increment(this.offset, value) : new StackManipulation.Compound(new StackManipulation[] { this.resolveRead(), IntegerConstant.forValue(1), Addition.INTEGER, this.resolveWrite() });
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.writeAssignment.equals(((ReadWrite)o).writeAssignment)));
                    }
                    
                    @Override
                    public int hashCode() {
                        return super.hashCode() * 31 + this.writeAssignment.hashCode();
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public abstract static class ForArray implements Target
            {
                protected final TypeDescription.Generic target;
                protected final List<? extends StackManipulation> valueReads;
                
                protected ForArray(final TypeDescription.Generic target, final List<? extends StackManipulation> valueReads) {
                    this.target = target;
                    this.valueReads = valueReads;
                }
                
                public StackManipulation resolveRead() {
                    return ArrayFactory.forType(this.target).withValues(this.valueReads);
                }
                
                public StackManipulation resolveIncrement(final int value) {
                    throw new IllegalStateException("Cannot increment read-only array value");
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.target.equals(((ForArray)o).target) && this.valueReads.equals(((ForArray)o).valueReads));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.valueReads.hashCode();
                }
                
                public static class ReadOnly extends ForArray
                {
                    public ReadOnly(final TypeDescription.Generic target, final List<? extends StackManipulation> valueReads) {
                        super(target, valueReads);
                    }
                    
                    public StackManipulation resolveWrite() {
                        throw new IllegalStateException("Cannot write to read-only array value");
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ReadWrite extends ForArray
                {
                    private final List<? extends StackManipulation> valueWrites;
                    
                    public ReadWrite(final TypeDescription.Generic target, final List<? extends StackManipulation> valueReads, final List<? extends StackManipulation> valueWrites) {
                        super(target, valueReads);
                        this.valueWrites = valueWrites;
                    }
                    
                    public StackManipulation resolveWrite() {
                        return new StackManipulation.Compound(new StackManipulation[] { ArrayAccess.of(this.target).forEach(this.valueWrites), Removal.SINGLE });
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.valueWrites.equals(((ReadWrite)o).valueWrites)));
                    }
                    
                    @Override
                    public int hashCode() {
                        return super.hashCode() * 31 + this.valueWrites.hashCode();
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public abstract static class ForField implements Target
            {
                protected final FieldDescription fieldDescription;
                protected final StackManipulation readAssignment;
                
                protected ForField(final FieldDescription fieldDescription, final StackManipulation readAssignment) {
                    this.fieldDescription = fieldDescription;
                    this.readAssignment = readAssignment;
                }
                
                public StackManipulation resolveRead() {
                    return new StackManipulation.Compound(new StackManipulation[] { this.fieldDescription.isStatic() ? StackManipulation.Trivial.INSTANCE : MethodVariableAccess.loadThis(), FieldAccess.forField(this.fieldDescription).read(), this.readAssignment });
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.fieldDescription.equals(((ForField)o).fieldDescription) && this.readAssignment.equals(((ForField)o).readAssignment));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.fieldDescription.hashCode()) * 31 + this.readAssignment.hashCode();
                }
                
                public static class ReadOnly extends ForField
                {
                    public ReadOnly(final FieldDescription fieldDescription) {
                        this(fieldDescription, StackManipulation.Trivial.INSTANCE);
                    }
                    
                    public ReadOnly(final FieldDescription fieldDescription, final StackManipulation readAssignment) {
                        super(fieldDescription, readAssignment);
                    }
                    
                    public StackManipulation resolveWrite() {
                        throw new IllegalStateException("Cannot write to read-only field value");
                    }
                    
                    public StackManipulation resolveIncrement(final int value) {
                        throw new IllegalStateException("Cannot write to read-only field value");
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class WriteOnly implements Target
                {
                    private final FieldDescription fieldDescription;
                    private final StackManipulation writeAssignment;
                    
                    protected WriteOnly(final FieldDescription fieldDescription, final StackManipulation writeAssignment) {
                        this.fieldDescription = fieldDescription;
                        this.writeAssignment = writeAssignment;
                    }
                    
                    public StackManipulation resolveRead() {
                        throw new IllegalStateException("Cannot read write-only field value");
                    }
                    
                    public StackManipulation resolveWrite() {
                        StackManipulation preparation;
                        if (this.fieldDescription.isStatic()) {
                            preparation = StackManipulation.Trivial.INSTANCE;
                        }
                        else {
                            preparation = new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.loadThis(), Duplication.SINGLE.flipOver(this.fieldDescription.getType()), Removal.SINGLE });
                        }
                        return new StackManipulation.Compound(new StackManipulation[] { this.writeAssignment, preparation, FieldAccess.forField(this.fieldDescription).write() });
                    }
                    
                    public StackManipulation resolveIncrement(final int value) {
                        throw new IllegalStateException("Cannot increment write-only field value");
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.fieldDescription.equals(((WriteOnly)o).fieldDescription) && this.writeAssignment.equals(((WriteOnly)o).writeAssignment));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.fieldDescription.hashCode()) * 31 + this.writeAssignment.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ReadWrite extends ForField
                {
                    private final StackManipulation writeAssignment;
                    
                    public ReadWrite(final FieldDescription fieldDescription) {
                        this(fieldDescription, StackManipulation.Trivial.INSTANCE, StackManipulation.Trivial.INSTANCE);
                    }
                    
                    public ReadWrite(final FieldDescription fieldDescription, final StackManipulation readAssignment, final StackManipulation writeAssignment) {
                        super(fieldDescription, readAssignment);
                        this.writeAssignment = writeAssignment;
                    }
                    
                    public StackManipulation resolveWrite() {
                        StackManipulation preparation;
                        if (this.fieldDescription.isStatic()) {
                            preparation = StackManipulation.Trivial.INSTANCE;
                        }
                        else {
                            preparation = new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.loadThis(), Duplication.SINGLE.flipOver(this.fieldDescription.getType()), Removal.SINGLE });
                        }
                        return new StackManipulation.Compound(new StackManipulation[] { this.writeAssignment, preparation, FieldAccess.forField(this.fieldDescription).write() });
                    }
                    
                    public StackManipulation resolveIncrement(final int value) {
                        return new StackManipulation.Compound(new StackManipulation[] { this.resolveRead(), IntegerConstant.forValue(value), Addition.INTEGER, this.resolveWrite() });
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.writeAssignment.equals(((ReadWrite)o).writeAssignment)));
                    }
                    
                    @Override
                    public int hashCode() {
                        return super.hashCode() * 31 + this.writeAssignment.hashCode();
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForStackManipulation implements Target
            {
                private final StackManipulation stackManipulation;
                
                public ForStackManipulation(final StackManipulation stackManipulation) {
                    this.stackManipulation = stackManipulation;
                }
                
                public static Target of(final MethodDescription.InDefinedShape methodDescription) {
                    return new ForStackManipulation(MethodConstant.of(methodDescription));
                }
                
                public static Target of(final TypeDescription typeDescription) {
                    return new ForStackManipulation(ClassConstant.of(typeDescription));
                }
                
                public static Target of(@MaybeNull final Object value) {
                    return new ForStackManipulation((value == null) ? NullConstant.INSTANCE : ConstantValue.Simple.wrap(value).toStackManipulation());
                }
                
                public StackManipulation resolveRead() {
                    return this.stackManipulation;
                }
                
                public StackManipulation resolveWrite() {
                    throw new IllegalStateException("Cannot write to constant value: " + this.stackManipulation);
                }
                
                public StackManipulation resolveIncrement(final int value) {
                    throw new IllegalStateException("Cannot write to constant value: " + this.stackManipulation);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.stackManipulation.equals(((ForStackManipulation)o).stackManipulation));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.stackManipulation.hashCode();
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class Writable implements Target
                {
                    private final StackManipulation read;
                    private final StackManipulation write;
                    
                    public Writable(final StackManipulation read, final StackManipulation write) {
                        this.read = read;
                        this.write = write;
                    }
                    
                    public StackManipulation resolveRead() {
                        return this.read;
                    }
                    
                    public StackManipulation resolveWrite() {
                        return this.write;
                    }
                    
                    public StackManipulation resolveIncrement(final int value) {
                        throw new IllegalStateException("Cannot increment mutable constant value: " + this.write);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.read.equals(((Writable)o).read) && this.write.equals(((Writable)o).write));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.read.hashCode()) * 31 + this.write.hashCode();
                    }
                }
            }
        }
    }
    
    public interface ArgumentHandler
    {
        public static final int THIS_REFERENCE = 0;
        
        int argument(final int p0);
        
        int exit();
        
        int enter();
        
        int named(final String p0);
        
        int returned();
        
        int thrown();
        
        public enum Factory
        {
            SIMPLE {
                @Override
                protected ForInstrumentedMethod resolve(final MethodDescription instrumentedMethod, final TypeDefinition enterType, final TypeDefinition exitType, final SortedMap<String, TypeDefinition> namedTypes) {
                    return new ForInstrumentedMethod.Default.Simple(instrumentedMethod, exitType, namedTypes, enterType);
                }
            }, 
            COPYING {
                @Override
                protected ForInstrumentedMethod resolve(final MethodDescription instrumentedMethod, final TypeDefinition enterType, final TypeDefinition exitType, final SortedMap<String, TypeDefinition> namedTypes) {
                    return new ForInstrumentedMethod.Default.Copying(instrumentedMethod, exitType, namedTypes, enterType);
                }
            };
            
            protected abstract ForInstrumentedMethod resolve(final MethodDescription p0, final TypeDefinition p1, final TypeDefinition p2, final SortedMap<String, TypeDefinition> p3);
        }
        
        public interface ForInstrumentedMethod extends ArgumentHandler
        {
            int prepare(final MethodVisitor p0);
            
            ForAdvice bindEnter(final MethodDescription p0);
            
            ForAdvice bindExit(final MethodDescription p0, final boolean p1);
            
            boolean isCopyingArguments();
            
            List<TypeDescription> getNamedTypes();
            
            public abstract static class Default implements ForInstrumentedMethod
            {
                protected final MethodDescription instrumentedMethod;
                protected final TypeDefinition exitType;
                protected final SortedMap<String, TypeDefinition> namedTypes;
                protected final TypeDefinition enterType;
                
                protected Default(final MethodDescription instrumentedMethod, final TypeDefinition exitType, final SortedMap<String, TypeDefinition> namedTypes, final TypeDefinition enterType) {
                    this.instrumentedMethod = instrumentedMethod;
                    this.namedTypes = namedTypes;
                    this.exitType = exitType;
                    this.enterType = enterType;
                }
                
                public int exit() {
                    return this.instrumentedMethod.getStackSize();
                }
                
                public int named(final String name) {
                    return this.instrumentedMethod.getStackSize() + this.exitType.getStackSize().getSize() + StackSize.of(this.namedTypes.headMap(name).values());
                }
                
                public int enter() {
                    return this.instrumentedMethod.getStackSize() + this.exitType.getStackSize().getSize() + StackSize.of(this.namedTypes.values());
                }
                
                public int returned() {
                    return this.instrumentedMethod.getStackSize() + this.exitType.getStackSize().getSize() + StackSize.of(this.namedTypes.values()) + this.enterType.getStackSize().getSize();
                }
                
                public int thrown() {
                    return this.instrumentedMethod.getStackSize() + this.exitType.getStackSize().getSize() + StackSize.of(this.namedTypes.values()) + this.enterType.getStackSize().getSize() + this.instrumentedMethod.getReturnType().getStackSize().getSize();
                }
                
                public ForAdvice bindEnter(final MethodDescription adviceMethod) {
                    return new ForAdvice.Default.ForMethodEnter(this.instrumentedMethod, adviceMethod, this.exitType, this.namedTypes);
                }
                
                public ForAdvice bindExit(final MethodDescription adviceMethod, final boolean skipThrowable) {
                    return new ForAdvice.Default.ForMethodExit(this.instrumentedMethod, adviceMethod, this.exitType, this.namedTypes, this.enterType, skipThrowable ? StackSize.ZERO : StackSize.SINGLE);
                }
                
                public List<TypeDescription> getNamedTypes() {
                    final List<TypeDescription> namedTypes = new ArrayList<TypeDescription>(this.namedTypes.size());
                    for (final TypeDefinition typeDefinition : this.namedTypes.values()) {
                        namedTypes.add(typeDefinition.asErasure());
                    }
                    return namedTypes;
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected static class Simple extends Default
                {
                    protected Simple(final MethodDescription instrumentedMethod, final TypeDefinition exitType, final SortedMap<String, TypeDefinition> namedTypes, final TypeDefinition enterType) {
                        super(instrumentedMethod, exitType, namedTypes, enterType);
                    }
                    
                    public int argument(final int offset) {
                        return (offset < this.instrumentedMethod.getStackSize()) ? offset : (offset + this.exitType.getStackSize().getSize() + StackSize.of(this.namedTypes.values()) + this.enterType.getStackSize().getSize());
                    }
                    
                    public boolean isCopyingArguments() {
                        return false;
                    }
                    
                    public int prepare(final MethodVisitor methodVisitor) {
                        return 0;
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass());
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected static class Copying extends Default
                {
                    protected Copying(final MethodDescription instrumentedMethod, final TypeDefinition exitType, final SortedMap<String, TypeDefinition> namedTypes, final TypeDefinition enterType) {
                        super(instrumentedMethod, exitType, namedTypes, enterType);
                    }
                    
                    public int argument(final int offset) {
                        return this.instrumentedMethod.getStackSize() + this.exitType.getStackSize().getSize() + StackSize.of(this.namedTypes.values()) + this.enterType.getStackSize().getSize() + offset;
                    }
                    
                    public boolean isCopyingArguments() {
                        return true;
                    }
                    
                    public int prepare(final MethodVisitor methodVisitor) {
                        StackSize stackSize;
                        if (!this.instrumentedMethod.isStatic()) {
                            methodVisitor.visitVarInsn(25, 0);
                            methodVisitor.visitVarInsn(58, this.instrumentedMethod.getStackSize() + this.exitType.getStackSize().getSize() + StackSize.of(this.namedTypes.values()) + this.enterType.getStackSize().getSize());
                            stackSize = StackSize.SINGLE;
                        }
                        else {
                            stackSize = StackSize.ZERO;
                        }
                        for (final ParameterDescription parameterDescription : this.instrumentedMethod.getParameters()) {
                            final ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type type = ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(parameterDescription.getType().asErasure().getDescriptor());
                            methodVisitor.visitVarInsn(type.getOpcode(21), parameterDescription.getOffset());
                            methodVisitor.visitVarInsn(type.getOpcode(54), this.instrumentedMethod.getStackSize() + this.exitType.getStackSize().getSize() + StackSize.of(this.namedTypes.values()) + this.enterType.getStackSize().getSize() + parameterDescription.getOffset());
                            stackSize = stackSize.maximum(parameterDescription.getType().getStackSize());
                        }
                        return stackSize.getSize();
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass());
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode();
                    }
                }
            }
        }
        
        public interface ForAdvice extends ArgumentHandler
        {
            int mapped(final int p0);
            
            public abstract static class Default implements ForAdvice
            {
                protected final MethodDescription instrumentedMethod;
                protected final MethodDescription adviceMethod;
                protected final TypeDefinition exitType;
                protected final SortedMap<String, TypeDefinition> namedTypes;
                
                protected Default(final MethodDescription instrumentedMethod, final MethodDescription adviceMethod, final TypeDefinition exitType, final SortedMap<String, TypeDefinition> namedTypes) {
                    this.instrumentedMethod = instrumentedMethod;
                    this.adviceMethod = adviceMethod;
                    this.exitType = exitType;
                    this.namedTypes = namedTypes;
                }
                
                public int argument(final int offset) {
                    return offset;
                }
                
                public int exit() {
                    return this.instrumentedMethod.getStackSize();
                }
                
                public int named(final String name) {
                    return this.instrumentedMethod.getStackSize() + this.exitType.getStackSize().getSize() + StackSize.of(this.namedTypes.headMap(name).values());
                }
                
                public int enter() {
                    return this.instrumentedMethod.getStackSize() + this.exitType.getStackSize().getSize() + StackSize.of(this.namedTypes.values());
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected static class ForMethodEnter extends Default
                {
                    protected ForMethodEnter(final MethodDescription instrumentedMethod, final MethodDescription adviceMethod, final TypeDefinition exitType, final SortedMap<String, TypeDefinition> namedTypes) {
                        super(instrumentedMethod, adviceMethod, exitType, namedTypes);
                    }
                    
                    public int returned() {
                        throw new IllegalStateException("Cannot resolve the return value offset during enter advice");
                    }
                    
                    public int thrown() {
                        throw new IllegalStateException("Cannot resolve the thrown value offset during enter advice");
                    }
                    
                    public int mapped(final int offset) {
                        return this.instrumentedMethod.getStackSize() + this.exitType.getStackSize().getSize() + StackSize.of(this.namedTypes.values()) - this.adviceMethod.getStackSize() + offset;
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass());
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected static class ForMethodExit extends Default
                {
                    private final TypeDefinition enterType;
                    private final StackSize throwableSize;
                    
                    protected ForMethodExit(final MethodDescription instrumentedMethod, final MethodDescription adviceMethod, final TypeDefinition exitType, final SortedMap<String, TypeDefinition> namedTypes, final TypeDefinition enterType, final StackSize throwableSize) {
                        super(instrumentedMethod, adviceMethod, exitType, namedTypes);
                        this.enterType = enterType;
                        this.throwableSize = throwableSize;
                    }
                    
                    public int returned() {
                        return this.instrumentedMethod.getStackSize() + this.exitType.getStackSize().getSize() + StackSize.of(this.namedTypes.values()) + this.enterType.getStackSize().getSize();
                    }
                    
                    public int thrown() {
                        return this.instrumentedMethod.getStackSize() + this.exitType.getStackSize().getSize() + StackSize.of(this.namedTypes.values()) + this.enterType.getStackSize().getSize() + this.instrumentedMethod.getReturnType().getStackSize().getSize();
                    }
                    
                    public int mapped(final int offset) {
                        return this.instrumentedMethod.getStackSize() + this.exitType.getStackSize().getSize() + StackSize.of(this.namedTypes.values()) + this.enterType.getStackSize().getSize() + this.instrumentedMethod.getReturnType().getStackSize().getSize() + this.throwableSize.getSize() - this.adviceMethod.getStackSize() + offset;
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.throwableSize.equals(((ForMethodExit)o).throwableSize) && this.enterType.equals(((ForMethodExit)o).enterType));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.enterType.hashCode()) * 31 + this.throwableSize.hashCode();
                    }
                }
            }
        }
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @java.lang.annotation.Target({ ElementType.PARAMETER })
    public @interface Thrown {
        boolean readOnly() default true;
        
        Assigner.Typing typing() default Assigner.Typing.DYNAMIC;
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @java.lang.annotation.Target({ ElementType.METHOD })
    public @interface OnMethodExit {
        Class<?> repeatOn() default void.class;
        
        int repeatOnIndex() default -1;
        
        Class<? extends Throwable> onThrowable() default NoExceptionHandler.class;
        
        boolean backupArguments() default true;
        
        boolean inline() default true;
        
        Class<? extends Throwable> suppress() default NoExceptionHandler.class;
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @java.lang.annotation.Target({ ElementType.PARAMETER })
    public @interface Return {
        boolean readOnly() default true;
        
        Assigner.Typing typing() default Assigner.Typing.STATIC;
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @java.lang.annotation.Target({ ElementType.PARAMETER })
    public @interface Local {
        String value();
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @java.lang.annotation.Target({ ElementType.PARAMETER })
    public @interface Exit {
        boolean readOnly() default true;
        
        Assigner.Typing typing() default Assigner.Typing.STATIC;
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @java.lang.annotation.Target({ ElementType.PARAMETER })
    public @interface Enter {
        boolean readOnly() default true;
        
        Assigner.Typing typing() default Assigner.Typing.STATIC;
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @java.lang.annotation.Target({ ElementType.PARAMETER })
    public @interface StubValue {
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @java.lang.annotation.Target({ ElementType.PARAMETER })
    public @interface Unused {
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @java.lang.annotation.Target({ ElementType.PARAMETER })
    public @interface SelfCallHandle {
        boolean bound() default true;
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @java.lang.annotation.Target({ ElementType.PARAMETER })
    public @interface Origin {
        public static final String DEFAULT = "";
        
        String value() default "";
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @java.lang.annotation.Target({ ElementType.PARAMETER })
    public @interface FieldSetterHandle {
        String value() default "";
        
        Class<?> declaringType() default void.class;
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @java.lang.annotation.Target({ ElementType.PARAMETER })
    public @interface FieldGetterHandle {
        String value() default "";
        
        Class<?> declaringType() default void.class;
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @java.lang.annotation.Target({ ElementType.PARAMETER })
    public @interface FieldValue {
        String value() default "";
        
        Class<?> declaringType() default void.class;
        
        boolean readOnly() default true;
        
        Assigner.Typing typing() default Assigner.Typing.STATIC;
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @java.lang.annotation.Target({ ElementType.PARAMETER })
    public @interface AllArguments {
        boolean readOnly() default true;
        
        Assigner.Typing typing() default Assigner.Typing.STATIC;
        
        boolean includeSelf() default false;
        
        boolean nullIfEmpty() default false;
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @java.lang.annotation.Target({ ElementType.PARAMETER })
    public @interface This {
        boolean readOnly() default true;
        
        Assigner.Typing typing() default Assigner.Typing.STATIC;
        
        boolean optional() default false;
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @java.lang.annotation.Target({ ElementType.PARAMETER })
    public @interface Argument {
        int value();
        
        boolean readOnly() default true;
        
        Assigner.Typing typing() default Assigner.Typing.STATIC;
        
        boolean optional() default false;
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @java.lang.annotation.Target({ ElementType.METHOD })
    public @interface OnMethodEnter {
        Class<?> skipOn() default void.class;
        
        int skipOnIndex() default -1;
        
        boolean prependLineNumber() default true;
        
        boolean inline() default true;
        
        Class<? extends Throwable> suppress() default NoExceptionHandler.class;
    }
    
    public interface PostProcessor
    {
        StackManipulation resolve(final TypeDescription p0, final MethodDescription p1, final Assigner p2, final ArgumentHandler p3, final StackMapFrameHandler.ForPostProcessor p4, final StackManipulation p5);
        
        public enum NoOp implements PostProcessor, Factory
        {
            INSTANCE;
            
            public StackManipulation resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final ArgumentHandler argumentHandler, final StackMapFrameHandler.ForPostProcessor stackMapFrameHandler, final StackManipulation exceptionHandler) {
                return StackManipulation.Trivial.INSTANCE;
            }
            
            public PostProcessor make(final MethodDescription.InDefinedShape advice, final boolean exit) {
                return this;
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Compound implements PostProcessor
        {
            private final List<PostProcessor> postProcessors;
            
            protected Compound(final List<PostProcessor> postProcessors) {
                this.postProcessors = postProcessors;
            }
            
            public StackManipulation resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final ArgumentHandler argumentHandler, final StackMapFrameHandler.ForPostProcessor stackMapFrameHandler, final StackManipulation exceptionHandler) {
                final List<StackManipulation> stackManipulations = new ArrayList<StackManipulation>(this.postProcessors.size());
                for (final PostProcessor postProcessor : this.postProcessors) {
                    stackManipulations.add(postProcessor.resolve(instrumentedType, instrumentedMethod, assigner, argumentHandler, stackMapFrameHandler, exceptionHandler));
                }
                return new StackManipulation.Compound(stackManipulations);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.postProcessors.equals(((Compound)o).postProcessors));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.postProcessors.hashCode();
            }
        }
        
        public interface Factory
        {
            PostProcessor make(final MethodDescription.InDefinedShape p0, final boolean p1);
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Compound implements Factory
            {
                private final List<Factory> factories;
                
                public Compound(final Factory... factory) {
                    this(Arrays.asList(factory));
                }
                
                public Compound(final List<? extends Factory> factories) {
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
                
                public PostProcessor make(final MethodDescription.InDefinedShape advice, final boolean exit) {
                    final List<PostProcessor> postProcessors = new ArrayList<PostProcessor>(this.factories.size());
                    for (final Factory factory : this.factories) {
                        postProcessors.add(factory.make(advice, exit));
                    }
                    return new PostProcessor.Compound(postProcessors);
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
    
    public interface StackMapFrameHandler
    {
        void translateFrame(final MethodVisitor p0, final int p1, final int p2, @MaybeNull final Object[] p3, final int p4, @MaybeNull final Object[] p5);
        
        void injectReturnFrame(final MethodVisitor p0);
        
        void injectExceptionFrame(final MethodVisitor p0);
        
        void injectCompletionFrame(final MethodVisitor p0);
        
        public enum NoOp implements ForInstrumentedMethod, ForAdvice
        {
            INSTANCE;
            
            public ForAdvice bindEnter(final MethodDescription.InDefinedShape adviceMethod) {
                return this;
            }
            
            public ForAdvice bindExit(final MethodDescription.InDefinedShape adviceMethod) {
                return this;
            }
            
            public int getReaderHint() {
                return 4;
            }
            
            public void translateFrame(final MethodVisitor methodVisitor, final int type, final int localVariableLength, @MaybeNull final Object[] localVariable, final int stackSize, @MaybeNull final Object[] stack) {
            }
            
            public void injectReturnFrame(final MethodVisitor methodVisitor) {
            }
            
            public void injectExceptionFrame(final MethodVisitor methodVisitor) {
            }
            
            public void injectCompletionFrame(final MethodVisitor methodVisitor) {
            }
            
            public void injectInitializationFrame(final MethodVisitor methodVisitor) {
            }
            
            public void injectStartFrame(final MethodVisitor methodVisitor) {
            }
            
            public void injectPostCompletionFrame(final MethodVisitor methodVisitor) {
            }
            
            public void injectIntermediateFrame(final MethodVisitor methodVisitor, final List<? extends TypeDescription> stack) {
            }
        }
        
        public abstract static class Default implements ForInstrumentedMethod
        {
            protected static final Object[] EMPTY;
            protected final TypeDescription instrumentedType;
            protected final MethodDescription instrumentedMethod;
            protected final List<? extends TypeDescription> initialTypes;
            protected final List<? extends TypeDescription> latentTypes;
            protected final List<? extends TypeDescription> preMethodTypes;
            protected final List<? extends TypeDescription> postMethodTypes;
            protected final boolean expandFrames;
            protected int currentFrameDivergence;
            
            protected Default(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final List<? extends TypeDescription> initialTypes, final List<? extends TypeDescription> latentTypes, final List<? extends TypeDescription> preMethodTypes, final List<? extends TypeDescription> postMethodTypes, final boolean expandFrames) {
                this.instrumentedType = instrumentedType;
                this.instrumentedMethod = instrumentedMethod;
                this.initialTypes = initialTypes;
                this.latentTypes = latentTypes;
                this.preMethodTypes = preMethodTypes;
                this.postMethodTypes = postMethodTypes;
                this.expandFrames = expandFrames;
            }
            
            protected static ForInstrumentedMethod of(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final List<? extends TypeDescription> initialTypes, final List<? extends TypeDescription> latentTypes, final List<? extends TypeDescription> preMethodTypes, final List<? extends TypeDescription> postMethodTypes, final boolean exitAdvice, final boolean copyArguments, final ClassFileVersion classFileVersion, final int writerFlags, final int readerFlags) {
                if ((writerFlags & 0x2) != 0x0 || classFileVersion.isLessThan(ClassFileVersion.JAVA_V6)) {
                    return NoOp.INSTANCE;
                }
                if (!exitAdvice && initialTypes.isEmpty()) {
                    return new Trivial(instrumentedType, instrumentedMethod, latentTypes, (readerFlags & 0x8) != 0x0);
                }
                if (copyArguments) {
                    return new WithPreservedArguments.WithArgumentCopy(instrumentedType, instrumentedMethod, initialTypes, latentTypes, preMethodTypes, postMethodTypes, (readerFlags & 0x8) != 0x0);
                }
                return new WithPreservedArguments.WithoutArgumentCopy(instrumentedType, instrumentedMethod, initialTypes, latentTypes, preMethodTypes, postMethodTypes, (readerFlags & 0x8) != 0x0, !instrumentedMethod.isConstructor());
            }
            
            public StackMapFrameHandler.ForAdvice bindEnter(final MethodDescription.InDefinedShape adviceMethod) {
                return new ForAdvice(adviceMethod, this.initialTypes, this.latentTypes, this.preMethodTypes, TranslationMode.ENTER, this.instrumentedMethod.isConstructor() ? Initialization.UNITIALIZED : Initialization.INITIALIZED);
            }
            
            public int getReaderHint() {
                return this.expandFrames ? 8 : 0;
            }
            
            protected void translateFrame(final MethodVisitor methodVisitor, final TranslationMode translationMode, final MethodDescription methodDescription, final List<? extends TypeDescription> additionalTypes, final int type, int localVariableLength, @MaybeNull Object[] localVariable, final int stackSize, @MaybeNull final Object[] stack) {
                switch (type) {
                    case 3:
                    case 4: {
                        break;
                    }
                    case 1: {
                        this.currentFrameDivergence += localVariableLength;
                        break;
                    }
                    case 2: {
                        this.currentFrameDivergence -= localVariableLength;
                        if (this.currentFrameDivergence < 0) {
                            throw new IllegalStateException(methodDescription + " dropped " + Math.abs(this.currentFrameDivergence) + " implicit frames");
                        }
                        break;
                    }
                    case -1:
                    case 0: {
                        if (methodDescription.getParameters().size() + (methodDescription.isStatic() ? 0 : 1) > localVariableLength) {
                            throw new IllegalStateException("Inconsistent frame length for " + methodDescription + ": " + localVariableLength);
                        }
                        int offset;
                        if (methodDescription.isStatic()) {
                            offset = 0;
                        }
                        else {
                            if (!translationMode.isPossibleThisFrameValue(this.instrumentedType, this.instrumentedMethod, localVariable[0])) {
                                throw new IllegalStateException(methodDescription + " is inconsistent for 'this' reference: " + localVariable[0]);
                            }
                            offset = 1;
                        }
                        for (int index = 0; index < methodDescription.getParameters().size(); ++index) {
                            if (!Initialization.INITIALIZED.toFrame(methodDescription.getParameters().get(index).getType().asErasure()).equals(localVariable[index + offset])) {
                                throw new IllegalStateException(methodDescription + " is inconsistent at " + index + ": " + localVariable[index + offset]);
                            }
                        }
                        final Object[] translated = new Object[localVariableLength - (methodDescription.isStatic() ? 0 : 1) - methodDescription.getParameters().size() + (this.instrumentedMethod.isStatic() ? 0 : 1) + this.instrumentedMethod.getParameters().size() + additionalTypes.size()];
                        int index2 = translationMode.copy(this.instrumentedType, this.instrumentedMethod, methodDescription, localVariable, translated);
                        for (final TypeDescription typeDescription : additionalTypes) {
                            translated[index2++] = Initialization.INITIALIZED.toFrame(typeDescription);
                        }
                        if (translated.length != index2) {
                            System.arraycopy(localVariable, methodDescription.getParameters().size() + (methodDescription.isStatic() ? 0 : 1), translated, index2, translated.length - index2);
                        }
                        localVariableLength = translated.length;
                        localVariable = translated;
                        this.currentFrameDivergence = translated.length - index2;
                        break;
                    }
                    default: {
                        throw new IllegalArgumentException("Unexpected frame type: " + type);
                    }
                }
                methodVisitor.visitFrame(type, localVariableLength, localVariable, stackSize, stack);
            }
            
            protected void injectFullFrame(final MethodVisitor methodVisitor, final Initialization initialization, final List<? extends TypeDescription> typesInArray, final List<? extends TypeDescription> typesOnStack) {
                final Object[] localVariable = new Object[this.instrumentedMethod.getParameters().size() + (this.instrumentedMethod.isStatic() ? 0 : 1) + typesInArray.size()];
                int index = 0;
                if (!this.instrumentedMethod.isStatic()) {
                    localVariable[index++] = initialization.toFrame(this.instrumentedType);
                }
                for (final TypeDescription typeDescription : this.instrumentedMethod.getParameters().asTypeList().asErasures()) {
                    localVariable[index++] = Initialization.INITIALIZED.toFrame(typeDescription);
                }
                for (final TypeDescription typeDescription : typesInArray) {
                    localVariable[index++] = Initialization.INITIALIZED.toFrame(typeDescription);
                }
                index = 0;
                final Object[] stackType = new Object[typesOnStack.size()];
                for (final TypeDescription typeDescription2 : typesOnStack) {
                    stackType[index++] = Initialization.INITIALIZED.toFrame(typeDescription2);
                }
                methodVisitor.visitFrame(this.expandFrames ? -1 : 0, localVariable.length, localVariable, stackType.length, stackType);
                this.currentFrameDivergence = 0;
            }
            
            static {
                EMPTY = new Object[0];
            }
            
            protected enum TranslationMode
            {
                COPY {
                    @Override
                    protected int copy(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final MethodDescription methodDescription, final Object[] localVariable, final Object[] translated) {
                        final int length = instrumentedMethod.getParameters().size() + (instrumentedMethod.isStatic() ? 0 : 1);
                        System.arraycopy(localVariable, 0, translated, 0, length);
                        return length;
                    }
                    
                    @Override
                    protected boolean isPossibleThisFrameValue(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Object frame) {
                        return (instrumentedMethod.isConstructor() && Opcodes.UNINITIALIZED_THIS.equals(frame)) || Initialization.INITIALIZED.toFrame(instrumentedType).equals(frame);
                    }
                }, 
                ENTER {
                    @Override
                    protected int copy(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final MethodDescription methodDescription, final Object[] localVariable, final Object[] translated) {
                        int index = 0;
                        if (!instrumentedMethod.isStatic()) {
                            translated[index++] = (instrumentedMethod.isConstructor() ? Opcodes.UNINITIALIZED_THIS : Initialization.INITIALIZED.toFrame(instrumentedType));
                        }
                        for (final TypeDescription typeDescription : instrumentedMethod.getParameters().asTypeList().asErasures()) {
                            translated[index++] = Initialization.INITIALIZED.toFrame(typeDescription);
                        }
                        return index;
                    }
                    
                    @Override
                    protected boolean isPossibleThisFrameValue(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Object frame) {
                        return instrumentedMethod.isConstructor() ? Opcodes.UNINITIALIZED_THIS.equals(frame) : Initialization.INITIALIZED.toFrame(instrumentedType).equals(frame);
                    }
                }, 
                EXIT {
                    @Override
                    protected int copy(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final MethodDescription methodDescription, final Object[] localVariable, final Object[] translated) {
                        int index = 0;
                        if (!instrumentedMethod.isStatic()) {
                            translated[index++] = Initialization.INITIALIZED.toFrame(instrumentedType);
                        }
                        for (final TypeDescription typeDescription : instrumentedMethod.getParameters().asTypeList().asErasures()) {
                            translated[index++] = Initialization.INITIALIZED.toFrame(typeDescription);
                        }
                        return index;
                    }
                    
                    @Override
                    protected boolean isPossibleThisFrameValue(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Object frame) {
                        return Initialization.INITIALIZED.toFrame(instrumentedType).equals(frame);
                    }
                };
                
                protected abstract int copy(final TypeDescription p0, final MethodDescription p1, final MethodDescription p2, final Object[] p3, final Object[] p4);
                
                protected abstract boolean isPossibleThisFrameValue(final TypeDescription p0, final MethodDescription p1, final Object p2);
            }
            
            protected enum Initialization
            {
                UNITIALIZED {
                    @Override
                    protected Object toFrame(final TypeDescription typeDescription) {
                        if (typeDescription.isPrimitive()) {
                            throw new IllegalArgumentException("Cannot assume primitive uninitialized value: " + typeDescription);
                        }
                        return Opcodes.UNINITIALIZED_THIS;
                    }
                }, 
                INITIALIZED {
                    @Override
                    protected Object toFrame(final TypeDescription typeDescription) {
                        if (typeDescription.represents(Boolean.TYPE) || typeDescription.represents(Byte.TYPE) || typeDescription.represents(Short.TYPE) || typeDescription.represents(Character.TYPE) || typeDescription.represents(Integer.TYPE)) {
                            return Opcodes.INTEGER;
                        }
                        if (typeDescription.represents(Long.TYPE)) {
                            return Opcodes.LONG;
                        }
                        if (typeDescription.represents(Float.TYPE)) {
                            return Opcodes.FLOAT;
                        }
                        if (typeDescription.represents(Double.TYPE)) {
                            return Opcodes.DOUBLE;
                        }
                        return typeDescription.getInternalName();
                    }
                };
                
                protected abstract Object toFrame(final TypeDescription p0);
            }
            
            protected static class Trivial extends Default
            {
                protected Trivial(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final List<? extends TypeDescription> latentTypes, final boolean expandFrames) {
                    super(instrumentedType, instrumentedMethod, Collections.emptyList(), latentTypes, Collections.emptyList(), Collections.emptyList(), expandFrames);
                }
                
                public void translateFrame(final MethodVisitor methodVisitor, final int type, final int localVariableLength, @MaybeNull final Object[] localVariable, final int stackSize, @MaybeNull final Object[] stack) {
                    methodVisitor.visitFrame(type, localVariableLength, localVariable, stackSize, stack);
                }
                
                public StackMapFrameHandler.ForAdvice bindExit(final MethodDescription.InDefinedShape adviceMethod) {
                    throw new IllegalStateException("Did not expect exit advice " + adviceMethod + " for " + this.instrumentedMethod);
                }
                
                public void injectReturnFrame(final MethodVisitor methodVisitor) {
                    throw new IllegalStateException("Did not expect return frame for " + this.instrumentedMethod);
                }
                
                public void injectExceptionFrame(final MethodVisitor methodVisitor) {
                    throw new IllegalStateException("Did not expect exception frame for " + this.instrumentedMethod);
                }
                
                public void injectCompletionFrame(final MethodVisitor methodVisitor) {
                    throw new IllegalStateException("Did not expect completion frame for " + this.instrumentedMethod);
                }
                
                public void injectPostCompletionFrame(final MethodVisitor methodVisitor) {
                    throw new IllegalStateException("Did not expect post completion frame for " + this.instrumentedMethod);
                }
                
                public void injectInitializationFrame(final MethodVisitor methodVisitor) {
                }
                
                public void injectStartFrame(final MethodVisitor methodVisitor) {
                }
            }
            
            protected abstract static class WithPreservedArguments extends Default
            {
                protected boolean allowCompactCompletionFrame;
                
                protected WithPreservedArguments(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final List<? extends TypeDescription> initialTypes, final List<? extends TypeDescription> latentTypes, final List<? extends TypeDescription> preMethodTypes, final List<? extends TypeDescription> postMethodTypes, final boolean expandFrames, final boolean allowCompactCompletionFrame) {
                    super(instrumentedType, instrumentedMethod, initialTypes, latentTypes, preMethodTypes, postMethodTypes, expandFrames);
                    this.allowCompactCompletionFrame = allowCompactCompletionFrame;
                }
                
                @SuppressFBWarnings(value = { "RC_REF_COMPARISON_BAD_PRACTICE" }, justification = "ASM models frames by reference identity.")
                @Override
                protected void translateFrame(final MethodVisitor methodVisitor, final TranslationMode translationMode, final MethodDescription methodDescription, final List<? extends TypeDescription> additionalTypes, final int type, final int localVariableLength, @MaybeNull final Object[] localVariable, final int stackSize, @MaybeNull final Object[] stack) {
                    if (type == 0 && localVariableLength > 0 && localVariable[0] != Opcodes.UNINITIALIZED_THIS) {
                        this.allowCompactCompletionFrame = true;
                    }
                    super.translateFrame(methodVisitor, translationMode, methodDescription, additionalTypes, type, localVariableLength, localVariable, stackSize, stack);
                }
                
                public StackMapFrameHandler.ForAdvice bindExit(final MethodDescription.InDefinedShape adviceMethod) {
                    return new ForAdvice(adviceMethod, CompoundList.of(this.initialTypes, this.preMethodTypes, this.postMethodTypes), Collections.emptyList(), Collections.emptyList(), TranslationMode.EXIT, Initialization.INITIALIZED);
                }
                
                public void injectReturnFrame(final MethodVisitor methodVisitor) {
                    if (!this.expandFrames && this.currentFrameDivergence == 0) {
                        if (this.instrumentedMethod.getReturnType().represents(Void.TYPE)) {
                            methodVisitor.visitFrame(3, WithPreservedArguments.EMPTY.length, WithPreservedArguments.EMPTY, WithPreservedArguments.EMPTY.length, WithPreservedArguments.EMPTY);
                        }
                        else {
                            methodVisitor.visitFrame(4, WithPreservedArguments.EMPTY.length, WithPreservedArguments.EMPTY, 1, new Object[] { Initialization.INITIALIZED.toFrame(this.instrumentedMethod.getReturnType().asErasure()) });
                        }
                    }
                    else {
                        this.injectFullFrame(methodVisitor, Initialization.INITIALIZED, CompoundList.of(this.initialTypes, this.preMethodTypes), this.instrumentedMethod.getReturnType().represents(Void.TYPE) ? Collections.emptyList() : Collections.singletonList(this.instrumentedMethod.getReturnType().asErasure()));
                    }
                }
                
                public void injectExceptionFrame(final MethodVisitor methodVisitor) {
                    if (!this.expandFrames && this.currentFrameDivergence == 0) {
                        methodVisitor.visitFrame(4, WithPreservedArguments.EMPTY.length, WithPreservedArguments.EMPTY, 1, new Object[] { ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(Throwable.class) });
                    }
                    else {
                        this.injectFullFrame(methodVisitor, Initialization.INITIALIZED, CompoundList.of(this.initialTypes, this.preMethodTypes), Collections.singletonList(TypeDescription.ForLoadedType.of(Throwable.class)));
                    }
                }
                
                public void injectCompletionFrame(final MethodVisitor methodVisitor) {
                    if (this.allowCompactCompletionFrame && !this.expandFrames && this.currentFrameDivergence == 0 && this.postMethodTypes.size() < 4) {
                        if (this.postMethodTypes.isEmpty()) {
                            methodVisitor.visitFrame(3, WithPreservedArguments.EMPTY.length, WithPreservedArguments.EMPTY, WithPreservedArguments.EMPTY.length, WithPreservedArguments.EMPTY);
                        }
                        else {
                            final Object[] local = new Object[this.postMethodTypes.size()];
                            int index = 0;
                            for (final TypeDescription typeDescription : this.postMethodTypes) {
                                local[index++] = Initialization.INITIALIZED.toFrame(typeDescription);
                            }
                            methodVisitor.visitFrame(1, local.length, local, WithPreservedArguments.EMPTY.length, WithPreservedArguments.EMPTY);
                        }
                    }
                    else {
                        this.injectFullFrame(methodVisitor, Initialization.INITIALIZED, CompoundList.of(this.initialTypes, this.preMethodTypes, this.postMethodTypes), Collections.emptyList());
                    }
                }
                
                public void injectPostCompletionFrame(final MethodVisitor methodVisitor) {
                    if (!this.expandFrames && this.currentFrameDivergence == 0) {
                        methodVisitor.visitFrame(3, WithPreservedArguments.EMPTY.length, WithPreservedArguments.EMPTY, WithPreservedArguments.EMPTY.length, WithPreservedArguments.EMPTY);
                    }
                    else {
                        this.injectFullFrame(methodVisitor, Initialization.INITIALIZED, CompoundList.of(this.initialTypes, this.preMethodTypes, this.postMethodTypes), Collections.emptyList());
                    }
                }
                
                public void injectInitializationFrame(final MethodVisitor methodVisitor) {
                    if (!this.initialTypes.isEmpty()) {
                        if (!this.expandFrames && this.initialTypes.size() < 4) {
                            final Object[] localVariable = new Object[this.initialTypes.size()];
                            int index = 0;
                            for (final TypeDescription typeDescription : this.initialTypes) {
                                localVariable[index++] = Initialization.INITIALIZED.toFrame(typeDescription);
                            }
                            methodVisitor.visitFrame(1, localVariable.length, localVariable, WithPreservedArguments.EMPTY.length, WithPreservedArguments.EMPTY);
                        }
                        else {
                            final Object[] localVariable = new Object[(this.instrumentedMethod.isStatic() ? 0 : 1) + this.instrumentedMethod.getParameters().size() + this.initialTypes.size()];
                            int index = 0;
                            if (this.instrumentedMethod.isConstructor()) {
                                localVariable[index++] = Opcodes.UNINITIALIZED_THIS;
                            }
                            else if (!this.instrumentedMethod.isStatic()) {
                                localVariable[index++] = Initialization.INITIALIZED.toFrame(this.instrumentedType);
                            }
                            for (final TypeDescription typeDescription : this.instrumentedMethod.getParameters().asTypeList().asErasures()) {
                                localVariable[index++] = Initialization.INITIALIZED.toFrame(typeDescription);
                            }
                            for (final TypeDescription typeDescription : this.initialTypes) {
                                localVariable[index++] = Initialization.INITIALIZED.toFrame(typeDescription);
                            }
                            methodVisitor.visitFrame(this.expandFrames ? -1 : 0, localVariable.length, localVariable, WithPreservedArguments.EMPTY.length, WithPreservedArguments.EMPTY);
                        }
                    }
                }
                
                protected static class WithoutArgumentCopy extends WithPreservedArguments
                {
                    protected WithoutArgumentCopy(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final List<? extends TypeDescription> initialTypes, final List<? extends TypeDescription> latentTypes, final List<? extends TypeDescription> preMethodTypes, final List<? extends TypeDescription> postMethodTypes, final boolean expandFrames, final boolean allowCompactCompletionFrame) {
                        super(instrumentedType, instrumentedMethod, initialTypes, latentTypes, preMethodTypes, postMethodTypes, expandFrames, allowCompactCompletionFrame);
                    }
                    
                    public void injectStartFrame(final MethodVisitor methodVisitor) {
                    }
                    
                    public void translateFrame(final MethodVisitor methodVisitor, final int type, final int localVariableLength, @MaybeNull final Object[] localVariable, final int stackSize, @MaybeNull final Object[] stack) {
                        this.translateFrame(methodVisitor, TranslationMode.COPY, this.instrumentedMethod, CompoundList.of(this.initialTypes, this.preMethodTypes), type, localVariableLength, localVariable, stackSize, stack);
                    }
                }
                
                protected static class WithArgumentCopy extends WithPreservedArguments
                {
                    protected WithArgumentCopy(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final List<? extends TypeDescription> initialTypes, final List<? extends TypeDescription> latentTypes, final List<? extends TypeDescription> preMethodTypes, final List<? extends TypeDescription> postMethodTypes, final boolean expandFrames) {
                        super(instrumentedType, instrumentedMethod, initialTypes, latentTypes, preMethodTypes, postMethodTypes, expandFrames, true);
                    }
                    
                    public void injectStartFrame(final MethodVisitor methodVisitor) {
                        if (!this.instrumentedMethod.isStatic() || !this.instrumentedMethod.getParameters().isEmpty()) {
                            if (!this.expandFrames && (this.instrumentedMethod.isStatic() ? 0 : 1) + this.instrumentedMethod.getParameters().size() < 4) {
                                final Object[] localVariable = new Object[(this.instrumentedMethod.isStatic() ? 0 : 1) + this.instrumentedMethod.getParameters().size()];
                                int index = 0;
                                if (this.instrumentedMethod.isConstructor()) {
                                    localVariable[index++] = Opcodes.UNINITIALIZED_THIS;
                                }
                                else if (!this.instrumentedMethod.isStatic()) {
                                    localVariable[index++] = Initialization.INITIALIZED.toFrame(this.instrumentedType);
                                }
                                for (final TypeDescription typeDescription : this.instrumentedMethod.getParameters().asTypeList().asErasures()) {
                                    localVariable[index++] = Initialization.INITIALIZED.toFrame(typeDescription);
                                }
                                methodVisitor.visitFrame(1, localVariable.length, localVariable, WithArgumentCopy.EMPTY.length, WithArgumentCopy.EMPTY);
                            }
                            else {
                                final Object[] localVariable = new Object[(this.instrumentedMethod.isStatic() ? 0 : 2) + this.instrumentedMethod.getParameters().size() * 2 + this.initialTypes.size() + this.preMethodTypes.size()];
                                int index = 0;
                                if (this.instrumentedMethod.isConstructor()) {
                                    localVariable[index++] = Opcodes.UNINITIALIZED_THIS;
                                }
                                else if (!this.instrumentedMethod.isStatic()) {
                                    localVariable[index++] = Initialization.INITIALIZED.toFrame(this.instrumentedType);
                                }
                                for (final TypeDescription typeDescription : this.instrumentedMethod.getParameters().asTypeList().asErasures()) {
                                    localVariable[index++] = Initialization.INITIALIZED.toFrame(typeDescription);
                                }
                                for (final TypeDescription typeDescription : this.initialTypes) {
                                    localVariable[index++] = Initialization.INITIALIZED.toFrame(typeDescription);
                                }
                                for (final TypeDescription typeDescription : this.preMethodTypes) {
                                    localVariable[index++] = Initialization.INITIALIZED.toFrame(typeDescription);
                                }
                                if (this.instrumentedMethod.isConstructor()) {
                                    localVariable[index++] = Opcodes.UNINITIALIZED_THIS;
                                }
                                else if (!this.instrumentedMethod.isStatic()) {
                                    localVariable[index++] = Initialization.INITIALIZED.toFrame(this.instrumentedType);
                                }
                                for (final TypeDescription typeDescription : this.instrumentedMethod.getParameters().asTypeList().asErasures()) {
                                    localVariable[index++] = Initialization.INITIALIZED.toFrame(typeDescription);
                                }
                                methodVisitor.visitFrame(this.expandFrames ? -1 : 0, localVariable.length, localVariable, WithArgumentCopy.EMPTY.length, WithArgumentCopy.EMPTY);
                            }
                        }
                        this.currentFrameDivergence = (this.instrumentedMethod.isStatic() ? 0 : 1) + this.instrumentedMethod.getParameters().size();
                    }
                    
                    @SuppressFBWarnings(value = { "RC_REF_COMPARISON_BAD_PRACTICE" }, justification = "ASM models frames by reference identity.")
                    public void translateFrame(final MethodVisitor methodVisitor, final int type, int localVariableLength, @MaybeNull Object[] localVariable, final int stackSize, @MaybeNull final Object[] stack) {
                        switch (type) {
                            case 3:
                            case 4: {
                                break;
                            }
                            case 1: {
                                this.currentFrameDivergence += localVariableLength;
                                break;
                            }
                            case 2: {
                                this.currentFrameDivergence -= localVariableLength;
                                break;
                            }
                            case -1:
                            case 0: {
                                final Object[] translated = new Object[localVariableLength + (this.instrumentedMethod.isStatic() ? 0 : 1) + this.instrumentedMethod.getParameters().size() + this.initialTypes.size() + this.preMethodTypes.size()];
                                int index = 0;
                                if (this.instrumentedMethod.isConstructor()) {
                                    Initialization initialization = Initialization.INITIALIZED;
                                    for (int variableIndex = 0; variableIndex < localVariableLength; ++variableIndex) {
                                        if (localVariable[variableIndex] == Opcodes.UNINITIALIZED_THIS) {
                                            initialization = Initialization.UNITIALIZED;
                                            break;
                                        }
                                    }
                                    translated[index++] = initialization.toFrame(this.instrumentedType);
                                }
                                else if (!this.instrumentedMethod.isStatic()) {
                                    translated[index++] = Initialization.INITIALIZED.toFrame(this.instrumentedType);
                                }
                                for (final TypeDescription typeDescription : this.instrumentedMethod.getParameters().asTypeList().asErasures()) {
                                    translated[index++] = Initialization.INITIALIZED.toFrame(typeDescription);
                                }
                                for (final TypeDescription typeDescription : this.initialTypes) {
                                    translated[index++] = Initialization.INITIALIZED.toFrame(typeDescription);
                                }
                                for (final TypeDescription typeDescription : this.preMethodTypes) {
                                    translated[index++] = Initialization.INITIALIZED.toFrame(typeDescription);
                                }
                                if (localVariableLength > 0) {
                                    System.arraycopy(localVariable, 0, translated, index, localVariableLength);
                                }
                                localVariableLength = translated.length;
                                localVariable = translated;
                                this.currentFrameDivergence = localVariableLength;
                                break;
                            }
                            default: {
                                throw new IllegalArgumentException("Unexpected frame type: " + type);
                            }
                        }
                        if (this.instrumentedMethod.isConstructor() && this.currentFrameDivergence < this.instrumentedMethod.getStackSize()) {
                            throw new IllegalStateException(this.instrumentedMethod + " dropped implicit 'this' frame");
                        }
                        methodVisitor.visitFrame(type, localVariableLength, localVariable, stackSize, stack);
                    }
                }
            }
            
            protected class ForAdvice implements StackMapFrameHandler.ForAdvice
            {
                protected final MethodDescription.InDefinedShape adviceMethod;
                protected final List<? extends TypeDescription> startTypes;
                private final List<? extends TypeDescription> intermediateTypes;
                protected final List<? extends TypeDescription> endTypes;
                protected final TranslationMode translationMode;
                private final Initialization initialization;
                private boolean intermedate;
                
                protected ForAdvice(final MethodDescription.InDefinedShape adviceMethod, final List<? extends TypeDescription> startTypes, final List<? extends TypeDescription> intermediateTypes, final List<? extends TypeDescription> endTypes, final TranslationMode translationMode, final Initialization initialization) {
                    this.adviceMethod = adviceMethod;
                    this.startTypes = startTypes;
                    this.intermediateTypes = intermediateTypes;
                    this.endTypes = endTypes;
                    this.translationMode = translationMode;
                    this.initialization = initialization;
                    this.intermedate = false;
                }
                
                public void translateFrame(final MethodVisitor methodVisitor, final int type, final int localVariableLength, @MaybeNull final Object[] localVariable, final int stackSize, @MaybeNull final Object[] stack) {
                    Default.this.translateFrame(methodVisitor, this.translationMode, this.adviceMethod, this.startTypes, type, localVariableLength, localVariable, stackSize, stack);
                }
                
                public void injectReturnFrame(final MethodVisitor methodVisitor) {
                    if (!Default.this.expandFrames && Default.this.currentFrameDivergence == 0) {
                        if (this.adviceMethod.getReturnType().represents(Void.TYPE)) {
                            methodVisitor.visitFrame(3, Default.EMPTY.length, Default.EMPTY, Default.EMPTY.length, Default.EMPTY);
                        }
                        else {
                            methodVisitor.visitFrame(4, Default.EMPTY.length, Default.EMPTY, 1, new Object[] { Initialization.INITIALIZED.toFrame(this.adviceMethod.getReturnType().asErasure()) });
                        }
                    }
                    else {
                        Default.this.injectFullFrame(methodVisitor, this.initialization, this.startTypes, this.adviceMethod.getReturnType().represents(Void.TYPE) ? Collections.emptyList() : Collections.singletonList(this.adviceMethod.getReturnType().asErasure()));
                    }
                }
                
                public void injectExceptionFrame(final MethodVisitor methodVisitor) {
                    if (!Default.this.expandFrames && Default.this.currentFrameDivergence == 0) {
                        methodVisitor.visitFrame(4, Default.EMPTY.length, Default.EMPTY, 1, new Object[] { ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(Throwable.class) });
                    }
                    else {
                        Default.this.injectFullFrame(methodVisitor, this.initialization, this.startTypes, Collections.singletonList(TypeDescription.ForLoadedType.of(Throwable.class)));
                    }
                }
                
                public void injectCompletionFrame(final MethodVisitor methodVisitor) {
                    if (Default.this.expandFrames) {
                        Default.this.injectFullFrame(methodVisitor, this.initialization, CompoundList.of(this.startTypes, this.endTypes), Collections.emptyList());
                    }
                    else if (Default.this.currentFrameDivergence == 0 && (this.intermedate || this.endTypes.size() < 4)) {
                        if (this.intermedate || this.endTypes.isEmpty()) {
                            methodVisitor.visitFrame(3, Default.EMPTY.length, Default.EMPTY, Default.EMPTY.length, Default.EMPTY);
                        }
                        else {
                            final Object[] local = new Object[this.endTypes.size()];
                            int index = 0;
                            for (final TypeDescription typeDescription : this.endTypes) {
                                local[index++] = Initialization.INITIALIZED.toFrame(typeDescription);
                            }
                            methodVisitor.visitFrame(1, local.length, local, Default.EMPTY.length, Default.EMPTY);
                        }
                    }
                    else if (Default.this.currentFrameDivergence < 3 && this.endTypes.isEmpty()) {
                        methodVisitor.visitFrame(2, Default.this.currentFrameDivergence, Default.EMPTY, Default.EMPTY.length, Default.EMPTY);
                        Default.this.currentFrameDivergence = 0;
                    }
                    else {
                        Default.this.injectFullFrame(methodVisitor, this.initialization, CompoundList.of(this.startTypes, this.endTypes), Collections.emptyList());
                    }
                }
                
                public void injectIntermediateFrame(final MethodVisitor methodVisitor, final List<? extends TypeDescription> stack) {
                    if (Default.this.expandFrames) {
                        Default.this.injectFullFrame(methodVisitor, this.initialization, CompoundList.of(this.startTypes, this.intermediateTypes), stack);
                    }
                    else if (this.intermedate && stack.size() < 2) {
                        if (stack.isEmpty()) {
                            methodVisitor.visitFrame(3, Default.EMPTY.length, Default.EMPTY, Default.EMPTY.length, Default.EMPTY);
                        }
                        else {
                            methodVisitor.visitFrame(4, Default.EMPTY.length, Default.EMPTY, 1, new Object[] { Initialization.INITIALIZED.toFrame((TypeDescription)stack.get(0)) });
                        }
                    }
                    else if (Default.this.currentFrameDivergence == 0 && this.intermediateTypes.size() < 4 && (stack.isEmpty() || (stack.size() < 2 && this.intermediateTypes.isEmpty()))) {
                        if (this.intermediateTypes.isEmpty()) {
                            if (stack.isEmpty()) {
                                methodVisitor.visitFrame(3, Default.EMPTY.length, Default.EMPTY, Default.EMPTY.length, Default.EMPTY);
                            }
                            else {
                                methodVisitor.visitFrame(4, Default.EMPTY.length, Default.EMPTY, 1, new Object[] { Initialization.INITIALIZED.toFrame((TypeDescription)stack.get(0)) });
                            }
                        }
                        else {
                            final Object[] local = new Object[this.intermediateTypes.size()];
                            int index = 0;
                            for (final TypeDescription typeDescription : this.intermediateTypes) {
                                local[index++] = Initialization.INITIALIZED.toFrame(typeDescription);
                            }
                            methodVisitor.visitFrame(1, local.length, local, Default.EMPTY.length, Default.EMPTY);
                        }
                    }
                    else if (Default.this.currentFrameDivergence < 3 && this.intermediateTypes.isEmpty() && stack.isEmpty()) {
                        methodVisitor.visitFrame(2, Default.this.currentFrameDivergence, Default.EMPTY, Default.EMPTY.length, Default.EMPTY);
                    }
                    else {
                        Default.this.injectFullFrame(methodVisitor, this.initialization, CompoundList.of(this.startTypes, this.intermediateTypes), stack);
                    }
                    Default.this.currentFrameDivergence = this.intermediateTypes.size() - this.endTypes.size();
                    this.intermedate = true;
                }
            }
        }
        
        public interface ForInstrumentedMethod extends StackMapFrameHandler
        {
            ForAdvice bindEnter(final MethodDescription.InDefinedShape p0);
            
            ForAdvice bindExit(final MethodDescription.InDefinedShape p0);
            
            int getReaderHint();
            
            void injectInitializationFrame(final MethodVisitor p0);
            
            void injectStartFrame(final MethodVisitor p0);
            
            void injectPostCompletionFrame(final MethodVisitor p0);
        }
        
        public interface ForAdvice extends StackMapFrameHandler, ForPostProcessor
        {
        }
        
        public interface ForPostProcessor
        {
            void injectIntermediateFrame(final MethodVisitor p0, final List<? extends TypeDescription> p1);
        }
    }
    
    protected interface Delegator
    {
        StackManipulation apply(final TypeDescription p0, final MethodDescription p1);
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForRegularInvocation implements Delegator
        {
            private final MethodDescription.InDefinedShape adviceMethod;
            
            protected ForRegularInvocation(final MethodDescription.InDefinedShape adviceMethod) {
                this.adviceMethod = adviceMethod;
            }
            
            public StackManipulation apply(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                return MethodInvocation.invoke(this.adviceMethod);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.adviceMethod.equals(((ForRegularInvocation)o).adviceMethod));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.adviceMethod.hashCode();
            }
            
            protected enum Factory implements Delegator.Factory
            {
                INSTANCE;
                
                public Delegator make(final MethodDescription.InDefinedShape adviceMethod, final boolean exit) {
                    return new ForRegularInvocation(adviceMethod);
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForDynamicInvocation implements Delegator
        {
            private final MethodDescription.InDefinedShape bootstrapMethod;
            private final MethodDescription.InDefinedShape adviceMethod;
            private final BootstrapArgumentResolver resolver;
            
            protected ForDynamicInvocation(final MethodDescription.InDefinedShape bootstrapMethod, final MethodDescription.InDefinedShape adviceMethod, final BootstrapArgumentResolver resolver) {
                this.bootstrapMethod = bootstrapMethod;
                this.adviceMethod = adviceMethod;
                this.resolver = resolver;
            }
            
            protected static Delegator.Factory of(final MethodDescription.InDefinedShape bootstrapMethod, final BootstrapArgumentResolver.Factory resolverFactory) {
                if (!bootstrapMethod.isInvokeBootstrap()) {
                    throw new IllegalArgumentException("Not a suitable bootstrap target: " + bootstrapMethod);
                }
                return new Factory(bootstrapMethod, resolverFactory);
            }
            
            public StackManipulation apply(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                final List<JavaConstant> constants = this.resolver.resolve(instrumentedType, instrumentedMethod);
                if (!this.bootstrapMethod.isInvokeBootstrap(TypeList.Explicit.of((List<? extends JavaConstant>)constants))) {
                    throw new IllegalStateException("Cannot invoke " + this.bootstrapMethod + " with arguments: " + constants);
                }
                return MethodInvocation.invoke(this.bootstrapMethod).dynamic(this.adviceMethod.getInternalName(), this.adviceMethod.getReturnType().asErasure(), this.adviceMethod.getParameters().asTypeList().asErasures(), constants);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.bootstrapMethod.equals(((ForDynamicInvocation)o).bootstrapMethod) && this.adviceMethod.equals(((ForDynamicInvocation)o).adviceMethod) && this.resolver.equals(((ForDynamicInvocation)o).resolver));
            }
            
            @Override
            public int hashCode() {
                return ((this.getClass().hashCode() * 31 + this.bootstrapMethod.hashCode()) * 31 + this.adviceMethod.hashCode()) * 31 + this.resolver.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class Factory implements Delegator.Factory
            {
                private final MethodDescription.InDefinedShape bootstrapMethod;
                private final BootstrapArgumentResolver.Factory resolverFactory;
                
                protected Factory(final MethodDescription.InDefinedShape bootstrapMethod, final BootstrapArgumentResolver.Factory resolverFactory) {
                    this.bootstrapMethod = bootstrapMethod;
                    this.resolverFactory = resolverFactory;
                }
                
                public Delegator make(final MethodDescription.InDefinedShape adviceMethod, final boolean exit) {
                    return new ForDynamicInvocation(this.bootstrapMethod, adviceMethod, this.resolverFactory.resolve(adviceMethod, exit));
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
            Delegator make(final MethodDescription.InDefinedShape p0, final boolean p1);
        }
    }
    
    public interface BootstrapArgumentResolver
    {
        List<JavaConstant> resolve(final TypeDescription p0, final MethodDescription p1);
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForDefaultValues implements BootstrapArgumentResolver
        {
            private final MethodDescription.InDefinedShape adviceMethod;
            private final boolean exit;
            
            protected ForDefaultValues(final MethodDescription.InDefinedShape adviceMethod, final boolean exit) {
                this.adviceMethod = adviceMethod;
                this.exit = exit;
            }
            
            public List<JavaConstant> resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                if (instrumentedMethod.isTypeInitializer()) {
                    return Arrays.asList(JavaConstant.Simple.ofLoaded(this.adviceMethod.getDeclaringType().getName()), JavaConstant.Simple.ofLoaded((int)(this.exit ? 1 : 0)), JavaConstant.Simple.of(instrumentedType), JavaConstant.Simple.ofLoaded(instrumentedMethod.getInternalName()));
                }
                return Arrays.asList(JavaConstant.Simple.ofLoaded(this.adviceMethod.getDeclaringType().getName()), JavaConstant.Simple.ofLoaded((int)(this.exit ? 1 : 0)), JavaConstant.Simple.of(instrumentedType), JavaConstant.Simple.ofLoaded(instrumentedMethod.getInternalName()), JavaConstant.MethodHandle.of(((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)instrumentedMethod).asDefined()));
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.exit == ((ForDefaultValues)o).exit && this.adviceMethod.equals(((ForDefaultValues)o).adviceMethod));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.adviceMethod.hashCode()) * 31 + (this.exit ? 1 : 0);
            }
            
            public enum Factory implements BootstrapArgumentResolver.Factory
            {
                INSTANCE;
                
                public BootstrapArgumentResolver resolve(final MethodDescription.InDefinedShape adviceMethod, final boolean exit) {
                    return new ForDefaultValues(adviceMethod, exit);
                }
            }
        }
        
        public interface Factory
        {
            BootstrapArgumentResolver resolve(final MethodDescription.InDefinedShape p0, final boolean p1);
        }
    }
    
    protected interface MethodSizeHandler
    {
        public static final int UNDEFINED_SIZE = 32767;
        
        void requireStackSize(final int p0);
        
        void requireLocalVariableLength(final int p0);
        
        public enum NoOp implements ForInstrumentedMethod, ForAdvice
        {
            INSTANCE;
            
            public ForAdvice bindEnter(final MethodDescription.InDefinedShape adviceMethod) {
                return this;
            }
            
            public ForAdvice bindExit(final MethodDescription.InDefinedShape adviceMethod) {
                return this;
            }
            
            public int compoundStackSize(final int stackSize) {
                return 32767;
            }
            
            public int compoundLocalVariableLength(final int localVariableLength) {
                return 32767;
            }
            
            public void requireStackSize(final int stackSize) {
            }
            
            public void requireLocalVariableLength(final int localVariableLength) {
            }
            
            public void requireStackSizePadding(final int stackSizePadding) {
            }
            
            public void requireLocalVariableLengthPadding(final int localVariableLengthPadding) {
            }
            
            public void recordMaxima(final int stackSize, final int localVariableLength) {
            }
        }
        
        public abstract static class Default implements ForInstrumentedMethod
        {
            protected final MethodDescription instrumentedMethod;
            protected final List<? extends TypeDescription> initialTypes;
            protected final List<? extends TypeDescription> preMethodTypes;
            protected final List<? extends TypeDescription> postMethodTypes;
            protected int stackSize;
            protected int localVariableLength;
            
            protected Default(final MethodDescription instrumentedMethod, final List<? extends TypeDescription> initialTypes, final List<? extends TypeDescription> preMethodTypes, final List<? extends TypeDescription> postMethodTypes) {
                this.instrumentedMethod = instrumentedMethod;
                this.initialTypes = initialTypes;
                this.preMethodTypes = preMethodTypes;
                this.postMethodTypes = postMethodTypes;
            }
            
            protected static ForInstrumentedMethod of(final MethodDescription instrumentedMethod, final List<? extends TypeDescription> initialTypes, final List<? extends TypeDescription> preMethodTypes, final List<? extends TypeDescription> postMethodTypes, final boolean copyArguments, final int writerFlags) {
                if ((writerFlags & 0x3) != 0x0) {
                    return NoOp.INSTANCE;
                }
                if (copyArguments) {
                    return new WithCopiedArguments(instrumentedMethod, initialTypes, preMethodTypes, postMethodTypes);
                }
                return new WithRetainedArguments(instrumentedMethod, initialTypes, preMethodTypes, postMethodTypes);
            }
            
            public MethodSizeHandler.ForAdvice bindEnter(final MethodDescription.InDefinedShape adviceMethod) {
                return new ForAdvice(adviceMethod, this.instrumentedMethod.getStackSize() + StackSize.of(this.initialTypes));
            }
            
            public void requireStackSize(final int stackSize) {
                this.stackSize = Math.max(this.stackSize, stackSize);
            }
            
            public void requireLocalVariableLength(final int localVariableLength) {
                this.localVariableLength = Math.max(this.localVariableLength, localVariableLength);
            }
            
            public int compoundStackSize(final int stackSize) {
                return Math.max(this.stackSize, stackSize);
            }
            
            public int compoundLocalVariableLength(final int localVariableLength) {
                return Math.max(this.localVariableLength, localVariableLength + StackSize.of(this.postMethodTypes) + StackSize.of(this.initialTypes) + StackSize.of(this.preMethodTypes));
            }
            
            protected static class WithRetainedArguments extends Default
            {
                protected WithRetainedArguments(final MethodDescription instrumentedMethod, final List<? extends TypeDescription> initialTypes, final List<? extends TypeDescription> preMethodTypes, final List<? extends TypeDescription> postMethodTypes) {
                    super(instrumentedMethod, initialTypes, preMethodTypes, postMethodTypes);
                }
                
                public MethodSizeHandler.ForAdvice bindExit(final MethodDescription.InDefinedShape adviceMethod) {
                    return new ForAdvice(adviceMethod, this.instrumentedMethod.getStackSize() + StackSize.of(this.postMethodTypes) + StackSize.of(this.initialTypes) + StackSize.of(this.preMethodTypes));
                }
                
                @Override
                public int compoundLocalVariableLength(final int localVariableLength) {
                    return Math.max(this.localVariableLength, localVariableLength + StackSize.of(this.postMethodTypes) + StackSize.of(this.initialTypes) + StackSize.of(this.preMethodTypes));
                }
            }
            
            protected static class WithCopiedArguments extends Default
            {
                protected WithCopiedArguments(final MethodDescription instrumentedMethod, final List<? extends TypeDescription> initialTypes, final List<? extends TypeDescription> preMethodTypes, final List<? extends TypeDescription> postMethodTypes) {
                    super(instrumentedMethod, initialTypes, preMethodTypes, postMethodTypes);
                }
                
                public MethodSizeHandler.ForAdvice bindExit(final MethodDescription.InDefinedShape adviceMethod) {
                    return new ForAdvice(adviceMethod, 2 * this.instrumentedMethod.getStackSize() + StackSize.of(this.initialTypes) + StackSize.of(this.preMethodTypes) + StackSize.of(this.postMethodTypes));
                }
                
                @Override
                public int compoundLocalVariableLength(final int localVariableLength) {
                    return Math.max(this.localVariableLength, localVariableLength + this.instrumentedMethod.getStackSize() + StackSize.of(this.postMethodTypes) + StackSize.of(this.initialTypes) + StackSize.of(this.preMethodTypes));
                }
            }
            
            protected class ForAdvice implements MethodSizeHandler.ForAdvice
            {
                private final MethodDescription.InDefinedShape adviceMethod;
                private final int baseLocalVariableLength;
                private int stackSizePadding;
                private int localVariableLengthPadding;
                
                protected ForAdvice(final MethodDescription.InDefinedShape adviceMethod, final int baseLocalVariableLength) {
                    this.adviceMethod = adviceMethod;
                    this.baseLocalVariableLength = baseLocalVariableLength;
                }
                
                public void requireStackSize(final int stackSize) {
                    Default.this.requireStackSize(stackSize);
                }
                
                public void requireLocalVariableLength(final int localVariableLength) {
                    Default.this.requireLocalVariableLength(localVariableLength);
                }
                
                public void requireStackSizePadding(final int stackSizePadding) {
                    this.stackSizePadding = Math.max(this.stackSizePadding, stackSizePadding);
                }
                
                public void requireLocalVariableLengthPadding(final int localVariableLengthPadding) {
                    this.localVariableLengthPadding = Math.max(this.localVariableLengthPadding, localVariableLengthPadding);
                }
                
                public void recordMaxima(final int stackSize, final int localVariableLength) {
                    Default.this.requireStackSize(stackSize + this.stackSizePadding);
                    Default.this.requireLocalVariableLength(localVariableLength - this.adviceMethod.getStackSize() + this.baseLocalVariableLength + this.localVariableLengthPadding);
                }
            }
        }
        
        public interface ForInstrumentedMethod extends MethodSizeHandler
        {
            ForAdvice bindEnter(final MethodDescription.InDefinedShape p0);
            
            ForAdvice bindExit(final MethodDescription.InDefinedShape p0);
            
            int compoundStackSize(final int p0);
            
            int compoundLocalVariableLength(final int p0);
        }
        
        public interface ForAdvice extends MethodSizeHandler
        {
            void requireStackSizePadding(final int p0);
            
            void requireLocalVariableLengthPadding(final int p0);
            
            void recordMaxima(final int p0, final int p1);
        }
    }
    
    public interface ExceptionHandler
    {
        StackManipulation resolve(final MethodDescription p0, final TypeDescription p1);
        
        public enum Default implements ExceptionHandler
        {
            SUPPRESSING {
                public StackManipulation resolve(final MethodDescription instrumentedMethod, final TypeDescription instrumentedType) {
                    return Removal.SINGLE;
                }
            }, 
            PRINTING {
                public StackManipulation resolve(final MethodDescription instrumentedMethod, final TypeDescription instrumentedType) {
                    try {
                        return MethodInvocation.invoke(new MethodDescription.ForLoadedMethod(Throwable.class.getMethod("printStackTrace", (Class<?>[])new Class[0])));
                    }
                    catch (final NoSuchMethodException exception) {
                        throw new IllegalStateException("Cannot locate Throwable::printStackTrace");
                    }
                }
            }, 
            RETHROWING {
                public StackManipulation resolve(final MethodDescription instrumentedMethod, final TypeDescription instrumentedType) {
                    return Throw.INSTANCE;
                }
            };
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Simple implements ExceptionHandler
        {
            private final StackManipulation stackManipulation;
            
            public Simple(final StackManipulation stackManipulation) {
                this.stackManipulation = stackManipulation;
            }
            
            public StackManipulation resolve(final MethodDescription instrumentedMethod, final TypeDescription instrumentedType) {
                return this.stackManipulation;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.stackManipulation.equals(((Simple)o).stackManipulation));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.stackManipulation.hashCode();
            }
        }
    }
}
