// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ByteCodeElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.FilterableList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.RecordComponentAttributeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.FieldAttributeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.TypeCasting;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationList;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nonnull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.AnnotationAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.MethodAttributeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodReturn;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.DefaultValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.Visibility;
import java.io.OutputStream;
import java.io.FileOutputStream;
import java.io.File;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Opcodes;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.ModifierContributor;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeList;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.visitor.MetadataAwareClassVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.commons.ClassRemapper;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.commons.Remapper;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.commons.SimpleRemapper;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.RecordComponentVisitor;
import java.util.Iterator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Label;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ConstantDynamic;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Handle;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.TypePath;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.AnnotationVisitor;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.OpenedClassReader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.UnknownNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.FieldVisitor;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.privilege.GetSystemPropertyAction;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.inline.RebaseImplementationTarget;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.CompoundList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.inline.MethodRebaseResolver;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.subclass.SubclassImplementationTarget;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.ClassFileLocator;
import java.security.PrivilegedExceptionAction;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.AccessControllerPlugin;
import java.security.AccessController;
import java.security.PrivilegedAction;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.AsmClassWriter;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.AsmClassReader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.auxiliary.AuxiliaryType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.AnnotationRetention;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.AnnotationValueFilter;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.asm.AsmVisitorWrapper;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.TypeAttributeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.LoadedTypeInitializer;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.RecordComponentDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.RecordComponentList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.AlwaysNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.visitor.ContextClassVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ClassVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.TypeResolutionStrategy;

public interface TypeWriter<T>
{
    public static final String DUMP_PROPERTY = "ru.elementcraft.commons.__libraries__.net.bytebuddy.dump";
    
    DynamicType.Unloaded<T> make(final TypeResolutionStrategy.Resolved p0);
    
    ContextClassVisitor wrap(final ClassVisitor p0, final int p1, final int p2);
    
    @HashCodeAndEqualsPlugin.Enhance
    public abstract static class Default<S> implements TypeWriter<S>
    {
        @AlwaysNull
        private static final String NO_REFERENCE;
        @MaybeNull
        protected static final String DUMP_FOLDER;
        protected final TypeDescription instrumentedType;
        protected final ClassFileVersion classFileVersion;
        protected final FieldPool fieldPool;
        protected final RecordComponentPool recordComponentPool;
        protected final List<? extends DynamicType> auxiliaryTypes;
        protected final FieldList<FieldDescription.InDefinedShape> fields;
        protected final MethodList<?> methods;
        protected final MethodList<?> instrumentedMethods;
        protected final RecordComponentList<RecordComponentDescription.InDefinedShape> recordComponents;
        protected final LoadedTypeInitializer loadedTypeInitializer;
        protected final TypeInitializer typeInitializer;
        protected final TypeAttributeAppender typeAttributeAppender;
        protected final AsmVisitorWrapper asmVisitorWrapper;
        protected final AnnotationValueFilter.Factory annotationValueFilterFactory;
        protected final AnnotationRetention annotationRetention;
        protected final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy;
        protected final Implementation.Context.Factory implementationContextFactory;
        protected final TypeValidation typeValidation;
        protected final AsmClassReader.Factory classReaderFactory;
        protected final AsmClassWriter.Factory classWriterFactory;
        protected final TypePool typePool;
        private static final boolean ACCESS_CONTROLLER;
        
        protected Default(final TypeDescription instrumentedType, final ClassFileVersion classFileVersion, final FieldPool fieldPool, final RecordComponentPool recordComponentPool, final List<? extends DynamicType> auxiliaryTypes, final FieldList<FieldDescription.InDefinedShape> fields, final MethodList<?> methods, final MethodList<?> instrumentedMethods, final RecordComponentList<RecordComponentDescription.InDefinedShape> recordComponents, final LoadedTypeInitializer loadedTypeInitializer, final TypeInitializer typeInitializer, final TypeAttributeAppender typeAttributeAppender, final AsmVisitorWrapper asmVisitorWrapper, final AnnotationValueFilter.Factory annotationValueFilterFactory, final AnnotationRetention annotationRetention, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final Implementation.Context.Factory implementationContextFactory, final TypeValidation typeValidation, final AsmClassReader.Factory classReaderFactory, final AsmClassWriter.Factory classWriterFactory, final TypePool typePool) {
            this.instrumentedType = instrumentedType;
            this.classFileVersion = classFileVersion;
            this.fieldPool = fieldPool;
            this.recordComponentPool = recordComponentPool;
            this.auxiliaryTypes = auxiliaryTypes;
            this.fields = fields;
            this.methods = methods;
            this.instrumentedMethods = instrumentedMethods;
            this.recordComponents = recordComponents;
            this.loadedTypeInitializer = loadedTypeInitializer;
            this.typeInitializer = typeInitializer;
            this.typeAttributeAppender = typeAttributeAppender;
            this.asmVisitorWrapper = asmVisitorWrapper;
            this.auxiliaryTypeNamingStrategy = auxiliaryTypeNamingStrategy;
            this.annotationValueFilterFactory = annotationValueFilterFactory;
            this.annotationRetention = annotationRetention;
            this.implementationContextFactory = implementationContextFactory;
            this.typeValidation = typeValidation;
            this.classReaderFactory = classReaderFactory;
            this.classWriterFactory = classWriterFactory;
            this.typePool = typePool;
        }
        
        @AccessControllerPlugin.Enhance
        private static <T> T doPrivileged(final PrivilegedAction<T> action) {
            if (Default.ACCESS_CONTROLLER) {
                return AccessController.doPrivileged(action);
            }
            return action.run();
        }
        
        @AccessControllerPlugin.Enhance
        private static <T> T doPrivileged(final PrivilegedExceptionAction<T> action) throws Exception {
            if (Default.ACCESS_CONTROLLER) {
                return AccessController.doPrivileged(action);
            }
            return action.run();
        }
        
        public static <U> TypeWriter<U> forCreation(final MethodRegistry.Compiled methodRegistry, final List<? extends DynamicType> auxiliaryTypes, final FieldPool fieldPool, final RecordComponentPool recordComponentPool, final TypeAttributeAppender typeAttributeAppender, final AsmVisitorWrapper asmVisitorWrapper, final ClassFileVersion classFileVersion, final AnnotationValueFilter.Factory annotationValueFilterFactory, final AnnotationRetention annotationRetention, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final Implementation.Context.Factory implementationContextFactory, final TypeValidation typeValidation, final AsmClassReader.Factory classReaderFactory, final AsmClassWriter.Factory classWriterFactory, final TypePool typePool) {
            return new ForCreation<U>(methodRegistry.getInstrumentedType(), classFileVersion, fieldPool, methodRegistry, recordComponentPool, auxiliaryTypes, methodRegistry.getInstrumentedType().getDeclaredFields(), methodRegistry.getMethods(), methodRegistry.getInstrumentedMethods(), methodRegistry.getInstrumentedType().getRecordComponents(), methodRegistry.getLoadedTypeInitializer(), methodRegistry.getTypeInitializer(), typeAttributeAppender, asmVisitorWrapper, annotationValueFilterFactory, annotationRetention, auxiliaryTypeNamingStrategy, implementationContextFactory, typeValidation, classReaderFactory, classWriterFactory, typePool);
        }
        
        public static <U> TypeWriter<U> forRedefinition(final MethodRegistry.Prepared methodRegistry, final List<? extends DynamicType> auxiliaryTypes, final FieldPool fieldPool, final RecordComponentPool recordComponentPool, final TypeAttributeAppender typeAttributeAppender, final AsmVisitorWrapper asmVisitorWrapper, final ClassFileVersion classFileVersion, final AnnotationValueFilter.Factory annotationValueFilterFactory, final AnnotationRetention annotationRetention, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final Implementation.Context.Factory implementationContextFactory, final TypeValidation typeValidation, final AsmClassReader.Factory classReaderFactory, final AsmClassWriter.Factory classWriterFactory, final TypePool typePool, final TypeDescription originalType, final ClassFileLocator classFileLocator) {
            return new ForInlining.WithFullProcessing<U>(methodRegistry.getInstrumentedType(), classFileVersion, fieldPool, recordComponentPool, auxiliaryTypes, methodRegistry.getInstrumentedType().getDeclaredFields(), methodRegistry.getMethods(), methodRegistry.getInstrumentedMethods(), methodRegistry.getInstrumentedType().getRecordComponents(), methodRegistry.getLoadedTypeInitializer(), methodRegistry.getTypeInitializer(), typeAttributeAppender, asmVisitorWrapper, annotationValueFilterFactory, annotationRetention, auxiliaryTypeNamingStrategy, implementationContextFactory, typeValidation, classReaderFactory, classWriterFactory, typePool, originalType, classFileLocator, methodRegistry, SubclassImplementationTarget.Factory.LEVEL_TYPE, MethodRebaseResolver.Disabled.INSTANCE);
        }
        
        public static <U> TypeWriter<U> forRebasing(final MethodRegistry.Prepared methodRegistry, final List<? extends DynamicType> auxiliaryTypes, final FieldPool fieldPool, final RecordComponentPool recordComponentPool, final TypeAttributeAppender typeAttributeAppender, final AsmVisitorWrapper asmVisitorWrapper, final ClassFileVersion classFileVersion, final AnnotationValueFilter.Factory annotationValueFilterFactory, final AnnotationRetention annotationRetention, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final Implementation.Context.Factory implementationContextFactory, final TypeValidation typeValidation, final AsmClassReader.Factory classReaderFactory, final AsmClassWriter.Factory classWriterFactory, final TypePool typePool, final TypeDescription originalType, final ClassFileLocator classFileLocator, final MethodRebaseResolver methodRebaseResolver) {
            return new ForInlining.WithFullProcessing<U>(methodRegistry.getInstrumentedType(), classFileVersion, fieldPool, recordComponentPool, CompoundList.of(auxiliaryTypes, (List<? extends DynamicType>)methodRebaseResolver.getAuxiliaryTypes()), methodRegistry.getInstrumentedType().getDeclaredFields(), methodRegistry.getMethods(), methodRegistry.getInstrumentedMethods(), methodRegistry.getInstrumentedType().getRecordComponents(), methodRegistry.getLoadedTypeInitializer(), methodRegistry.getTypeInitializer(), typeAttributeAppender, asmVisitorWrapper, annotationValueFilterFactory, annotationRetention, auxiliaryTypeNamingStrategy, implementationContextFactory, typeValidation, classReaderFactory, classWriterFactory, typePool, originalType, classFileLocator, methodRegistry, new RebaseImplementationTarget.Factory(methodRebaseResolver), methodRebaseResolver);
        }
        
        public static <U> TypeWriter<U> forDecoration(final TypeDescription instrumentedType, final ClassFileVersion classFileVersion, final List<? extends DynamicType> auxiliaryTypes, final List<? extends MethodDescription> methods, final TypeAttributeAppender typeAttributeAppender, final AsmVisitorWrapper asmVisitorWrapper, final AnnotationValueFilter.Factory annotationValueFilterFactory, final AnnotationRetention annotationRetention, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final Implementation.Context.Factory implementationContextFactory, final TypeValidation typeValidation, final AsmClassReader.Factory classReaderFactory, final AsmClassWriter.Factory classWriterFactory, final TypePool typePool, final ClassFileLocator classFileLocator) {
            return new ForInlining.WithDecorationOnly<U>(instrumentedType, classFileVersion, auxiliaryTypes, new MethodList.Explicit<Object>(methods), typeAttributeAppender, asmVisitorWrapper, annotationValueFilterFactory, annotationRetention, auxiliaryTypeNamingStrategy, implementationContextFactory, typeValidation, classReaderFactory, classWriterFactory, typePool, classFileLocator);
        }
        
        @SuppressFBWarnings(value = { "REC_CATCH_EXCEPTION" }, justification = "Setting a debugging property should never change the program outcome.")
        public DynamicType.Unloaded<S> make(final TypeResolutionStrategy.Resolved typeResolutionStrategy) {
            final ClassDumpAction.Dispatcher dispatcher = (Default.DUMP_FOLDER == null) ? ClassDumpAction.Dispatcher.Disabled.INSTANCE : new ClassDumpAction.Dispatcher.Enabled(Default.DUMP_FOLDER, System.currentTimeMillis());
            final UnresolvedType unresolvedType = this.create(typeResolutionStrategy.injectedInto(this.typeInitializer), dispatcher);
            dispatcher.dump(this.instrumentedType, false, unresolvedType.getBinaryRepresentation());
            return unresolvedType.toDynamicType(typeResolutionStrategy);
        }
        
        protected abstract UnresolvedType create(final TypeInitializer p0, final ClassDumpAction.Dispatcher p1);
        
