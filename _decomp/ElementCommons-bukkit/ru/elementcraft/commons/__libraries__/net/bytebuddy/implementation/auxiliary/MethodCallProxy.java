// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.auxiliary;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.Duplication;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.TypeCreation;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodReturn;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.FieldAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.InstrumentedType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationValue;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.Visibility;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.ModifierContributor;
import java.io.Serializable;
import java.util.concurrent.Callable;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.MethodGraph;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.TypeValidation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ByteBuddy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.MethodAccessorFactory;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.RandomString;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class MethodCallProxy implements AuxiliaryType
{
    private static final String FIELD_NAME_PREFIX = "argument";
    private final Implementation.SpecialMethodInvocation specialMethodInvocation;
    private final boolean serializableProxy;
    private final Assigner assigner;
    
    public MethodCallProxy(final Implementation.SpecialMethodInvocation specialMethodInvocation, final boolean serializableProxy) {
        this(specialMethodInvocation, serializableProxy, Assigner.DEFAULT);
    }
    
    public MethodCallProxy(final Implementation.SpecialMethodInvocation specialMethodInvocation, final boolean serializableProxy, final Assigner assigner) {
        this.specialMethodInvocation = specialMethodInvocation;
        this.serializableProxy = serializableProxy;
        this.assigner = assigner;
    }
    
    private static LinkedHashMap<String, TypeDescription> extractFields(final MethodDescription methodDescription) {
        final LinkedHashMap<String, TypeDescription> typeDescriptions = new LinkedHashMap<String, TypeDescription>();
        int currentIndex = 0;
        if (!methodDescription.isStatic()) {
            typeDescriptions.put(fieldName(currentIndex++), methodDescription.getDeclaringType().asErasure());
        }
        for (final ParameterDescription parameterDescription : methodDescription.getParameters()) {
            typeDescriptions.put(fieldName(currentIndex++), parameterDescription.getType().asErasure());
        }
        return typeDescriptions;
    }
    
    private static String fieldName(final int index) {
        return "argument" + index;
    }
    
    public String getSuffix() {
        return RandomString.hashOf(this.specialMethodInvocation.getMethodDescription().hashCode()) + (this.serializableProxy ? "S" : "0");
    }
    
    public DynamicType make(final String auxiliaryTypeName, final ClassFileVersion classFileVersion, final MethodAccessorFactory methodAccessorFactory) {
        final MethodDescription accessorMethod = methodAccessorFactory.registerAccessorFor(this.specialMethodInvocation, MethodAccessorFactory.AccessType.DEFAULT);
        final LinkedHashMap<String, TypeDescription> parameterFields = extractFields(accessorMethod);
        DynamicType.Builder<?> builder = new ByteBuddy(classFileVersion).with(TypeValidation.DISABLED).with(PrecomputedMethodGraph.INSTANCE).subclass(Object.class, ConstructorStrategy.Default.NO_CONSTRUCTORS).name(auxiliaryTypeName).modifiers(MethodCallProxy.DEFAULT_TYPE_MODIFIER).implement(Runnable.class, Callable.class).intercept(new MethodCall(accessorMethod, this.assigner)).implement((Type[])(this.serializableProxy ? new Class[] { Serializable.class } : new Class[0])).defineConstructor(new ModifierContributor.ForMethod[0]).withParameters(parameterFields.values()).intercept(ConstructorCall.INSTANCE);
        for (final Map.Entry<String, TypeDescription> field : parameterFields.entrySet()) {
            builder = builder.defineField(field.getKey(), field.getValue(), Visibility.PRIVATE);
        }
        return builder.make();
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.serializableProxy == ((MethodCallProxy)o).serializableProxy && this.specialMethodInvocation.equals(((MethodCallProxy)o).specialMethodInvocation) && this.assigner.equals(((MethodCallProxy)o).assigner));
    }
    
    @Override
    public int hashCode() {
        return ((this.getClass().hashCode() * 31 + this.specialMethodInvocation.hashCode()) * 31 + (this.serializableProxy ? 1 : 0)) * 31 + this.assigner.hashCode();
    }
    
    protected enum PrecomputedMethodGraph implements MethodGraph.Compiler
    {
        INSTANCE;
        
        private final transient MethodGraph.Linked methodGraph;
        
        private PrecomputedMethodGraph() {
            final LinkedHashMap<MethodDescription.SignatureToken, MethodGraph.Node> nodes = new LinkedHashMap<MethodDescription.SignatureToken, MethodGraph.Node>();
            final MethodDescription callMethod = new MethodDescription.Latent(TypeDescription.ForLoadedType.of(Callable.class), "call", 1025, Collections.emptyList(), TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class), Collections.emptyList(), Collections.singletonList(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Exception.class)), Collections.emptyList(), AnnotationValue.UNDEFINED, TypeDescription.Generic.UNDEFINED);
            nodes.put(callMethod.asSignatureToken(), new MethodGraph.Node.Simple(callMethod));
            final MethodDescription runMethod = new MethodDescription.Latent(TypeDescription.ForLoadedType.of(Runnable.class), "run", 1025, Collections.emptyList(), TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Void.TYPE), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), AnnotationValue.UNDEFINED, TypeDescription.Generic.UNDEFINED);
            nodes.put(runMethod.asSignatureToken(), new MethodGraph.Node.Simple(runMethod));
            final MethodGraph methodGraph = new MethodGraph.Simple(nodes);
            this.methodGraph = new MethodGraph.Linked.Delegation(methodGraph, methodGraph, Collections.emptyMap());
        }
        
        public MethodGraph.Linked compile(final TypeDefinition typeDefinition) {
            return this.methodGraph;
        }
        
        @Deprecated
        public MethodGraph.Linked compile(final TypeDescription typeDescription) {
            return this.methodGraph;
        }
        
        public MethodGraph.Linked compile(final TypeDefinition typeDefinition, final TypeDescription viewPoint) {
            return this.methodGraph;
        }
        
        @Deprecated
        public MethodGraph.Linked compile(final TypeDescription typeDefinition, final TypeDescription viewPoint) {
            return this.methodGraph;
        }
    }
    
    protected enum ConstructorCall implements Implementation
    {
        INSTANCE;
        
        private final MethodDescription objectTypeDefaultConstructor;
        
        private ConstructorCall() {
            this.objectTypeDefaultConstructor = (MethodDescription)TypeDescription.ForLoadedType.of(Object.class).getDeclaredMethods().filter(ElementMatchers.isConstructor()).getOnly();
        }
        
        public InstrumentedType prepare(final InstrumentedType instrumentedType) {
            return instrumentedType;
        }
        
        public ByteCodeAppender appender(final Target implementationTarget) {
            return new Appender(implementationTarget.getInstrumentedType());
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class Appender implements ByteCodeAppender
        {
            private final TypeDescription instrumentedType;
            
            private Appender(final TypeDescription instrumentedType) {
                this.instrumentedType = instrumentedType;
            }
            
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
                final FieldList<?> fieldList = this.instrumentedType.getDeclaredFields();
                final StackManipulation[] fieldLoading = new StackManipulation[fieldList.size()];
                int index = 0;
                for (final FieldDescription fieldDescription : fieldList) {
                    fieldLoading[index] = new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.loadThis(), MethodVariableAccess.load(instrumentedMethod.getParameters().get(index)), FieldAccess.forField(fieldDescription).write() });
                    ++index;
                }
                final StackManipulation.Size stackSize = new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.loadThis(), MethodInvocation.invoke(ConstructorCall.INSTANCE.objectTypeDefaultConstructor), new StackManipulation.Compound(fieldLoading), MethodReturn.VOID }).apply(methodVisitor, implementationContext);
                return new Size(stackSize.getMaximalSize(), instrumentedMethod.getStackSize());
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedType.equals(((Appender)o).instrumentedType));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class MethodCall implements Implementation
    {
        private final MethodDescription accessorMethod;
        private final Assigner assigner;
        
        protected MethodCall(final MethodDescription accessorMethod, final Assigner assigner) {
            this.accessorMethod = accessorMethod;
            this.assigner = assigner;
        }
        
        public InstrumentedType prepare(final InstrumentedType instrumentedType) {
            return instrumentedType;
        }
        
        public ByteCodeAppender appender(final Target implementationTarget) {
            return new Appender(implementationTarget.getInstrumentedType());
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.accessorMethod.equals(((MethodCall)o).accessorMethod) && this.assigner.equals(((MethodCall)o).assigner));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.accessorMethod.hashCode()) * 31 + this.assigner.hashCode();
        }
        
        @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
        protected class Appender implements ByteCodeAppender
        {
            private final TypeDescription instrumentedType;
            final /* synthetic */ MethodCall this$0;
            
            private Appender(final TypeDescription instrumentedType) {
                this.instrumentedType = instrumentedType;
            }
            
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
                final FieldList<?> fieldList = this.instrumentedType.getDeclaredFields();
                final List<StackManipulation> fieldLoadings = new ArrayList<StackManipulation>(fieldList.size());
                for (final FieldDescription fieldDescription : fieldList) {
                    fieldLoadings.add(new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.loadThis(), FieldAccess.forField(fieldDescription).read() }));
                }
                final StackManipulation.Size stackSize = new StackManipulation.Compound(new StackManipulation[] { new StackManipulation.Compound(fieldLoadings), MethodInvocation.invoke(MethodCall.this.accessorMethod), MethodCall.this.assigner.assign(MethodCall.this.accessorMethod.getReturnType(), instrumentedMethod.getReturnType(), Assigner.Typing.DYNAMIC), MethodReturn.of(instrumentedMethod.getReturnType()) }).apply(methodVisitor, implementationContext);
                return new Size(stackSize.getMaximalSize(), instrumentedMethod.getStackSize());
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedType.equals(((Appender)o).instrumentedType) && MethodCall.this.equals(((Appender)o).this$0));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + MethodCall.this.hashCode();
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class AssignableSignatureCall extends StackManipulation.AbstractBase
    {
        private final Implementation.SpecialMethodInvocation specialMethodInvocation;
        private final boolean serializable;
        
        public AssignableSignatureCall(final Implementation.SpecialMethodInvocation specialMethodInvocation, final boolean serializable) {
            this.specialMethodInvocation = specialMethodInvocation;
            this.serializable = serializable;
        }
        
        public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            final TypeDescription auxiliaryType = implementationContext.register(new MethodCallProxy(this.specialMethodInvocation, this.serializable));
            return new StackManipulation.Compound(new StackManipulation[] { TypeCreation.of(auxiliaryType), Duplication.SINGLE, MethodVariableAccess.allArgumentsOf(this.specialMethodInvocation.getMethodDescription()).prependThisReference(), MethodInvocation.invoke((MethodDescription.InDefinedShape)auxiliaryType.getDeclaredMethods().filter(ElementMatchers.isConstructor()).getOnly()) }).apply(methodVisitor, implementationContext);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.serializable == ((AssignableSignatureCall)o).serializable && this.specialMethodInvocation.equals(((AssignableSignatureCall)o).specialMethodInvocation));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.specialMethodInvocation.hashCode()) * 31 + (this.serializable ? 1 : 0);
        }
    }
}
