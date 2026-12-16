// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ByteCodeElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.MethodGraph;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.CachedReturnPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodReturn;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.Visibility;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.FieldAccess;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nonnull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.RandomString;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.FieldVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.TypeWriter;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Set;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.AnnotationValueFilter;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ClassVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.TypeInitializer;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Opcodes;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.auxiliary.AuxiliaryType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.InstrumentedType.Prepareable;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.CompoundList;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.InstrumentedType;

public interface Implementation extends InstrumentedType.Prepareable
{
    ByteCodeAppender appender(final Target p0);
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Compound implements Implementation
    {
        private final List<Implementation> implementations;
        
        public Compound(final Implementation... implementation) {
            this(Arrays.asList(implementation));
        }
        
        public Compound(final List<? extends Implementation> implementations) {
            this.implementations = new ArrayList<Implementation>();
            for (final Implementation implementation : implementations) {
                if (implementation instanceof Composable) {
                    this.implementations.addAll(((Composable)implementation).implementations);
                    this.implementations.add(((Composable)implementation).composable);
                }
                else if (implementation instanceof Compound) {
                    this.implementations.addAll(((Compound)implementation).implementations);
                }
                else {
                    this.implementations.add(implementation);
                }
            }
        }
        
        public InstrumentedType prepare(InstrumentedType instrumentedType) {
            for (final Implementation implementation : this.implementations) {
                instrumentedType = implementation.prepare(instrumentedType);
            }
            return instrumentedType;
        }
        
        public ByteCodeAppender appender(final Target implementationTarget) {
            final ByteCodeAppender[] byteCodeAppender = new ByteCodeAppender[this.implementations.size()];
            int index = 0;
            for (final Implementation implementation : this.implementations) {
                byteCodeAppender[index++] = implementation.appender(implementationTarget);
            }
            return new ByteCodeAppender.Compound(byteCodeAppender);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.implementations.equals(((Compound)o).implementations));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.implementations.hashCode();
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Composable implements Implementation.Composable
        {
            private final Implementation.Composable composable;
            private final List<Implementation> implementations;
            
            public Composable(final Implementation implementation, final Implementation.Composable composable) {
                this(Collections.singletonList(implementation), composable);
            }
            
            public Composable(final List<? extends Implementation> implementations, final Implementation.Composable composable) {
                this.implementations = new ArrayList<Implementation>();
                for (final Implementation implementation : implementations) {
                    if (implementation instanceof Composable) {
                        this.implementations.addAll(((Composable)implementation).implementations);
                        this.implementations.add(((Composable)implementation).composable);
                    }
                    else if (implementation instanceof Compound) {
                        this.implementations.addAll(((Compound)implementation).implementations);
                    }
                    else {
                        this.implementations.add(implementation);
                    }
                }
                if (composable instanceof Composable) {
                    this.implementations.addAll(((Composable)composable).implementations);
                    this.composable = ((Composable)composable).composable;
                }
                else {
                    this.composable = composable;
                }
            }
            
            public InstrumentedType prepare(InstrumentedType instrumentedType) {
                for (final Implementation implementation : this.implementations) {
                    instrumentedType = implementation.prepare(instrumentedType);
                }
                return this.composable.prepare(instrumentedType);
            }
            
            public ByteCodeAppender appender(final Target implementationTarget) {
                final ByteCodeAppender[] byteCodeAppender = new ByteCodeAppender[this.implementations.size() + 1];
                int index = 0;
                for (final Implementation implementation : this.implementations) {
                    byteCodeAppender[index++] = implementation.appender(implementationTarget);
                }
                byteCodeAppender[index] = this.composable.appender(implementationTarget);
                return new ByteCodeAppender.Compound(byteCodeAppender);
            }
            
            public Implementation andThen(final Implementation implementation) {
                return new Compound(CompoundList.of(this.implementations, this.composable.andThen(implementation)));
            }
            
            public Implementation.Composable andThen(final Implementation.Composable implementation) {
                return new Composable(this.implementations, this.composable.andThen(implementation));
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.composable.equals(((Composable)o).composable) && this.implementations.equals(((Composable)o).implementations));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.composable.hashCode()) * 31 + this.implementations.hashCode();
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Simple implements Implementation
    {
        private static final int NO_ADDITIONAL_VARIABLES = 0;
        private final ByteCodeAppender byteCodeAppender;
        
        public Simple(final ByteCodeAppender... byteCodeAppender) {
            this.byteCodeAppender = new ByteCodeAppender.Compound(byteCodeAppender);
        }
        
        public Simple(final StackManipulation... stackManipulation) {
            this.byteCodeAppender = new ByteCodeAppender.Simple(stackManipulation);
        }
        
        public static Implementation of(final Dispatcher dispatcher) {
            return of(dispatcher, 0);
        }
        
        public static Implementation of(final Dispatcher dispatcher, final int additionalVariableLength) {
            return of(dispatcher, NoOp.INSTANCE, additionalVariableLength);
        }
        
        public static Implementation of(final Dispatcher dispatcher, final InstrumentedType.Prepareable prepareable) {
            return of(dispatcher, prepareable, 0);
        }
        
        public static Implementation of(final Dispatcher dispatcher, final InstrumentedType.Prepareable prepareable, final int additionalVariableLength) {
            if (additionalVariableLength < 0) {
                throw new IllegalArgumentException("Additional variable length cannot be negative: " + additionalVariableLength);
            }
            return new ForDispatcher(dispatcher, prepareable, additionalVariableLength);
        }
        
        public InstrumentedType prepare(final InstrumentedType instrumentedType) {
            return instrumentedType;
        }
        
        public ByteCodeAppender appender(final Target implementationTarget) {
            return this.byteCodeAppender;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.byteCodeAppender.equals(((Simple)o).byteCodeAppender));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.byteCodeAppender.hashCode();
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class ForDispatcher implements Implementation
        {
            private final Dispatcher dispatcher;
            private final InstrumentedType.Prepareable prepareable;
            private final int additionalVariableLength;
            
            protected ForDispatcher(final Dispatcher dispatcher, final InstrumentedType.Prepareable prepareable, final int additionalVariableLength) {
                this.dispatcher = dispatcher;
                this.prepareable = prepareable;
                this.additionalVariableLength = additionalVariableLength;
            }
            
            public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                return this.prepareable.prepare(instrumentedType);
            }
            
            public ByteCodeAppender appender(final Target implementationTarget) {
                return new Appender(implementationTarget);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.additionalVariableLength == ((ForDispatcher)o).additionalVariableLength && this.dispatcher.equals(((ForDispatcher)o).dispatcher) && this.prepareable.equals(((ForDispatcher)o).prepareable));
            }
            
            @Override
            public int hashCode() {
                return ((this.getClass().hashCode() * 31 + this.dispatcher.hashCode()) * 31 + this.prepareable.hashCode()) * 31 + this.additionalVariableLength;
            }
            
            @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
            protected class Appender implements ByteCodeAppender
            {
                private final Target implementationTarget;
                final /* synthetic */ ForDispatcher this$0;
                
                protected Appender(final Target implementationTarget) {
                    this.implementationTarget = implementationTarget;
                }
                
                public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
                    return new Size(ForDispatcher.this.dispatcher.apply(this.implementationTarget, instrumentedMethod).apply(methodVisitor, implementationContext).getMaximalSize(), instrumentedMethod.getStackSize() + ForDispatcher.this.additionalVariableLength);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.implementationTarget.equals(((Appender)o).implementationTarget) && ForDispatcher.this.equals(((Appender)o).this$0));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.implementationTarget.hashCode()) * 31 + ForDispatcher.this.hashCode();
                }
            }
        }
        
        public interface Dispatcher
        {
            StackManipulation apply(final Target p0, final MethodDescription p1);
        }
    }
    
    public interface Context extends MethodAccessorFactory
    {
        TypeDescription register(final AuxiliaryType p0);
        
        FieldDescription.InDefinedShape cache(final StackManipulation p0, final TypeDescription p1);
        
        TypeDescription getInstrumentedType();
        
        ClassFileVersion getClassFileVersion();
        
        FrameGeneration getFrameGeneration();
        
        public enum FrameGeneration
        {
            GENERATE(true) {
                public void generate(final MethodVisitor methodVisitor, final int type, final int stackCount, @MaybeNull final Object[] stack, final int changedLocalVariableCount, @MaybeNull final Object[] changedLocalVariable, final int fullLocalVariableCount, @MaybeNull final Object[] fullLocalVariable) {
                    methodVisitor.visitFrame(type, changedLocalVariableCount, changedLocalVariable, stackCount, stack);
                }
            }, 
            EXPAND(true) {
                public void generate(final MethodVisitor methodVisitor, final int type, final int stackCount, @MaybeNull final Object[] stack, final int changedLocalVariableCount, @MaybeNull final Object[] changedLocalVariable, final int fullLocalVariableCount, @MaybeNull final Object[] fullLocalVariable) {
                    methodVisitor.visitFrame(-1, fullLocalVariableCount, fullLocalVariable, stackCount, stack);
                }
            }, 
            DISABLED(false) {
                public void generate(final MethodVisitor methodVisitor, final int type, final int stackCount, @MaybeNull final Object[] stack, final int changedLocalVariableCount, @MaybeNull final Object[] changedLocalVariable, final int fullLocalVariableCount, @MaybeNull final Object[] fullLocalVariable) {
                }
            };
            
            private static final Object[] EMPTY;
            private final boolean active;
            
            private FrameGeneration(final boolean active) {
                this.active = active;
            }
            
            public boolean isActive() {
                return this.active;
            }
            
            public void same(final MethodVisitor methodVisitor, final List<? extends TypeDefinition> localVariables) {
                this.generate(methodVisitor, 3, FrameGeneration.EMPTY.length, FrameGeneration.EMPTY, FrameGeneration.EMPTY.length, FrameGeneration.EMPTY, localVariables.size(), toStackMapFrames(localVariables));
            }
            
            public void same1(final MethodVisitor methodVisitor, final TypeDefinition stackValue, final List<? extends TypeDefinition> localVariables) {
                this.generate(methodVisitor, 4, 1, new Object[] { toStackMapFrame(stackValue) }, FrameGeneration.EMPTY.length, FrameGeneration.EMPTY, localVariables.size(), toStackMapFrames(localVariables));
            }
            
            public void append(final MethodVisitor methodVisitor, final List<? extends TypeDefinition> appended, final List<? extends TypeDefinition> localVariables) {
                this.generate(methodVisitor, 1, FrameGeneration.EMPTY.length, FrameGeneration.EMPTY, appended.size(), toStackMapFrames(appended), localVariables.size() + appended.size(), toStackMapFrames(CompoundList.of(localVariables, appended)));
            }
            
            public void chop(final MethodVisitor methodVisitor, final int chopped, final List<? extends TypeDefinition> localVariables) {
                this.generate(methodVisitor, 2, FrameGeneration.EMPTY.length, FrameGeneration.EMPTY, chopped, FrameGeneration.EMPTY, localVariables.size(), toStackMapFrames(localVariables));
            }
            
            public void full(final MethodVisitor methodVisitor, final List<? extends TypeDefinition> stackValues, final List<? extends TypeDefinition> localVariables) {
                this.generate(methodVisitor, 0, stackValues.size(), toStackMapFrames(stackValues), localVariables.size(), toStackMapFrames(localVariables), localVariables.size(), toStackMapFrames(localVariables));
            }
            
            protected abstract void generate(final MethodVisitor p0, final int p1, final int p2, @MaybeNull final Object[] p3, final int p4, @MaybeNull final Object[] p5, final int p6, @MaybeNull final Object[] p7);
            
            private static Object[] toStackMapFrames(final List<? extends TypeDefinition> typeDefinitions) {
                final Object[] value = typeDefinitions.isEmpty() ? FrameGeneration.EMPTY : new Object[typeDefinitions.size()];
                for (int index = 0; index < typeDefinitions.size(); ++index) {
                    value[index] = toStackMapFrame((TypeDefinition)typeDefinitions.get(index));
                }
                return value;
            }
            
            private static Object toStackMapFrame(final TypeDefinition typeDefinition) {
                if (typeDefinition.represents(Boolean.TYPE) || typeDefinition.represents(Byte.TYPE) || typeDefinition.represents(Short.TYPE) || typeDefinition.represents(Character.TYPE) || typeDefinition.represents(Integer.TYPE)) {
                    return Opcodes.INTEGER;
                }
                if (typeDefinition.represents(Long.TYPE)) {
                    return Opcodes.LONG;
                }
                if (typeDefinition.represents(Float.TYPE)) {
                    return Opcodes.FLOAT;
                }
                if (typeDefinition.represents(Double.TYPE)) {
                    return Opcodes.DOUBLE;
                }
                return typeDefinition.asErasure().getInternalName();
            }
            
            static {
                EMPTY = new Object[0];
            }
        }
        
        public static class Disabled extends ExtractableView.AbstractBase
        {
            protected Disabled(final TypeDescription instrumentedType, final ClassFileVersion classFileVersion, final FrameGeneration frameGeneration) {
                super(instrumentedType, classFileVersion, frameGeneration);
            }
            
            public boolean isEnabled() {
                return false;
            }
            
            public List<DynamicType> getAuxiliaryTypes() {
                return Collections.emptyList();
            }
            
            public void drain(final TypeInitializer.Drain drain, final ClassVisitor classVisitor, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                drain.apply(classVisitor, TypeInitializer.None.INSTANCE, this);
            }
            
            public TypeDescription register(final AuxiliaryType auxiliaryType) {
                throw new IllegalStateException("Registration of auxiliary types was disabled: " + auxiliaryType);
            }
            
            public MethodDescription.InDefinedShape registerAccessorFor(final SpecialMethodInvocation specialMethodInvocation, final AccessType accessType) {
                throw new IllegalStateException("Registration of method accessors was disabled: " + specialMethodInvocation.getMethodDescription());
            }
            
            public MethodDescription.InDefinedShape registerGetterFor(final FieldDescription fieldDescription, final AccessType accessType) {
                throw new IllegalStateException("Registration of field accessor was disabled: " + fieldDescription);
            }
            
            public MethodDescription.InDefinedShape registerSetterFor(final FieldDescription fieldDescription, final AccessType accessType) {
                throw new IllegalStateException("Registration of field accessor was disabled: " + fieldDescription);
            }
            
            public FieldDescription.InDefinedShape cache(final StackManipulation fieldValue, final TypeDescription fieldType) {
                throw new IllegalStateException("Field values caching was disabled: " + fieldType);
            }
            
            public enum Factory implements Context.Factory
            {
                INSTANCE;
                
                @Deprecated
                public ExtractableView make(final TypeDescription instrumentedType, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final TypeInitializer typeInitializer, final ClassFileVersion classFileVersion, final ClassFileVersion auxiliaryClassFileVersion) {
                    return this.make(instrumentedType, auxiliaryTypeNamingStrategy, typeInitializer, classFileVersion, auxiliaryClassFileVersion, classFileVersion.isAtLeast(ClassFileVersion.JAVA_V6) ? FrameGeneration.GENERATE : FrameGeneration.DISABLED);
                }
                
                public ExtractableView make(final TypeDescription instrumentedType, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final TypeInitializer typeInitializer, final ClassFileVersion classFileVersion, final ClassFileVersion auxiliaryClassFileVersion, final FrameGeneration frameGeneration) {
                    if (typeInitializer.isDefined()) {
                        throw new IllegalStateException("Cannot define type initializer which was explicitly disabled: " + typeInitializer);
                    }
                    return new Disabled(instrumentedType, classFileVersion, frameGeneration);
                }
            }
        }
        
        public static class Default extends ExtractableView.AbstractBase
        {
            public static final String ACCESSOR_METHOD_SUFFIX = "accessor";
            public static final String FIELD_CACHE_PREFIX = "cachedValue";
            private final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy;
            private final TypeInitializer typeInitializer;
            private final ClassFileVersion auxiliaryClassFileVersion;
            private final Map<SpecialMethodInvocation, DelegationRecord> registeredAccessorMethods;
            private final Map<FieldDescription, DelegationRecord> registeredGetters;
            private final Map<FieldDescription, DelegationRecord> registeredSetters;
            private final Map<AuxiliaryType, DynamicType> auxiliaryTypes;
            private final Map<FieldCacheEntry, FieldDescription.InDefinedShape> registeredFieldCacheEntries;
            private final Set<FieldDescription.InDefinedShape> registeredFieldCacheFields;
            private final String suffix;
            private boolean fieldCacheCanAppendEntries;
            
            protected Default(final TypeDescription instrumentedType, final ClassFileVersion classFileVersion, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final TypeInitializer typeInitializer, final ClassFileVersion auxiliaryClassFileVersion, final FrameGeneration frameGeneration, final String suffix) {
                super(instrumentedType, classFileVersion, frameGeneration);
                this.auxiliaryTypeNamingStrategy = auxiliaryTypeNamingStrategy;
                this.typeInitializer = typeInitializer;
                this.auxiliaryClassFileVersion = auxiliaryClassFileVersion;
                this.suffix = suffix;
                this.registeredAccessorMethods = new HashMap<SpecialMethodInvocation, DelegationRecord>();
                this.registeredGetters = new HashMap<FieldDescription, DelegationRecord>();
                this.registeredSetters = new HashMap<FieldDescription, DelegationRecord>();
                this.auxiliaryTypes = new HashMap<AuxiliaryType, DynamicType>();
                this.registeredFieldCacheEntries = new HashMap<FieldCacheEntry, FieldDescription.InDefinedShape>();
                this.registeredFieldCacheFields = new HashSet<FieldDescription.InDefinedShape>();
                this.fieldCacheCanAppendEntries = true;
            }
            
            public boolean isEnabled() {
                return true;
            }
            
            public MethodDescription.InDefinedShape registerAccessorFor(final SpecialMethodInvocation specialMethodInvocation, final AccessType accessType) {
                DelegationRecord record = this.registeredAccessorMethods.get(specialMethodInvocation);
                record = ((record == null) ? new AccessorMethodDelegation(this.instrumentedType, this.suffix, accessType, specialMethodInvocation) : record.with(accessType));
                this.registeredAccessorMethods.put(specialMethodInvocation, record);
                return record.getMethod();
            }
            
            public MethodDescription.InDefinedShape registerGetterFor(final FieldDescription fieldDescription, final AccessType accessType) {
                DelegationRecord record = this.registeredGetters.get(fieldDescription);
                record = ((record == null) ? new FieldGetterDelegation(this.instrumentedType, this.suffix, accessType, fieldDescription) : record.with(accessType));
                this.registeredGetters.put(fieldDescription, record);
                return record.getMethod();
            }
            
            public MethodDescription.InDefinedShape registerSetterFor(final FieldDescription fieldDescription, final AccessType accessType) {
                DelegationRecord record = this.registeredSetters.get(fieldDescription);
                record = ((record == null) ? new FieldSetterDelegation(this.instrumentedType, this.suffix, accessType, fieldDescription) : record.with(accessType));
                this.registeredSetters.put(fieldDescription, record);
                return record.getMethod();
            }
            
            public TypeDescription register(final AuxiliaryType auxiliaryType) {
                DynamicType dynamicType = this.auxiliaryTypes.get(auxiliaryType);
                if (dynamicType == null) {
                    dynamicType = auxiliaryType.make(this.auxiliaryTypeNamingStrategy.name(this.instrumentedType, auxiliaryType), this.auxiliaryClassFileVersion, this);
                    this.auxiliaryTypes.put(auxiliaryType, dynamicType);
                }
                return dynamicType.getTypeDescription();
            }
            
            public List<DynamicType> getAuxiliaryTypes() {
                return new ArrayList<DynamicType>(this.auxiliaryTypes.values());
            }
            
            public FieldDescription.InDefinedShape cache(final StackManipulation fieldValue, final TypeDescription fieldType) {
                final FieldCacheEntry fieldCacheEntry = new FieldCacheEntry(fieldValue, fieldType);
                FieldDescription.InDefinedShape fieldCache = this.registeredFieldCacheEntries.get(fieldCacheEntry);
                if (fieldCache != null) {
                    return fieldCache;
                }
                if (!this.fieldCacheCanAppendEntries) {
                    throw new IllegalStateException("Cached values cannot be registered after defining the type initializer for " + this.instrumentedType);
                }
                int hashCode = fieldValue.hashCode();
                do {
                    fieldCache = new CacheValueField(this.instrumentedType, fieldType.asGenericType(), this.suffix, hashCode++);
                } while (!this.registeredFieldCacheFields.add(fieldCache));
                this.registeredFieldCacheEntries.put(fieldCacheEntry, fieldCache);
                return fieldCache;
            }
            
            public void drain(final TypeInitializer.Drain drain, final ClassVisitor classVisitor, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                this.fieldCacheCanAppendEntries = false;
                TypeInitializer typeInitializer = this.typeInitializer;
                for (final Map.Entry<FieldCacheEntry, FieldDescription.InDefinedShape> entry : this.registeredFieldCacheEntries.entrySet()) {
                    final FieldVisitor fieldVisitor = classVisitor.visitField(entry.getValue().getModifiers(), entry.getValue().getInternalName(), entry.getValue().getDescriptor(), entry.getValue().getGenericSignature(), FieldDescription.NO_DEFAULT_VALUE);
                    if (fieldVisitor != null) {
                        fieldVisitor.visitEnd();
                        typeInitializer = typeInitializer.expandWith(entry.getKey().storeIn(entry.getValue()));
                    }
                }
                drain.apply(classVisitor, typeInitializer, this);
                for (final TypeWriter.MethodPool.Record record : this.registeredAccessorMethods.values()) {
                    record.apply(classVisitor, this, annotationValueFilterFactory);
                }
                for (final TypeWriter.MethodPool.Record record : this.registeredGetters.values()) {
                    record.apply(classVisitor, this, annotationValueFilterFactory);
                }
                for (final TypeWriter.MethodPool.Record record : this.registeredSetters.values()) {
                    record.apply(classVisitor, this, annotationValueFilterFactory);
                }
            }
            
            protected static class CacheValueField extends FieldDescription.InDefinedShape.AbstractBase
            {
                private final TypeDescription instrumentedType;
                private final TypeDescription.Generic fieldType;
                private final String name;
                
                protected CacheValueField(final TypeDescription instrumentedType, final TypeDescription.Generic fieldType, final String suffix, final int hashCode) {
                    this.instrumentedType = instrumentedType;
                    this.fieldType = fieldType;
                    this.name = "cachedValue$" + suffix + "$" + RandomString.hashOf(hashCode);
                }
                
                public TypeDescription.Generic getType() {
                    return this.fieldType;
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    return new AnnotationList.Empty();
                }
                
                @Nonnull
                public TypeDescription getDeclaringType() {
                    return this.instrumentedType;
                }
                
                public int getModifiers() {
                    return 0x1018 | (this.instrumentedType.isInterface() ? 1 : 2);
                }
                
                public String getName() {
                    return this.name;
                }
            }
            
            protected static class FieldCacheEntry implements StackManipulation
            {
                private final StackManipulation fieldValue;
                private final TypeDescription fieldType;
                
                protected FieldCacheEntry(final StackManipulation fieldValue, final TypeDescription fieldType) {
                    this.fieldValue = fieldValue;
                    this.fieldType = fieldType;
                }
                
                protected ByteCodeAppender storeIn(final FieldDescription fieldDescription) {
                    return new ByteCodeAppender.Simple(new StackManipulation[] { this, FieldAccess.forField(fieldDescription).write() });
                }
                
                protected TypeDescription getFieldType() {
                    return this.fieldType;
                }
                
                public boolean isValid() {
                    return this.fieldValue.isValid();
                }
                
                public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                    return this.fieldValue.apply(methodVisitor, implementationContext);
                }
                
                @Override
                public int hashCode() {
                    int result = this.fieldValue.hashCode();
                    result = 31 * result + this.fieldType.hashCode();
                    return result;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (other == null || this.getClass() != other.getClass()) {
                        return false;
                    }
                    final FieldCacheEntry fieldCacheEntry = (FieldCacheEntry)other;
                    return this.fieldValue.equals(fieldCacheEntry.fieldValue) && this.fieldType.equals(fieldCacheEntry.fieldType);
                }
            }
            
            protected abstract static class AbstractPropertyAccessorMethod extends MethodDescription.InDefinedShape.AbstractBase
            {
                public int getModifiers() {
                    return 0x1000 | this.getBaseModifiers() | (this.getDeclaringType().isInterface() ? 1 : 16);
                }
                
                protected abstract int getBaseModifiers();
            }
            
            protected static class AccessorMethod extends AbstractPropertyAccessorMethod
            {
                private final TypeDescription instrumentedType;
                private final MethodDescription methodDescription;
                private final String name;
                
                protected AccessorMethod(final TypeDescription instrumentedType, final MethodDescription methodDescription, final TypeDescription typeDescription, final String suffix) {
                    this.instrumentedType = instrumentedType;
                    this.methodDescription = methodDescription;
                    this.name = methodDescription.getInternalName() + "$" + "accessor" + "$" + suffix + (typeDescription.isInterface() ? ("$" + RandomString.hashOf(typeDescription.hashCode())) : "");
                }
                
                public TypeDescription.Generic getReturnType() {
                    return this.methodDescription.getReturnType().asRawType();
                }
                
                public ParameterList<ParameterDescription.InDefinedShape> getParameters() {
                    return new ParameterList.Explicit.ForTypes(this, this.methodDescription.getParameters().asTypeList().asRawTypes());
                }
                
                public TypeList.Generic getExceptionTypes() {
                    return this.methodDescription.getExceptionTypes().asRawTypes();
                }
                
                @MaybeNull
                public AnnotationValue<?, ?> getDefaultValue() {
                    return AnnotationValue.UNDEFINED;
                }
                
                public TypeList.Generic getTypeVariables() {
                    return new TypeList.Generic.Empty();
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    return new AnnotationList.Empty();
                }
                
                @Nonnull
                public TypeDescription getDeclaringType() {
                    return this.instrumentedType;
                }
                
                @Override
                protected int getBaseModifiers() {
                    return this.methodDescription.isStatic() ? 8 : 0;
                }
                
                public String getInternalName() {
                    return this.name;
                }
            }
            
            protected static class FieldGetter extends AbstractPropertyAccessorMethod
            {
                private final TypeDescription instrumentedType;
                private final FieldDescription fieldDescription;
                private final String name;
                
                protected FieldGetter(final TypeDescription instrumentedType, final FieldDescription fieldDescription, final String suffix) {
                    this.instrumentedType = instrumentedType;
                    this.fieldDescription = fieldDescription;
                    this.name = fieldDescription.getName() + "$" + "accessor" + "$" + suffix;
                }
                
                public TypeDescription.Generic getReturnType() {
                    return this.fieldDescription.getType().asRawType();
                }
                
                public ParameterList<ParameterDescription.InDefinedShape> getParameters() {
                    return new ParameterList.Empty<ParameterDescription.InDefinedShape>();
                }
                
                public TypeList.Generic getExceptionTypes() {
                    return new TypeList.Generic.Empty();
                }
                
                @MaybeNull
                public AnnotationValue<?, ?> getDefaultValue() {
                    return AnnotationValue.UNDEFINED;
                }
                
                public TypeList.Generic getTypeVariables() {
                    return new TypeList.Generic.Empty();
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    return new AnnotationList.Empty();
                }
                
                @Nonnull
                public TypeDescription getDeclaringType() {
                    return this.instrumentedType;
                }
                
                @Override
                protected int getBaseModifiers() {
                    return this.fieldDescription.isStatic() ? 8 : 0;
                }
                
                public String getInternalName() {
                    return this.name;
                }
            }
            
            protected static class FieldSetter extends AbstractPropertyAccessorMethod
            {
                private final TypeDescription instrumentedType;
                private final FieldDescription fieldDescription;
                private final String name;
                
                protected FieldSetter(final TypeDescription instrumentedType, final FieldDescription fieldDescription, final String suffix) {
                    this.instrumentedType = instrumentedType;
                    this.fieldDescription = fieldDescription;
                    this.name = fieldDescription.getName() + "$" + "accessor" + "$" + suffix;
                }
                
                public TypeDescription.Generic getReturnType() {
                    return TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Void.TYPE);
                }
                
                public ParameterList<ParameterDescription.InDefinedShape> getParameters() {
                    return new ParameterList.Explicit.ForTypes(this, Collections.singletonList(this.fieldDescription.getType().asRawType()));
                }
                
                public TypeList.Generic getExceptionTypes() {
                    return new TypeList.Generic.Empty();
                }
                
                @MaybeNull
                public AnnotationValue<?, ?> getDefaultValue() {
                    return AnnotationValue.UNDEFINED;
                }
                
                public TypeList.Generic getTypeVariables() {
                    return new TypeList.Generic.Empty();
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    return new AnnotationList.Empty();
                }
                
                @Nonnull
                public TypeDescription getDeclaringType() {
                    return this.instrumentedType;
                }
                
                @Override
                protected int getBaseModifiers() {
                    return this.fieldDescription.isStatic() ? 8 : 0;
                }
                
                public String getInternalName() {
                    return this.name;
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected abstract static class DelegationRecord extends TypeWriter.MethodPool.Record.ForDefinedMethod implements ByteCodeAppender
            {
                protected final MethodDescription.InDefinedShape methodDescription;
                protected final Visibility visibility;
                
                protected DelegationRecord(final MethodDescription.InDefinedShape methodDescription, final Visibility visibility) {
                    this.methodDescription = methodDescription;
                    this.visibility = visibility;
                }
                
                protected abstract DelegationRecord with(final AccessType p0);
                
                public MethodDescription.InDefinedShape getMethod() {
                    return this.methodDescription;
                }
                
                public TypeWriter.MethodPool.Record.Sort getSort() {
                    return TypeWriter.MethodPool.Record.Sort.IMPLEMENTED;
                }
                
                public Visibility getVisibility() {
                    return this.visibility;
                }
                
                public void applyHead(final MethodVisitor methodVisitor) {
                }
                
                public void applyBody(final MethodVisitor methodVisitor, final Context implementationContext, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                    methodVisitor.visitCode();
                    final Size size = this.applyCode(methodVisitor, implementationContext);
                    methodVisitor.visitMaxs(size.getOperandStackSize(), size.getLocalVariableSize());
                }
                
                public void applyAttributes(final MethodVisitor methodVisitor, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                }
                
                public Size applyCode(final MethodVisitor methodVisitor, final Context implementationContext) {
                    return this.apply(methodVisitor, implementationContext, this.getMethod());
                }
                
                public TypeWriter.MethodPool.Record prepend(final ByteCodeAppender byteCodeAppender) {
                    throw new UnsupportedOperationException("Cannot prepend code to a delegation for " + this.methodDescription);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.visibility.equals(((DelegationRecord)o).visibility) && this.methodDescription.equals(((DelegationRecord)o).methodDescription));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.methodDescription.hashCode()) * 31 + this.visibility.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class AccessorMethodDelegation extends DelegationRecord
            {
                private final StackManipulation accessorMethodInvocation;
                
                protected AccessorMethodDelegation(final TypeDescription instrumentedType, final String suffix, final AccessType accessType, final SpecialMethodInvocation specialMethodInvocation) {
                    this(new AccessorMethod(instrumentedType, specialMethodInvocation.getMethodDescription(), specialMethodInvocation.getTypeDescription(), suffix), accessType.getVisibility(), specialMethodInvocation);
                }
                
                private AccessorMethodDelegation(final MethodDescription.InDefinedShape methodDescription, final Visibility visibility, final StackManipulation accessorMethodInvocation) {
                    super(methodDescription, visibility);
                    this.accessorMethodInvocation = accessorMethodInvocation;
                }
                
                @Override
                protected DelegationRecord with(final AccessType accessType) {
                    return new AccessorMethodDelegation(this.methodDescription, this.visibility.expandTo(accessType.getVisibility()), this.accessorMethodInvocation);
                }
                
                public ByteCodeAppender.Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
                    final StackManipulation.Size stackSize = new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.allArgumentsOf(instrumentedMethod).prependThisReference(), this.accessorMethodInvocation, MethodReturn.of(instrumentedMethod.getReturnType()) }).apply(methodVisitor, implementationContext);
                    return new ByteCodeAppender.Size(stackSize.getMaximalSize(), instrumentedMethod.getStackSize());
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.accessorMethodInvocation.equals(((AccessorMethodDelegation)o).accessorMethodInvocation)));
                }
                
                @Override
                public int hashCode() {
                    return super.hashCode() * 31 + this.accessorMethodInvocation.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class FieldGetterDelegation extends DelegationRecord
            {
                private final FieldDescription fieldDescription;
                
                protected FieldGetterDelegation(final TypeDescription instrumentedType, final String suffix, final AccessType accessType, final FieldDescription fieldDescription) {
                    this(new FieldGetter(instrumentedType, fieldDescription, suffix), accessType.getVisibility(), fieldDescription);
                }
                
                private FieldGetterDelegation(final MethodDescription.InDefinedShape methodDescription, final Visibility visibility, final FieldDescription fieldDescription) {
                    super(methodDescription, visibility);
                    this.fieldDescription = fieldDescription;
                }
                
                @Override
                protected DelegationRecord with(final AccessType accessType) {
                    return new FieldGetterDelegation(this.methodDescription, this.visibility.expandTo(accessType.getVisibility()), this.fieldDescription);
                }
                
                public ByteCodeAppender.Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
                    final StackManipulation.Size stackSize = new StackManipulation.Compound(new StackManipulation[] { this.fieldDescription.isStatic() ? StackManipulation.Trivial.INSTANCE : MethodVariableAccess.loadThis(), FieldAccess.forField(this.fieldDescription).read(), MethodReturn.of(this.fieldDescription.getType()) }).apply(methodVisitor, implementationContext);
                    return new ByteCodeAppender.Size(stackSize.getMaximalSize(), instrumentedMethod.getStackSize());
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.fieldDescription.equals(((FieldGetterDelegation)o).fieldDescription)));
                }
                
                @Override
                public int hashCode() {
                    return super.hashCode() * 31 + this.fieldDescription.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class FieldSetterDelegation extends DelegationRecord
            {
                private final FieldDescription fieldDescription;
                
                protected FieldSetterDelegation(final TypeDescription instrumentedType, final String suffix, final AccessType accessType, final FieldDescription fieldDescription) {
                    this(new FieldSetter(instrumentedType, fieldDescription, suffix), accessType.getVisibility(), fieldDescription);
                }
                
                private FieldSetterDelegation(final MethodDescription.InDefinedShape methodDescription, final Visibility visibility, final FieldDescription fieldDescription) {
                    super(methodDescription, visibility);
                    this.fieldDescription = fieldDescription;
                }
                
                @Override
                protected DelegationRecord with(final AccessType accessType) {
                    return new FieldSetterDelegation(this.methodDescription, this.visibility.expandTo(accessType.getVisibility()), this.fieldDescription);
                }
                
                public ByteCodeAppender.Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
                    final StackManipulation.Size stackSize = new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.allArgumentsOf(instrumentedMethod).prependThisReference(), FieldAccess.forField(this.fieldDescription).write(), MethodReturn.VOID }).apply(methodVisitor, implementationContext);
                    return new ByteCodeAppender.Size(stackSize.getMaximalSize(), instrumentedMethod.getStackSize());
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.fieldDescription.equals(((FieldSetterDelegation)o).fieldDescription)));
                }
                
                @Override
                public int hashCode() {
                    return super.hashCode() * 31 + this.fieldDescription.hashCode();
                }
            }
            
            public enum Factory implements Context.Factory
            {
                INSTANCE;
                
                @Deprecated
                public ExtractableView make(final TypeDescription instrumentedType, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final TypeInitializer typeInitializer, final ClassFileVersion classFileVersion, final ClassFileVersion auxiliaryClassFileVersion) {
                    return this.make(instrumentedType, auxiliaryTypeNamingStrategy, typeInitializer, classFileVersion, auxiliaryClassFileVersion, classFileVersion.isAtLeast(ClassFileVersion.JAVA_V6) ? FrameGeneration.GENERATE : FrameGeneration.DISABLED);
                }
                
                public ExtractableView make(final TypeDescription instrumentedType, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final TypeInitializer typeInitializer, final ClassFileVersion classFileVersion, final ClassFileVersion auxiliaryClassFileVersion, final FrameGeneration frameGeneration) {
                    return new Default(instrumentedType, classFileVersion, auxiliaryTypeNamingStrategy, typeInitializer, auxiliaryClassFileVersion, frameGeneration, RandomString.make());
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class WithFixedSuffix implements Context.Factory
                {
                    private final String suffix;
                    
                    public WithFixedSuffix(final String suffix) {
                        this.suffix = suffix;
                    }
                    
                    @Deprecated
                    public ExtractableView make(final TypeDescription instrumentedType, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final TypeInitializer typeInitializer, final ClassFileVersion classFileVersion, final ClassFileVersion auxiliaryClassFileVersion) {
                        return this.make(instrumentedType, auxiliaryTypeNamingStrategy, typeInitializer, classFileVersion, auxiliaryClassFileVersion, classFileVersion.isAtLeast(ClassFileVersion.JAVA_V6) ? FrameGeneration.GENERATE : FrameGeneration.DISABLED);
                    }
                    
                    public ExtractableView make(final TypeDescription instrumentedType, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final TypeInitializer typeInitializer, final ClassFileVersion classFileVersion, final ClassFileVersion auxiliaryClassFileVersion, final FrameGeneration frameGeneration) {
                        return new Default(instrumentedType, classFileVersion, auxiliaryTypeNamingStrategy, typeInitializer, auxiliaryClassFileVersion, frameGeneration, this.suffix);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.suffix.equals(((WithFixedSuffix)o).suffix));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.suffix.hashCode();
                    }
                }
            }
        }
        
        public interface ExtractableView extends Context
        {
            boolean isEnabled();
            
            List<DynamicType> getAuxiliaryTypes();
            
            void drain(final TypeInitializer.Drain p0, final ClassVisitor p1, final AnnotationValueFilter.Factory p2);
            
            @HashCodeAndEqualsPlugin.Enhance
            public abstract static class AbstractBase implements ExtractableView
            {
                protected final TypeDescription instrumentedType;
                protected final ClassFileVersion classFileVersion;
                protected final FrameGeneration frameGeneration;
                
                protected AbstractBase(final TypeDescription instrumentedType, final ClassFileVersion classFileVersion, final FrameGeneration frameGeneration) {
                    this.instrumentedType = instrumentedType;
                    this.classFileVersion = classFileVersion;
                    this.frameGeneration = frameGeneration;
                }
                
                public TypeDescription getInstrumentedType() {
                    return this.instrumentedType;
                }
                
                public ClassFileVersion getClassFileVersion() {
                    return this.classFileVersion;
                }
                
                public FrameGeneration getFrameGeneration() {
                    return this.frameGeneration;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.frameGeneration.equals(((AbstractBase)o).frameGeneration) && this.instrumentedType.equals(((AbstractBase)o).instrumentedType) && this.classFileVersion.equals(((AbstractBase)o).classFileVersion));
                }
                
                @Override
                public int hashCode() {
                    return ((this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.classFileVersion.hashCode()) * 31 + this.frameGeneration.hashCode();
                }
            }
        }
        
        public interface Factory
        {
            @Deprecated
            ExtractableView make(final TypeDescription p0, final AuxiliaryType.NamingStrategy p1, final TypeInitializer p2, final ClassFileVersion p3, final ClassFileVersion p4);
            
            ExtractableView make(final TypeDescription p0, final AuxiliaryType.NamingStrategy p1, final TypeInitializer p2, final ClassFileVersion p3, final ClassFileVersion p4, final FrameGeneration p5);
        }
    }
    
    public interface SpecialMethodInvocation extends StackManipulation
    {
        MethodDescription getMethodDescription();
        
        TypeDescription getTypeDescription();
        
        SpecialMethodInvocation withCheckedCompatibilityTo(final MethodDescription.TypeToken p0);
        
        JavaConstant.MethodHandle toMethodHandle();
        
        public enum Illegal implements SpecialMethodInvocation
        {
            INSTANCE;
            
            public boolean isValid() {
                return false;
            }
            
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                throw new IllegalStateException("Cannot implement an undefined method");
            }
            
            public MethodDescription getMethodDescription() {
                throw new IllegalStateException("An illegal special method invocation must not be applied");
            }
            
            public TypeDescription getTypeDescription() {
                throw new IllegalStateException("An illegal special method invocation must not be applied");
            }
            
            public SpecialMethodInvocation withCheckedCompatibilityTo(final MethodDescription.TypeToken token) {
                return this;
            }
            
            public JavaConstant.MethodHandle toMethodHandle() {
                throw new IllegalStateException("An illegal special method invocation must not be applied");
            }
        }
        
        public abstract static class AbstractBase extends StackManipulation.AbstractBase implements SpecialMethodInvocation
        {
            private transient /* synthetic */ int hashCode;
            
            @CachedReturnPlugin.Enhance("hashCode")
            @Override
            public int hashCode() {
                int hashCode = (this.hashCode != 0) ? 0 : (31 * this.getMethodDescription().asSignatureToken().hashCode() + this.getTypeDescription().hashCode());
                if (hashCode == 0) {
                    hashCode = this.hashCode;
                }
                else {
                    this.hashCode = hashCode;
                }
                return hashCode;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SpecialMethodInvocation)) {
                    return false;
                }
                final SpecialMethodInvocation specialMethodInvocation = (SpecialMethodInvocation)other;
                return this.getMethodDescription().asSignatureToken().equals(specialMethodInvocation.getMethodDescription().asSignatureToken()) && this.getTypeDescription().equals(specialMethodInvocation.getTypeDescription());
            }
        }
        
        public static class Simple extends AbstractBase
        {
            private final MethodDescription methodDescription;
            private final TypeDescription typeDescription;
            private final StackManipulation stackManipulation;
            
            protected Simple(final MethodDescription methodDescription, final TypeDescription typeDescription, final StackManipulation stackManipulation) {
                this.methodDescription = methodDescription;
                this.typeDescription = typeDescription;
                this.stackManipulation = stackManipulation;
            }
            
            public static SpecialMethodInvocation of(final MethodDescription methodDescription, final TypeDescription typeDescription) {
                final StackManipulation stackManipulation = MethodInvocation.invoke(methodDescription).special(typeDescription);
                return stackManipulation.isValid() ? new Simple(methodDescription, typeDescription, stackManipulation) : SpecialMethodInvocation.Illegal.INSTANCE;
            }
            
            public MethodDescription getMethodDescription() {
                return this.methodDescription;
            }
            
            public TypeDescription getTypeDescription() {
                return this.typeDescription;
            }
            
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                return this.stackManipulation.apply(methodVisitor, implementationContext);
            }
            
            public SpecialMethodInvocation withCheckedCompatibilityTo(final MethodDescription.TypeToken token) {
                if (this.methodDescription.asTypeToken().equals(token)) {
                    return this;
                }
                return SpecialMethodInvocation.Illegal.INSTANCE;
            }
            
            public JavaConstant.MethodHandle toMethodHandle() {
                return JavaConstant.MethodHandle.ofSpecial(((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)this.methodDescription).asDefined(), this.typeDescription);
            }
        }
    }
    
    public interface Composable extends Implementation
    {
        Implementation andThen(final Implementation p0);
        
        Composable andThen(final Composable p0);
    }
    
    public interface Target
    {
        TypeDescription getInstrumentedType();
        
        TypeDefinition getOriginType();
        
        SpecialMethodInvocation invokeSuper(final MethodDescription.SignatureToken p0);
        
        SpecialMethodInvocation invokeDefault(final MethodDescription.SignatureToken p0);
        
        SpecialMethodInvocation invokeDefault(final MethodDescription.SignatureToken p0, final TypeDescription p1);
        
        SpecialMethodInvocation invokeDominant(final MethodDescription.SignatureToken p0);
        
        @HashCodeAndEqualsPlugin.Enhance
        public abstract static class AbstractBase implements Target
        {
            protected final TypeDescription instrumentedType;
            protected final MethodGraph.Linked methodGraph;
            protected final DefaultMethodInvocation defaultMethodInvocation;
            
            protected AbstractBase(final TypeDescription instrumentedType, final MethodGraph.Linked methodGraph, final DefaultMethodInvocation defaultMethodInvocation) {
                this.instrumentedType = instrumentedType;
                this.methodGraph = methodGraph;
                this.defaultMethodInvocation = defaultMethodInvocation;
            }
            
            public TypeDescription getInstrumentedType() {
                return this.instrumentedType;
            }
            
            public SpecialMethodInvocation invokeDefault(final MethodDescription.SignatureToken token) {
                SpecialMethodInvocation specialMethodInvocation = SpecialMethodInvocation.Illegal.INSTANCE;
                for (final TypeDescription interfaceType : this.instrumentedType.getInterfaces().asErasures()) {
                    final SpecialMethodInvocation invocation = this.invokeDefault(token, interfaceType).withCheckedCompatibilityTo(token.asTypeToken());
                    if (invocation.isValid()) {
                        if (specialMethodInvocation.isValid()) {
                            return SpecialMethodInvocation.Illegal.INSTANCE;
                        }
                        specialMethodInvocation = invocation;
                    }
                }
                return specialMethodInvocation;
            }
            
            public SpecialMethodInvocation invokeDefault(final MethodDescription.SignatureToken token, final TypeDescription targetType) {
                return this.defaultMethodInvocation.apply(this.methodGraph.getInterfaceGraph(targetType).locate(token), targetType);
            }
            
            public SpecialMethodInvocation invokeDominant(final MethodDescription.SignatureToken token) {
                final SpecialMethodInvocation specialMethodInvocation = this.invokeSuper(token);
                return specialMethodInvocation.isValid() ? specialMethodInvocation : this.invokeDefault(token);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.defaultMethodInvocation.equals(((AbstractBase)o).defaultMethodInvocation) && this.instrumentedType.equals(((AbstractBase)o).instrumentedType) && this.methodGraph.equals(((AbstractBase)o).methodGraph));
            }
            
            @Override
            public int hashCode() {
                return ((this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.methodGraph.hashCode()) * 31 + this.defaultMethodInvocation.hashCode();
            }
            
            protected enum DefaultMethodInvocation
            {
                ENABLED {
                    @Override
                    protected SpecialMethodInvocation apply(final MethodGraph.Node node, final TypeDescription targetType) {
                        return node.getSort().isUnique() ? SpecialMethodInvocation.Simple.of(node.getRepresentative(), targetType) : SpecialMethodInvocation.Illegal.INSTANCE;
                    }
                }, 
                DISABLED {
                    @Override
                    protected SpecialMethodInvocation apply(final MethodGraph.Node node, final TypeDescription targetType) {
                        return SpecialMethodInvocation.Illegal.INSTANCE;
                    }
                };
                
                public static DefaultMethodInvocation of(final ClassFileVersion classFileVersion) {
                    return classFileVersion.isAtLeast(ClassFileVersion.JAVA_V8) ? DefaultMethodInvocation.ENABLED : DefaultMethodInvocation.DISABLED;
                }
                
                protected abstract SpecialMethodInvocation apply(final MethodGraph.Node p0, final TypeDescription p1);
            }
        }
        
        public interface Factory
        {
            Target make(final TypeDescription p0, final MethodGraph.Linked p1, final ClassFileVersion p2);
        }
    }
}