        static {
            try {
                Class.forName("java.security.AccessController", false, null);
                ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("ru.elementcraft.commons.__libraries__.net.bytebuddy.securitymanager", "true"));
            }
            catch (final ClassNotFoundException ex) {
                ACCESS_CONTROLLER = false;
            }
            catch (final SecurityException ex2) {
                ACCESS_CONTROLLER = true;
            }
            NO_REFERENCE = null;
            String dumpFolder;
            try {
                dumpFolder = doPrivileged((PrivilegedAction<String>)new GetSystemPropertyAction("ru.elementcraft.commons.__libraries__.net.bytebuddy.dump"));
            }
            catch (final RuntimeException exception) {
                dumpFolder = null;
            }
            DUMP_FOLDER = dumpFolder;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.annotationRetention.equals(((Default)o).annotationRetention) && this.typeValidation.equals(((Default)o).typeValidation) && this.instrumentedType.equals(((Default)o).instrumentedType) && this.classFileVersion.equals(((Default)o).classFileVersion) && this.fieldPool.equals(((Default)o).fieldPool) && this.recordComponentPool.equals(((Default)o).recordComponentPool) && this.auxiliaryTypes.equals(((Default)o).auxiliaryTypes) && this.fields.equals(((Default)o).fields) && this.methods.equals(((Default)o).methods) && this.instrumentedMethods.equals(((Default)o).instrumentedMethods) && this.recordComponents.equals(((Default)o).recordComponents) && this.loadedTypeInitializer.equals(((Default)o).loadedTypeInitializer) && this.typeInitializer.equals(((Default)o).typeInitializer) && this.typeAttributeAppender.equals(((Default)o).typeAttributeAppender) && this.asmVisitorWrapper.equals(((Default)o).asmVisitorWrapper) && this.annotationValueFilterFactory.equals(((Default)o).annotationValueFilterFactory) && this.auxiliaryTypeNamingStrategy.equals(((Default)o).auxiliaryTypeNamingStrategy) && this.implementationContextFactory.equals(((Default)o).implementationContextFactory) && this.classReaderFactory.equals(((Default)o).classReaderFactory) && this.classWriterFactory.equals(((Default)o).classWriterFactory) && this.typePool.equals(((Default)o).typePool));
        }
        
        @Override
        public int hashCode() {
            return ((((((((((((((((((((this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.classFileVersion.hashCode()) * 31 + this.fieldPool.hashCode()) * 31 + this.recordComponentPool.hashCode()) * 31 + this.auxiliaryTypes.hashCode()) * 31 + this.fields.hashCode()) * 31 + this.methods.hashCode()) * 31 + this.instrumentedMethods.hashCode()) * 31 + this.recordComponents.hashCode()) * 31 + this.loadedTypeInitializer.hashCode()) * 31 + this.typeInitializer.hashCode()) * 31 + this.typeAttributeAppender.hashCode()) * 31 + this.asmVisitorWrapper.hashCode()) * 31 + this.annotationValueFilterFactory.hashCode()) * 31 + this.annotationRetention.hashCode()) * 31 + this.auxiliaryTypeNamingStrategy.hashCode()) * 31 + this.implementationContextFactory.hashCode()) * 31 + this.typeValidation.hashCode()) * 31 + this.classReaderFactory.hashCode()) * 31 + this.classWriterFactory.hashCode()) * 31 + this.typePool.hashCode();
        }
        
        @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
        protected class UnresolvedType
        {
            private final byte[] binaryRepresentation;
            private final List<? extends DynamicType> auxiliaryTypes;
            final /* synthetic */ Default this$0;
            
            protected UnresolvedType(final byte[] binaryRepresentation, final List<? extends DynamicType> auxiliaryTypes) {
                this.binaryRepresentation = binaryRepresentation;
                this.auxiliaryTypes = auxiliaryTypes;
            }
            
            protected DynamicType.Unloaded<S> toDynamicType(final TypeResolutionStrategy.Resolved typeResolutionStrategy) {
                return new DynamicType.Default.Unloaded<S>(Default.this.instrumentedType, this.binaryRepresentation, Default.this.loadedTypeInitializer, CompoundList.of(Default.this.auxiliaryTypes, this.auxiliaryTypes), typeResolutionStrategy);
            }
            
            protected byte[] getBinaryRepresentation() {
                return this.binaryRepresentation;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && Arrays.equals(this.binaryRepresentation, ((UnresolvedType)o).binaryRepresentation) && this.auxiliaryTypes.equals(((UnresolvedType)o).auxiliaryTypes) && Default.this.equals(((UnresolvedType)o).this$0));
            }
            
            @Override
            public int hashCode() {
                return ((this.getClass().hashCode() * 31 + Arrays.hashCode(this.binaryRepresentation)) * 31 + this.auxiliaryTypes.hashCode()) * 31 + Default.this.hashCode();
            }
        }
        
        protected static class SignatureKey
        {
            private final String internalName;
            private final String descriptor;
            
            public SignatureKey(final String internalName, final String descriptor) {
                this.internalName = internalName;
                this.descriptor = descriptor;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object other) {
                if (this == other) {
                    return true;
                }
                if (other == null || this.getClass() != other.getClass()) {
                    return false;
                }
                final SignatureKey that = (SignatureKey)other;
                return this.internalName.equals(that.internalName) && this.descriptor.equals(that.descriptor);
            }
            
            @Override
            public int hashCode() {
                return 17 + this.internalName.hashCode() + 31 * this.descriptor.hashCode();
            }
        }
        
        protected static class ValidatingClassVisitor extends ClassVisitor
        {
            private static final String NO_PARAMETERS = "()";
            private static final String RETURNS_VOID = "V";
            private static final String STRING_DESCRIPTOR = "Ljava/lang/String;";
            @AlwaysNull
            private static final FieldVisitor IGNORE_FIELD;
            @AlwaysNull
            private static final MethodVisitor IGNORE_METHOD;
            @UnknownNull
            private Constraint constraint;
            
            protected ValidatingClassVisitor(final ClassVisitor classVisitor) {
                super(OpenedClassReader.ASM_API, classVisitor);
            }
            
            protected static ClassVisitor of(final ClassVisitor classVisitor, final TypeValidation typeValidation) {
                return typeValidation.isEnabled() ? new ValidatingClassVisitor(classVisitor) : classVisitor;
            }
            
            @Override
            public void visit(final int version, final int modifiers, final String name, @MaybeNull final String signature, @MaybeNull final String superName, @MaybeNull final String[] interfaceInternalName) {
                final ClassFileVersion classFileVersion = ClassFileVersion.ofMinorMajor(version);
                final List<Constraint> constraints = new ArrayList<Constraint>();
                constraints.add(new Constraint.ForClassFileVersion(classFileVersion));
                if (name.endsWith("/package-info")) {
                    constraints.add(Constraint.ForPackageType.INSTANCE);
                }
                else if ((modifiers & 0x2000) != 0x0) {
                    if (!classFileVersion.isAtLeast(ClassFileVersion.JAVA_V5)) {
                        throw new IllegalStateException("Cannot define an annotation type for class file version " + classFileVersion);
                    }
                    constraints.add(classFileVersion.isAtLeast(ClassFileVersion.JAVA_V8) ? Constraint.ForAnnotation.JAVA_8 : Constraint.ForAnnotation.CLASSIC);
                }
                else if ((modifiers & 0x200) != 0x0) {
                    constraints.add(classFileVersion.isAtLeast(ClassFileVersion.JAVA_V8) ? Constraint.ForInterface.JAVA_8 : Constraint.ForInterface.CLASSIC);
                }
                else if ((modifiers & 0x400) != 0x0) {
                    constraints.add(Constraint.ForClass.ABSTRACT);
                }
                else {
                    constraints.add(Constraint.ForClass.MANIFEST);
                }
                boolean record;
                if ((modifiers & 0x10000) != 0x0) {
                    constraints.add(Constraint.ForRecord.INSTANCE);
                    record = true;
                }
                else {
                    record = false;
                }
                (this.constraint = new Constraint.Compound(constraints)).assertType(modifiers, interfaceInternalName != null, signature != null);
                if (record) {
                    this.constraint.assertRecord();
                }
                super.visit(version, modifiers, name, signature, superName, interfaceInternalName);
            }
            
            @Override
            public void visitPermittedSubclass(final String permittedSubclass) {
                this.constraint.assertPermittedSubclass();
                super.visitPermittedSubclass(permittedSubclass);
            }
            
            @MaybeNull
            @Override
            public AnnotationVisitor visitAnnotation(final String descriptor, final boolean visible) {
                this.constraint.assertAnnotation();
                return super.visitAnnotation(descriptor, visible);
            }
            
            @MaybeNull
            @Override
            public AnnotationVisitor visitTypeAnnotation(final int typeReference, @MaybeNull final TypePath typePath, final String descriptor, final boolean visible) {
                this.constraint.assertTypeAnnotation();
                return super.visitTypeAnnotation(typeReference, typePath, descriptor, visible);
            }
            
            @Override
            public void visitNestHost(final String nestHost) {
                this.constraint.assertNestMate();
                super.visitNestHost(nestHost);
            }
            
            @Override
            public void visitNestMember(final String nestMember) {
                this.constraint.assertNestMate();
                super.visitNestMember(nestMember);
            }
            
            @MaybeNull
            @Override
            public FieldVisitor visitField(final int modifiers, final String name, final String descriptor, @MaybeNull final String signature, @MaybeNull final Object value) {
                if (value != null) {
                    Class<?> type = null;
                    switch (descriptor.charAt(0)) {
                        case 'B':
                        case 'C':
                        case 'I':
                        case 'S':
                        case 'Z': {
                            type = Integer.class;
                            break;
                        }
                        case 'J': {
                            type = Long.class;
                            break;
                        }
                        case 'F': {
                            type = Float.class;
                            break;
                        }
                        case 'D': {
                            type = Double.class;
                            break;
                        }
                        default: {
                            if (!descriptor.equals("Ljava/lang/String;")) {
                                throw new IllegalStateException("Cannot define a default value for type of field " + name);
                            }
                            type = String.class;
                            break;
                        }
                    }
                    if (!type.isInstance(value)) {
                        throw new IllegalStateException("Field " + name + " defines an incompatible default value " + value + " (" + value.getClass().getName() + ")");
                    }
                    if (type == Integer.class) {
                        boolean outOfRange = false;
                        switch (descriptor.charAt(0)) {
                            case 'Z': {
                                outOfRange = ((int)value < 0 || (int)value > 1);
                                break;
                            }
                            case 'B': {
                                outOfRange = ((int)value < -128 || (int)value > 127);
                                break;
                            }
                            case 'S': {
                                outOfRange = ((int)value < -32768 || (int)value > 32767);
                                break;
                            }
                            case 'C': {
                                outOfRange = ((int)value < 0 || (int)value > 65535);
                                break;
                            }
                            default: {
                                outOfRange = false;
                                break;
                            }
                        }
                        if (outOfRange) {
                            throw new IllegalStateException("Field " + name + " defines an incompatible default value " + value);
                        }
                    }
                }
                this.constraint.assertField(name, (modifiers & 0x1) != 0x0, (modifiers & 0x8) != 0x0, (modifiers & 0x10) != 0x0, signature != null);
                final FieldVisitor fieldVisitor = super.visitField(modifiers, name, descriptor, signature, value);
                return (fieldVisitor == null) ? ValidatingClassVisitor.IGNORE_FIELD : new ValidatingFieldVisitor(fieldVisitor);
            }
            
            @MaybeNull
            @Override
            public MethodVisitor visitMethod(final int modifiers, final String name, final String descriptor, @MaybeNull final String signature, @MaybeNull final String[] exceptionInternalName) {
                this.constraint.assertMethod(name, (modifiers & 0x400) != 0x0, (modifiers & 0x1) != 0x0, (modifiers & 0x2) != 0x0, (modifiers & 0x8) != 0x0, !name.equals("<init>") && !name.equals("<clinit>") && (modifiers & 0xA) == 0x0, name.equals("<init>"), !descriptor.startsWith("()") || descriptor.endsWith("V"), signature != null);
                final MethodVisitor methodVisitor = super.visitMethod(modifiers, name, descriptor, signature, exceptionInternalName);
                return (methodVisitor == null) ? ValidatingClassVisitor.IGNORE_METHOD : new ValidatingMethodVisitor(methodVisitor, name);
            }
            
            static {
                IGNORE_FIELD = null;
                IGNORE_METHOD = null;
            }
            
            protected class ValidatingFieldVisitor extends FieldVisitor
            {
                protected ValidatingFieldVisitor(final FieldVisitor fieldVisitor) {
                    super(OpenedClassReader.ASM_API, fieldVisitor);
                }
                
                @Override
                public AnnotationVisitor visitAnnotation(final String descriptor, final boolean visible) {
                    ValidatingClassVisitor.this.constraint.assertAnnotation();
                    return super.visitAnnotation(descriptor, visible);
                }
            }
            
            protected class ValidatingMethodVisitor extends MethodVisitor
            {
                private final String name;
                
                protected ValidatingMethodVisitor(final MethodVisitor methodVisitor, final String name) {
                    super(OpenedClassReader.ASM_API, methodVisitor);
                    this.name = name;
                }
                
                @MaybeNull
                @Override
                public AnnotationVisitor visitAnnotation(final String descriptor, final boolean visible) {
                    ValidatingClassVisitor.this.constraint.assertAnnotation();
                    return super.visitAnnotation(descriptor, visible);
                }
                
                @MaybeNull
                @Override
                public AnnotationVisitor visitAnnotationDefault() {
                    ValidatingClassVisitor.this.constraint.assertDefaultValue(this.name);
                    return super.visitAnnotationDefault();
                }
                
                @SuppressFBWarnings(value = { "SF_SWITCH_NO_DEFAULT" }, justification = "Fall through to default case is intentional.")
                @Override
                public void visitLdcInsn(Object value) {
                    if (value instanceof Type) {
                        final Type type = (Type)value;
                        switch (type.getSort()) {
                            case 9:
                            case 10: {
                                ValidatingClassVisitor.this.constraint.assertTypeInConstantPool();
                                break;
                            }
                            case 11: {
                                ValidatingClassVisitor.this.constraint.assertMethodTypeInConstantPool();
                                break;
                            }
                        }
                    }
                    else if (value instanceof Handle) {
                        ValidatingClassVisitor.this.constraint.assertHandleInConstantPool();
                    }
                    else if (value instanceof ConstantDynamic) {
                        ValidatingClassVisitor.this.constraint.assertDynamicValueInConstantPool();
                    }
                    super.visitLdcInsn(value);
                }
                
                @Override
                public void visitMethodInsn(final int opcode, final String owner, final String name, final String descriptor, final boolean isInterface) {
                    if (isInterface && opcode == 183) {
                        ValidatingClassVisitor.this.constraint.assertDefaultMethodCall();
                    }
                    super.visitMethodInsn(opcode, owner, name, descriptor, isInterface);
                }
                
                @Override
                public void visitInvokeDynamicInsn(final String name, final String descriptor, final Handle bootstrapMethod, final Object... bootstrapArgument) {
                    ValidatingClassVisitor.this.constraint.assertInvokeDynamic();
                    for (final Object constant : bootstrapArgument) {
                        if (constant instanceof ConstantDynamic) {
                            ValidatingClassVisitor.this.constraint.assertDynamicValueInConstantPool();
                        }
                    }
                    super.visitInvokeDynamicInsn(name, descriptor, bootstrapMethod, bootstrapArgument);
                }
                
                @Override
                public void visitJumpInsn(final int opcode, final Label label) {
                    if (opcode == 168) {
                        ValidatingClassVisitor.this.constraint.assertSubRoutine();
                    }
                    super.visitJumpInsn(opcode, label);
                }
            }
            
            protected interface Constraint
            {
                void assertType(final int p0, final boolean p1, final boolean p2);
                
                void assertField(final String p0, final boolean p1, final boolean p2, final boolean p3, final boolean p4);
                
                void assertMethod(final String p0, final boolean p1, final boolean p2, final boolean p3, final boolean p4, final boolean p5, final boolean p6, final boolean p7, final boolean p8);
                
                void assertAnnotation();
                
                void assertTypeAnnotation();
                
                void assertDefaultValue(final String p0);
                
                void assertDefaultMethodCall();
                
                void assertTypeInConstantPool();
                
                void assertMethodTypeInConstantPool();
                
                void assertHandleInConstantPool();
                
                void assertInvokeDynamic();
                
                void assertSubRoutine();
                
                void assertDynamicValueInConstantPool();
                
                void assertNestMate();
                
                void assertRecord();
                
                void assertPermittedSubclass();
                
                public enum ForClass implements Constraint
                {
                    MANIFEST(true), 
                    ABSTRACT(false);
                    
                    private final boolean manifestType;
                    
                    private ForClass(final boolean manifestType) {
                        this.manifestType = manifestType;
                    }
                    
                    public void assertType(final int modifier, final boolean definesInterfaces, final boolean isGeneric) {
                    }
                    
                    public void assertField(final String name, final boolean isPublic, final boolean isStatic, final boolean isFinal, final boolean isGeneric) {
                    }
                    
                    public void assertMethod(final String name, final boolean isAbstract, final boolean isPublic, final boolean isPrivate, final boolean isStatic, final boolean isVirtual, final boolean isConstructor, final boolean isDefaultValueIncompatible, final boolean isGeneric) {
                        if (isAbstract && this.manifestType) {
                            throw new IllegalStateException("Cannot define abstract method '" + name + "' for non-abstract class");
                        }
                    }
                    
                    public void assertAnnotation() {
                    }
                    
                    public void assertTypeAnnotation() {
                    }
                    
                    public void assertDefaultValue(final String name) {
                        throw new IllegalStateException("Cannot define default value for '" + name + "' for non-annotation type");
                    }
                    
                    public void assertDefaultMethodCall() {
                    }
                    
                    public void assertTypeInConstantPool() {
                    }
                    
                    public void assertMethodTypeInConstantPool() {
                    }
                    
                    public void assertHandleInConstantPool() {
                    }
                    
                    public void assertInvokeDynamic() {
                    }
                    
                    public void assertSubRoutine() {
                    }
                    
                    public void assertDynamicValueInConstantPool() {
                    }
                    
                    public void assertNestMate() {
                    }
                    
                    public void assertRecord() {
                    }
                    
                    public void assertPermittedSubclass() {
                    }
                }
                
                public enum ForPackageType implements Constraint
                {
                    INSTANCE;
                    
                    public void assertField(final String name, final boolean isPublic, final boolean isStatic, final boolean isFinal, final boolean isGeneric) {
                        throw new IllegalStateException("Cannot define a field for a package description type");
                    }
                    
                    public void assertMethod(final String name, final boolean isAbstract, final boolean isPublic, final boolean isPrivate, final boolean isStatic, final boolean isVirtual, final boolean isConstructor, final boolean isNoDefaultValue, final boolean isGeneric) {
                        throw new IllegalStateException("Cannot define a method for a package description type");
                    }
                    
                    public void assertAnnotation() {
                    }
                    
                    public void assertTypeAnnotation() {
                    }
                    
                    public void assertDefaultValue(final String name) {
                    }
                    
                    public void assertDefaultMethodCall() {
                    }
                    
                    public void assertTypeInConstantPool() {
                    }
                    
                    public void assertMethodTypeInConstantPool() {
                    }
                    
                    public void assertHandleInConstantPool() {
                    }
                    
                    public void assertInvokeDynamic() {
                    }
                    
                    public void assertSubRoutine() {
                    }
                    
                    public void assertType(final int modifier, final boolean definesInterfaces, final boolean isGeneric) {
                        if (modifier != 5632) {
                            throw new IllegalStateException("A package description type must define 5632 as modifier");
                        }
                        if (definesInterfaces) {
                            throw new IllegalStateException("Cannot implement interface for package type");
                        }
                    }
                    
                    public void assertDynamicValueInConstantPool() {
                    }
                    
                    public void assertNestMate() {
                    }
                    
                    public void assertRecord() {
                    }
                    
                    public void assertPermittedSubclass() {
                    }
                }
                
                public enum ForInterface implements Constraint
                {
                    CLASSIC(true), 
                    JAVA_8(false);
                    
                    private final boolean classic;
                    
                    private ForInterface(final boolean classic) {
                        this.classic = classic;
                    }
                    
                    public void assertField(final String name, final boolean isPublic, final boolean isStatic, final boolean isFinal, final boolean isGeneric) {
                        if (!isStatic || !isPublic || !isFinal) {
                            throw new IllegalStateException("Cannot only define public, static, final field '" + name + "' for interface type");
                        }
                    }
                    
                    public void assertMethod(final String name, final boolean isAbstract, final boolean isPublic, final boolean isPrivate, final boolean isStatic, final boolean isVirtual, final boolean isConstructor, final boolean isDefaultValueIncompatible, final boolean isGeneric) {
                        if (!name.equals("<clinit>")) {
                            if (isConstructor) {
                                throw new IllegalStateException("Cannot define constructor for interface type");
                            }
                            if (this.classic && !isPublic) {
                                throw new IllegalStateException("Cannot define non-public method '" + name + "' for interface type");
                            }
                            if (this.classic && !isVirtual) {
                                throw new IllegalStateException("Cannot define non-virtual method '" + name + "' for a pre-Java 8 interface type");
                            }
                            if (this.classic && !isAbstract) {
                                throw new IllegalStateException("Cannot define default method '" + name + "' for pre-Java 8 interface type");
                            }
                        }
                    }
                    
                    public void assertAnnotation() {
                    }
                    
                    public void assertTypeAnnotation() {
                    }
                    
                    public void assertDefaultValue(final String name) {
                        throw new IllegalStateException("Cannot define default value for '" + name + "' for non-annotation type");
                    }
                    
                    public void assertDefaultMethodCall() {
                    }
                    
                    public void assertType(final int modifier, final boolean definesInterfaces, final boolean isGeneric) {
                    }
                    
                    public void assertTypeInConstantPool() {
                    }
                    
                    public void assertMethodTypeInConstantPool() {
                    }
                    
                    public void assertHandleInConstantPool() {
                    }
                    
                    public void assertInvokeDynamic() {
                    }
                    
                    public void assertSubRoutine() {
                    }
                    
                    public void assertDynamicValueInConstantPool() {
                    }
                    
                    public void assertNestMate() {
                    }
                    
                    public void assertRecord() {
                    }
                    
                    public void assertPermittedSubclass() {
                    }
                }
                
                public enum ForRecord implements Constraint
                {
                    INSTANCE;
                    
                    public void assertField(final String name, final boolean isPublic, final boolean isStatic, final boolean isFinal, final boolean isGeneric) {
                    }
                    
                    public void assertMethod(final String name, final boolean isAbstract, final boolean isPublic, final boolean isPrivate, final boolean isStatic, final boolean isVirtual, final boolean isConstructor, final boolean isDefaultValueIncompatible, final boolean isGeneric) {
                    }
                    
                    public void assertAnnotation() {
                    }
                    
                    public void assertTypeAnnotation() {
                    }
                    
                    public void assertDefaultValue(final String name) {
                    }
                    
                    public void assertDefaultMethodCall() {
                    }
                    
                    public void assertType(final int modifier, final boolean definesInterfaces, final boolean isGeneric) {
                        if ((modifier & 0x400) != 0x0) {
                            throw new IllegalStateException("Cannot define a record class as abstract");
                        }
                    }
                    
                    public void assertTypeInConstantPool() {
                    }
                    
                    public void assertMethodTypeInConstantPool() {
                    }
                    
                    public void assertHandleInConstantPool() {
                    }
                    
                    public void assertInvokeDynamic() {
                    }
                    
                    public void assertSubRoutine() {
                    }
                    
                    public void assertDynamicValueInConstantPool() {
                    }
                    
                    public void assertNestMate() {
                    }
                    
                    public void assertRecord() {
                    }
                    
                    public void assertPermittedSubclass() {
                    }
                }
                
                public enum ForAnnotation implements Constraint
                {
                    CLASSIC(true), 
                    JAVA_8(false);
                    
                    private final boolean classic;
                    
                    private ForAnnotation(final boolean classic) {
                        this.classic = classic;
                    }
                    
                    public void assertField(final String name, final boolean isPublic, final boolean isStatic, final boolean isFinal, final boolean isGeneric) {
                        if (!isStatic || !isPublic || !isFinal) {
                            throw new IllegalStateException("Cannot only define public, static, final field '" + name + "' for interface type");
                        }
                    }
                    
                    public void assertMethod(final String name, final boolean isAbstract, final boolean isPublic, final boolean isPrivate, final boolean isStatic, final boolean isVirtual, final boolean isConstructor, final boolean isDefaultValueIncompatible, final boolean isGeneric) {
                        if (!name.equals("<clinit>")) {
                            if (isConstructor) {
                                throw new IllegalStateException("Cannot define constructor for interface type");
                            }
                            if (this.classic && !isVirtual) {
                                throw new IllegalStateException("Cannot define non-virtual method '" + name + "' for a pre-Java 8 annotation type");
                            }
                            if (!isStatic && isDefaultValueIncompatible) {
                                throw new IllegalStateException("Cannot define method '" + name + "' with the given signature as an annotation type method");
                            }
                        }
                    }
                    
                    public void assertAnnotation() {
                    }
                    
                    public void assertTypeAnnotation() {
                    }
                    
                    public void assertDefaultValue(final String name) {
                    }
                    
                    public void assertDefaultMethodCall() {
                    }
                    
                    public void assertType(final int modifier, final boolean definesInterfaces, final boolean isGeneric) {
                        if ((modifier & 0x200) == 0x0) {
                            throw new IllegalStateException("Cannot define annotation type without interface modifier");
                        }
                    }
                    
                    public void assertTypeInConstantPool() {
                    }
                    
                    public void assertMethodTypeInConstantPool() {
                    }
                    
                    public void assertHandleInConstantPool() {
                    }
                    
                    public void assertInvokeDynamic() {
                    }
                    
                    public void assertSubRoutine() {
                    }
                    
                    public void assertDynamicValueInConstantPool() {
                    }
                    
                    public void assertNestMate() {
                    }
                    
                    public void assertRecord() {
                    }
                    
                    public void assertPermittedSubclass() {
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForClassFileVersion implements Constraint
                {
                    private final ClassFileVersion classFileVersion;
                    
                    protected ForClassFileVersion(final ClassFileVersion classFileVersion) {
                        this.classFileVersion = classFileVersion;
                    }
                    
                    public void assertType(final int modifiers, final boolean definesInterfaces, final boolean isGeneric) {
                        if ((modifiers & 0x2000) != 0x0 && !this.classFileVersion.isAtLeast(ClassFileVersion.JAVA_V5)) {
                            throw new IllegalStateException("Cannot define annotation type for class file version " + this.classFileVersion);
                        }
                        if (isGeneric && !this.classFileVersion.isAtLeast(ClassFileVersion.JAVA_V4)) {
                            throw new IllegalStateException("Cannot define a generic type for class file version " + this.classFileVersion);
                        }
                    }
                    
                    public void assertField(final String name, final boolean isPublic, final boolean isStatic, final boolean isFinal, final boolean isGeneric) {
                        if (isGeneric && !this.classFileVersion.isAtLeast(ClassFileVersion.JAVA_V4)) {
                            throw new IllegalStateException("Cannot define generic field '" + name + "' for class file version " + this.classFileVersion);
                        }
                    }
                    
                    public void assertMethod(final String name, final boolean isAbstract, final boolean isPublic, final boolean isPrivate, final boolean isStatic, final boolean isVirtual, final boolean isConstructor, final boolean isDefaultValueIncompatible, final boolean isGeneric) {
                        if (isGeneric && !this.classFileVersion.isAtLeast(ClassFileVersion.JAVA_V4)) {
                            throw new IllegalStateException("Cannot define generic method '" + name + "' for class file version " + this.classFileVersion);
                        }
                        if (!isVirtual && isAbstract) {
                            throw new IllegalStateException("Cannot define static or non-virtual method '" + name + "' to be abstract");
                        }
                    }
                    
                    public void assertAnnotation() {
                        if (this.classFileVersion.isLessThan(ClassFileVersion.JAVA_V5)) {
                            throw new IllegalStateException("Cannot write annotations for class file version " + this.classFileVersion);
                        }
                    }
                    
                    public void assertTypeAnnotation() {
                        if (this.classFileVersion.isLessThan(ClassFileVersion.JAVA_V5)) {
                            throw new IllegalStateException("Cannot write type annotations for class file version " + this.classFileVersion);
                        }
                    }
                    
                    public void assertDefaultValue(final String name) {
                    }
                    
                    public void assertDefaultMethodCall() {
                        if (this.classFileVersion.isLessThan(ClassFileVersion.JAVA_V8)) {
                            throw new IllegalStateException("Cannot invoke default method for class file version " + this.classFileVersion);
                        }
                    }
                    
                    public void assertTypeInConstantPool() {
                        if (this.classFileVersion.isLessThan(ClassFileVersion.JAVA_V5)) {
                            throw new IllegalStateException("Cannot write type to constant pool for class file version " + this.classFileVersion);
                        }
                    }
                    
                    public void assertMethodTypeInConstantPool() {
                        if (this.classFileVersion.isLessThan(ClassFileVersion.JAVA_V7)) {
                            throw new IllegalStateException("Cannot write method type to constant pool for class file version " + this.classFileVersion);
                        }
                    }
                    
                    public void assertHandleInConstantPool() {
                        if (this.classFileVersion.isLessThan(ClassFileVersion.JAVA_V7)) {
                            throw new IllegalStateException("Cannot write method handle to constant pool for class file version " + this.classFileVersion);
                        }
                    }
                    
                    public void assertInvokeDynamic() {
                        if (this.classFileVersion.isLessThan(ClassFileVersion.JAVA_V7)) {
                            throw new IllegalStateException("Cannot write invoke dynamic instruction for class file version " + this.classFileVersion);
                        }
                    }
                    
                    public void assertSubRoutine() {
                        if (this.classFileVersion.isGreaterThan(ClassFileVersion.JAVA_V5)) {
                            throw new IllegalStateException("Cannot write subroutine for class file version " + this.classFileVersion);
                        }
                    }
                    
                    public void assertDynamicValueInConstantPool() {
                        if (this.classFileVersion.isLessThan(ClassFileVersion.JAVA_V11)) {
                            throw new IllegalStateException("Cannot write dynamic constant for class file version " + this.classFileVersion);
                        }
                    }
                    
                    public void assertNestMate() {
                        if (this.classFileVersion.isLessThan(ClassFileVersion.JAVA_V11)) {
                            throw new IllegalStateException("Cannot define nest mate for class file version " + this.classFileVersion);
                        }
                    }
                    
                    public void assertRecord() {
                        if (this.classFileVersion.isLessThan(ClassFileVersion.JAVA_V14)) {
                            throw new IllegalStateException("Cannot define record for class file version " + this.classFileVersion);
                        }
                    }
                    
                    public void assertPermittedSubclass() {
                        if (this.classFileVersion.isLessThan(ClassFileVersion.JAVA_V17)) {
                            throw new IllegalStateException("Cannot define permitted subclasses for class file version " + this.classFileVersion);
                        }
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.classFileVersion.equals(((ForClassFileVersion)o).classFileVersion));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.classFileVersion.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class Compound implements Constraint
                {
                    private final List<Constraint> constraints;
                    
                    public Compound(final List<? extends Constraint> constraints) {
                        this.constraints = new ArrayList<Constraint>();
                        for (final Constraint constraint : constraints) {
                            if (constraint instanceof Compound) {
                                this.constraints.addAll(((Compound)constraint).constraints);
                            }
                            else {
                                this.constraints.add(constraint);
                            }
                        }
                    }
                    
                    public void assertType(final int modifier, final boolean definesInterfaces, final boolean isGeneric) {
                        for (final Constraint constraint : this.constraints) {
                            constraint.assertType(modifier, definesInterfaces, isGeneric);
                        }
                    }
                    
                    public void assertField(final String name, final boolean isPublic, final boolean isStatic, final boolean isFinal, final boolean isGeneric) {
                        for (final Constraint constraint : this.constraints) {
                            constraint.assertField(name, isPublic, isStatic, isFinal, isGeneric);
                        }
                    }
                    
                    public void assertMethod(final String name, final boolean isAbstract, final boolean isPublic, final boolean isPrivate, final boolean isStatic, final boolean isVirtual, final boolean isConstructor, final boolean isDefaultValueIncompatible, final boolean isGeneric) {
                        for (final Constraint constraint : this.constraints) {
                            constraint.assertMethod(name, isAbstract, isPublic, isPrivate, isStatic, isVirtual, isConstructor, isDefaultValueIncompatible, isGeneric);
                        }
                    }
                    
                    public void assertDefaultValue(final String name) {
                        for (final Constraint constraint : this.constraints) {
                            constraint.assertDefaultValue(name);
                        }
                    }
                    
                    public void assertDefaultMethodCall() {
                        for (final Constraint constraint : this.constraints) {
                            constraint.assertDefaultMethodCall();
                        }
                    }
                    
                    public void assertAnnotation() {
                        for (final Constraint constraint : this.constraints) {
                            constraint.assertAnnotation();
                        }
                    }
                    
                    public void assertTypeAnnotation() {
                        for (final Constraint constraint : this.constraints) {
                            constraint.assertTypeAnnotation();
                        }
                    }
                    
                    public void assertTypeInConstantPool() {
                        for (final Constraint constraint : this.constraints) {
                            constraint.assertTypeInConstantPool();
                        }
                    }
                    
                    public void assertMethodTypeInConstantPool() {
                        for (final Constraint constraint : this.constraints) {
                            constraint.assertMethodTypeInConstantPool();
                        }
                    }
                    
                    public void assertHandleInConstantPool() {
                        for (final Constraint constraint : this.constraints) {
                            constraint.assertHandleInConstantPool();
                        }
                    }
                    
                    public void assertInvokeDynamic() {
                        for (final Constraint constraint : this.constraints) {
                            constraint.assertInvokeDynamic();
                        }
                    }
                    
                    public void assertSubRoutine() {
                        for (final Constraint constraint : this.constraints) {
                            constraint.assertSubRoutine();
                        }
                    }
                    
                    public void assertDynamicValueInConstantPool() {
                        for (final Constraint constraint : this.constraints) {
                            constraint.assertDynamicValueInConstantPool();
                        }
                    }
                    
                    public void assertNestMate() {
                        for (final Constraint constraint : this.constraints) {
                            constraint.assertNestMate();
                        }
                    }
                    
                    public void assertRecord() {
                        for (final Constraint constraint : this.constraints) {
                            constraint.assertRecord();
                        }
                    }
                    
                    public void assertPermittedSubclass() {
                        for (final Constraint constraint : this.constraints) {
                            constraint.assertPermittedSubclass();
                        }
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.constraints.equals(((Compound)o).constraints));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.constraints.hashCode();
                    }
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public abstract static class ForInlining<U> extends Default<U>
        {
            @AlwaysNull
            private static final FieldVisitor IGNORE_FIELD;
            @AlwaysNull
            private static final MethodVisitor IGNORE_METHOD;
            @AlwaysNull
            private static final RecordComponentVisitor IGNORE_RECORD_COMPONENT;
            @AlwaysNull
            private static final AnnotationVisitor IGNORE_ANNOTATION;
            protected final TypeDescription originalType;
            protected final ClassFileLocator classFileLocator;
            
            protected ForInlining(final TypeDescription instrumentedType, final ClassFileVersion classFileVersion, final FieldPool fieldPool, final RecordComponentPool recordComponentPool, final List<? extends DynamicType> auxiliaryTypes, final FieldList<FieldDescription.InDefinedShape> fields, final MethodList<?> methods, final MethodList<?> instrumentedMethods, final RecordComponentList<RecordComponentDescription.InDefinedShape> recordComponents, final LoadedTypeInitializer loadedTypeInitializer, final TypeInitializer typeInitializer, final TypeAttributeAppender typeAttributeAppender, final AsmVisitorWrapper asmVisitorWrapper, final AnnotationValueFilter.Factory annotationValueFilterFactory, final AnnotationRetention annotationRetention, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final Implementation.Context.Factory implementationContextFactory, final TypeValidation typeValidation, final AsmClassReader.Factory classReaderFactory, final AsmClassWriter.Factory classWriterFactory, final TypePool typePool, final TypeDescription originalType, final ClassFileLocator classFileLocator) {
                super(instrumentedType, classFileVersion, fieldPool, recordComponentPool, auxiliaryTypes, fields, methods, instrumentedMethods, recordComponents, loadedTypeInitializer, typeInitializer, typeAttributeAppender, asmVisitorWrapper, annotationValueFilterFactory, annotationRetention, auxiliaryTypeNamingStrategy, implementationContextFactory, typeValidation, classReaderFactory, classWriterFactory, typePool);
                this.originalType = originalType;
                this.classFileLocator = classFileLocator;
            }
            
            public ContextClassVisitor wrap(final ClassVisitor classVisitor, final int writerFlags, final int readerFlags) {
                final ContextRegistry contextRegistry = new ContextRegistry();
                return new RegistryContextClassVisitor(this.writeTo(ValidatingClassVisitor.of(classVisitor, this.typeValidation), this.typeInitializer, contextRegistry, this.asmVisitorWrapper.mergeWriter(writerFlags), this.asmVisitorWrapper.mergeReader(readerFlags)), contextRegistry);
            }
            
            @Override
            protected UnresolvedType create(final TypeInitializer typeInitializer, final ClassDumpAction.Dispatcher dispatcher) {
                try {
                    final int writerFlags = this.asmVisitorWrapper.mergeWriter(0);
                    final int readerFlags = this.asmVisitorWrapper.mergeReader(0);
                    final byte[] binaryRepresentation = this.classFileLocator.locate(this.originalType.getName()).resolve();
                    dispatcher.dump(this.instrumentedType, true, binaryRepresentation);
                    final AsmClassReader classReader = this.classReaderFactory.make(binaryRepresentation);
                    final AsmClassWriter classWriter = this.classWriterFactory.make(writerFlags, classReader, this.typePool);
                    final ContextRegistry contextRegistry = new ContextRegistry();
                    classReader.accept(this.writeTo(ValidatingClassVisitor.of(classWriter.getVisitor(), this.typeValidation), typeInitializer, contextRegistry, writerFlags, readerFlags), readerFlags);
                    return new UnresolvedType(classWriter.getBinaryRepresentation(), contextRegistry.getAuxiliaryTypes());
                }
                catch (final IOException exception) {
                    throw new RuntimeException("The class file could not be written", exception);
                }
            }
            
            protected abstract ClassVisitor writeTo(final ClassVisitor p0, final TypeInitializer p1, final ContextRegistry p2, final int p3, final int p4);
            
            static {
                IGNORE_FIELD = null;
                IGNORE_METHOD = null;
                IGNORE_RECORD_COMPONENT = null;
                IGNORE_ANNOTATION = null;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.originalType.equals(((ForInlining)o).originalType) && this.classFileLocator.equals(((ForInlining)o).classFileLocator)));
            }
            
            @Override
            public int hashCode() {
                return (super.hashCode() * 31 + this.originalType.hashCode()) * 31 + this.classFileLocator.hashCode();
            }
            
            protected class RegistryContextClassVisitor extends ContextClassVisitor
            {
                private final ContextRegistry contextRegistry;
                
                protected RegistryContextClassVisitor(final ClassVisitor classVisitor, final ContextRegistry contextRegistry) {
                    super(classVisitor);
                    this.contextRegistry = contextRegistry;
                }
                
                @Override
                public List<DynamicType> getAuxiliaryTypes() {
                    return CompoundList.of(ForInlining.this.auxiliaryTypes, (List<? extends DynamicType>)this.contextRegistry.getAuxiliaryTypes());
                }
                
                @Override
                public LoadedTypeInitializer getLoadedTypeInitializer() {
                    return ForInlining.this.loadedTypeInitializer;
                }
            }
            
            protected static class ContextRegistry
            {
                @UnknownNull
                private Implementation.Context.ExtractableView implementationContext;
                
                public void setImplementationContext(final Implementation.Context.ExtractableView implementationContext) {
                    this.implementationContext = implementationContext;
                }
                
                @SuppressFBWarnings(value = { "UWF_FIELD_NOT_INITIALIZED_IN_CONSTRUCTOR" }, justification = "Lazy value definition is intended.")
                public List<DynamicType> getAuxiliaryTypes() {
                    return this.implementationContext.getAuxiliaryTypes();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class WithFullProcessing<V> extends ForInlining<V>
            {
                private static final Object[] EMPTY;
                private final MethodRegistry.Prepared methodRegistry;
                private final Implementation.Target.Factory implementationTargetFactory;
                private final MethodRebaseResolver methodRebaseResolver;
                
                protected WithFullProcessing(final TypeDescription instrumentedType, final ClassFileVersion classFileVersion, final FieldPool fieldPool, final RecordComponentPool recordComponentPool, final List<? extends DynamicType> auxiliaryTypes, final FieldList<FieldDescription.InDefinedShape> fields, final MethodList<?> methods, final MethodList<?> instrumentedMethods, final RecordComponentList<RecordComponentDescription.InDefinedShape> recordComponents, final LoadedTypeInitializer loadedTypeInitializer, final TypeInitializer typeInitializer, final TypeAttributeAppender typeAttributeAppender, final AsmVisitorWrapper asmVisitorWrapper, final AnnotationValueFilter.Factory annotationValueFilterFactory, final AnnotationRetention annotationRetention, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final Implementation.Context.Factory implementationContextFactory, final TypeValidation typeValidation, final AsmClassReader.Factory classReaderFactory, final AsmClassWriter.Factory classWriterFactory, final TypePool typePool, final TypeDescription originalType, final ClassFileLocator classFileLocator, final MethodRegistry.Prepared methodRegistry, final Implementation.Target.Factory implementationTargetFactory, final MethodRebaseResolver methodRebaseResolver) {
                    super(instrumentedType, classFileVersion, fieldPool, recordComponentPool, auxiliaryTypes, fields, methods, instrumentedMethods, recordComponents, loadedTypeInitializer, typeInitializer, typeAttributeAppender, asmVisitorWrapper, annotationValueFilterFactory, annotationRetention, auxiliaryTypeNamingStrategy, implementationContextFactory, typeValidation, classReaderFactory, classWriterFactory, typePool, originalType, classFileLocator);
                    this.methodRegistry = methodRegistry;
                    this.implementationTargetFactory = implementationTargetFactory;
                    this.methodRebaseResolver = methodRebaseResolver;
                }
                
                @Override
                protected ClassVisitor writeTo(ClassVisitor classVisitor, final TypeInitializer typeInitializer, final ContextRegistry contextRegistry, final int writerFlags, final int readerFlags) {
                    classVisitor = new RedefinitionClassVisitor(classVisitor, typeInitializer, contextRegistry, writerFlags, readerFlags);
                    return this.originalType.getName().equals(this.instrumentedType.getName()) ? classVisitor : new OpenedClassRemapper(classVisitor, new SimpleRemapper(this.originalType.getInternalName(), this.instrumentedType.getInternalName()));
                }
                
                static {
                    EMPTY = new Object[0];
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.methodRegistry.equals(((WithFullProcessing)o).methodRegistry) && this.implementationTargetFactory.equals(((WithFullProcessing)o).implementationTargetFactory) && this.methodRebaseResolver.equals(((WithFullProcessing)o).methodRebaseResolver)));
                }
                
                @Override
                public int hashCode() {
                    return ((super.hashCode() * 31 + this.methodRegistry.hashCode()) * 31 + this.implementationTargetFactory.hashCode()) * 31 + this.methodRebaseResolver.hashCode();
                }
                
                protected static class OpenedClassRemapper extends ClassRemapper
                {
                    protected OpenedClassRemapper(final ClassVisitor classVisitor, final Remapper remapper) {
                        super(OpenedClassReader.ASM_API, classVisitor, remapper);
                    }
                }
                
                @SuppressFBWarnings(value = { "UWF_FIELD_NOT_INITIALIZED_IN_CONSTRUCTOR" }, justification = "Field access order is implied by ASM.")
                protected class RedefinitionClassVisitor extends MetadataAwareClassVisitor
                {
                    private final TypeInitializer typeInitializer;
                    private final ContextRegistry contextRegistry;
                    private final int writerFlags;
                    private final int readerFlags;
                    private final LinkedHashMap<SignatureKey, FieldDescription> declarableFields;
                    private final LinkedHashMap<SignatureKey, MethodDescription> declarableMethods;
                    private final LinkedHashMap<String, RecordComponentDescription> declarableRecordComponents;
                    private final Set<String> nestMembers;
                    private final LinkedHashMap<String, TypeDescription> declaredTypes;
                    @MaybeNull
                    private final Set<String> permittedSubclasses;
                    @UnknownNull
                    private MethodPool methodPool;
                    @UnknownNull
                    private InitializationHandler initializationHandler;
                    @UnknownNull
                    private Implementation.Context.ExtractableView implementationContext;
                    private boolean retainDeprecationModifiers;
                    
                    protected RedefinitionClassVisitor(final ClassVisitor classVisitor, final TypeInitializer typeInitializer, final ContextRegistry contextRegistry, final int writerFlags, final int readerFlags) {
                        super(OpenedClassReader.ASM_API, classVisitor);
                        this.typeInitializer = typeInitializer;
                        this.contextRegistry = contextRegistry;
                        this.writerFlags = writerFlags;
                        this.readerFlags = readerFlags;
                        this.declarableFields = new LinkedHashMap<SignatureKey, FieldDescription>((int)Math.ceil(WithFullProcessing.this.fields.size() / 0.75));
                        for (final FieldDescription fieldDescription : WithFullProcessing.this.fields) {
                            this.declarableFields.put(new SignatureKey(fieldDescription.getInternalName(), fieldDescription.getDescriptor()), fieldDescription);
                        }
                        this.declarableMethods = new LinkedHashMap<SignatureKey, MethodDescription>((int)Math.ceil(WithFullProcessing.this.instrumentedMethods.size() / 0.75));
                        for (final MethodDescription methodDescription : WithFullProcessing.this.instrumentedMethods) {
                            this.declarableMethods.put(new SignatureKey(methodDescription.getInternalName(), methodDescription.getDescriptor()), methodDescription);
                        }
                        this.declarableRecordComponents = new LinkedHashMap<String, RecordComponentDescription>((int)Math.ceil(WithFullProcessing.this.recordComponents.size() / 0.75));
                        for (final RecordComponentDescription recordComponentDescription : WithFullProcessing.this.recordComponents) {
                            this.declarableRecordComponents.put(recordComponentDescription.getActualName(), recordComponentDescription);
                        }
                        if (WithFullProcessing.this.instrumentedType.isNestHost()) {
                            this.nestMembers = new LinkedHashSet<String>((int)Math.ceil(WithFullProcessing.this.instrumentedType.getNestMembers().size() / 0.75));
                            for (final TypeDescription typeDescription : ((FilterableList<Object, TypeList>)WithFullProcessing.this.instrumentedType.getNestMembers()).filter(ElementMatchers.not(ElementMatchers.is(WithFullProcessing.this.instrumentedType)))) {
                                this.nestMembers.add(typeDescription.getInternalName());
                            }
                        }
                        else {
                            this.nestMembers = Collections.emptySet();
                        }
                        this.declaredTypes = new LinkedHashMap<String, TypeDescription>((int)Math.ceil(WithFullProcessing.this.instrumentedType.getDeclaredTypes().size() / 0.75));
                        for (final TypeDescription typeDescription : WithFullProcessing.this.instrumentedType.getDeclaredTypes()) {
                            this.declaredTypes.put(typeDescription.getInternalName(), typeDescription);
                        }
                        if (WithFullProcessing.this.instrumentedType.isSealed()) {
                            this.permittedSubclasses = new LinkedHashSet<String>((int)Math.ceil(WithFullProcessing.this.instrumentedType.getPermittedSubtypes().size() / 0.75));
                            for (final TypeDescription typeDescription : WithFullProcessing.this.instrumentedType.getPermittedSubtypes()) {
                                this.permittedSubclasses.add(typeDescription.getInternalName());
                            }
                        }
                        else {
                            this.permittedSubclasses = null;
                        }
                    }
                    
                    @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Relying on correlated type properties.")
                    @Override
                    public void visit(final int classFileVersionNumber, final int modifiers, final String internalName, final String genericSignature, final String superClassInternalName, final String[] interfaceTypeInternalName) {
                        final ClassFileVersion classFileVersion = ClassFileVersion.ofMinorMajor(classFileVersionNumber);
                        this.methodPool = WithFullProcessing.this.methodRegistry.compile(WithFullProcessing.this.implementationTargetFactory, classFileVersion);
                        this.initializationHandler = new InitializationHandler.Creating(WithFullProcessing.this.instrumentedType, this.methodPool, WithFullProcessing.this.annotationValueFilterFactory);
                        this.implementationContext = WithFullProcessing.this.implementationContextFactory.make(WithFullProcessing.this.instrumentedType, WithFullProcessing.this.auxiliaryTypeNamingStrategy, this.typeInitializer, classFileVersion, WithFullProcessing.this.classFileVersion, ((this.writerFlags & 0x2) == 0x0 && classFileVersion.isAtLeast(ClassFileVersion.JAVA_V6)) ? (((this.readerFlags & 0x8) == 0x0) ? Implementation.Context.FrameGeneration.GENERATE : Implementation.Context.FrameGeneration.EXPAND) : Implementation.Context.FrameGeneration.DISABLED);
                        this.retainDeprecationModifiers = classFileVersion.isLessThan(ClassFileVersion.JAVA_V5);
                        this.contextRegistry.setImplementationContext(this.implementationContext);
                        (this.cv = WithFullProcessing.this.asmVisitorWrapper.wrap(WithFullProcessing.this.instrumentedType, this.cv, this.implementationContext, WithFullProcessing.this.typePool, WithFullProcessing.this.fields, WithFullProcessing.this.methods, this.writerFlags, this.readerFlags)).visit(classFileVersionNumber, WithFullProcessing.this.instrumentedType.getActualModifiers((modifiers & 0x20) != 0x0 && !WithFullProcessing.this.instrumentedType.isInterface()) | this.resolveDeprecationModifiers(modifiers) | (((modifiers & 0x10) != 0x0 && WithFullProcessing.this.instrumentedType.isAnonymousType()) ? 16 : 0), WithFullProcessing.this.instrumentedType.getInternalName(), TypeDescription.AbstractBase.RAW_TYPES ? genericSignature : WithFullProcessing.this.instrumentedType.getGenericSignature(), (WithFullProcessing.this.instrumentedType.getSuperClass() == null) ? (WithFullProcessing.this.instrumentedType.isInterface() ? TypeDescription.ForLoadedType.of(Object.class).getInternalName() : Default.NO_REFERENCE) : WithFullProcessing.this.instrumentedType.getSuperClass().asErasure().getInternalName(), WithFullProcessing.this.instrumentedType.getInterfaces().asErasures().toInternalNames());
                    }
                    
                    @Override
                    protected void onVisitNestHost(final String nestHost) {
                        this.onNestHost();
                    }
                    
                    @Override
                    protected void onNestHost() {
                        if (!WithFullProcessing.this.instrumentedType.isNestHost()) {
                            this.cv.visitNestHost(WithFullProcessing.this.instrumentedType.getNestHost().getInternalName());
                        }
                    }
                    
                    @Override
                    protected void onVisitPermittedSubclass(final String permittedSubclass) {
                        if (this.permittedSubclasses != null && this.permittedSubclasses.remove(permittedSubclass)) {
                            this.cv.visitPermittedSubclass(permittedSubclass);
                        }
                    }
                    
                    @Override
                    protected void onVisitOuterClass(final String owner, @MaybeNull final String name, @MaybeNull final String descriptor) {
                        try {
                            this.onOuterType();
                        }
                        catch (final Throwable ignored) {
                            this.cv.visitOuterClass(owner, name, descriptor);
                        }
                    }
                    
                    @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH" }, justification = "Relying on correlated type properties.")
                    @Override
                    protected void onOuterType() {
                        final MethodDescription.InDefinedShape enclosingMethod = WithFullProcessing.this.instrumentedType.getEnclosingMethod();
                        if (enclosingMethod != null) {
                            this.cv.visitOuterClass(enclosingMethod.getDeclaringType().getInternalName(), enclosingMethod.getInternalName(), enclosingMethod.getDescriptor());
                        }
                        else if (WithFullProcessing.this.instrumentedType.isLocalType() || WithFullProcessing.this.instrumentedType.isAnonymousType()) {
                            this.cv.visitOuterClass(WithFullProcessing.this.instrumentedType.getEnclosingType().getInternalName(), Default.NO_REFERENCE, Default.NO_REFERENCE);
                        }
                    }
                    
                    @Override
                    protected void onAfterAttributes() {
                        WithFullProcessing.this.typeAttributeAppender.apply(this.cv, WithFullProcessing.this.instrumentedType, WithFullProcessing.this.annotationValueFilterFactory.on(WithFullProcessing.this.instrumentedType));
                    }
                    
                    @MaybeNull
                    @Override
                    protected AnnotationVisitor onVisitTypeAnnotation(final int typeReference, final TypePath typePath, final String descriptor, final boolean visible) {
                        return WithFullProcessing.this.annotationRetention.isEnabled() ? this.cv.visitTypeAnnotation(typeReference, typePath, descriptor, visible) : ForInlining.IGNORE_ANNOTATION;
                    }
                    
                    @MaybeNull
                    @Override
                    protected AnnotationVisitor onVisitAnnotation(final String descriptor, final boolean visible) {
                        return WithFullProcessing.this.annotationRetention.isEnabled() ? this.cv.visitAnnotation(descriptor, visible) : ForInlining.IGNORE_ANNOTATION;
                    }
                    
                    @MaybeNull
                    @Override
                    protected RecordComponentVisitor onVisitRecordComponent(final String name, final String descriptor, @MaybeNull final String genericSignature) {
                        final RecordComponentDescription recordComponentDescription = this.declarableRecordComponents.remove(name);
                        if (recordComponentDescription != null) {
                            final RecordComponentPool.Record record = WithFullProcessing.this.recordComponentPool.target(recordComponentDescription);
                            if (!record.isImplicit()) {
                                return this.redefine(record, genericSignature);
                            }
                        }
                        return this.cv.visitRecordComponent(name, descriptor, genericSignature);
                    }
                    
                    @MaybeNull
                    protected RecordComponentVisitor redefine(final RecordComponentPool.Record record, @MaybeNull final String genericSignature) {
                        final RecordComponentDescription recordComponentDescription = record.getRecordComponent();
                        final RecordComponentVisitor recordComponentVisitor = this.cv.visitRecordComponent(recordComponentDescription.getActualName(), recordComponentDescription.getDescriptor(), TypeDescription.AbstractBase.RAW_TYPES ? genericSignature : recordComponentDescription.getGenericSignature());
                        return (recordComponentVisitor == null) ? ForInlining.IGNORE_RECORD_COMPONENT : new AttributeObtainingRecordComponentVisitor(recordComponentVisitor, record);
                    }
                    
                    @MaybeNull
                    @Override
                    protected FieldVisitor onVisitField(final int modifiers, final String internalName, final String descriptor, @MaybeNull final String genericSignature, @MaybeNull final Object value) {
                        final FieldDescription fieldDescription = this.declarableFields.remove(new SignatureKey(internalName, descriptor));
                        if (fieldDescription != null) {
                            final FieldPool.Record record = WithFullProcessing.this.fieldPool.target(fieldDescription);
                            if (!record.isImplicit()) {
                                return this.redefine(record, value, modifiers, genericSignature);
                            }
                        }
                        return this.cv.visitField(modifiers, internalName, descriptor, genericSignature, value);
                    }
                    
                    @MaybeNull
                    protected FieldVisitor redefine(final FieldPool.Record record, @MaybeNull final Object value, final int modifiers, @MaybeNull final String genericSignature) {
                        final FieldDescription instrumentedField = record.getField();
                        final FieldVisitor fieldVisitor = this.cv.visitField(instrumentedField.getActualModifiers() | this.resolveDeprecationModifiers(modifiers), instrumentedField.getInternalName(), instrumentedField.getDescriptor(), TypeDescription.AbstractBase.RAW_TYPES ? genericSignature : instrumentedField.getGenericSignature(), record.resolveDefault(value));
                        return (fieldVisitor == null) ? ForInlining.IGNORE_FIELD : new AttributeObtainingFieldVisitor(fieldVisitor, record);
                    }
                    
                    @MaybeNull
                    @Override
                    protected MethodVisitor onVisitMethod(final int modifiers, final String internalName, final String descriptor, @MaybeNull final String genericSignature, @MaybeNull final String[] exceptionName) {
                        if (internalName.equals("<clinit>")) {
                            final MethodVisitor methodVisitor = this.cv.visitMethod(modifiers, internalName, descriptor, genericSignature, exceptionName);
                            MethodVisitor access$700;
                            if (methodVisitor == null) {
                                access$700 = ForInlining.IGNORE_METHOD;
                            }
                            else {
                                final InitializationHandler of = InitializationHandler.Appending.of(this.implementationContext.isEnabled(), methodVisitor, WithFullProcessing.this.instrumentedType, this.methodPool, WithFullProcessing.this.annotationValueFilterFactory, (this.writerFlags & 0x2) == 0x0 && this.implementationContext.getClassFileVersion().isAtLeast(ClassFileVersion.JAVA_V6), (this.readerFlags & 0x8) != 0x0);
                                this.initializationHandler = of;
                                access$700 = (MethodVisitor)of;
                            }
                            return access$700;
                        }
                        final MethodDescription methodDescription = this.declarableMethods.remove(new SignatureKey(internalName, descriptor));
                        return (methodDescription == null) ? this.cv.visitMethod(modifiers, internalName, descriptor, genericSignature, exceptionName) : this.redefine(methodDescription, (modifiers & 0x400) != 0x0, modifiers, genericSignature);
                    }
                    
                    @MaybeNull
                    protected MethodVisitor redefine(final MethodDescription methodDescription, final boolean abstractOrigin, final int modifiers, @MaybeNull final String genericSignature) {
                        final MethodPool.Record record = this.methodPool.target(methodDescription);
                        if (!record.getSort().isDefined()) {
                            return this.cv.visitMethod(methodDescription.getActualModifiers() | this.resolveDeprecationModifiers(modifiers), methodDescription.getInternalName(), methodDescription.getDescriptor(), TypeDescription.AbstractBase.RAW_TYPES ? genericSignature : methodDescription.getGenericSignature(), methodDescription.getExceptionTypes().asErasures().toInternalNames());
                        }
                        final MethodDescription implementedMethod = record.getMethod();
                        final MethodVisitor methodVisitor = this.cv.visitMethod(ModifierContributor.Resolver.of((Collection<? extends ModifierContributor>)Collections.singleton(record.getVisibility())).resolve(implementedMethod.getActualModifiers(record.getSort().isImplemented())) | this.resolveDeprecationModifiers(modifiers), implementedMethod.getInternalName(), implementedMethod.getDescriptor(), TypeDescription.AbstractBase.RAW_TYPES ? genericSignature : implementedMethod.getGenericSignature(), implementedMethod.getExceptionTypes().asErasures().toInternalNames());
                        if (methodVisitor == null) {
                            return ForInlining.IGNORE_METHOD;
                        }
                        if (abstractOrigin) {
                            return new AttributeObtainingMethodVisitor(methodVisitor, record);
                        }
                        if (methodDescription.isNative()) {
                            final MethodRebaseResolver.Resolution resolution = WithFullProcessing.this.methodRebaseResolver.resolve(((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)implementedMethod).asDefined());
                            if (resolution.isRebased()) {
                                final MethodVisitor rebasedMethodVisitor = super.visitMethod(resolution.getResolvedMethod().getActualModifiers() | this.resolveDeprecationModifiers(modifiers), resolution.getResolvedMethod().getInternalName(), resolution.getResolvedMethod().getDescriptor(), TypeDescription.AbstractBase.RAW_TYPES ? genericSignature : implementedMethod.getGenericSignature(), resolution.getResolvedMethod().getExceptionTypes().asErasures().toInternalNames());
                                if (rebasedMethodVisitor != null) {
                                    rebasedMethodVisitor.visitEnd();
                                }
                            }
                            return new AttributeObtainingMethodVisitor(methodVisitor, record);
                        }
                        return new CodePreservingMethodVisitor(methodVisitor, record, WithFullProcessing.this.methodRebaseResolver.resolve(((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)implementedMethod).asDefined()));
                    }
                    
                    @Override
                    protected void onVisitInnerClass(final String internalName, @MaybeNull final String outerName, @MaybeNull final String innerName, final int modifiers) {
                        if (!internalName.equals(WithFullProcessing.this.instrumentedType.getInternalName())) {
                            final TypeDescription declaredType = this.declaredTypes.remove(internalName);
                            if (declaredType == null) {
                                this.cv.visitInnerClass(internalName, outerName, innerName, modifiers);
                            }
                            else {
                                this.cv.visitInnerClass(internalName, (declaredType.isMemberType() || (outerName != null && innerName == null && declaredType.isAnonymousType())) ? WithFullProcessing.this.instrumentedType.getInternalName() : Default.NO_REFERENCE, declaredType.isAnonymousType() ? Default.NO_REFERENCE : declaredType.getSimpleName(), declaredType.getModifiers());
                            }
                        }
                    }
                    
                    @Override
                    protected void onVisitNestMember(final String nestMember) {
                        if (WithFullProcessing.this.instrumentedType.isNestHost() && this.nestMembers.remove(nestMember)) {
                            this.cv.visitNestMember(nestMember);
                        }
                    }
                    
                    @Override
                    protected void onVisitEnd() {
                        for (final String nestMember : this.nestMembers) {
                            this.cv.visitNestMember(nestMember);
                        }
                        if (this.permittedSubclasses != null) {
                            for (final String permittedSubclass : this.permittedSubclasses) {
                                this.cv.visitPermittedSubclass(permittedSubclass);
                            }
                        }
                        final TypeDescription declaringType = WithFullProcessing.this.instrumentedType.getDeclaringType();
                        if (declaringType != null) {
                            this.cv.visitInnerClass(WithFullProcessing.this.instrumentedType.getInternalName(), declaringType.getInternalName(), WithFullProcessing.this.instrumentedType.getSimpleName(), WithFullProcessing.this.instrumentedType.getModifiers());
                        }
                        else if (WithFullProcessing.this.instrumentedType.isLocalType()) {
                            this.cv.visitInnerClass(WithFullProcessing.this.instrumentedType.getInternalName(), Default.NO_REFERENCE, WithFullProcessing.this.instrumentedType.getSimpleName(), WithFullProcessing.this.instrumentedType.getModifiers());
                        }
                        else if (WithFullProcessing.this.instrumentedType.isAnonymousType()) {
                            this.cv.visitInnerClass(WithFullProcessing.this.instrumentedType.getInternalName(), Default.NO_REFERENCE, Default.NO_REFERENCE, WithFullProcessing.this.instrumentedType.getModifiers());
                        }
                        for (final TypeDescription typeDescription : this.declaredTypes.values()) {
                            this.cv.visitInnerClass(typeDescription.getInternalName(), typeDescription.isMemberType() ? WithFullProcessing.this.instrumentedType.getInternalName() : Default.NO_REFERENCE, typeDescription.isAnonymousType() ? Default.NO_REFERENCE : typeDescription.getSimpleName(), typeDescription.getModifiers());
                        }
                        for (final RecordComponentDescription recordComponent : this.declarableRecordComponents.values()) {
                            WithFullProcessing.this.recordComponentPool.target(recordComponent).apply(this.cv, WithFullProcessing.this.annotationValueFilterFactory);
                        }
                        for (final FieldDescription fieldDescription : this.declarableFields.values()) {
                            WithFullProcessing.this.fieldPool.target(fieldDescription).apply(this.cv, WithFullProcessing.this.annotationValueFilterFactory);
                        }
                        for (final MethodDescription methodDescription : this.declarableMethods.values()) {
                            this.methodPool.target(methodDescription).apply(this.cv, this.implementationContext, WithFullProcessing.this.annotationValueFilterFactory);
                        }
                        this.initializationHandler.complete(this.cv, this.implementationContext);
                        this.cv.visitEnd();
                    }
                    
                    private int resolveDeprecationModifiers(final int modifiers) {
                        return (this.retainDeprecationModifiers && (modifiers & 0x20000) != 0x0) ? 131072 : 0;
                    }
                    
                    protected class AttributeObtainingFieldVisitor extends FieldVisitor
                    {
                        private final FieldPool.Record record;
                        
                        protected AttributeObtainingFieldVisitor(final FieldVisitor fieldVisitor, final FieldPool.Record record) {
                            super(OpenedClassReader.ASM_API, fieldVisitor);
                            this.record = record;
                        }
                        
                        @MaybeNull
                        @Override
                        public AnnotationVisitor visitTypeAnnotation(final int typeReference, @MaybeNull final TypePath typePath, final String descriptor, final boolean visible) {
                            return WithFullProcessing.this.annotationRetention.isEnabled() ? super.visitTypeAnnotation(typeReference, typePath, descriptor, visible) : ForInlining.IGNORE_ANNOTATION;
                        }
                        
                        @MaybeNull
                        @Override
                        public AnnotationVisitor visitAnnotation(final String descriptor, final boolean visible) {
                            return WithFullProcessing.this.annotationRetention.isEnabled() ? super.visitAnnotation(descriptor, visible) : ForInlining.IGNORE_ANNOTATION;
                        }
                        
                        @Override
                        public void visitEnd() {
                            this.record.apply(this.fv, WithFullProcessing.this.annotationValueFilterFactory);
                            super.visitEnd();
                        }
                    }
                    
                    protected class AttributeObtainingRecordComponentVisitor extends RecordComponentVisitor
                    {
                        private final RecordComponentPool.Record record;
                        
                        protected AttributeObtainingRecordComponentVisitor(final RecordComponentVisitor recordComponentVisitor, final RecordComponentPool.Record record) {
                            super(OpenedClassReader.ASM_API, recordComponentVisitor);
                            this.record = record;
                        }
                        
                        @Override
                        public AnnotationVisitor visitTypeAnnotation(final int typeReference, final TypePath typePath, final String descriptor, final boolean visible) {
                            return WithFullProcessing.this.annotationRetention.isEnabled() ? super.visitTypeAnnotation(typeReference, typePath, descriptor, visible) : ForInlining.IGNORE_ANNOTATION;
                        }
                        
                        @Override
                        public AnnotationVisitor visitAnnotation(final String descriptor, final boolean visible) {
                            return WithFullProcessing.this.annotationRetention.isEnabled() ? super.visitAnnotation(descriptor, visible) : ForInlining.IGNORE_ANNOTATION;
                        }
                        
                        @Override
                        public void visitEnd() {
                            this.record.apply(this.getDelegate(), WithFullProcessing.this.annotationValueFilterFactory);
                            super.visitEnd();
                        }
                    }
                    
                    protected class CodePreservingMethodVisitor extends MethodVisitor
                    {
                        private final MethodVisitor actualMethodVisitor;
                        private final MethodPool.Record record;
                        private final MethodRebaseResolver.Resolution resolution;
                        
                        protected CodePreservingMethodVisitor(final MethodVisitor actualMethodVisitor, final MethodPool.Record record, final MethodRebaseResolver.Resolution resolution) {
                            super(OpenedClassReader.ASM_API, actualMethodVisitor);
                            this.actualMethodVisitor = actualMethodVisitor;
                            this.record = record;
                            this.resolution = resolution;
                            record.applyHead(actualMethodVisitor);
                        }
                        
                        @MaybeNull
                        @Override
                        public AnnotationVisitor visitAnnotationDefault() {
                            return ForInlining.IGNORE_ANNOTATION;
                        }
                        
                        @MaybeNull
                        @Override
                        public AnnotationVisitor visitTypeAnnotation(final int typeReference, @MaybeNull final TypePath typePath, final String descriptor, final boolean visible) {
                            return WithFullProcessing.this.annotationRetention.isEnabled() ? super.visitTypeAnnotation(typeReference, typePath, descriptor, visible) : ForInlining.IGNORE_ANNOTATION;
                        }
                        
                        @MaybeNull
                        @Override
                        public AnnotationVisitor visitAnnotation(final String descriptor, final boolean visible) {
                            return WithFullProcessing.this.annotationRetention.isEnabled() ? super.visitAnnotation(descriptor, visible) : ForInlining.IGNORE_ANNOTATION;
                        }
                        
                        @Override
                        public void visitAnnotableParameterCount(final int count, final boolean visible) {
                            if (WithFullProcessing.this.annotationRetention.isEnabled()) {
                                super.visitAnnotableParameterCount(count, visible);
                            }
                        }
                        
                        @MaybeNull
                        @Override
                        public AnnotationVisitor visitParameterAnnotation(final int index, final String descriptor, final boolean visible) {
                            return WithFullProcessing.this.annotationRetention.isEnabled() ? super.visitParameterAnnotation(index, descriptor, visible) : ForInlining.IGNORE_ANNOTATION;
                        }
                        
                        @Override
                        public void visitCode() {
                            this.record.applyBody(this.actualMethodVisitor, RedefinitionClassVisitor.this.implementationContext, WithFullProcessing.this.annotationValueFilterFactory);
                            this.actualMethodVisitor.visitEnd();
                            if (this.resolution.isRebased()) {
                                this.mv = RedefinitionClassVisitor.this.cv.visitMethod(this.resolution.getResolvedMethod().getActualModifiers(), this.resolution.getResolvedMethod().getInternalName(), this.resolution.getResolvedMethod().getDescriptor(), this.resolution.getResolvedMethod().getGenericSignature(), this.resolution.getResolvedMethod().getExceptionTypes().asErasures().toInternalNames());
                                super.visitCode();
                                if (!this.resolution.getAppendedParameters().isEmpty() && RedefinitionClassVisitor.this.implementationContext.getFrameGeneration().isActive()) {
                                    if (RedefinitionClassVisitor.this.implementationContext.getFrameGeneration() == Implementation.Context.FrameGeneration.GENERATE && this.resolution.getAppendedParameters().size() < 4) {
                                        super.visitFrame(2, this.resolution.getAppendedParameters().size(), WithFullProcessing.EMPTY, WithFullProcessing.EMPTY.length, WithFullProcessing.EMPTY);
                                    }
                                    else {
                                        final Object[] frame = new Object[this.resolution.getResolvedMethod().getParameters().size() - this.resolution.getAppendedParameters().size() + 1];
                                        frame[0] = Opcodes.UNINITIALIZED_THIS;
                                        for (int index = 1; index < frame.length; ++index) {
                                            final TypeDefinition typeDefinition = this.resolution.getResolvedMethod().getParameters().get(index - 1).getType();
                                            if (typeDefinition.represents(Boolean.TYPE) || typeDefinition.represents(Byte.TYPE) || typeDefinition.represents(Short.TYPE) || typeDefinition.represents(Character.TYPE) || typeDefinition.represents(Integer.TYPE)) {
                                                frame[index] = Opcodes.INTEGER;
                                            }
                                            else if (typeDefinition.represents(Long.TYPE)) {
                                                frame[index] = Opcodes.LONG;
                                            }
                                            else if (typeDefinition.represents(Float.TYPE)) {
                                                frame[index] = Opcodes.FLOAT;
                                            }
                                            else if (typeDefinition.represents(Double.TYPE)) {
                                                frame[index] = Opcodes.DOUBLE;
                                            }
                                            else {
                                                frame[index] = typeDefinition.asErasure().getInternalName();
                                            }
                                        }
                                        super.visitFrame(((RedefinitionClassVisitor.this.readerFlags & 0x8) == 0x0) ? 0 : -1, frame.length, frame, WithFullProcessing.EMPTY.length, WithFullProcessing.EMPTY);
                                    }
                                    super.visitInsn(0);
                                }
                            }
                            else {
                                this.mv = ForInlining.IGNORE_METHOD;
                                super.visitCode();
                            }
                        }
                        
                        @Override
                        public void visitMaxs(final int stackSize, final int localVariableLength) {
                            super.visitMaxs(stackSize, Math.max(localVariableLength, this.resolution.getResolvedMethod().getStackSize()));
                        }
                    }
                    
                    protected class AttributeObtainingMethodVisitor extends MethodVisitor
                    {
                        private final MethodVisitor actualMethodVisitor;
                        private final MethodPool.Record record;
                        
                        protected AttributeObtainingMethodVisitor(final MethodVisitor actualMethodVisitor, final MethodPool.Record record) {
                            super(OpenedClassReader.ASM_API, actualMethodVisitor);
                            this.actualMethodVisitor = actualMethodVisitor;
                            (this.record = record).applyHead(actualMethodVisitor);
                        }
                        
                        @MaybeNull
                        @Override
                        public AnnotationVisitor visitAnnotationDefault() {
                            return ForInlining.IGNORE_ANNOTATION;
                        }
                        
                        @MaybeNull
                        @Override
                        public AnnotationVisitor visitTypeAnnotation(final int typeReference, @MaybeNull final TypePath typePath, final String descriptor, final boolean visible) {
                            return WithFullProcessing.this.annotationRetention.isEnabled() ? super.visitTypeAnnotation(typeReference, typePath, descriptor, visible) : ForInlining.IGNORE_ANNOTATION;
                        }
                        
                        @MaybeNull
                        @Override
                        public AnnotationVisitor visitAnnotation(final String descriptor, final boolean visible) {
                            return WithFullProcessing.this.annotationRetention.isEnabled() ? super.visitAnnotation(descriptor, visible) : ForInlining.IGNORE_ANNOTATION;
                        }
                        
                        @Override
                        public void visitAnnotableParameterCount(final int count, final boolean visible) {
                            if (WithFullProcessing.this.annotationRetention.isEnabled()) {
                                super.visitAnnotableParameterCount(count, visible);
                            }
                        }
                        
                        @MaybeNull
                        @Override
                        public AnnotationVisitor visitParameterAnnotation(final int index, final String descriptor, final boolean visible) {
                            return WithFullProcessing.this.annotationRetention.isEnabled() ? super.visitParameterAnnotation(index, descriptor, visible) : ForInlining.IGNORE_ANNOTATION;
                        }
                        
                        @Override
                        public void visitCode() {
                            this.mv = ForInlining.IGNORE_METHOD;
                        }
                        
                        @Override
                        public void visitEnd() {
                            this.record.applyBody(this.actualMethodVisitor, RedefinitionClassVisitor.this.implementationContext, WithFullProcessing.this.annotationValueFilterFactory);
                            this.actualMethodVisitor.visitEnd();
                        }
                    }
                }
                
                protected interface InitializationHandler
                {
                    void complete(final ClassVisitor p0, final Implementation.Context.ExtractableView p1);
                    
                    public static class Creating extends TypeInitializer.Drain.Default implements InitializationHandler
                    {
                        protected Creating(final TypeDescription instrumentedType, final MethodPool methodPool, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                            super(instrumentedType, methodPool, annotationValueFilterFactory);
                        }
                        
                        public void complete(final ClassVisitor classVisitor, final Implementation.Context.ExtractableView implementationContext) {
                            implementationContext.drain(this, classVisitor, this.annotationValueFilterFactory);
                        }
                    }
                    
                    public abstract static class Appending extends MethodVisitor implements InitializationHandler, TypeInitializer.Drain
                    {
                        protected final TypeDescription instrumentedType;
                        protected final MethodPool.Record record;
                        protected final AnnotationValueFilter.Factory annotationValueFilterFactory;
                        protected final FrameWriter frameWriter;
                        protected int stackSize;
                        protected int localVariableLength;
                        
                        protected Appending(final MethodVisitor methodVisitor, final TypeDescription instrumentedType, final MethodPool.Record record, final AnnotationValueFilter.Factory annotationValueFilterFactory, final boolean requireFrames, final boolean expandFrames) {
                            super(OpenedClassReader.ASM_API, methodVisitor);
                            this.instrumentedType = instrumentedType;
                            this.record = record;
                            this.annotationValueFilterFactory = annotationValueFilterFactory;
                            if (!requireFrames) {
                                this.frameWriter = FrameWriter.NoOp.INSTANCE;
                            }
                            else if (expandFrames) {
                                this.frameWriter = FrameWriter.Expanding.INSTANCE;
                            }
                            else {
                                this.frameWriter = new FrameWriter.Active();
                            }
                        }
                        
                        protected static InitializationHandler of(final boolean enabled, final MethodVisitor methodVisitor, final TypeDescription instrumentedType, final MethodPool methodPool, final AnnotationValueFilter.Factory annotationValueFilterFactory, final boolean requireFrames, final boolean expandFrames) {
                            return enabled ? withDrain(methodVisitor, instrumentedType, methodPool, annotationValueFilterFactory, requireFrames, expandFrames) : withoutDrain(methodVisitor, instrumentedType, methodPool, annotationValueFilterFactory, requireFrames, expandFrames);
                        }
                        
                        private static WithDrain withDrain(final MethodVisitor methodVisitor, final TypeDescription instrumentedType, final MethodPool methodPool, final AnnotationValueFilter.Factory annotationValueFilterFactory, final boolean requireFrames, final boolean expandFrames) {
                            final MethodPool.Record record = methodPool.target(new MethodDescription.Latent.TypeInitializer(instrumentedType));
                            return record.getSort().isImplemented() ? new WithDrain.WithActiveRecord(methodVisitor, instrumentedType, record, annotationValueFilterFactory, requireFrames, expandFrames) : new WithDrain.WithoutActiveRecord(methodVisitor, instrumentedType, record, annotationValueFilterFactory, requireFrames, expandFrames);
                        }
                        
                        private static WithoutDrain withoutDrain(final MethodVisitor methodVisitor, final TypeDescription instrumentedType, final MethodPool methodPool, final AnnotationValueFilter.Factory annotationValueFilterFactory, final boolean requireFrames, final boolean expandFrames) {
                            final MethodPool.Record record = methodPool.target(new MethodDescription.Latent.TypeInitializer(instrumentedType));
                            return record.getSort().isImplemented() ? new WithoutDrain.WithActiveRecord(methodVisitor, instrumentedType, record, annotationValueFilterFactory, requireFrames, expandFrames) : new WithoutDrain.WithoutActiveRecord(methodVisitor, instrumentedType, record, annotationValueFilterFactory);
                        }
                        
                        @Override
                        public void visitCode() {
                            this.record.applyAttributes(this.mv, this.annotationValueFilterFactory);
                            super.visitCode();
                            this.onStart();
                        }
                        
                        protected abstract void onStart();
                        
                        @Override
                        public void visitFrame(final int type, final int localVariableLength, @MaybeNull final Object[] localVariable, final int stackSize, @MaybeNull final Object[] stack) {
                            super.visitFrame(type, localVariableLength, localVariable, stackSize, stack);
                            this.frameWriter.onFrame(type, localVariableLength);
                        }
                        
                        @Override
                        public void visitMaxs(final int stackSize, final int localVariableLength) {
                            this.stackSize = stackSize;
                            this.localVariableLength = localVariableLength;
                        }
                        
                        @Override
                        public abstract void visitEnd();
                        
                        public void apply(final ClassVisitor classVisitor, final TypeInitializer typeInitializer, final Implementation.Context implementationContext) {
                            final ByteCodeAppender.Size size = typeInitializer.apply(this.mv, implementationContext, new MethodDescription.Latent.TypeInitializer(this.instrumentedType));
                            this.stackSize = Math.max(this.stackSize, size.getOperandStackSize());
                            this.localVariableLength = Math.max(this.localVariableLength, size.getLocalVariableSize());
                            this.onComplete(implementationContext);
                        }
                        
                        protected abstract void onComplete(final Implementation.Context p0);
                        
                        public void complete(final ClassVisitor classVisitor, final Implementation.Context.ExtractableView implementationContext) {
                            implementationContext.drain(this, classVisitor, this.annotationValueFilterFactory);
                            this.mv.visitMaxs(this.stackSize, this.localVariableLength);
                            this.mv.visitEnd();
                        }
                        
                        protected interface FrameWriter
                        {
                            public static final Object[] EMPTY = new Object[0];
                            
                            void onFrame(final int p0, final int p1);
                            
                            void emitFrame(final MethodVisitor p0);
                            
                            public enum NoOp implements FrameWriter
                            {
                                INSTANCE;
                                
                                public void onFrame(final int type, final int localVariableLength) {
                                }
                                
                                public void emitFrame(final MethodVisitor methodVisitor) {
                                }
                            }
                            
                            public enum Expanding implements FrameWriter
                            {
                                INSTANCE;
                                
                                public void onFrame(final int type, final int localVariableLength) {
                                }
                                
                                public void emitFrame(final MethodVisitor methodVisitor) {
                                    methodVisitor.visitFrame(-1, Expanding.EMPTY.length, Expanding.EMPTY, Expanding.EMPTY.length, Expanding.EMPTY);
                                    methodVisitor.visitInsn(0);
                                }
                            }
                            
                            public static class Active implements FrameWriter
                            {
                                private int currentLocalVariableLength;
                                
                                public void onFrame(final int type, final int localVariableLength) {
                                    switch (type) {
                                        case 3:
                                        case 4: {
                                            break;
                                        }
                                        case 1: {
                                            this.currentLocalVariableLength += localVariableLength;
                                            break;
                                        }
                                        case 2: {
                                            this.currentLocalVariableLength -= localVariableLength;
                                            break;
                                        }
                                        case -1:
                                        case 0: {
                                            this.currentLocalVariableLength = localVariableLength;
                                            break;
                                        }
                                        default: {
                                            throw new IllegalStateException("Unexpected frame type: " + type);
                                        }
                                    }
                                }
                                
                                public void emitFrame(final MethodVisitor methodVisitor) {
                                    if (this.currentLocalVariableLength == 0) {
                                        methodVisitor.visitFrame(3, Active.EMPTY.length, Active.EMPTY, Active.EMPTY.length, Active.EMPTY);
                                    }
                                    else if (this.currentLocalVariableLength > 3) {
                                        methodVisitor.visitFrame(0, Active.EMPTY.length, Active.EMPTY, Active.EMPTY.length, Active.EMPTY);
                                    }
                                    else {
                                        methodVisitor.visitFrame(2, this.currentLocalVariableLength, Active.EMPTY, Active.EMPTY.length, Active.EMPTY);
                                    }
                                    methodVisitor.visitInsn(0);
                                    this.currentLocalVariableLength = 0;
                                }
                            }
                        }
                        
                        protected abstract static class WithoutDrain extends Appending
                        {
                            protected WithoutDrain(final MethodVisitor methodVisitor, final TypeDescription instrumentedType, final MethodPool.Record record, final AnnotationValueFilter.Factory annotationValueFilterFactory, final boolean requireFrames, final boolean expandFrames) {
                                super(methodVisitor, instrumentedType, record, annotationValueFilterFactory, requireFrames, expandFrames);
                            }
                            
                            @Override
                            protected void onStart() {
                            }
                            
                            @Override
                            public void visitEnd() {
                            }
                            
                            protected static class WithoutActiveRecord extends WithoutDrain
                            {
                                protected WithoutActiveRecord(final MethodVisitor methodVisitor, final TypeDescription instrumentedType, final MethodPool.Record record, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                                    super(methodVisitor, instrumentedType, record, annotationValueFilterFactory, false, false);
                                }
                                
                                @Override
                                protected void onComplete(final Implementation.Context implementationContext) {
                                }
                            }
                            
                            protected static class WithActiveRecord extends WithoutDrain
                            {
                                private final Label label;
                                
                                protected WithActiveRecord(final MethodVisitor methodVisitor, final TypeDescription instrumentedType, final MethodPool.Record record, final AnnotationValueFilter.Factory annotationValueFilterFactory, final boolean requireFrames, final boolean expandFrames) {
                                    super(methodVisitor, instrumentedType, record, annotationValueFilterFactory, requireFrames, expandFrames);
                                    this.label = new Label();
                                }
                                
                                @Override
                                public void visitInsn(final int opcode) {
                                    if (opcode == 177) {
                                        this.mv.visitJumpInsn(167, this.label);
                                    }
                                    else {
                                        super.visitInsn(opcode);
                                    }
                                }
                                
                                @Override
                                protected void onComplete(final Implementation.Context implementationContext) {
                                    this.mv.visitLabel(this.label);
                                    this.frameWriter.emitFrame(this.mv);
                                    final ByteCodeAppender.Size size = this.record.applyCode(this.mv, implementationContext);
                                    this.stackSize = Math.max(this.stackSize, size.getOperandStackSize());
                                    this.localVariableLength = Math.max(this.localVariableLength, size.getLocalVariableSize());
                                }
                            }
                        }
                        
                        protected abstract static class WithDrain extends Appending
                        {
                            protected final Label appended;
                            protected final Label original;
                            
                            protected WithDrain(final MethodVisitor methodVisitor, final TypeDescription instrumentedType, final MethodPool.Record record, final AnnotationValueFilter.Factory annotationValueFilterFactory, final boolean requireFrames, final boolean expandFrames) {
                                super(methodVisitor, instrumentedType, record, annotationValueFilterFactory, requireFrames, expandFrames);
                                this.appended = new Label();
                                this.original = new Label();
                            }
                            
                            @Override
                            protected void onStart() {
                                this.mv.visitJumpInsn(167, this.appended);
                                this.mv.visitLabel(this.original);
                                this.frameWriter.emitFrame(this.mv);
                            }
                            
                            @Override
                            public void visitEnd() {
                                this.mv.visitLabel(this.appended);
                                this.frameWriter.emitFrame(this.mv);
                            }
                            
                            @Override
                            protected void onComplete(final Implementation.Context implementationContext) {
                                this.mv.visitJumpInsn(167, this.original);
                                this.onAfterComplete(implementationContext);
                            }
                            
                            protected abstract void onAfterComplete(final Implementation.Context p0);
                            
                            protected static class WithoutActiveRecord extends WithDrain
                            {
                                protected WithoutActiveRecord(final MethodVisitor methodVisitor, final TypeDescription instrumentedType, final MethodPool.Record record, final AnnotationValueFilter.Factory annotationValueFilterFactory, final boolean requireFrames, final boolean expandFrames) {
                                    super(methodVisitor, instrumentedType, record, annotationValueFilterFactory, requireFrames, expandFrames);
                                }
                                
                                @Override
                                protected void onAfterComplete(final Implementation.Context implementationContext) {
                                }
                            }
                            
                            protected static class WithActiveRecord extends WithDrain
                            {
                                private final Label label;
                                
                                protected WithActiveRecord(final MethodVisitor methodVisitor, final TypeDescription instrumentedType, final MethodPool.Record record, final AnnotationValueFilter.Factory annotationValueFilterFactory, final boolean requireFrames, final boolean expandFrames) {
                                    super(methodVisitor, instrumentedType, record, annotationValueFilterFactory, requireFrames, expandFrames);
                                    this.label = new Label();
                                }
                                
                                @Override
                                public void visitInsn(final int opcode) {
                                    if (opcode == 177) {
                                        this.mv.visitJumpInsn(167, this.label);
                                    }
                                    else {
                                        super.visitInsn(opcode);
                                    }
                                }
                                
                                @Override
                                protected void onAfterComplete(final Implementation.Context implementationContext) {
                                    this.mv.visitLabel(this.label);
                                    this.frameWriter.emitFrame(this.mv);
                                    final ByteCodeAppender.Size size = this.record.applyCode(this.mv, implementationContext);
                                    this.stackSize = Math.max(this.stackSize, size.getOperandStackSize());
                                    this.localVariableLength = Math.max(this.localVariableLength, size.getLocalVariableSize());
                                }
                            }
                        }
                    }
                }
            }
            
            protected static class WithDecorationOnly<V> extends ForInlining<V>
            {
                protected WithDecorationOnly(final TypeDescription instrumentedType, final ClassFileVersion classFileVersion, final List<? extends DynamicType> auxiliaryTypes, final MethodList<?> methods, final TypeAttributeAppender typeAttributeAppender, final AsmVisitorWrapper asmVisitorWrapper, final AnnotationValueFilter.Factory annotationValueFilterFactory, final AnnotationRetention annotationRetention, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final Implementation.Context.Factory implementationContextFactory, final TypeValidation typeValidation, final AsmClassReader.Factory classReaderFactory, final AsmClassWriter.Factory classWriterFactory, final TypePool typePool, final ClassFileLocator classFileLocator) {
                    super(instrumentedType, classFileVersion, FieldPool.Disabled.INSTANCE, RecordComponentPool.Disabled.INSTANCE, auxiliaryTypes, new LazyFieldList(instrumentedType), methods, new MethodList.Empty<Object>(), new RecordComponentList.Empty<RecordComponentDescription.InDefinedShape>(), LoadedTypeInitializer.NoOp.INSTANCE, TypeInitializer.None.INSTANCE, typeAttributeAppender, asmVisitorWrapper, annotationValueFilterFactory, annotationRetention, auxiliaryTypeNamingStrategy, implementationContextFactory, typeValidation, classReaderFactory, classWriterFactory, typePool, instrumentedType, classFileLocator);
                }
                
                @Override
                protected ClassVisitor writeTo(final ClassVisitor classVisitor, final TypeInitializer typeInitializer, final ContextRegistry contextRegistry, final int writerFlags, final int readerFlags) {
                    if (typeInitializer.isDefined()) {
                        throw new UnsupportedOperationException("Cannot apply a type initializer for a decoration");
                    }
                    return new DecorationClassVisitor(classVisitor, contextRegistry, writerFlags, readerFlags);
                }
                
                protected static class LazyFieldList extends FieldList.AbstractBase<FieldDescription.InDefinedShape>
                {
                    private final TypeDescription instrumentedType;
                    
                    protected LazyFieldList(final TypeDescription instrumentedType) {
                        this.instrumentedType = instrumentedType;
                    }
                    
                    @Override
                    public FieldDescription.InDefinedShape get(final int index) {
                        return this.instrumentedType.getDeclaredFields().get(index);
                    }
                    
                    @Override
                    public int size() {
                        return this.instrumentedType.getDeclaredFields().size();
                    }
                }
                
                @SuppressFBWarnings(value = { "UWF_FIELD_NOT_INITIALIZED_IN_CONSTRUCTOR" }, justification = "Field access order is implied by ASM.")
                protected class DecorationClassVisitor extends MetadataAwareClassVisitor implements TypeInitializer.Drain
                {
                    private final ContextRegistry contextRegistry;
                    private final int writerFlags;
                    private final int readerFlags;
                    @UnknownNull
                    private Implementation.Context.ExtractableView implementationContext;
                    
                    protected DecorationClassVisitor(final ClassVisitor classVisitor, final ContextRegistry contextRegistry, final int writerFlags, final int readerFlags) {
                        super(OpenedClassReader.ASM_API, classVisitor);
                        this.contextRegistry = contextRegistry;
                        this.writerFlags = writerFlags;
                        this.readerFlags = readerFlags;
                    }
                    
                    @Override
                    public void visit(final int classFileVersionNumber, final int modifiers, final String internalName, final String genericSignature, final String superClassInternalName, final String[] interfaceTypeInternalName) {
                        final ClassFileVersion classFileVersion = ClassFileVersion.ofMinorMajor(classFileVersionNumber);
                        this.implementationContext = WithDecorationOnly.this.implementationContextFactory.make(WithDecorationOnly.this.instrumentedType, WithDecorationOnly.this.auxiliaryTypeNamingStrategy, WithDecorationOnly.this.typeInitializer, classFileVersion, WithDecorationOnly.this.classFileVersion, ((this.writerFlags & 0x2) == 0x0 && classFileVersion.isAtLeast(ClassFileVersion.JAVA_V6)) ? (((this.readerFlags & 0x8) == 0x0) ? Implementation.Context.FrameGeneration.GENERATE : Implementation.Context.FrameGeneration.EXPAND) : Implementation.Context.FrameGeneration.DISABLED);
                        this.contextRegistry.setImplementationContext(this.implementationContext);
                        (this.cv = WithDecorationOnly.this.asmVisitorWrapper.wrap(WithDecorationOnly.this.instrumentedType, this.cv, this.implementationContext, WithDecorationOnly.this.typePool, WithDecorationOnly.this.fields, WithDecorationOnly.this.methods, this.writerFlags, this.readerFlags)).visit(classFileVersionNumber, modifiers, internalName, genericSignature, superClassInternalName, interfaceTypeInternalName);
                    }
                    
                    @MaybeNull
                    @Override
                    protected AnnotationVisitor onVisitTypeAnnotation(final int typeReference, final TypePath typePath, final String descriptor, final boolean visible) {
                        return WithDecorationOnly.this.annotationRetention.isEnabled() ? this.cv.visitTypeAnnotation(typeReference, typePath, descriptor, visible) : ForInlining.IGNORE_ANNOTATION;
                    }
                    
                    @MaybeNull
                    @Override
                    protected AnnotationVisitor onVisitAnnotation(final String descriptor, final boolean visible) {
                        return WithDecorationOnly.this.annotationRetention.isEnabled() ? this.cv.visitAnnotation(descriptor, visible) : ForInlining.IGNORE_ANNOTATION;
                    }
                    
                    @Override
                    protected void onAfterAttributes() {
                        WithDecorationOnly.this.typeAttributeAppender.apply(this.cv, WithDecorationOnly.this.instrumentedType, WithDecorationOnly.this.annotationValueFilterFactory.on(WithDecorationOnly.this.instrumentedType));
                    }
                    
                    @Override
                    protected void onVisitEnd() {
                        this.implementationContext.drain(this, this.cv, WithDecorationOnly.this.annotationValueFilterFactory);
                        this.cv.visitEnd();
                    }
                    
                    public void apply(final ClassVisitor classVisitor, final TypeInitializer typeInitializer, final Implementation.Context implementationContext) {
                    }
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForCreation<U> extends Default<U>
        {
            private final MethodPool methodPool;
            
            protected ForCreation(final TypeDescription instrumentedType, final ClassFileVersion classFileVersion, final FieldPool fieldPool, final MethodPool methodPool, final RecordComponentPool recordComponentPool, final List<? extends DynamicType> auxiliaryTypes, final FieldList<FieldDescription.InDefinedShape> fields, final MethodList<?> methods, final MethodList<?> instrumentedMethods, final RecordComponentList<RecordComponentDescription.InDefinedShape> recordComponents, final LoadedTypeInitializer loadedTypeInitializer, final TypeInitializer typeInitializer, final TypeAttributeAppender typeAttributeAppender, final AsmVisitorWrapper asmVisitorWrapper, final AnnotationValueFilter.Factory annotationValueFilterFactory, final AnnotationRetention annotationRetention, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final Implementation.Context.Factory implementationContextFactory, final TypeValidation typeValidation, final AsmClassReader.Factory classReaderFactory, final AsmClassWriter.Factory classWriterFactory, final TypePool typePool) {
                super(instrumentedType, classFileVersion, fieldPool, recordComponentPool, auxiliaryTypes, fields, methods, instrumentedMethods, recordComponents, loadedTypeInitializer, typeInitializer, typeAttributeAppender, asmVisitorWrapper, annotationValueFilterFactory, annotationRetention, auxiliaryTypeNamingStrategy, implementationContextFactory, typeValidation, classReaderFactory, classWriterFactory, typePool);
                this.methodPool = methodPool;
            }
            
            public ContextClassVisitor wrap(final ClassVisitor classVisitor, final int writerFlags, final int readerFlags) {
                final Implementation.Context.ExtractableView implementationContext = this.implementationContextFactory.make(this.instrumentedType, this.auxiliaryTypeNamingStrategy, this.typeInitializer, this.classFileVersion, this.classFileVersion, ((writerFlags & 0x2) == 0x0 && this.classFileVersion.isAtLeast(ClassFileVersion.JAVA_V6)) ? (((readerFlags & 0x8) == 0x0) ? Implementation.Context.FrameGeneration.GENERATE : Implementation.Context.FrameGeneration.EXPAND) : Implementation.Context.FrameGeneration.DISABLED);
                return new ImplementationContextClassVisitor(new CreationClassVisitor(this.asmVisitorWrapper.wrap(this.instrumentedType, ValidatingClassVisitor.of(classVisitor, this.typeValidation), implementationContext, this.typePool, this.fields, this.methods, this.asmVisitorWrapper.mergeWriter(writerFlags), this.asmVisitorWrapper.mergeReader(readerFlags)), implementationContext), implementationContext);
            }
            
            @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Relying on correlated type properties.")
            @Override
            protected UnresolvedType create(final TypeInitializer typeInitializer, final ClassDumpAction.Dispatcher dispatcher) {
                final int writerFlags = this.asmVisitorWrapper.mergeWriter(0);
                final int readerFlags = this.asmVisitorWrapper.mergeReader(0);
                final AsmClassWriter classWriter = this.classWriterFactory.make(writerFlags, this.typePool);
                final Implementation.Context.ExtractableView implementationContext = this.implementationContextFactory.make(this.instrumentedType, this.auxiliaryTypeNamingStrategy, typeInitializer, this.classFileVersion, this.classFileVersion, ((writerFlags & 0x2) == 0x0 && this.classFileVersion.isAtLeast(ClassFileVersion.JAVA_V6)) ? (((readerFlags & 0x8) == 0x0) ? Implementation.Context.FrameGeneration.GENERATE : Implementation.Context.FrameGeneration.EXPAND) : Implementation.Context.FrameGeneration.DISABLED);
                final ClassVisitor classVisitor = this.asmVisitorWrapper.wrap(this.instrumentedType, ValidatingClassVisitor.of(classWriter.getVisitor(), this.typeValidation), implementationContext, this.typePool, this.fields, this.methods, writerFlags, readerFlags);
                classVisitor.visit(this.classFileVersion.getMinorMajorVersion(), this.instrumentedType.getActualModifiers(!this.instrumentedType.isInterface()), this.instrumentedType.getInternalName(), this.instrumentedType.getGenericSignature(), ((this.instrumentedType.getSuperClass() == null) ? TypeDescription.ForLoadedType.of(Object.class) : this.instrumentedType.getSuperClass().asErasure()).getInternalName(), this.instrumentedType.getInterfaces().asErasures().toInternalNames());
                if (!this.instrumentedType.isNestHost()) {
                    classVisitor.visitNestHost(this.instrumentedType.getNestHost().getInternalName());
                }
                final MethodDescription.InDefinedShape enclosingMethod = this.instrumentedType.getEnclosingMethod();
                if (enclosingMethod != null) {
                    classVisitor.visitOuterClass(enclosingMethod.getDeclaringType().getInternalName(), enclosingMethod.getInternalName(), enclosingMethod.getDescriptor());
                }
                else if (this.instrumentedType.isLocalType() || this.instrumentedType.isAnonymousType()) {
                    classVisitor.visitOuterClass(this.instrumentedType.getEnclosingType().getInternalName(), Default.NO_REFERENCE, Default.NO_REFERENCE);
                }
                this.typeAttributeAppender.apply(classVisitor, this.instrumentedType, this.annotationValueFilterFactory.on(this.instrumentedType));
                if (this.instrumentedType.isNestHost()) {
                    for (final TypeDescription typeDescription : ((FilterableList<Object, TypeList>)this.instrumentedType.getNestMembers()).filter(ElementMatchers.not(ElementMatchers.is(this.instrumentedType)))) {
                        classVisitor.visitNestMember(typeDescription.getInternalName());
                    }
                }
                for (final TypeDescription typeDescription : this.instrumentedType.getPermittedSubtypes()) {
                    classVisitor.visitPermittedSubclass(typeDescription.getInternalName());
                }
                final TypeDescription declaringType = this.instrumentedType.getDeclaringType();
                if (declaringType != null) {
                    classVisitor.visitInnerClass(this.instrumentedType.getInternalName(), declaringType.getInternalName(), this.instrumentedType.getSimpleName(), this.instrumentedType.getModifiers());
                }
                else if (this.instrumentedType.isLocalType()) {
                    classVisitor.visitInnerClass(this.instrumentedType.getInternalName(), Default.NO_REFERENCE, this.instrumentedType.getSimpleName(), this.instrumentedType.getModifiers());
                }
                else if (this.instrumentedType.isAnonymousType()) {
                    classVisitor.visitInnerClass(this.instrumentedType.getInternalName(), Default.NO_REFERENCE, Default.NO_REFERENCE, this.instrumentedType.getModifiers());
                }
                for (final TypeDescription typeDescription2 : this.instrumentedType.getDeclaredTypes()) {
                    classVisitor.visitInnerClass(typeDescription2.getInternalName(), typeDescription2.isMemberType() ? this.instrumentedType.getInternalName() : Default.NO_REFERENCE, typeDescription2.isAnonymousType() ? Default.NO_REFERENCE : typeDescription2.getSimpleName(), typeDescription2.getModifiers());
                }
                for (final RecordComponentDescription recordComponentDescription : this.recordComponents) {
                    this.recordComponentPool.target(recordComponentDescription).apply(classVisitor, this.annotationValueFilterFactory);
                }
                for (final FieldDescription fieldDescription : this.fields) {
                    this.fieldPool.target(fieldDescription).apply(classVisitor, this.annotationValueFilterFactory);
                }
                for (final MethodDescription methodDescription : this.instrumentedMethods) {
                    this.methodPool.target(methodDescription).apply(classVisitor, implementationContext, this.annotationValueFilterFactory);
                }
                implementationContext.drain(new TypeInitializer.Drain.Default(this.instrumentedType, this.methodPool, this.annotationValueFilterFactory), classVisitor, this.annotationValueFilterFactory);
                classVisitor.visitEnd();
                return new UnresolvedType(classWriter.getBinaryRepresentation(), implementationContext.getAuxiliaryTypes());
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.methodPool.equals(((ForCreation)o).methodPool)));
            }
            
            @Override
            public int hashCode() {
                return super.hashCode() * 31 + this.methodPool.hashCode();
            }
            
            protected class CreationClassVisitor extends MetadataAwareClassVisitor
            {
                private final Implementation.Context.ExtractableView implementationContext;
                private final Set<String> declaredTypes;
                private final Set<SignatureKey> visitedFields;
                private final Set<SignatureKey> visitedMethods;
                
                protected CreationClassVisitor(final ClassVisitor classVisitor, final Implementation.Context.ExtractableView implementationContext) {
                    super(OpenedClassReader.ASM_API, classVisitor);
                    this.declaredTypes = new HashSet<String>();
                    this.visitedFields = new HashSet<SignatureKey>();
                    this.visitedMethods = new HashSet<SignatureKey>();
                    this.implementationContext = implementationContext;
                }
                
                @Override
                protected void onAfterAttributes() {
                    ForCreation.this.typeAttributeAppender.apply(this.cv, ForCreation.this.instrumentedType, ForCreation.this.annotationValueFilterFactory.on(ForCreation.this.instrumentedType));
                }
                
                @Override
                protected void onVisitInnerClass(final String internalName, @MaybeNull final String outerName, @MaybeNull final String innerName, final int modifiers) {
                    this.declaredTypes.add(internalName);
                    super.onVisitInnerClass(internalName, outerName, innerName, modifiers);
                }
                
                @Override
                protected FieldVisitor onVisitField(final int modifiers, final String name, final String descriptor, @MaybeNull final String signature, @MaybeNull final Object value) {
                    this.visitedFields.add(new SignatureKey(name, descriptor));
                    return super.onVisitField(modifiers, name, descriptor, signature, value);
                }
                
                @Override
                protected MethodVisitor onVisitMethod(final int modifiers, final String internalName, final String descriptor, @MaybeNull final String signature, @MaybeNull final String[] exception) {
                    this.visitedMethods.add(new SignatureKey(internalName, descriptor));
                    return super.onVisitMethod(modifiers, internalName, descriptor, signature, exception);
                }
                
                @Override
                protected void onVisitEnd() {
                    for (final TypeDescription typeDescription : ForCreation.this.instrumentedType.getDeclaredTypes()) {
                        if (!this.declaredTypes.contains(typeDescription.getInternalName())) {
                            this.cv.visitInnerClass(typeDescription.getInternalName(), typeDescription.isMemberType() ? ForCreation.this.instrumentedType.getInternalName() : Default.NO_REFERENCE, typeDescription.isAnonymousType() ? Default.NO_REFERENCE : typeDescription.getSimpleName(), typeDescription.getModifiers());
                        }
                    }
                    for (final FieldDescription fieldDescription : ForCreation.this.fields) {
                        if (!this.visitedFields.contains(new SignatureKey(fieldDescription.getName(), fieldDescription.getDescriptor()))) {
                            ForCreation.this.fieldPool.target(fieldDescription).apply(this.cv, ForCreation.this.annotationValueFilterFactory);
                        }
                    }
                    for (final MethodDescription methodDescription : ForCreation.this.instrumentedMethods) {
                        if (!this.visitedMethods.contains(new SignatureKey(methodDescription.getInternalName(), methodDescription.getDescriptor()))) {
                            ForCreation.this.methodPool.target(methodDescription).apply(this.cv, this.implementationContext, ForCreation.this.annotationValueFilterFactory);
                        }
                    }
                    this.implementationContext.drain(new TypeInitializer.Drain.Default(ForCreation.this.instrumentedType, ForCreation.this.methodPool, ForCreation.this.annotationValueFilterFactory), this.cv, ForCreation.this.annotationValueFilterFactory);
                    super.onVisitEnd();
                }
            }
            
            protected class ImplementationContextClassVisitor extends ContextClassVisitor
            {
                private final Implementation.Context.ExtractableView implementationContext;
                
                protected ImplementationContextClassVisitor(final ClassVisitor classVisitor, final Implementation.Context.ExtractableView implementationContext) {
                    super(classVisitor);
                    this.implementationContext = implementationContext;
                }
                
                @Override
                public List<DynamicType> getAuxiliaryTypes() {
                    return CompoundList.of(ForCreation.this.auxiliaryTypes, (List<? extends DynamicType>)this.implementationContext.getAuxiliaryTypes());
                }
                
                @Override
                public LoadedTypeInitializer getLoadedTypeInitializer() {
                    return ForCreation.this.loadedTypeInitializer;
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class ClassDumpAction implements PrivilegedExceptionAction<Void>
        {
            @AlwaysNull
            private static final Void NOTHING;
            private final String target;
            private final TypeDescription instrumentedType;
            private final boolean original;
            private final long suffix;
            private final byte[] binaryRepresentation;
            
            protected ClassDumpAction(final String target, final TypeDescription instrumentedType, final boolean original, final long suffix, final byte[] binaryRepresentation) {
                this.target = target;
                this.instrumentedType = instrumentedType;
                this.original = original;
                this.suffix = suffix;
                this.binaryRepresentation = binaryRepresentation;
            }
            
            public Void run() throws Exception {
                final OutputStream outputStream = new FileOutputStream(new File(this.target, this.instrumentedType.getName() + (this.original ? "-original." : ".") + this.suffix + ".class"));
                try {
                    outputStream.write(this.binaryRepresentation);
                    return ClassDumpAction.NOTHING;
                }
                finally {
                    outputStream.close();
                }
            }
            
            static {
                NOTHING = null;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.original == ((ClassDumpAction)o).original && this.suffix == ((ClassDumpAction)o).suffix && this.target.equals(((ClassDumpAction)o).target) && this.instrumentedType.equals(((ClassDumpAction)o).instrumentedType) && Arrays.equals(this.binaryRepresentation, ((ClassDumpAction)o).binaryRepresentation));
            }
            
            @Override
            public int hashCode() {
                final int n = (((this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.instrumentedType.hashCode()) * 31 + (this.original ? 1 : 0)) * 31;
                final long suffix = this.suffix;
                return (n + (int)(suffix ^ suffix >>> 32)) * 31 + Arrays.hashCode(this.binaryRepresentation);
            }
            
            protected interface Dispatcher
            {
                void dump(final TypeDescription p0, final boolean p1, final byte[] p2);
                
                public enum Disabled implements Dispatcher
                {
                    INSTANCE;
                    
                    public void dump(final TypeDescription instrumentedType, final boolean original, final byte[] binaryRepresentation) {
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class Enabled implements Dispatcher
                {
                    private final String folder;
                    private final long timestamp;
                    
                    protected Enabled(final String folder, final long timestamp) {
                        this.folder = folder;
                        this.timestamp = timestamp;
                    }
                    
                    public void dump(final TypeDescription instrumentedType, final boolean original, final byte[] binaryRepresentation) {
                        try {
                            doPrivileged((PrivilegedExceptionAction<Object>)new ClassDumpAction(this.folder, instrumentedType, original, this.timestamp, binaryRepresentation));
                        }
                        catch (final Exception exception) {
                            exception.printStackTrace();
                        }
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.timestamp == ((Enabled)o).timestamp && this.folder.equals(((Enabled)o).folder));
                    }
                    
                    @Override
                    public int hashCode() {
                        final int n = (this.getClass().hashCode() * 31 + this.folder.hashCode()) * 31;
                        final long timestamp = this.timestamp;
                        return n + (int)(timestamp ^ timestamp >>> 32);
                    }
                }
            }
        }
    }
    
    public interface MethodPool
    {
        Record target(final MethodDescription p0);
        
        public interface Record
        {
            Sort getSort();
            
            MethodDescription getMethod();
            
            Visibility getVisibility();
            
            Record prepend(final ByteCodeAppender p0);
            
            void apply(final ClassVisitor p0, final Implementation.Context p1, final AnnotationValueFilter.Factory p2);
            
            void applyHead(final MethodVisitor p0);
            
            void applyBody(final MethodVisitor p0, final Implementation.Context p1, final AnnotationValueFilter.Factory p2);
            
            void applyAttributes(final MethodVisitor p0, final AnnotationValueFilter.Factory p1);
            
            ByteCodeAppender.Size applyCode(final MethodVisitor p0, final Implementation.Context p1);
            
            public enum Sort
            {
                SKIPPED(false, false), 
                DEFINED(true, false), 
                IMPLEMENTED(true, true);
                
                private final boolean define;
                private final boolean implement;
                
                private Sort(final boolean define, final boolean implement) {
                    this.define = define;
                    this.implement = implement;
                }
                
                public boolean isDefined() {
                    return this.define;
                }
                
                public boolean isImplemented() {
                    return this.implement;
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForNonImplementedMethod implements Record
            {
                private final MethodDescription methodDescription;
                
                public ForNonImplementedMethod(final MethodDescription methodDescription) {
                    this.methodDescription = methodDescription;
                }
                
                public void apply(final ClassVisitor classVisitor, final Implementation.Context implementationContext, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                }
                
                public void applyBody(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                    throw new IllegalStateException("Cannot apply body for non-implemented method on " + this.methodDescription);
                }
                
                public void applyAttributes(final MethodVisitor methodVisitor, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                }
                
                public ByteCodeAppender.Size applyCode(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
                    throw new IllegalStateException("Cannot apply code for non-implemented method on " + this.methodDescription);
                }
                
                public void applyHead(final MethodVisitor methodVisitor) {
                    throw new IllegalStateException("Cannot apply head for non-implemented method on " + this.methodDescription);
                }
                
                public MethodDescription getMethod() {
                    return this.methodDescription;
                }
                
                public Visibility getVisibility() {
                    return this.methodDescription.getVisibility();
                }
                
                public Sort getSort() {
                    return Sort.SKIPPED;
                }
                
                public Record prepend(final ByteCodeAppender byteCodeAppender) {
                    return new ForDefinedMethod.WithBody(this.methodDescription, new ByteCodeAppender.Compound(new ByteCodeAppender[] { byteCodeAppender, new ByteCodeAppender.Simple(new StackManipulation[] { DefaultValue.of(this.methodDescription.getReturnType()), MethodReturn.of(this.methodDescription.getReturnType()) }) }));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.methodDescription.equals(((ForNonImplementedMethod)o).methodDescription));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.methodDescription.hashCode();
                }
            }
            
            public abstract static class ForDefinedMethod implements Record
            {
                public void apply(final ClassVisitor classVisitor, final Implementation.Context implementationContext, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                    final MethodVisitor methodVisitor = classVisitor.visitMethod(this.getMethod().getActualModifiers(this.getSort().isImplemented(), this.getVisibility()), this.getMethod().getInternalName(), this.getMethod().getDescriptor(), this.getMethod().getGenericSignature(), this.getMethod().getExceptionTypes().asErasures().toInternalNames());
                    if (methodVisitor != null) {
                        final ParameterList<?> parameterList = this.getMethod().getParameters();
                        if (parameterList.hasExplicitMetaData()) {
                            for (final ParameterDescription parameterDescription : parameterList) {
                                methodVisitor.visitParameter(parameterDescription.getName(), parameterDescription.getModifiers());
                            }
                        }
                        this.applyHead(methodVisitor);
                        this.applyBody(methodVisitor, implementationContext, annotationValueFilterFactory);
                        methodVisitor.visitEnd();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class WithBody extends ForDefinedMethod
                {
                    private final MethodDescription methodDescription;
                    private final ByteCodeAppender byteCodeAppender;
                    private final MethodAttributeAppender methodAttributeAppender;
                    private final Visibility visibility;
                    
                    public WithBody(final MethodDescription methodDescription, final ByteCodeAppender byteCodeAppender) {
                        this(methodDescription, byteCodeAppender, MethodAttributeAppender.NoOp.INSTANCE, methodDescription.getVisibility());
                    }
                    
                    public WithBody(final MethodDescription methodDescription, final ByteCodeAppender byteCodeAppender, final MethodAttributeAppender methodAttributeAppender, final Visibility visibility) {
                        this.methodDescription = methodDescription;
                        this.byteCodeAppender = byteCodeAppender;
                        this.methodAttributeAppender = methodAttributeAppender;
                        this.visibility = visibility;
                    }
                    
                    public MethodDescription getMethod() {
                        return this.methodDescription;
                    }
                    
                    public Sort getSort() {
                        return Sort.IMPLEMENTED;
                    }
                    
                    public Visibility getVisibility() {
                        return this.visibility;
                    }
                    
                    public void applyHead(final MethodVisitor methodVisitor) {
                    }
                    
                    public void applyBody(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                        this.applyAttributes(methodVisitor, annotationValueFilterFactory);
                        methodVisitor.visitCode();
                        final ByteCodeAppender.Size size = this.applyCode(methodVisitor, implementationContext);
                        methodVisitor.visitMaxs(size.getOperandStackSize(), size.getLocalVariableSize());
                    }
                    
                    public void applyAttributes(final MethodVisitor methodVisitor, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                        this.methodAttributeAppender.apply(methodVisitor, this.methodDescription, annotationValueFilterFactory.on(this.methodDescription));
                    }
                    
                    public ByteCodeAppender.Size applyCode(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
                        return this.byteCodeAppender.apply(methodVisitor, implementationContext, this.methodDescription);
                    }
                    
                    public Record prepend(final ByteCodeAppender byteCodeAppender) {
                        return new WithBody(this.methodDescription, new ByteCodeAppender.Compound(new ByteCodeAppender[] { byteCodeAppender, this.byteCodeAppender }), this.methodAttributeAppender, this.visibility);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.visibility.equals(((WithBody)o).visibility) && this.methodDescription.equals(((WithBody)o).methodDescription) && this.byteCodeAppender.equals(((WithBody)o).byteCodeAppender) && this.methodAttributeAppender.equals(((WithBody)o).methodAttributeAppender));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (((this.getClass().hashCode() * 31 + this.methodDescription.hashCode()) * 31 + this.byteCodeAppender.hashCode()) * 31 + this.methodAttributeAppender.hashCode()) * 31 + this.visibility.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class WithoutBody extends ForDefinedMethod
                {
                    private final MethodDescription methodDescription;
                    private final MethodAttributeAppender methodAttributeAppender;
                    private final Visibility visibility;
                    
                    public WithoutBody(final MethodDescription methodDescription, final MethodAttributeAppender methodAttributeAppender, final Visibility visibility) {
                        this.methodDescription = methodDescription;
                        this.methodAttributeAppender = methodAttributeAppender;
                        this.visibility = visibility;
                    }
                    
                    public MethodDescription getMethod() {
                        return this.methodDescription;
                    }
                    
                    public Sort getSort() {
                        return Sort.DEFINED;
                    }
                    
                    public Visibility getVisibility() {
                        return this.visibility;
                    }
                    
                    public void applyHead(final MethodVisitor methodVisitor) {
                    }
                    
                    public void applyBody(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                        this.applyAttributes(methodVisitor, annotationValueFilterFactory);
                    }
                    
                    public void applyAttributes(final MethodVisitor methodVisitor, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                        this.methodAttributeAppender.apply(methodVisitor, this.methodDescription, annotationValueFilterFactory.on(this.methodDescription));
                    }
                    
                    public ByteCodeAppender.Size applyCode(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
                        throw new IllegalStateException("Cannot apply code for abstract method on " + this.methodDescription);
                    }
                    
                    public Record prepend(final ByteCodeAppender byteCodeAppender) {
                        throw new IllegalStateException("Cannot prepend code for abstract method on " + this.methodDescription);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.visibility.equals(((WithoutBody)o).visibility) && this.methodDescription.equals(((WithoutBody)o).methodDescription) && this.methodAttributeAppender.equals(((WithoutBody)o).methodAttributeAppender));
                    }
                    
                    @Override
                    public int hashCode() {
                        return ((this.getClass().hashCode() * 31 + this.methodDescription.hashCode()) * 31 + this.methodAttributeAppender.hashCode()) * 31 + this.visibility.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class WithAnnotationDefaultValue extends ForDefinedMethod
                {
                    private final MethodDescription methodDescription;
                    private final AnnotationValue<?, ?> annotationValue;
                    private final MethodAttributeAppender methodAttributeAppender;
                    
                    public WithAnnotationDefaultValue(final MethodDescription methodDescription, final AnnotationValue<?, ?> annotationValue, final MethodAttributeAppender methodAttributeAppender) {
                        this.methodDescription = methodDescription;
                        this.annotationValue = annotationValue;
                        this.methodAttributeAppender = methodAttributeAppender;
                    }
                    
                    public MethodDescription getMethod() {
                        return this.methodDescription;
                    }
                    
                    public Sort getSort() {
                        return Sort.DEFINED;
                    }
                    
                    public Visibility getVisibility() {
                        return this.methodDescription.getVisibility();
                    }
                    
                    public void applyHead(final MethodVisitor methodVisitor) {
                        if (!this.methodDescription.isDefaultValue(this.annotationValue)) {
                            throw new IllegalStateException("Cannot set " + this.annotationValue + " as default for " + this.methodDescription);
                        }
                        final AnnotationVisitor annotationVisitor = methodVisitor.visitAnnotationDefault();
                        AnnotationAppender.Default.apply(annotationVisitor, this.methodDescription.getReturnType().asErasure(), AnnotationAppender.NO_NAME, this.annotationValue.resolve());
                        annotationVisitor.visitEnd();
                    }
                    
                    public void applyBody(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                        this.methodAttributeAppender.apply(methodVisitor, this.methodDescription, annotationValueFilterFactory.on(this.methodDescription));
                    }
                    
                    public void applyAttributes(final MethodVisitor methodVisitor, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                        throw new IllegalStateException("Cannot apply attributes for default value on " + this.methodDescription);
                    }
                    
                    public ByteCodeAppender.Size applyCode(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
                        throw new IllegalStateException("Cannot apply code for default value on " + this.methodDescription);
                    }
                    
                    public Record prepend(final ByteCodeAppender byteCodeAppender) {
                        throw new IllegalStateException("Cannot prepend code for default value on " + this.methodDescription);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.methodDescription.equals(((WithAnnotationDefaultValue)o).methodDescription) && this.annotationValue.equals(((WithAnnotationDefaultValue)o).annotationValue) && this.methodAttributeAppender.equals(((WithAnnotationDefaultValue)o).methodAttributeAppender));
                    }
                    
                    @Override
                    public int hashCode() {
                        return ((this.getClass().hashCode() * 31 + this.methodDescription.hashCode()) * 31 + this.annotationValue.hashCode()) * 31 + this.methodAttributeAppender.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class OfVisibilityBridge extends ForDefinedMethod implements ByteCodeAppender
                {
                    private final MethodDescription visibilityBridge;
                    private final MethodDescription bridgeTarget;
                    private final TypeDescription bridgeType;
                    private final MethodAttributeAppender attributeAppender;
                    
                    protected OfVisibilityBridge(final MethodDescription visibilityBridge, final MethodDescription bridgeTarget, final TypeDescription bridgeType, final MethodAttributeAppender attributeAppender) {
                        this.visibilityBridge = visibilityBridge;
                        this.bridgeTarget = bridgeTarget;
                        this.bridgeType = bridgeType;
                        this.attributeAppender = attributeAppender;
                    }
                    
                    public static Record of(final TypeDescription instrumentedType, final MethodDescription bridgeTarget, final MethodAttributeAppender attributeAppender) {
                        TypeDefinition bridgeType = null;
                        if (bridgeTarget.isDefaultMethod()) {
                            final TypeDescription declaringType = bridgeTarget.getDeclaringType().asErasure();
                            for (final TypeDescription interfaceType : ((FilterableList<Object, TypeList>)instrumentedType.getInterfaces().asErasures()).filter(ElementMatchers.isSubTypeOf(declaringType))) {
                                if (bridgeType == null || declaringType.isAssignableTo(bridgeType.asErasure())) {
                                    bridgeType = interfaceType;
                                }
                            }
                        }
                        if (bridgeType == null) {
                            bridgeType = instrumentedType.getSuperClass();
                            if (bridgeType == null) {
                                bridgeType = TypeDescription.ForLoadedType.of(Object.class);
                            }
                        }
                        return new OfVisibilityBridge(new VisibilityBridge(instrumentedType, bridgeTarget), bridgeTarget, bridgeType.asErasure(), attributeAppender);
                    }
                    
                    public MethodDescription getMethod() {
                        return this.visibilityBridge;
                    }
                    
                    public Sort getSort() {
                        return Sort.IMPLEMENTED;
                    }
                    
                    public Visibility getVisibility() {
                        return this.bridgeTarget.getVisibility();
                    }
                    
                    public Record prepend(final ByteCodeAppender byteCodeAppender) {
                        return new WithBody(this.visibilityBridge, new Compound(new ByteCodeAppender[] { this, byteCodeAppender }), this.attributeAppender, this.bridgeTarget.getVisibility());
                    }
                    
                    public void applyHead(final MethodVisitor methodVisitor) {
                    }
                    
                    public void applyBody(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                        this.applyAttributes(methodVisitor, annotationValueFilterFactory);
                        methodVisitor.visitCode();
                        final Size size = this.applyCode(methodVisitor, implementationContext);
                        methodVisitor.visitMaxs(size.getOperandStackSize(), size.getLocalVariableSize());
                    }
                    
                    public void applyAttributes(final MethodVisitor methodVisitor, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                        this.attributeAppender.apply(methodVisitor, this.visibilityBridge, annotationValueFilterFactory.on(this.visibilityBridge));
                    }
                    
                    public Size applyCode(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
                        return this.apply(methodVisitor, implementationContext, this.visibilityBridge);
                    }
                    
                    public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
                        return new Simple(new StackManipulation[] { MethodVariableAccess.allArgumentsOf(instrumentedMethod).prependThisReference(), MethodInvocation.invoke(this.bridgeTarget).special(this.bridgeType), MethodReturn.of(instrumentedMethod.getReturnType()) }).apply(methodVisitor, implementationContext, instrumentedMethod);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.visibilityBridge.equals(((OfVisibilityBridge)o).visibilityBridge) && this.bridgeTarget.equals(((OfVisibilityBridge)o).bridgeTarget) && this.bridgeType.equals(((OfVisibilityBridge)o).bridgeType) && this.attributeAppender.equals(((OfVisibilityBridge)o).attributeAppender));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (((this.getClass().hashCode() * 31 + this.visibilityBridge.hashCode()) * 31 + this.bridgeTarget.hashCode()) * 31 + this.bridgeType.hashCode()) * 31 + this.attributeAppender.hashCode();
                    }
                    
                    protected static class VisibilityBridge extends MethodDescription.InDefinedShape.AbstractBase
                    {
                        private final TypeDescription instrumentedType;
                        private final MethodDescription bridgeTarget;
                        
                        protected VisibilityBridge(final TypeDescription instrumentedType, final MethodDescription bridgeTarget) {
                            this.instrumentedType = instrumentedType;
                            this.bridgeTarget = bridgeTarget;
                        }
                        
                        @Nonnull
                        public TypeDescription getDeclaringType() {
                            return this.instrumentedType;
                        }
                        
                        public ParameterList<ParameterDescription.InDefinedShape> getParameters() {
                            return new ParameterList.Explicit.ForTypes(this, this.bridgeTarget.getParameters().asTypeList().asRawTypes());
                        }
                        
                        public TypeDescription.Generic getReturnType() {
                            return this.bridgeTarget.getReturnType().asRawType();
                        }
                        
                        public TypeList.Generic getExceptionTypes() {
                            return this.bridgeTarget.getExceptionTypes().asRawTypes();
                        }
                        
                        @MaybeNull
                        public AnnotationValue<?, ?> getDefaultValue() {
                            return AnnotationValue.UNDEFINED;
                        }
                        
                        public TypeList.Generic getTypeVariables() {
                            return new TypeList.Generic.Empty();
                        }
                        
                        public AnnotationList getDeclaredAnnotations() {
                            return this.bridgeTarget.getDeclaredAnnotations();
                        }
                        
                        public int getModifiers() {
                            return (this.bridgeTarget.getModifiers() | 0x1000 | 0x40) & 0xFFFFFEFF;
                        }
                        
                        public String getInternalName() {
                            return this.bridgeTarget.getName();
                        }
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class AccessBridgeWrapper implements Record
            {
                private final Record delegate;
                private final TypeDescription instrumentedType;
                private final MethodDescription bridgeTarget;
                private final Set<MethodDescription.TypeToken> bridgeTypes;
                private final MethodAttributeAppender attributeAppender;
                
                protected AccessBridgeWrapper(final Record delegate, final TypeDescription instrumentedType, final MethodDescription bridgeTarget, final Set<MethodDescription.TypeToken> bridgeTypes, final MethodAttributeAppender attributeAppender) {
                    this.delegate = delegate;
                    this.instrumentedType = instrumentedType;
                    this.bridgeTarget = bridgeTarget;
                    this.bridgeTypes = bridgeTypes;
                    this.attributeAppender = attributeAppender;
                }
                
                public static Record of(final Record delegate, final TypeDescription instrumentedType, final MethodDescription bridgeTarget, final Set<MethodDescription.TypeToken> bridgeTypes, final MethodAttributeAppender attributeAppender) {
                    final Set<MethodDescription.TypeToken> compatibleBridgeTypes = new HashSet<MethodDescription.TypeToken>();
                    for (final MethodDescription.TypeToken bridgeType : bridgeTypes) {
                        if (bridgeTarget.isBridgeCompatible(bridgeType)) {
                            compatibleBridgeTypes.add(bridgeType);
                        }
                    }
                    return (compatibleBridgeTypes.isEmpty() || (instrumentedType.isInterface() && !delegate.getSort().isImplemented())) ? delegate : new AccessBridgeWrapper(delegate, instrumentedType, bridgeTarget, compatibleBridgeTypes, attributeAppender);
                }
                
                public Sort getSort() {
                    return this.delegate.getSort();
                }
                
                public MethodDescription getMethod() {
                    return this.bridgeTarget;
                }
                
                public Visibility getVisibility() {
                    return this.delegate.getVisibility();
                }
                
                public Record prepend(final ByteCodeAppender byteCodeAppender) {
                    return new AccessBridgeWrapper(this.delegate.prepend(byteCodeAppender), this.instrumentedType, this.bridgeTarget, this.bridgeTypes, this.attributeAppender);
                }
                
                public void apply(final ClassVisitor classVisitor, final Implementation.Context implementationContext, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                    this.delegate.apply(classVisitor, implementationContext, annotationValueFilterFactory);
                    for (final MethodDescription.TypeToken bridgeType : this.bridgeTypes) {
                        final MethodDescription.InDefinedShape bridgeMethod = new AccessorBridge(this.bridgeTarget, bridgeType, this.instrumentedType);
                        final MethodDescription.InDefinedShape bridgeTarget = new BridgeTarget(this.bridgeTarget, this.instrumentedType);
                        final MethodVisitor methodVisitor = classVisitor.visitMethod(bridgeMethod.getActualModifiers(true, this.getVisibility()), bridgeMethod.getInternalName(), bridgeMethod.getDescriptor(), MethodDescription.NON_GENERIC_SIGNATURE, bridgeMethod.getExceptionTypes().asErasures().toInternalNames());
                        if (methodVisitor != null) {
                            this.attributeAppender.apply(methodVisitor, bridgeMethod, annotationValueFilterFactory.on(this.instrumentedType));
                            methodVisitor.visitCode();
                            final ByteCodeAppender.Size size = new ByteCodeAppender.Simple(new StackManipulation[] { MethodVariableAccess.allArgumentsOf(bridgeMethod).asBridgeOf(bridgeTarget).prependThisReference(), MethodInvocation.invoke(bridgeTarget).virtual(this.instrumentedType), bridgeTarget.getReturnType().asErasure().isAssignableTo(bridgeMethod.getReturnType().asErasure()) ? StackManipulation.Trivial.INSTANCE : TypeCasting.to(bridgeMethod.getReturnType().asErasure()), MethodReturn.of(bridgeMethod.getReturnType()) }).apply(methodVisitor, implementationContext, bridgeMethod);
                            methodVisitor.visitMaxs(size.getOperandStackSize(), size.getLocalVariableSize());
                            methodVisitor.visitEnd();
                        }
                    }
                }
                
                public void applyHead(final MethodVisitor methodVisitor) {
                    this.delegate.applyHead(methodVisitor);
                }
                
                public void applyBody(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                    this.delegate.applyBody(methodVisitor, implementationContext, annotationValueFilterFactory);
                }
                
                public void applyAttributes(final MethodVisitor methodVisitor, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                    this.delegate.applyAttributes(methodVisitor, annotationValueFilterFactory);
                }
                
                public ByteCodeAppender.Size applyCode(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
                    return this.delegate.applyCode(methodVisitor, implementationContext);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.delegate.equals(((AccessBridgeWrapper)o).delegate) && this.instrumentedType.equals(((AccessBridgeWrapper)o).instrumentedType) && this.bridgeTarget.equals(((AccessBridgeWrapper)o).bridgeTarget) && this.bridgeTypes.equals(((AccessBridgeWrapper)o).bridgeTypes) && this.attributeAppender.equals(((AccessBridgeWrapper)o).attributeAppender));
                }
                
                @Override
                public int hashCode() {
                    return ((((this.getClass().hashCode() * 31 + this.delegate.hashCode()) * 31 + this.instrumentedType.hashCode()) * 31 + this.bridgeTarget.hashCode()) * 31 + this.bridgeTypes.hashCode()) * 31 + this.attributeAppender.hashCode();
                }
                
                protected static class AccessorBridge extends MethodDescription.InDefinedShape.AbstractBase
                {
                    private final MethodDescription bridgeTarget;
                    private final MethodDescription.TypeToken bridgeType;
                    private final TypeDescription instrumentedType;
                    
                    protected AccessorBridge(final MethodDescription bridgeTarget, final MethodDescription.TypeToken bridgeType, final TypeDescription instrumentedType) {
                        this.bridgeTarget = bridgeTarget;
                        this.bridgeType = bridgeType;
                        this.instrumentedType = instrumentedType;
                    }
                    
                    @Nonnull
                    public TypeDescription getDeclaringType() {
                        return this.instrumentedType;
                    }
                    
                    public ParameterList<ParameterDescription.InDefinedShape> getParameters() {
                        return new ParameterList.Explicit.ForTypes(this, this.bridgeType.getParameterTypes());
                    }
                    
                    public TypeDescription.Generic getReturnType() {
                        return this.bridgeType.getReturnType().asGenericType();
                    }
                    
                    public TypeList.Generic getExceptionTypes() {
                        return this.bridgeTarget.getExceptionTypes().accept(TypeDescription.Generic.Visitor.TypeErasing.INSTANCE);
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
                    
                    public int getModifiers() {
                        return (this.bridgeTarget.getModifiers() | 0x40 | 0x1000) & 0xFFFFFAFF;
                    }
                    
                    public String getInternalName() {
                        return this.bridgeTarget.getInternalName();
                    }
                }
                
                protected static class BridgeTarget extends MethodDescription.InDefinedShape.AbstractBase
                {
                    private final MethodDescription bridgeTarget;
                    private final TypeDescription instrumentedType;
                    
                    protected BridgeTarget(final MethodDescription bridgeTarget, final TypeDescription instrumentedType) {
                        this.bridgeTarget = bridgeTarget;
                        this.instrumentedType = instrumentedType;
                    }
                    
                    @Nonnull
                    public TypeDescription getDeclaringType() {
                        return this.instrumentedType;
                    }
                    
                    public ParameterList<ParameterDescription.InDefinedShape> getParameters() {
                        return new ParameterList.ForTokens(this, (List<? extends ParameterDescription.Token>)this.bridgeTarget.getParameters().asTokenList(ElementMatchers.is(this.instrumentedType)));
                    }
                    
                    public TypeDescription.Generic getReturnType() {
                        return this.bridgeTarget.getReturnType();
                    }
                    
                    public TypeList.Generic getExceptionTypes() {
                        return this.bridgeTarget.getExceptionTypes();
                    }
                    
                    @MaybeNull
                    public AnnotationValue<?, ?> getDefaultValue() {
                        return this.bridgeTarget.getDefaultValue();
                    }
                    
                    public TypeList.Generic getTypeVariables() {
                        return this.bridgeTarget.getTypeVariables();
                    }
                    
                    public AnnotationList getDeclaredAnnotations() {
                        return this.bridgeTarget.getDeclaredAnnotations();
                    }
                    
                    public int getModifiers() {
                        return this.bridgeTarget.getModifiers();
                    }
                    
                    public String getInternalName() {
                        return this.bridgeTarget.getInternalName();
                    }
                }
            }
        }
    }
    
    public interface FieldPool
    {
        Record target(final FieldDescription p0);
        
        public enum Disabled implements FieldPool
        {
            INSTANCE;
            
            public Record target(final FieldDescription fieldDescription) {
                throw new IllegalStateException("Cannot look up field from disabled pool");
            }
        }
        
        public interface Record
        {
            boolean isImplicit();
            
            FieldDescription getField();
            
            FieldAttributeAppender getFieldAppender();
            
            @MaybeNull
            Object resolveDefault(@MaybeNull final Object p0);
            
            void apply(final ClassVisitor p0, final AnnotationValueFilter.Factory p1);
            
            void apply(final FieldVisitor p0, final AnnotationValueFilter.Factory p1);
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForImplicitField implements Record
            {
                private final FieldDescription fieldDescription;
                
                public ForImplicitField(final FieldDescription fieldDescription) {
                    this.fieldDescription = fieldDescription;
                }
                
                public boolean isImplicit() {
                    return true;
                }
                
                public FieldDescription getField() {
                    return this.fieldDescription;
                }
                
                public FieldAttributeAppender getFieldAppender() {
                    throw new IllegalStateException("An implicit field record does not expose a field appender: " + this);
                }
                
                public Object resolveDefault(@MaybeNull final Object defaultValue) {
                    throw new IllegalStateException("An implicit field record does not expose a default value: " + this);
                }
                
                public void apply(final ClassVisitor classVisitor, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                    final FieldVisitor fieldVisitor = classVisitor.visitField(this.fieldDescription.getActualModifiers(), this.fieldDescription.getInternalName(), this.fieldDescription.getDescriptor(), this.fieldDescription.getGenericSignature(), FieldDescription.NO_DEFAULT_VALUE);
                    if (fieldVisitor != null) {
                        FieldAttributeAppender.ForInstrumentedField.INSTANCE.apply(fieldVisitor, this.fieldDescription, annotationValueFilterFactory.on(this.fieldDescription));
                        fieldVisitor.visitEnd();
                    }
                }
                
                public void apply(final FieldVisitor fieldVisitor, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                    throw new IllegalStateException("An implicit field record is not intended for partial application: " + this);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.fieldDescription.equals(((ForImplicitField)o).fieldDescription));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.fieldDescription.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForExplicitField implements Record
            {
                private final FieldAttributeAppender attributeAppender;
                @MaybeNull
                @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                private final Object defaultValue;
                private final FieldDescription fieldDescription;
                
                public ForExplicitField(final FieldAttributeAppender attributeAppender, @MaybeNull final Object defaultValue, final FieldDescription fieldDescription) {
                    this.attributeAppender = attributeAppender;
                    this.defaultValue = defaultValue;
                    this.fieldDescription = fieldDescription;
                }
                
                public boolean isImplicit() {
                    return false;
                }
                
                public FieldDescription getField() {
                    return this.fieldDescription;
                }
                
                public FieldAttributeAppender getFieldAppender() {
                    return this.attributeAppender;
                }
                
                @MaybeNull
                public Object resolveDefault(@MaybeNull final Object defaultValue) {
                    return (this.defaultValue == null) ? defaultValue : this.defaultValue;
                }
                
                public void apply(final ClassVisitor classVisitor, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                    final FieldVisitor fieldVisitor = classVisitor.visitField(this.fieldDescription.getActualModifiers(), this.fieldDescription.getInternalName(), this.fieldDescription.getDescriptor(), this.fieldDescription.getGenericSignature(), this.resolveDefault(FieldDescription.NO_DEFAULT_VALUE));
                    if (fieldVisitor != null) {
                        this.attributeAppender.apply(fieldVisitor, this.fieldDescription, annotationValueFilterFactory.on(this.fieldDescription));
                        fieldVisitor.visitEnd();
                    }
                }
                
                public void apply(final FieldVisitor fieldVisitor, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                    this.attributeAppender.apply(fieldVisitor, this.fieldDescription, annotationValueFilterFactory.on(this.fieldDescription));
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
                    if (!this.attributeAppender.equals(((ForExplicitField)o).attributeAppender)) {
                        return false;
                    }
                    final Object defaultValue = this.defaultValue;
                    final Object defaultValue2 = ((ForExplicitField)o).defaultValue;
                    final Object o3;
                    final Object o2 = o3 = defaultValue;
                    if (defaultValue2 != null) {
                        if (o3 != null) {
                            if (!o2.equals(defaultValue2)) {
                                return false;
                            }
                            return this.fieldDescription.equals(((ForExplicitField)o).fieldDescription);
                        }
                    }
                    else if (o3 == null) {
                        return this.fieldDescription.equals(((ForExplicitField)o).fieldDescription);
                    }
                    return false;
                }
                
                @Override
                public int hashCode() {
                    final int n = (this.getClass().hashCode() * 31 + this.attributeAppender.hashCode()) * 31;
                    final Object defaultValue = this.defaultValue;
                    if (defaultValue != null) {
                        final int n2 = n + defaultValue.hashCode();
                    }
                    return n * 31 + this.fieldDescription.hashCode();
                }
            }
        }
    }
    
    public interface RecordComponentPool
    {
        Record target(final RecordComponentDescription p0);
        
        public enum Disabled implements RecordComponentPool
        {
            INSTANCE;
            
            public Record target(final RecordComponentDescription recordComponentDescription) {
                throw new IllegalStateException("Cannot look up record component from disabled pool");
            }
        }
        
        public interface Record
        {
            boolean isImplicit();
            
            RecordComponentDescription getRecordComponent();
            
            RecordComponentAttributeAppender getRecordComponentAppender();
            
            void apply(final ClassVisitor p0, final AnnotationValueFilter.Factory p1);
            
            void apply(final RecordComponentVisitor p0, final AnnotationValueFilter.Factory p1);
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForImplicitRecordComponent implements Record
            {
                private final RecordComponentDescription recordComponentDescription;
                
                public ForImplicitRecordComponent(final RecordComponentDescription recordComponentDescription) {
                    this.recordComponentDescription = recordComponentDescription;
                }
                
                public boolean isImplicit() {
                    return true;
                }
                
                public RecordComponentDescription getRecordComponent() {
                    return this.recordComponentDescription;
                }
                
                public RecordComponentAttributeAppender getRecordComponentAppender() {
                    throw new IllegalStateException("An implicit field record does not expose a field appender: " + this);
                }
                
                public void apply(final ClassVisitor classVisitor, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                    final RecordComponentVisitor recordComponentVisitor = classVisitor.visitRecordComponent(this.recordComponentDescription.getActualName(), this.recordComponentDescription.getDescriptor(), this.recordComponentDescription.getGenericSignature());
                    if (recordComponentVisitor != null) {
                        RecordComponentAttributeAppender.ForInstrumentedRecordComponent.INSTANCE.apply(recordComponentVisitor, this.recordComponentDescription, annotationValueFilterFactory.on(this.recordComponentDescription));
                        recordComponentVisitor.visitEnd();
                    }
                }
                
                public void apply(final RecordComponentVisitor recordComponentVisitor, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                    throw new IllegalStateException("An implicit field record is not intended for partial application: " + this);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.recordComponentDescription.equals(((ForImplicitRecordComponent)o).recordComponentDescription));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.recordComponentDescription.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForExplicitRecordComponent implements Record
            {
                private final RecordComponentAttributeAppender attributeAppender;
                private final RecordComponentDescription recordComponentDescription;
                
                public ForExplicitRecordComponent(final RecordComponentAttributeAppender attributeAppender, final RecordComponentDescription recordComponentDescription) {
                    this.attributeAppender = attributeAppender;
                    this.recordComponentDescription = recordComponentDescription;
                }
                
                public boolean isImplicit() {
                    return false;
                }
                
                public RecordComponentDescription getRecordComponent() {
                    return this.recordComponentDescription;
                }
                
                public RecordComponentAttributeAppender getRecordComponentAppender() {
                    return this.attributeAppender;
                }
                
                public void apply(final ClassVisitor classVisitor, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                    final RecordComponentVisitor recordComponentVisitor = classVisitor.visitRecordComponent(this.recordComponentDescription.getActualName(), this.recordComponentDescription.getDescriptor(), this.recordComponentDescription.getGenericSignature());
                    if (recordComponentVisitor != null) {
                        this.attributeAppender.apply(recordComponentVisitor, this.recordComponentDescription, annotationValueFilterFactory.on(this.recordComponentDescription));
                        recordComponentVisitor.visitEnd();
                    }
                }
                
                public void apply(final RecordComponentVisitor recordComponentVisitor, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                    this.attributeAppender.apply(recordComponentVisitor, this.recordComponentDescription, annotationValueFilterFactory.on(this.recordComponentDescription));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.attributeAppender.equals(((ForExplicitRecordComponent)o).attributeAppender) && this.recordComponentDescription.equals(((ForExplicitRecordComponent)o).recordComponentDescription));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.attributeAppender.hashCode()) * 31 + this.recordComponentDescription.hashCode();
                }
            }
        }
    }
}
