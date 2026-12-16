// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.NullConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.ClassConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.TextConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.FieldAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.RandomString;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.DoubleConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.FloatConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.LongConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import java.util.Collection;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.CompoundList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.Removal;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodReturn;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.InstrumentedType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.FieldLocator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.ConstantValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.enumeration.EnumerationDescription;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaType;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.MethodGraph;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeList;
import java.util.Arrays;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaConstant;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class InvokeDynamic implements Implementation.Composable
{
    protected final MethodDescription.InDefinedShape bootstrap;
    protected final List<? extends JavaConstant> arguments;
    protected final InvocationProvider invocationProvider;
    protected final TerminationHandler terminationHandler;
    protected final Assigner assigner;
    protected final Assigner.Typing typing;
    
    protected InvokeDynamic(final MethodDescription.InDefinedShape bootstrap, final List<? extends JavaConstant> arguments, final InvocationProvider invocationProvider, final TerminationHandler terminationHandler, final Assigner assigner, final Assigner.Typing typing) {
        this.bootstrap = bootstrap;
        this.arguments = arguments;
        this.invocationProvider = invocationProvider;
        this.terminationHandler = terminationHandler;
        this.assigner = assigner;
        this.typing = typing;
    }
    
    public static WithImplicitTarget bootstrap(final Method method, final Object... constant) {
        return bootstrap(new MethodDescription.ForLoadedMethod(method), constant);
    }
    
    public static WithImplicitTarget bootstrap(final Method method, final List<?> constants) {
        return bootstrap(new MethodDescription.ForLoadedMethod(method), constants);
    }
    
    public static WithImplicitTarget bootstrap(final Constructor<?> constructor, final Object... constant) {
        return bootstrap(new MethodDescription.ForLoadedConstructor(constructor), constant);
    }
    
    public static WithImplicitTarget bootstrap(final Constructor<?> constructor, final List<?> constants) {
        return bootstrap(new MethodDescription.ForLoadedConstructor(constructor), constants);
    }
    
    public static WithImplicitTarget bootstrap(final MethodDescription.InDefinedShape bootstrap, final Object... constant) {
        return bootstrap(bootstrap, Arrays.asList(constant));
    }
    
    public static WithImplicitTarget bootstrap(final MethodDescription.InDefinedShape bootstrap, final List<?> constants) {
        final List<JavaConstant> arguments = JavaConstant.Simple.wrap(constants);
        if (!bootstrap.isInvokeBootstrap(TypeList.Explicit.of((List<? extends JavaConstant>)arguments))) {
            throw new IllegalArgumentException("Not a valid bootstrap method " + bootstrap + " for " + arguments);
        }
        return new WithImplicitTarget(bootstrap, arguments, new InvocationProvider.Default(), TerminationHandler.RETURNING, Assigner.DEFAULT, Assigner.Typing.STATIC);
    }
    
    public static WithImplicitArguments lambda(final Method method, final Type functionalInterface) {
        return lambda(new MethodDescription.ForLoadedMethod(method), TypeDefinition.Sort.describe(functionalInterface));
    }
    
    public static WithImplicitArguments lambda(final Method method, final Type functionalInterface, final MethodGraph.Compiler methodGraphCompiler) {
        return lambda(new MethodDescription.ForLoadedMethod(method), TypeDefinition.Sort.describe(functionalInterface), methodGraphCompiler);
    }
    
    public static WithImplicitArguments lambda(final MethodDescription.InDefinedShape methodDescription, final TypeDefinition functionalInterface) {
        return lambda(methodDescription, functionalInterface, MethodGraph.Compiler.Default.forJavaHierarchy());
    }
    
    public static WithImplicitArguments lambda(final MethodDescription.InDefinedShape methodDescription, final TypeDefinition functionalInterface, final MethodGraph.Compiler methodGraphCompiler) {
        if (!functionalInterface.isInterface()) {
            throw new IllegalArgumentException(functionalInterface + " is not an interface type");
        }
        final MethodList<?> methods = methodGraphCompiler.compile(functionalInterface).listNodes().asMethodList().filter((ElementMatcher<? super Object>)ElementMatchers.isAbstract());
        if (methods.size() != 1) {
            throw new IllegalArgumentException(functionalInterface + " does not define exactly one abstract method: " + methods);
        }
        return bootstrap(new MethodDescription.Latent(new TypeDescription.Latent("java.lang.invoke.LambdaMetafactory", 1, TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class), new TypeDescription.Generic[0]), "metafactory", 9, Collections.emptyList(), JavaType.CALL_SITE.getTypeStub().asGenericType(), Arrays.asList(new ParameterDescription.Token(JavaType.METHOD_HANDLES_LOOKUP.getTypeStub().asGenericType()), new ParameterDescription.Token(TypeDescription.ForLoadedType.of(String.class).asGenericType()), new ParameterDescription.Token(JavaType.METHOD_TYPE.getTypeStub().asGenericType()), new ParameterDescription.Token(JavaType.METHOD_TYPE.getTypeStub().asGenericType()), new ParameterDescription.Token(JavaType.METHOD_HANDLE.getTypeStub().asGenericType()), new ParameterDescription.Token(JavaType.METHOD_TYPE.getTypeStub().asGenericType())), Collections.emptyList(), Collections.emptyList(), AnnotationValue.UNDEFINED, TypeDescription.Generic.UNDEFINED), JavaConstant.MethodType.ofSignature(methods.asDefined().getOnly()), JavaConstant.MethodHandle.of(methodDescription), JavaConstant.MethodType.ofSignature(methods.getOnly())).invoke(methods.asDefined().getOnly().getInternalName());
    }
    
    public InvokeDynamic withBooleanValue(final boolean... value) {
        final List<InvocationProvider.ArgumentProvider> argumentProviders = new ArrayList<InvocationProvider.ArgumentProvider>(value.length);
        for (final boolean aValue : value) {
            argumentProviders.add(new InvocationProvider.ArgumentProvider.ForBooleanConstant(aValue));
        }
        return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(argumentProviders), this.terminationHandler, this.assigner, this.typing);
    }
    
    public InvokeDynamic withByteValue(final byte... value) {
        final List<InvocationProvider.ArgumentProvider> argumentProviders = new ArrayList<InvocationProvider.ArgumentProvider>(value.length);
        for (final byte aValue : value) {
            argumentProviders.add(new InvocationProvider.ArgumentProvider.ForByteConstant(aValue));
        }
        return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(argumentProviders), this.terminationHandler, this.assigner, this.typing);
    }
    
    public InvokeDynamic withShortValue(final short... value) {
        final List<InvocationProvider.ArgumentProvider> argumentProviders = new ArrayList<InvocationProvider.ArgumentProvider>(value.length);
        for (final short aValue : value) {
            argumentProviders.add(new InvocationProvider.ArgumentProvider.ForShortConstant(aValue));
        }
        return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(argumentProviders), this.terminationHandler, this.assigner, this.typing);
    }
    
    public InvokeDynamic withCharacterValue(final char... value) {
        final List<InvocationProvider.ArgumentProvider> argumentProviders = new ArrayList<InvocationProvider.ArgumentProvider>(value.length);
        for (final char aValue : value) {
            argumentProviders.add(new InvocationProvider.ArgumentProvider.ForCharacterConstant(aValue));
        }
        return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(argumentProviders), this.terminationHandler, this.assigner, this.typing);
    }
    
    public InvokeDynamic withIntegerValue(final int... value) {
        final List<InvocationProvider.ArgumentProvider> argumentProviders = new ArrayList<InvocationProvider.ArgumentProvider>(value.length);
        for (final int aValue : value) {
            argumentProviders.add(new InvocationProvider.ArgumentProvider.ForIntegerConstant(aValue));
        }
        return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(argumentProviders), this.terminationHandler, this.assigner, this.typing);
    }
    
    public InvokeDynamic withLongValue(final long... value) {
        final List<InvocationProvider.ArgumentProvider> argumentProviders = new ArrayList<InvocationProvider.ArgumentProvider>(value.length);
        for (final long aValue : value) {
            argumentProviders.add(new InvocationProvider.ArgumentProvider.ForLongConstant(aValue));
        }
        return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(argumentProviders), this.terminationHandler, this.assigner, this.typing);
    }
    
    public InvokeDynamic withFloatValue(final float... value) {
        final List<InvocationProvider.ArgumentProvider> argumentProviders = new ArrayList<InvocationProvider.ArgumentProvider>(value.length);
        for (final float aValue : value) {
            argumentProviders.add(new InvocationProvider.ArgumentProvider.ForFloatConstant(aValue));
        }
        return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(argumentProviders), this.terminationHandler, this.assigner, this.typing);
    }
    
    public InvokeDynamic withDoubleValue(final double... value) {
        final List<InvocationProvider.ArgumentProvider> argumentProviders = new ArrayList<InvocationProvider.ArgumentProvider>(value.length);
        for (final double aValue : value) {
            argumentProviders.add(new InvocationProvider.ArgumentProvider.ForDoubleConstant(aValue));
        }
        return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(argumentProviders), this.terminationHandler, this.assigner, this.typing);
    }
    
    public InvokeDynamic withValue(final Object... value) {
        final List<InvocationProvider.ArgumentProvider> argumentProviders = new ArrayList<InvocationProvider.ArgumentProvider>(value.length);
        for (final Object aValue : value) {
            argumentProviders.add(InvocationProvider.ArgumentProvider.ConstantPoolWrapper.of(aValue));
        }
        return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(argumentProviders), this.terminationHandler, this.assigner, this.typing);
    }
    
    public WithImplicitType withReference(final Object value) {
        return new WithImplicitType.OfInstance(this.bootstrap, this.arguments, this.invocationProvider, this.terminationHandler, this.assigner, this.typing, value);
    }
    
    public InvokeDynamic withReference(final Object... value) {
        final List<InvocationProvider.ArgumentProvider> argumentProviders = new ArrayList<InvocationProvider.ArgumentProvider>(value.length);
        for (final Object aValue : value) {
            argumentProviders.add(InvocationProvider.ArgumentProvider.ForInstance.of(aValue));
        }
        return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(argumentProviders), this.terminationHandler, this.assigner, this.typing);
    }
    
    public InvokeDynamic withType(final TypeDescription... typeDescription) {
        final List<InvocationProvider.ArgumentProvider> argumentProviders = new ArrayList<InvocationProvider.ArgumentProvider>(typeDescription.length);
        for (final TypeDescription aTypeDescription : typeDescription) {
            argumentProviders.add(new InvocationProvider.ArgumentProvider.ForClassConstant(aTypeDescription));
        }
        return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(argumentProviders), this.terminationHandler, this.assigner, this.typing);
    }
    
    public InvokeDynamic withEnumeration(final EnumerationDescription... enumerationDescription) {
        final List<InvocationProvider.ArgumentProvider> argumentProviders = new ArrayList<InvocationProvider.ArgumentProvider>(enumerationDescription.length);
        for (final EnumerationDescription anEnumerationDescription : enumerationDescription) {
            argumentProviders.add(new InvocationProvider.ArgumentProvider.ForEnumerationValue(anEnumerationDescription));
        }
        return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(argumentProviders), this.terminationHandler, this.assigner, this.typing);
    }
    
    public InvokeDynamic withInstance(final ConstantValue... constant) {
        final List<InvocationProvider.ArgumentProvider> argumentProviders = new ArrayList<InvocationProvider.ArgumentProvider>(constant.length);
        for (final ConstantValue aConstant : constant) {
            argumentProviders.add(new InvocationProvider.ArgumentProvider.ForJavaConstant(aConstant));
        }
        return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(argumentProviders), this.terminationHandler, this.assigner, this.typing);
    }
    
    public InvokeDynamic withInstance(final JavaConstant... constant) {
        return this.withInstance((ConstantValue[])constant);
    }
    
    public InvokeDynamic withNullValue(final Class<?>... type) {
        return this.withNullValue((TypeDescription[])new TypeList.ForLoadedTypes(type).toArray(new TypeDescription[0]));
    }
    
    public InvokeDynamic withNullValue(final TypeDescription... typeDescription) {
        final List<InvocationProvider.ArgumentProvider> argumentProviders = new ArrayList<InvocationProvider.ArgumentProvider>(typeDescription.length);
        for (final TypeDescription aTypeDescription : typeDescription) {
            if (aTypeDescription.isPrimitive()) {
                throw new IllegalArgumentException("Cannot assign null to primitive type: " + aTypeDescription);
            }
            argumentProviders.add(new InvocationProvider.ArgumentProvider.ForNullValue(aTypeDescription));
        }
        return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(argumentProviders), this.terminationHandler, this.assigner, this.typing);
    }
    
    public InvokeDynamic withArgument(final int... index) {
        final List<InvocationProvider.ArgumentProvider> argumentProviders = new ArrayList<InvocationProvider.ArgumentProvider>(index.length);
        for (final int anIndex : index) {
            if (anIndex < 0) {
                throw new IllegalArgumentException("Method parameter indices cannot be negative: " + anIndex);
            }
            argumentProviders.add(new InvocationProvider.ArgumentProvider.ForMethodParameter(anIndex));
        }
        return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(argumentProviders), this.terminationHandler, this.assigner, this.typing);
    }
    
    public WithImplicitType withArgument(final int index) {
        if (index < 0) {
            throw new IllegalArgumentException("Method parameter indices cannot be negative: " + index);
        }
        return new WithImplicitType.OfArgument(this.bootstrap, this.arguments, this.invocationProvider, this.terminationHandler, this.assigner, this.typing, index);
    }
    
    public InvokeDynamic withThis(final Class<?>... type) {
        return this.withThis((TypeDescription[])new TypeList.ForLoadedTypes(type).toArray(new TypeDescription[0]));
    }
    
    public InvokeDynamic withThis(final TypeDescription... typeDescription) {
        final List<InvocationProvider.ArgumentProvider> argumentProviders = new ArrayList<InvocationProvider.ArgumentProvider>(typeDescription.length);
        for (final TypeDescription aTypeDescription : typeDescription) {
            argumentProviders.add(new InvocationProvider.ArgumentProvider.ForThisInstance(aTypeDescription));
        }
        return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(argumentProviders), this.terminationHandler, this.assigner, this.typing);
    }
    
    public InvokeDynamic withMethodArguments() {
        return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArgument(InvocationProvider.ArgumentProvider.ForInterceptedMethodParameters.INSTANCE), this.terminationHandler, this.assigner, this.typing);
    }
    
    public InvokeDynamic withImplicitAndMethodArguments() {
        return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArgument(InvocationProvider.ArgumentProvider.ForInterceptedMethodInstanceAndParameters.INSTANCE), this.terminationHandler, this.assigner, this.typing);
    }
    
    public InvokeDynamic withField(final String... name) {
        return this.withField(FieldLocator.ForClassHierarchy.Factory.INSTANCE, name);
    }
    
    public InvokeDynamic withField(final FieldLocator.Factory fieldLocatorFactory, final String... name) {
        final List<InvocationProvider.ArgumentProvider> argumentProviders = new ArrayList<InvocationProvider.ArgumentProvider>(name.length);
        for (final String aName : name) {
            argumentProviders.add(new InvocationProvider.ArgumentProvider.ForField(aName, fieldLocatorFactory));
        }
        return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(argumentProviders), this.terminationHandler, this.assigner, this.typing);
    }
    
    public WithImplicitType withField(final String name) {
        return this.withField(name, FieldLocator.ForClassHierarchy.Factory.INSTANCE);
    }
    
    public WithImplicitType withField(final String name, final FieldLocator.Factory fieldLocatorFactory) {
        return new WithImplicitType.OfField(this.bootstrap, this.arguments, this.invocationProvider, this.terminationHandler, this.assigner, this.typing, name, fieldLocatorFactory);
    }
    
    public Implementation.Composable withAssigner(final Assigner assigner, final Assigner.Typing typing) {
        return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider, this.terminationHandler, assigner, typing);
    }
    
    public Implementation andThen(final Implementation implementation) {
        return new Implementation.Compound(new Implementation[] { new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider, TerminationHandler.DROPPING, this.assigner, this.typing), implementation });
    }
    
    public Implementation.Composable andThen(final Implementation.Composable implementation) {
        return new Implementation.Compound.Composable(new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider, TerminationHandler.DROPPING, this.assigner, this.typing), implementation);
    }
    
    public InstrumentedType prepare(final InstrumentedType instrumentedType) {
        return this.invocationProvider.prepare(instrumentedType);
    }
    
    public ByteCodeAppender appender(final Implementation.Target implementationTarget) {
        return new Appender(implementationTarget.getInstrumentedType());
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.terminationHandler.equals(((InvokeDynamic)o).terminationHandler) && this.typing.equals(((InvokeDynamic)o).typing) && this.bootstrap.equals(((InvokeDynamic)o).bootstrap) && this.arguments.equals(((InvokeDynamic)o).arguments) && this.invocationProvider.equals(((InvokeDynamic)o).invocationProvider) && this.assigner.equals(((InvokeDynamic)o).assigner));
    }
    
    @Override
    public int hashCode() {
        return (((((this.getClass().hashCode() * 31 + this.bootstrap.hashCode()) * 31 + this.arguments.hashCode()) * 31 + this.invocationProvider.hashCode()) * 31 + this.terminationHandler.hashCode()) * 31 + this.assigner.hashCode()) * 31 + this.typing.hashCode();
    }
    
    protected enum TerminationHandler
    {
        RETURNING {
            @Override
            protected StackManipulation resolve(final MethodDescription interceptedMethod, final TypeDescription returnType, final Assigner assigner, final Assigner.Typing typing) {
                final StackManipulation stackManipulation = assigner.assign(returnType.asGenericType(), interceptedMethod.getReturnType(), typing);
                if (!stackManipulation.isValid()) {
                    throw new IllegalStateException("Cannot return " + returnType + " from " + interceptedMethod);
                }
                return new StackManipulation.Compound(new StackManipulation[] { stackManipulation, MethodReturn.of(interceptedMethod.getReturnType()) });
            }
        }, 
        DROPPING {
            @Override
            protected StackManipulation resolve(final MethodDescription interceptedMethod, final TypeDescription returnType, final Assigner assigner, final Assigner.Typing typing) {
                return Removal.of(returnType);
            }
        };
        
        protected abstract StackManipulation resolve(final MethodDescription p0, final TypeDescription p1, final Assigner p2, final Assigner.Typing p3);
    }
    
    protected abstract static class AbstractDelegator extends InvokeDynamic
    {
        protected AbstractDelegator(final MethodDescription.InDefinedShape bootstrap, final List<? extends JavaConstant> arguments, final InvocationProvider invocationProvider, final TerminationHandler terminationHandler, final Assigner assigner, final Assigner.Typing typing) {
            super(bootstrap, arguments, invocationProvider, terminationHandler, assigner, typing);
        }
        
        protected abstract InvokeDynamic materialize();
        
        @Override
        public InvokeDynamic withBooleanValue(final boolean... value) {
            return this.materialize().withBooleanValue(value);
        }
        
        @Override
        public InvokeDynamic withByteValue(final byte... value) {
            return this.materialize().withByteValue(value);
        }
        
        @Override
        public InvokeDynamic withShortValue(final short... value) {
            return this.materialize().withShortValue(value);
        }
        
        @Override
        public InvokeDynamic withCharacterValue(final char... value) {
            return this.materialize().withCharacterValue(value);
        }
        
        @Override
        public InvokeDynamic withIntegerValue(final int... value) {
            return this.materialize().withIntegerValue(value);
        }
        
        @Override
        public InvokeDynamic withLongValue(final long... value) {
            return this.materialize().withLongValue(value);
        }
        
        @Override
        public InvokeDynamic withFloatValue(final float... value) {
            return this.materialize().withFloatValue(value);
        }
        
        @Override
        public InvokeDynamic withDoubleValue(final double... value) {
            return this.materialize().withDoubleValue(value);
        }
        
        @Override
        public InvokeDynamic withValue(final Object... value) {
            return this.materialize().withValue(value);
        }
        
        @Override
        public WithImplicitType withReference(final Object value) {
            return this.materialize().withReference(value);
        }
        
        @Override
        public InvokeDynamic withReference(final Object... value) {
            return this.materialize().withReference(value);
        }
        
        @Override
        public InvokeDynamic withType(final TypeDescription... typeDescription) {
            return this.materialize().withType(typeDescription);
        }
        
        @Override
        public InvokeDynamic withInstance(final JavaConstant... javaConstant) {
            return this.materialize().withInstance(javaConstant);
        }
        
        @Override
        public InvokeDynamic withNullValue(final Class<?>... type) {
            return this.materialize().withNullValue(type);
        }
        
        @Override
        public InvokeDynamic withNullValue(final TypeDescription... typeDescription) {
            return this.materialize().withNullValue(typeDescription);
        }
        
        @Override
        public InvokeDynamic withArgument(final int... index) {
            return this.materialize().withArgument(index);
        }
        
        @Override
        public WithImplicitType withArgument(final int index) {
            return this.materialize().withArgument(index);
        }
        
        @Override
        public InvokeDynamic withThis(final Class<?>... type) {
            return this.materialize().withThis(type);
        }
        
        @Override
        public InvokeDynamic withThis(final TypeDescription... typeDescription) {
            return this.materialize().withThis(typeDescription);
        }
        
        @Override
        public InvokeDynamic withMethodArguments() {
            return this.materialize().withMethodArguments();
        }
        
        @Override
        public InvokeDynamic withImplicitAndMethodArguments() {
            return this.materialize().withImplicitAndMethodArguments();
        }
        
        @Override
        public InvokeDynamic withField(final String... fieldName) {
            return this.materialize().withField(fieldName);
        }
        
        @Override
        public InvokeDynamic withEnumeration(final EnumerationDescription... enumerationDescription) {
            return this.materialize().withEnumeration(enumerationDescription);
        }
        
        @Override
        public InvokeDynamic withField(final FieldLocator.Factory fieldLocatorFactory, final String... name) {
            return this.materialize().withField(fieldLocatorFactory, name);
        }
        
        @Override
        public WithImplicitType withField(final String name) {
            return this.materialize().withField(name);
        }
        
        @Override
        public WithImplicitType withField(final String name, final FieldLocator.Factory fieldLocatorFactory) {
            return this.materialize().withField(name, fieldLocatorFactory);
        }
        
        @Override
        public Implementation.Composable withAssigner(final Assigner assigner, final Assigner.Typing typing) {
            return this.materialize().withAssigner(assigner, typing);
        }
        
        @Override
        public Implementation andThen(final Implementation implementation) {
            return this.materialize().andThen(implementation);
        }
        
        @Override
        public InstrumentedType prepare(final InstrumentedType instrumentedType) {
            return this.materialize().prepare(instrumentedType);
        }
        
        @Override
        public ByteCodeAppender appender(final Implementation.Target implementationTarget) {
            return this.materialize().appender(implementationTarget);
        }
    }
    
    public static class WithImplicitArguments extends AbstractDelegator
    {
        protected WithImplicitArguments(final MethodDescription.InDefinedShape bootstrap, final List<? extends JavaConstant> arguments, final InvocationProvider invocationProvider, final TerminationHandler terminationHandler, final Assigner assigner, final Assigner.Typing typing) {
            super(bootstrap, arguments, invocationProvider, terminationHandler, assigner, typing);
        }
        
        public InvokeDynamic withoutArguments() {
            return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.withoutArguments(), this.terminationHandler, this.assigner, this.typing);
        }
        
        @Override
        protected InvokeDynamic materialize() {
            return this.withoutArguments();
        }
        
        @Override
        public WithImplicitArguments withAssigner(final Assigner assigner, final Assigner.Typing typing) {
            return new WithImplicitArguments(this.bootstrap, this.arguments, this.invocationProvider, this.terminationHandler, assigner, typing);
        }
    }
    
    public static class WithImplicitTarget extends WithImplicitArguments
    {
        protected WithImplicitTarget(final MethodDescription.InDefinedShape bootstrap, final List<? extends JavaConstant> arguments, final InvocationProvider invocationProvider, final TerminationHandler terminationHandler, final Assigner assigner, final Assigner.Typing typing) {
            super(bootstrap, arguments, invocationProvider, terminationHandler, assigner, typing);
        }
        
        public WithImplicitArguments invoke(final Class<?> returnType) {
            return this.invoke(TypeDescription.ForLoadedType.of(returnType));
        }
        
        public WithImplicitArguments invoke(final TypeDescription returnType) {
            return new WithImplicitArguments(this.bootstrap, this.arguments, this.invocationProvider.withReturnTypeProvider(new InvocationProvider.ReturnTypeProvider.ForExplicitType(returnType)), this.terminationHandler, this.assigner, this.typing);
        }
        
        public WithImplicitArguments invoke(final String methodName) {
            return new WithImplicitArguments(this.bootstrap, this.arguments, this.invocationProvider.withNameProvider(new InvocationProvider.NameProvider.ForExplicitName(methodName)), this.terminationHandler, this.assigner, this.typing);
        }
        
        public WithImplicitArguments invoke(final String methodName, final Class<?> returnType) {
            return this.invoke(methodName, TypeDescription.ForLoadedType.of(returnType));
        }
        
        public WithImplicitArguments invoke(final String methodName, final TypeDescription returnType) {
            return new WithImplicitArguments(this.bootstrap, this.arguments, this.invocationProvider.withNameProvider(new InvocationProvider.NameProvider.ForExplicitName(methodName)).withReturnTypeProvider(new InvocationProvider.ReturnTypeProvider.ForExplicitType(returnType)), this.terminationHandler, this.assigner, this.typing);
        }
    }
    
    public abstract static class WithImplicitType extends AbstractDelegator
    {
        protected WithImplicitType(final MethodDescription.InDefinedShape bootstrap, final List<? extends JavaConstant> arguments, final InvocationProvider invocationProvider, final TerminationHandler terminationHandler, final Assigner assigner, final Assigner.Typing typing) {
            super(bootstrap, arguments, invocationProvider, terminationHandler, assigner, typing);
        }
        
        public InvokeDynamic as(final Class<?> type) {
            return this.as(TypeDescription.ForLoadedType.of(type));
        }
        
        public abstract InvokeDynamic as(final TypeDescription p0);
        
        @SuppressFBWarnings(value = { "EQ_DOESNT_OVERRIDE_EQUALS" }, justification = "Super type implementation covers use case")
        protected static class OfInstance extends WithImplicitType
        {
            private final Object value;
            private final InvocationProvider.ArgumentProvider argumentProvider;
            
            protected OfInstance(final MethodDescription.InDefinedShape bootstrap, final List<? extends JavaConstant> arguments, final InvocationProvider invocationProvider, final TerminationHandler terminationHandler, final Assigner assigner, final Assigner.Typing typing, final Object value) {
                super(bootstrap, arguments, invocationProvider, terminationHandler, assigner, typing);
                this.value = value;
                this.argumentProvider = InvocationProvider.ArgumentProvider.ForInstance.of(value);
            }
            
            @Override
            public InvokeDynamic as(final TypeDescription typeDescription) {
                if (!typeDescription.asBoxed().isInstance(this.value)) {
                    throw new IllegalArgumentException(this.value + " is not of type " + typeDescription);
                }
                return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArgument(new InvocationProvider.ArgumentProvider.ForInstance(this.value, typeDescription)), this.terminationHandler, this.assigner, this.typing);
            }
            
            @Override
            protected InvokeDynamic materialize() {
                return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArgument(this.argumentProvider), this.terminationHandler, this.assigner, this.typing);
            }
        }
        
        @SuppressFBWarnings(value = { "EQ_DOESNT_OVERRIDE_EQUALS" }, justification = "Super type implementation covers use case")
        protected static class OfArgument extends WithImplicitType
        {
            private final int index;
            
            protected OfArgument(final MethodDescription.InDefinedShape bootstrap, final List<? extends JavaConstant> arguments, final InvocationProvider invocationProvider, final TerminationHandler terminationHandler, final Assigner assigner, final Assigner.Typing typing, final int index) {
                super(bootstrap, arguments, invocationProvider, terminationHandler, assigner, typing);
                this.index = index;
            }
            
            @Override
            public InvokeDynamic as(final TypeDescription typeDescription) {
                return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArgument(new InvocationProvider.ArgumentProvider.ForMethodParameter.WithExplicitType(this.index, typeDescription)), this.terminationHandler, this.assigner, this.typing);
            }
            
            @Override
            protected InvokeDynamic materialize() {
                return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArgument(new InvocationProvider.ArgumentProvider.ForMethodParameter(this.index)), this.terminationHandler, this.assigner, this.typing);
            }
        }
        
        @SuppressFBWarnings(value = { "EQ_DOESNT_OVERRIDE_EQUALS" }, justification = "Super type implementation covers use case")
        protected static class OfField extends WithImplicitType
        {
            private final String fieldName;
            private final FieldLocator.Factory fieldLocatorFactory;
            
            protected OfField(final MethodDescription.InDefinedShape bootstrap, final List<? extends JavaConstant> arguments, final InvocationProvider invocationProvider, final TerminationHandler terminationHandler, final Assigner assigner, final Assigner.Typing typing, final String fieldName, final FieldLocator.Factory fieldLocatorFactory) {
                super(bootstrap, arguments, invocationProvider, terminationHandler, assigner, typing);
                this.fieldName = fieldName;
                this.fieldLocatorFactory = fieldLocatorFactory;
            }
            
            @Override
            public InvokeDynamic as(final TypeDescription typeDescription) {
                return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArgument(new InvocationProvider.ArgumentProvider.ForField.WithExplicitType(this.fieldName, this.fieldLocatorFactory, typeDescription)), this.terminationHandler, this.assigner, this.typing);
            }
            
            @Override
            protected InvokeDynamic materialize() {
                return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArgument(new InvocationProvider.ArgumentProvider.ForField(this.fieldName, this.fieldLocatorFactory)), this.terminationHandler, this.assigner, this.typing);
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
    protected class Appender implements ByteCodeAppender
    {
        private final TypeDescription instrumentedType;
        final /* synthetic */ InvokeDynamic this$0;
        
        public Appender(final TypeDescription instrumentedType) {
            this.instrumentedType = instrumentedType;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
            final InvocationProvider.Target.Resolved target = InvokeDynamic.this.invocationProvider.make(instrumentedMethod).resolve(this.instrumentedType, InvokeDynamic.this.assigner, InvokeDynamic.this.typing);
            final StackManipulation.Size size = new StackManipulation.Compound(new StackManipulation[] { target.getStackManipulation(), MethodInvocation.invoke(InvokeDynamic.this.bootstrap).dynamic(target.getInternalName(), target.getReturnType(), target.getParameterTypes(), InvokeDynamic.this.arguments), InvokeDynamic.this.terminationHandler.resolve(instrumentedMethod, target.getReturnType(), InvokeDynamic.this.assigner, InvokeDynamic.this.typing) }).apply(methodVisitor, implementationContext);
            return new Size(size.getMaximalSize(), instrumentedMethod.getStackSize());
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedType.equals(((Appender)o).instrumentedType) && InvokeDynamic.this.equals(((Appender)o).this$0));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + InvokeDynamic.this.hashCode();
        }
    }
    
    protected interface InvocationProvider
    {
        Target make(final MethodDescription p0);
        
        InvocationProvider appendArguments(final List<ArgumentProvider> p0);
        
        InvocationProvider appendArgument(final ArgumentProvider p0);
        
        InvocationProvider withoutArguments();
        
        InvocationProvider withNameProvider(final NameProvider p0);
        
        InvocationProvider withReturnTypeProvider(final ReturnTypeProvider p0);
        
        InstrumentedType prepare(final InstrumentedType p0);
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Default implements InvocationProvider
        {
            private final NameProvider nameProvider;
            private final ReturnTypeProvider returnTypeProvider;
            private final List<ArgumentProvider> argumentProviders;
            
            protected Default() {
                this(NameProvider.ForInterceptedMethod.INSTANCE, ReturnTypeProvider.ForInterceptedMethod.INSTANCE, (List<ArgumentProvider>)Collections.singletonList(ArgumentProvider.ForInterceptedMethodInstanceAndParameters.INSTANCE));
            }
            
            protected Default(final NameProvider nameProvider, final ReturnTypeProvider returnTypeProvider, final List<ArgumentProvider> argumentProviders) {
                this.nameProvider = nameProvider;
                this.returnTypeProvider = returnTypeProvider;
                this.argumentProviders = argumentProviders;
            }
            
            public Target make(final MethodDescription methodDescription) {
                return new Target(this.nameProvider.resolve(methodDescription), this.returnTypeProvider.resolve(methodDescription), this.argumentProviders, methodDescription);
            }
            
            public InvocationProvider appendArguments(final List<ArgumentProvider> argumentProviders) {
                return new Default(this.nameProvider, this.returnTypeProvider, CompoundList.of((List<? extends ArgumentProvider>)this.argumentProviders, (List<? extends ArgumentProvider>)argumentProviders));
            }
            
            public InvocationProvider appendArgument(final ArgumentProvider argumentProvider) {
                return new Default(this.nameProvider, this.returnTypeProvider, CompoundList.of(this.argumentProviders, argumentProvider));
            }
            
            public InvocationProvider withoutArguments() {
                return new Default(this.nameProvider, this.returnTypeProvider, Collections.emptyList());
            }
            
            public InvocationProvider withNameProvider(final NameProvider nameProvider) {
                return new Default(nameProvider, this.returnTypeProvider, this.argumentProviders);
            }
            
            public InvocationProvider withReturnTypeProvider(final ReturnTypeProvider returnTypeProvider) {
                return new Default(this.nameProvider, returnTypeProvider, this.argumentProviders);
            }
            
            public InstrumentedType prepare(InstrumentedType instrumentedType) {
                for (final ArgumentProvider argumentProvider : this.argumentProviders) {
                    instrumentedType = argumentProvider.prepare(instrumentedType);
                }
                return instrumentedType;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.nameProvider.equals(((Default)o).nameProvider) && this.returnTypeProvider.equals(((Default)o).returnTypeProvider) && this.argumentProviders.equals(((Default)o).argumentProviders));
            }
            
            @Override
            public int hashCode() {
                return ((this.getClass().hashCode() * 31 + this.nameProvider.hashCode()) * 31 + this.returnTypeProvider.hashCode()) * 31 + this.argumentProviders.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class Target implements InvocationProvider.Target
            {
                private final String internalName;
                private final TypeDescription returnType;
                private final List<ArgumentProvider> argumentProviders;
                private final MethodDescription instrumentedMethod;
                
                protected Target(final String internalName, final TypeDescription returnType, final List<ArgumentProvider> argumentProviders, final MethodDescription instrumentedMethod) {
                    this.internalName = internalName;
                    this.returnType = returnType;
                    this.argumentProviders = argumentProviders;
                    this.instrumentedMethod = instrumentedMethod;
                }
                
                public Resolved resolve(final TypeDescription instrumentedType, final Assigner assigner, final Assigner.Typing typing) {
                    final StackManipulation[] stackManipulation = new StackManipulation[this.argumentProviders.size()];
                    final List<TypeDescription> parameterTypes = new ArrayList<TypeDescription>();
                    int index = 0;
                    for (final ArgumentProvider argumentProvider : this.argumentProviders) {
                        final ArgumentProvider.Resolved resolved = argumentProvider.resolve(instrumentedType, this.instrumentedMethod, assigner, typing);
                        parameterTypes.addAll(resolved.getLoadedTypes());
                        stackManipulation[index++] = resolved.getLoadInstruction();
                    }
                    return new Resolved.Simple(new StackManipulation.Compound(stackManipulation), this.internalName, this.returnType, parameterTypes);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.internalName.equals(((Target)o).internalName) && this.returnType.equals(((Target)o).returnType) && this.argumentProviders.equals(((Target)o).argumentProviders) && this.instrumentedMethod.equals(((Target)o).instrumentedMethod));
                }
                
                @Override
                public int hashCode() {
                    return (((this.getClass().hashCode() * 31 + this.internalName.hashCode()) * 31 + this.returnType.hashCode()) * 31 + this.argumentProviders.hashCode()) * 31 + this.instrumentedMethod.hashCode();
                }
            }
        }
        
        public interface Target
        {
            Resolved resolve(final TypeDescription p0, final Assigner p1, final Assigner.Typing p2);
            
            public interface Resolved
            {
                StackManipulation getStackManipulation();
                
                TypeDescription getReturnType();
                
                String getInternalName();
                
                List<TypeDescription> getParameterTypes();
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class Simple implements Resolved
                {
                    private final StackManipulation stackManipulation;
                    private final String internalName;
                    private final TypeDescription returnType;
                    private final List<TypeDescription> parameterTypes;
                    
                    public Simple(final StackManipulation stackManipulation, final String internalName, final TypeDescription returnType, final List<TypeDescription> parameterTypes) {
                        this.stackManipulation = stackManipulation;
                        this.internalName = internalName;
                        this.returnType = returnType;
                        this.parameterTypes = parameterTypes;
                    }
                    
                    public StackManipulation getStackManipulation() {
                        return this.stackManipulation;
                    }
                    
                    public TypeDescription getReturnType() {
                        return this.returnType;
                    }
                    
                    public String getInternalName() {
                        return this.internalName;
                    }
                    
                    public List<TypeDescription> getParameterTypes() {
                        return this.parameterTypes;
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.internalName.equals(((Simple)o).internalName) && this.stackManipulation.equals(((Simple)o).stackManipulation) && this.returnType.equals(((Simple)o).returnType) && this.parameterTypes.equals(((Simple)o).parameterTypes));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (((this.getClass().hashCode() * 31 + this.stackManipulation.hashCode()) * 31 + this.internalName.hashCode()) * 31 + this.returnType.hashCode()) * 31 + this.parameterTypes.hashCode();
                    }
                }
            }
        }
        
        public interface ArgumentProvider
        {
            Resolved resolve(final TypeDescription p0, final MethodDescription p1, final Assigner p2, final Assigner.Typing p3);
            
            InstrumentedType prepare(final InstrumentedType p0);
            
            public enum ForInterceptedMethodInstanceAndParameters implements ArgumentProvider
            {
                INSTANCE;
                
                public Resolved resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final Assigner.Typing typing) {
                    return new Resolved.Simple(MethodVariableAccess.allArgumentsOf(instrumentedMethod).prependThisReference(), instrumentedMethod.isStatic() ? instrumentedMethod.getParameters().asTypeList().asErasures() : CompoundList.of(instrumentedMethod.getDeclaringType().asErasure(), instrumentedMethod.getParameters().asTypeList().asErasures()));
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
            }
            
            public enum ForInterceptedMethodParameters implements ArgumentProvider
            {
                INSTANCE;
                
                public Resolved resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final Assigner.Typing typing) {
                    return new Resolved.Simple(MethodVariableAccess.allArgumentsOf(instrumentedMethod), instrumentedMethod.getParameters().asTypeList().asErasures());
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
            }
            
            public enum ConstantPoolWrapper
            {
                BOOLEAN((Class)Boolean.TYPE, (Class)Boolean.class) {
                    @Override
                    protected ArgumentProvider make(final Object value) {
                        return this.new WrappingArgumentProvider(IntegerConstant.forValue((boolean)value));
                    }
                }, 
                BYTE((Class)Byte.TYPE, (Class)Byte.class) {
                    @Override
                    protected ArgumentProvider make(final Object value) {
                        return this.new WrappingArgumentProvider(IntegerConstant.forValue((byte)value));
                    }
                }, 
                SHORT((Class)Short.TYPE, (Class)Short.class) {
                    @Override
                    protected ArgumentProvider make(final Object value) {
                        return this.new WrappingArgumentProvider(IntegerConstant.forValue((short)value));
                    }
                }, 
                CHARACTER((Class)Character.TYPE, (Class)Character.class) {
                    @Override
                    protected ArgumentProvider make(final Object value) {
                        return this.new WrappingArgumentProvider(IntegerConstant.forValue((char)value));
                    }
                }, 
                INTEGER((Class)Integer.TYPE, (Class)Integer.class) {
                    @Override
                    protected ArgumentProvider make(final Object value) {
                        return this.new WrappingArgumentProvider(IntegerConstant.forValue((int)value));
                    }
                }, 
                LONG((Class)Long.TYPE, (Class)Long.class) {
                    @Override
                    protected ArgumentProvider make(final Object value) {
                        return this.new WrappingArgumentProvider(LongConstant.forValue((long)value));
                    }
                }, 
                FLOAT((Class)Float.TYPE, (Class)Float.class) {
                    @Override
                    protected ArgumentProvider make(final Object value) {
                        return this.new WrappingArgumentProvider(FloatConstant.forValue((float)value));
                    }
                }, 
                DOUBLE((Class)Double.TYPE, (Class)Double.class) {
                    @Override
                    protected ArgumentProvider make(final Object value) {
                        return this.new WrappingArgumentProvider(DoubleConstant.forValue((double)value));
                    }
                };
                
                private final TypeDescription primitiveType;
                private final TypeDescription wrapperType;
                
                private ConstantPoolWrapper(final Class<?> primitiveType, final Class<?> wrapperType) {
                    this.primitiveType = TypeDescription.ForLoadedType.of(primitiveType);
                    this.wrapperType = TypeDescription.ForLoadedType.of(wrapperType);
                }
                
                public static ArgumentProvider of(final Object value) {
                    if (value instanceof Boolean) {
                        return ConstantPoolWrapper.BOOLEAN.make(value);
                    }
                    if (value instanceof Byte) {
                        return ConstantPoolWrapper.BYTE.make(value);
                    }
                    if (value instanceof Short) {
                        return ConstantPoolWrapper.SHORT.make(value);
                    }
                    if (value instanceof Character) {
                        return ConstantPoolWrapper.CHARACTER.make(value);
                    }
                    if (value instanceof Integer) {
                        return ConstantPoolWrapper.INTEGER.make(value);
                    }
                    if (value instanceof Long) {
                        return ConstantPoolWrapper.LONG.make(value);
                    }
                    if (value instanceof Float) {
                        return ConstantPoolWrapper.FLOAT.make(value);
                    }
                    if (value instanceof Double) {
                        return ConstantPoolWrapper.DOUBLE.make(value);
                    }
                    if (value instanceof String) {
                        return new ForStringConstant((String)value);
                    }
                    if (value instanceof Class) {
                        return new ForClassConstant(TypeDescription.ForLoadedType.of((Class<?>)value));
                    }
                    if (value instanceof TypeDescription) {
                        return new ForClassConstant((TypeDescription)value);
                    }
                    if (value instanceof Enum) {
                        return new ForEnumerationValue(new EnumerationDescription.ForLoadedEnumeration((Enum<?>)value));
                    }
                    if (value instanceof EnumerationDescription) {
                        return new ForEnumerationValue((EnumerationDescription)value);
                    }
                    if (JavaType.METHOD_HANDLE.isInstance(value)) {
                        return new ForJavaConstant(JavaConstant.MethodHandle.ofLoaded(value));
                    }
                    if (JavaType.METHOD_TYPE.isInstance(value)) {
                        return new ForJavaConstant(JavaConstant.MethodType.ofLoaded(value));
                    }
                    if (value instanceof JavaConstant) {
                        return new ForJavaConstant((ConstantValue)value);
                    }
                    return ForInstance.of(value);
                }
                
                protected abstract ArgumentProvider make(final Object p0);
                
                @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                protected class WrappingArgumentProvider implements ArgumentProvider
                {
                    private final StackManipulation stackManipulation;
                    final /* synthetic */ ConstantPoolWrapper this$0;
                    
                    protected WrappingArgumentProvider(final StackManipulation stackManipulation) {
                        this.stackManipulation = stackManipulation;
                    }
                    
                    public Resolved resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final Assigner.Typing typing) {
                        return new Resolved.Simple(new StackManipulation.Compound(new StackManipulation[] { this.stackManipulation, assigner.assign(ConstantPoolWrapper.this.primitiveType.asGenericType(), ConstantPoolWrapper.this.wrapperType.asGenericType(), typing) }), ConstantPoolWrapper.this.wrapperType);
                    }
                    
                    public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                        return instrumentedType;
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && ConstantPoolWrapper.this.equals(((WrappingArgumentProvider)o).this$0) && this.stackManipulation.equals(((WrappingArgumentProvider)o).stackManipulation));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.stackManipulation.hashCode()) * 31 + ConstantPoolWrapper.this.hashCode();
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForThisInstance implements ArgumentProvider
            {
                private final TypeDescription typeDescription;
                
                protected ForThisInstance(final TypeDescription typeDescription) {
                    this.typeDescription = typeDescription;
                }
                
                public Resolved resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final Assigner.Typing typing) {
                    if (instrumentedMethod.isStatic()) {
                        throw new IllegalStateException("Cannot get this instance from static method: " + instrumentedMethod);
                    }
                    if (!instrumentedType.isAssignableTo(this.typeDescription)) {
                        throw new IllegalStateException(instrumentedType + " is not assignable to " + instrumentedType);
                    }
                    return new Resolved.Simple(MethodVariableAccess.loadThis(), this.typeDescription);
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((ForThisInstance)o).typeDescription));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForInstance implements ArgumentProvider
            {
                private static final String FIELD_PREFIX = "invokeDynamic";
                private final Object value;
                private final TypeDescription fieldType;
                @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)
                private final String name;
                
                protected ForInstance(final Object value, final TypeDescription fieldType) {
                    this.value = value;
                    this.fieldType = fieldType;
                    this.name = "invokeDynamic$" + RandomString.hashOf(value);
                }
                
                protected static ArgumentProvider of(final Object value) {
                    return new ForInstance(value, TypeDescription.ForLoadedType.of(value.getClass()));
                }
                
                public Resolved resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final Assigner.Typing typing) {
                    final FieldDescription fieldDescription = (FieldDescription)instrumentedType.getDeclaredFields().filter(ElementMatchers.named(this.name)).getOnly();
                    final StackManipulation stackManipulation = assigner.assign(fieldDescription.getType(), this.fieldType.asGenericType(), typing);
                    if (!stackManipulation.isValid()) {
                        throw new IllegalStateException("Cannot assign " + fieldDescription + " to " + this.fieldType);
                    }
                    return new Resolved.Simple(new StackManipulation.Compound(new StackManipulation[] { FieldAccess.forField(fieldDescription).read(), stackManipulation }), fieldDescription.getType().asErasure());
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType.withAuxiliaryField(new FieldDescription.Token(this.name, 4169, this.fieldType.asGenericType()), this.value);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.value.equals(((ForInstance)o).value) && this.fieldType.equals(((ForInstance)o).fieldType));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.value.hashCode()) * 31 + this.fieldType.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForField implements ArgumentProvider
            {
                protected final String fieldName;
                protected final FieldLocator.Factory fieldLocatorFactory;
                
                protected ForField(final String fieldName, final FieldLocator.Factory fieldLocatorFactory) {
                    this.fieldName = fieldName;
                    this.fieldLocatorFactory = fieldLocatorFactory;
                }
                
                public Resolved resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final Assigner.Typing typing) {
                    final FieldLocator.Resolution resolution = this.fieldLocatorFactory.make(instrumentedType).locate(this.fieldName);
                    if (!resolution.isResolved()) {
                        throw new IllegalStateException("Cannot find a field " + this.fieldName + " for " + instrumentedType);
                    }
                    if (!resolution.getField().isStatic() && instrumentedMethod.isStatic()) {
                        throw new IllegalStateException("Cannot access non-static " + resolution.getField() + " from " + instrumentedMethod);
                    }
                    return this.doResolve(new StackManipulation.Compound(new StackManipulation[] { resolution.getField().isStatic() ? StackManipulation.Trivial.INSTANCE : MethodVariableAccess.loadThis(), FieldAccess.forField(resolution.getField()).read() }), resolution.getField().getType(), assigner, typing);
                }
                
                protected Resolved doResolve(final StackManipulation access, final TypeDescription.Generic type, final Assigner assigner, final Assigner.Typing typing) {
                    return new Resolved.Simple(access, type.asErasure());
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.fieldName.equals(((ForField)o).fieldName) && this.fieldLocatorFactory.equals(((ForField)o).fieldLocatorFactory));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.fieldName.hashCode()) * 31 + this.fieldLocatorFactory.hashCode();
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected static class WithExplicitType extends ForField
                {
                    private final TypeDescription typeDescription;
                    
                    protected WithExplicitType(final String fieldName, final FieldLocator.Factory fieldLocatorFactory, final TypeDescription typeDescription) {
                        super(fieldName, fieldLocatorFactory);
                        this.typeDescription = typeDescription;
                    }
                    
                    @Override
                    protected Resolved doResolve(final StackManipulation access, final TypeDescription.Generic typeDescription, final Assigner assigner, final Assigner.Typing typing) {
                        final StackManipulation stackManipulation = assigner.assign(typeDescription, this.typeDescription.asGenericType(), typing);
                        if (!stackManipulation.isValid()) {
                            throw new IllegalStateException("Cannot assign " + typeDescription + " to " + this.typeDescription);
                        }
                        return new Resolved.Simple(new StackManipulation.Compound(new StackManipulation[] { access, stackManipulation }), this.typeDescription);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((WithExplicitType)o).typeDescription)));
                    }
                    
                    @Override
                    public int hashCode() {
                        return super.hashCode() * 31 + this.typeDescription.hashCode();
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForMethodParameter implements ArgumentProvider
            {
                protected final int index;
                
                protected ForMethodParameter(final int index) {
                    this.index = index;
                }
                
                public Resolved resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final Assigner.Typing typing) {
                    final ParameterList<?> parameters = instrumentedMethod.getParameters();
                    if (this.index >= parameters.size()) {
                        throw new IllegalStateException("No parameter " + this.index + " for " + instrumentedMethod);
                    }
                    return this.doResolve(MethodVariableAccess.load(parameters.get(this.index)), parameters.get(this.index).getType(), assigner, typing);
                }
                
                protected Resolved doResolve(final StackManipulation access, final TypeDescription.Generic type, final Assigner assigner, final Assigner.Typing typing) {
                    return new Resolved.Simple(access, type.asErasure());
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.index == ((ForMethodParameter)o).index);
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.index;
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected static class WithExplicitType extends ForMethodParameter
                {
                    private final TypeDescription typeDescription;
                    
                    protected WithExplicitType(final int index, final TypeDescription typeDescription) {
                        super(index);
                        this.typeDescription = typeDescription;
                    }
                    
                    @Override
                    protected Resolved doResolve(final StackManipulation access, final TypeDescription.Generic type, final Assigner assigner, final Assigner.Typing typing) {
                        final StackManipulation stackManipulation = assigner.assign(type, this.typeDescription.asGenericType(), typing);
                        if (!stackManipulation.isValid()) {
                            throw new IllegalStateException("Cannot assign " + type + " to " + this.typeDescription);
                        }
                        return new Resolved.Simple(new StackManipulation.Compound(new StackManipulation[] { access, stackManipulation }), this.typeDescription);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((WithExplicitType)o).typeDescription)));
                    }
                    
                    @Override
                    public int hashCode() {
                        return super.hashCode() * 31 + this.typeDescription.hashCode();
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForBooleanConstant implements ArgumentProvider
            {
                private final boolean value;
                
                protected ForBooleanConstant(final boolean value) {
                    this.value = value;
                }
                
                public Resolved resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final Assigner.Typing typing) {
                    return new Resolved.Simple(IntegerConstant.forValue(this.value), TypeDescription.ForLoadedType.of(Boolean.TYPE));
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.value == ((ForBooleanConstant)o).value);
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + (this.value ? 1 : 0);
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForByteConstant implements ArgumentProvider
            {
                private final byte value;
                
                protected ForByteConstant(final byte value) {
                    this.value = value;
                }
                
                public Resolved resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final Assigner.Typing typing) {
                    return new Resolved.Simple(IntegerConstant.forValue(this.value), TypeDescription.ForLoadedType.of(Byte.TYPE));
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.value == ((ForByteConstant)o).value);
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.value;
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForShortConstant implements ArgumentProvider
            {
                private final short value;
                
                protected ForShortConstant(final short value) {
                    this.value = value;
                }
                
                public Resolved resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final Assigner.Typing typing) {
                    return new Resolved.Simple(IntegerConstant.forValue(this.value), TypeDescription.ForLoadedType.of(Short.TYPE));
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.value == ((ForShortConstant)o).value);
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.value;
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForCharacterConstant implements ArgumentProvider
            {
                private final char value;
                
                protected ForCharacterConstant(final char value) {
                    this.value = value;
                }
                
                public Resolved resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final Assigner.Typing typing) {
                    return new Resolved.Simple(IntegerConstant.forValue(this.value), TypeDescription.ForLoadedType.of(Character.TYPE));
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.value == ((ForCharacterConstant)o).value);
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.value;
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForIntegerConstant implements ArgumentProvider
            {
                private final int value;
                
                protected ForIntegerConstant(final int value) {
                    this.value = value;
                }
                
                public Resolved resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final Assigner.Typing typing) {
                    return new Resolved.Simple(IntegerConstant.forValue(this.value), TypeDescription.ForLoadedType.of(Integer.TYPE));
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.value == ((ForIntegerConstant)o).value);
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.value;
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForLongConstant implements ArgumentProvider
            {
                private final long value;
                
                protected ForLongConstant(final long value) {
                    this.value = value;
                }
                
                public Resolved resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final Assigner.Typing typing) {
                    return new Resolved.Simple(LongConstant.forValue(this.value), TypeDescription.ForLoadedType.of(Long.TYPE));
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.value == ((ForLongConstant)o).value);
                }
                
                @Override
                public int hashCode() {
                    final int n = this.getClass().hashCode() * 31;
                    final long value = this.value;
                    return n + (int)(value ^ value >>> 32);
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForFloatConstant implements ArgumentProvider
            {
                private final float value;
                
                protected ForFloatConstant(final float value) {
                    this.value = value;
                }
                
                public Resolved resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final Assigner.Typing typing) {
                    return new Resolved.Simple(FloatConstant.forValue(this.value), TypeDescription.ForLoadedType.of(Float.TYPE));
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && Float.compare(this.value, ((ForFloatConstant)o).value) == 0);
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + Float.floatToIntBits(this.value);
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForDoubleConstant implements ArgumentProvider
            {
                private final double value;
                
                protected ForDoubleConstant(final double value) {
                    this.value = value;
                }
                
                public Resolved resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final Assigner.Typing typing) {
                    return new Resolved.Simple(DoubleConstant.forValue(this.value), TypeDescription.ForLoadedType.of(Double.TYPE));
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && Double.compare(this.value, ((ForDoubleConstant)o).value) == 0);
                }
                
                @Override
                public int hashCode() {
                    final int n = this.getClass().hashCode() * 31;
                    final long doubleToLongBits = Double.doubleToLongBits(this.value);
                    return n + (int)(doubleToLongBits ^ doubleToLongBits >>> 32);
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForStringConstant implements ArgumentProvider
            {
                private final String value;
                
                protected ForStringConstant(final String value) {
                    this.value = value;
                }
                
                public Resolved resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final Assigner.Typing typing) {
                    return new Resolved.Simple(new TextConstant(this.value), TypeDescription.ForLoadedType.of(String.class));
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.value.equals(((ForStringConstant)o).value));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.value.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForClassConstant implements ArgumentProvider
            {
                private final TypeDescription typeDescription;
                
                protected ForClassConstant(final TypeDescription typeDescription) {
                    this.typeDescription = typeDescription;
                }
                
                public Resolved resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final Assigner.Typing typing) {
                    return new Resolved.Simple(ClassConstant.of(this.typeDescription), TypeDescription.ForLoadedType.of(Class.class));
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((ForClassConstant)o).typeDescription));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForEnumerationValue implements ArgumentProvider
            {
                private final EnumerationDescription enumerationDescription;
                
                protected ForEnumerationValue(final EnumerationDescription enumerationDescription) {
                    this.enumerationDescription = enumerationDescription;
                }
                
                public Resolved resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final Assigner.Typing typing) {
                    return new Resolved.Simple(FieldAccess.forEnumeration(this.enumerationDescription), this.enumerationDescription.getEnumerationType());
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.enumerationDescription.equals(((ForEnumerationValue)o).enumerationDescription));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.enumerationDescription.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForNullValue implements ArgumentProvider
            {
                private final TypeDescription typeDescription;
                
                protected ForNullValue(final TypeDescription typeDescription) {
                    this.typeDescription = typeDescription;
                }
                
                public Resolved resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final Assigner.Typing typing) {
                    return new Resolved.Simple(NullConstant.INSTANCE, this.typeDescription);
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((ForNullValue)o).typeDescription));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForJavaConstant implements ArgumentProvider
            {
                private final ConstantValue constant;
                
                protected ForJavaConstant(final ConstantValue constant) {
                    this.constant = constant;
                }
                
                public Resolved resolve(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final Assigner assigner, final Assigner.Typing typing) {
                    return new Resolved.Simple(this.constant.toStackManipulation(), this.constant.getTypeDescription());
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.constant.equals(((ForJavaConstant)o).constant));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.constant.hashCode();
                }
            }
            
            public interface Resolved
            {
                StackManipulation getLoadInstruction();
                
                List<TypeDescription> getLoadedTypes();
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class Simple implements Resolved
                {
                    private final StackManipulation stackManipulation;
                    private final List<TypeDescription> loadedTypes;
                    
                    public Simple(final StackManipulation stackManipulation, final TypeDescription loadedType) {
                        this(stackManipulation, Collections.singletonList(loadedType));
                    }
                    
                    public Simple(final StackManipulation stackManipulation, final List<TypeDescription> loadedTypes) {
                        this.stackManipulation = stackManipulation;
                        this.loadedTypes = loadedTypes;
                    }
                    
                    public StackManipulation getLoadInstruction() {
                        return this.stackManipulation;
                    }
                    
                    public List<TypeDescription> getLoadedTypes() {
                        return this.loadedTypes;
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.stackManipulation.equals(((Simple)o).stackManipulation) && this.loadedTypes.equals(((Simple)o).loadedTypes));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.stackManipulation.hashCode()) * 31 + this.loadedTypes.hashCode();
                    }
                }
            }
        }
        
        public interface NameProvider
        {
            String resolve(final MethodDescription p0);
            
            public enum ForInterceptedMethod implements NameProvider
            {
                INSTANCE;
                
                public String resolve(final MethodDescription methodDescription) {
                    return methodDescription.getInternalName();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForExplicitName implements NameProvider
            {
                private final String internalName;
                
                protected ForExplicitName(final String internalName) {
                    this.internalName = internalName;
                }
                
                public String resolve(final MethodDescription methodDescription) {
                    return this.internalName;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.internalName.equals(((ForExplicitName)o).internalName));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.internalName.hashCode();
                }
            }
        }
        
        public interface ReturnTypeProvider
        {
            TypeDescription resolve(final MethodDescription p0);
            
            public enum ForInterceptedMethod implements ReturnTypeProvider
            {
                INSTANCE;
                
                public TypeDescription resolve(final MethodDescription methodDescription) {
                    return methodDescription.getReturnType().asErasure();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForExplicitType implements ReturnTypeProvider
            {
                private final TypeDescription typeDescription;
                
                protected ForExplicitType(final TypeDescription typeDescription) {
                    this.typeDescription = typeDescription;
                }
                
                public TypeDescription resolve(final MethodDescription methodDescription) {
                    return this.typeDescription;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((ForExplicitType)o).typeDescription));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
                }
            }
        }
    }
}
