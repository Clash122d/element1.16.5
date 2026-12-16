// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.FilterableList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import java.lang.annotation.ElementType;
import java.util.HashSet;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.RecordComponentList;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.PackageDescription;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.Transformer;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.TargetType;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.CompoundList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.ModifierContributor;
import java.util.Map;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription.AbstractBase;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.LoadedTypeInitializer;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeVariableToken;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.RecordComponentDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;

public interface InstrumentedType extends TypeDescription
{
    InstrumentedType withField(final FieldDescription.Token p0);
    
    InstrumentedType withAuxiliaryField(final FieldDescription.Token p0, final Object p1);
    
    InstrumentedType withMethod(final MethodDescription.Token p0);
    
    InstrumentedType withRecordComponent(final RecordComponentDescription.Token p0);
    
    InstrumentedType withModifiers(final int p0);
    
    InstrumentedType withInterfaces(final TypeList.Generic p0);
    
    InstrumentedType withTypeVariable(final TypeVariableToken p0);
    
    InstrumentedType withAnnotations(final List<? extends AnnotationDescription> p0);
    
    InstrumentedType withNestHost(final TypeDescription p0);
    
    InstrumentedType withNestMembers(final TypeList p0);
    
    InstrumentedType withEnclosingType(final TypeDescription p0);
    
    InstrumentedType withEnclosingMethod(final MethodDescription.InDefinedShape p0);
    
    InstrumentedType withDeclaringType(@MaybeNull final TypeDescription p0);
    
    InstrumentedType withDeclaredTypes(final TypeList p0);
    
    InstrumentedType withPermittedSubclasses(@MaybeNull final TypeList p0);
    
    InstrumentedType withLocalClass(final boolean p0);
    
    InstrumentedType withAnonymousClass(final boolean p0);
    
    InstrumentedType withRecord(final boolean p0);
    
    InstrumentedType withInitializer(final LoadedTypeInitializer p0);
    
    InstrumentedType withInitializer(final ByteCodeAppender p0);
    
    LoadedTypeInitializer getLoadedTypeInitializer();
    
    TypeInitializer getTypeInitializer();
    
    TypeDescription validated();
    
    public static class Default extends OfSimpleType implements WithFlexibleName
    {
        private static final Set<String> KEYWORDS;
        private final String name;
        private final int modifiers;
        @MaybeNull
        private final Generic superClass;
        private final List<? extends TypeVariableToken> typeVariables;
        private final List<? extends Generic> interfaceTypes;
        private final List<? extends FieldDescription.Token> fieldTokens;
        private final Map<String, Object> auxiliaryFields;
        private final List<? extends MethodDescription.Token> methodTokens;
        private final List<? extends RecordComponentDescription.Token> recordComponentTokens;
        private final List<? extends AnnotationDescription> annotationDescriptions;
        private final TypeInitializer typeInitializer;
        private final LoadedTypeInitializer loadedTypeInitializer;
        @MaybeNull
        private final TypeDescription declaringType;
        @MaybeNull
        private final MethodDescription.InDefinedShape enclosingMethod;
        @MaybeNull
        private final TypeDescription enclosingType;
        private final List<? extends TypeDescription> declaredTypes;
        @MaybeNull
        private final List<? extends TypeDescription> permittedSubclasses;
        private final boolean anonymousClass;
        private final boolean localClass;
        private final boolean record;
        private final TypeDescription nestHost;
        private final List<? extends TypeDescription> nestMembers;
        
        protected Default(final String name, final int modifiers, @MaybeNull final Generic superClass, final List<? extends TypeVariableToken> typeVariables, final List<? extends Generic> interfaceTypes, final List<? extends FieldDescription.Token> fieldTokens, final Map<String, Object> auxiliaryFieldValues, final List<? extends MethodDescription.Token> methodTokens, final List<? extends RecordComponentDescription.Token> recordComponentTokens, final List<? extends AnnotationDescription> annotationDescriptions, final TypeInitializer typeInitializer, final LoadedTypeInitializer loadedTypeInitializer, @MaybeNull final TypeDescription declaringType, @MaybeNull final MethodDescription.InDefinedShape enclosingMethod, @MaybeNull final TypeDescription enclosingType, final List<? extends TypeDescription> declaredTypes, @MaybeNull final List<? extends TypeDescription> permittedSubclasses, final boolean anonymousClass, final boolean localClass, final boolean record, final TypeDescription nestHost, final List<? extends TypeDescription> nestMembers) {
            this.name = name;
            this.modifiers = modifiers;
            this.typeVariables = typeVariables;
            this.superClass = superClass;
            this.interfaceTypes = interfaceTypes;
            this.fieldTokens = fieldTokens;
            this.auxiliaryFields = auxiliaryFieldValues;
            this.methodTokens = methodTokens;
            this.recordComponentTokens = recordComponentTokens;
            this.annotationDescriptions = annotationDescriptions;
            this.typeInitializer = typeInitializer;
            this.loadedTypeInitializer = loadedTypeInitializer;
            this.declaringType = declaringType;
            this.enclosingMethod = enclosingMethod;
            this.enclosingType = enclosingType;
            this.declaredTypes = declaredTypes;
            this.permittedSubclasses = permittedSubclasses;
            this.anonymousClass = anonymousClass;
            this.localClass = localClass;
            this.record = record;
            this.nestHost = nestHost;
            this.nestMembers = nestMembers;
        }
        
        public static InstrumentedType of(final String name, final Generic superClass, final ModifierContributor.ForType... modifierContributor) {
            return of(name, superClass, ModifierContributor.Resolver.of(modifierContributor).resolve());
        }
        
        public static InstrumentedType of(final String name, final Generic superClass, final int modifiers) {
            return Factory.Default.MODIFIABLE.subclass(name, modifiers, superClass);
        }
        
        public WithFlexibleName withModifiers(final int modifiers) {
            return new Default(this.name, modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
        }
        
        public WithFlexibleName withField(final FieldDescription.Token token) {
            return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, CompoundList.of(this.fieldTokens, token.accept((Generic.Visitor<? extends Generic>)Generic.Visitor.Substitutor.ForDetachment.of(this))), this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
        }
        
        public WithFlexibleName withAuxiliaryField(final FieldDescription.Token token, final Object value) {
            final Map<String, Object> auxiliaryFields = new HashMap<String, Object>(this.auxiliaryFields);
            final Object previous = auxiliaryFields.put(token.getName(), value);
            if (previous == null) {
                return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, CompoundList.of(this.fieldTokens, token.accept((Generic.Visitor<? extends Generic>)Generic.Visitor.Substitutor.ForDetachment.of(this))), auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, new LoadedTypeInitializer.Compound(new LoadedTypeInitializer[] { this.loadedTypeInitializer, new LoadedTypeInitializer.ForStaticField(token.getName(), value) }), this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
            }
            if (previous == value) {
                return this;
            }
            throw new IllegalStateException("Field " + token.getName() + " for " + this + " already mapped to " + previous + " and not " + value);
        }
        
        public WithFlexibleName withMethod(final MethodDescription.Token token) {
            return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, CompoundList.of(this.methodTokens, token.accept((Generic.Visitor<? extends Generic>)Generic.Visitor.Substitutor.ForDetachment.of(this))), this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
        }
        
        public WithFlexibleName withRecordComponent(final RecordComponentDescription.Token token) {
            return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, CompoundList.of(this.recordComponentTokens, token.accept((Generic.Visitor<? extends Generic>)Generic.Visitor.Substitutor.ForDetachment.of(this))), this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, true, this.nestHost, this.nestMembers);
        }
        
        public WithFlexibleName withInterfaces(final TypeList.Generic interfaceTypes) {
            return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, CompoundList.of(this.interfaceTypes, (List<? extends Generic>)interfaceTypes.accept(Generic.Visitor.Substitutor.ForDetachment.of(this))), this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
        }
        
        public WithFlexibleName withAnnotations(final List<? extends AnnotationDescription> annotationDescriptions) {
            return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, CompoundList.of(this.annotationDescriptions, annotationDescriptions), this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
        }
        
        public WithFlexibleName withNestHost(final TypeDescription nestHost) {
            return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, nestHost.equals(this) ? TargetType.DESCRIPTION : nestHost, Collections.emptyList());
        }
        
        public WithFlexibleName withNestMembers(final TypeList nestMembers) {
            return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, TargetType.DESCRIPTION, CompoundList.of(this.nestMembers, (List<? extends TypeDescription>)nestMembers));
        }
        
        public WithFlexibleName withEnclosingType(@MaybeNull final TypeDescription enclosingType) {
            return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, MethodDescription.UNDEFINED, enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
        }
        
        public WithFlexibleName withEnclosingMethod(final MethodDescription.InDefinedShape enclosingMethod) {
            return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, enclosingMethod, enclosingMethod.getDeclaringType(), this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
        }
        
        public WithFlexibleName withDeclaringType(@MaybeNull final TypeDescription declaringType) {
            return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
        }
        
        public WithFlexibleName withDeclaredTypes(final TypeList declaredTypes) {
            return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, CompoundList.of(this.declaredTypes, (List<? extends TypeDescription>)declaredTypes), this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
        }
        
        public WithFlexibleName withPermittedSubclasses(@MaybeNull final TypeList permittedSubclasses) {
            return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, (permittedSubclasses == null || this.permittedSubclasses == null) ? permittedSubclasses : CompoundList.of(this.permittedSubclasses, (List<? extends TypeDescription>)permittedSubclasses), this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
        }
        
        public WithFlexibleName withTypeVariable(final TypeVariableToken typeVariable) {
            return new Default(this.name, this.modifiers, this.superClass, CompoundList.of(this.typeVariables, typeVariable.accept((Generic.Visitor<? extends Generic>)Generic.Visitor.Substitutor.ForDetachment.of(this))), this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
        }
        
        public WithFlexibleName withName(final String name) {
            return new Default(name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
        }
        
        public WithFlexibleName withTypeVariables(final ElementMatcher<? super Generic> matcher, final Transformer<TypeVariableToken> transformer) {
            final List<TypeVariableToken> typeVariables = new ArrayList<TypeVariableToken>(this.typeVariables.size());
            int index = 0;
            for (final TypeVariableToken typeVariableToken : this.typeVariables) {
                typeVariables.add(matcher.matches(this.getTypeVariables().get(index++)) ? transformer.transform(this, typeVariableToken) : typeVariableToken);
            }
            return new Default(this.name, this.modifiers, this.superClass, typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
        }
        
        public WithFlexibleName withLocalClass(final boolean localClass) {
            return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, false, localClass, this.record, this.nestHost, this.nestMembers);
        }
        
        public WithFlexibleName withAnonymousClass(final boolean anonymousClass) {
            return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, anonymousClass, false, this.record, this.nestHost, this.nestMembers);
        }
        
        public WithFlexibleName withRecord(final boolean record) {
            return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, record ? this.recordComponentTokens : Collections.emptyList(), this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, record, this.nestHost, this.nestMembers);
        }
        
        public WithFlexibleName withInitializer(final LoadedTypeInitializer loadedTypeInitializer) {
            return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, new LoadedTypeInitializer.Compound(new LoadedTypeInitializer[] { this.loadedTypeInitializer, loadedTypeInitializer }), this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
        }
        
        public WithFlexibleName withInitializer(final ByteCodeAppender byteCodeAppender) {
            return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer.expandWith(byteCodeAppender), this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
        }
        
        public LoadedTypeInitializer getLoadedTypeInitializer() {
            return this.loadedTypeInitializer;
        }
        
        public TypeInitializer getTypeInitializer() {
            return this.typeInitializer;
        }
        
        @MaybeNull
        public MethodDescription.InDefinedShape getEnclosingMethod() {
            return this.enclosingMethod;
        }
        
        @MaybeNull
        public TypeDescription getEnclosingType() {
            return this.enclosingType;
        }
        
        public TypeList getDeclaredTypes() {
            return new TypeList.Explicit(this.declaredTypes);
        }
        
        public boolean isAnonymousType() {
            return this.anonymousClass;
        }
        
        public boolean isLocalType() {
            return this.localClass;
        }
        
        @MaybeNull
        public PackageDescription getPackage() {
            final int packageIndex = this.name.lastIndexOf(46);
            return (packageIndex == -1) ? PackageDescription.DEFAULT : new PackageDescription.Simple(this.name.substring(0, packageIndex));
        }
        
        public AnnotationList getDeclaredAnnotations() {
            return new AnnotationList.Explicit(this.annotationDescriptions);
        }
        
        @MaybeNull
        public TypeDescription getDeclaringType() {
            return this.declaringType;
        }
        
        @MaybeNull
        public Generic getSuperClass() {
            return (this.superClass == null) ? Generic.UNDEFINED : new Generic.LazyProjection.WithResolvedErasure(this.superClass, Generic.Visitor.Substitutor.ForAttachment.of(this));
        }
        
        public TypeList.Generic getInterfaces() {
            return new TypeList.Generic.ForDetachedTypes.WithResolvedErasure(this.interfaceTypes, Generic.Visitor.Substitutor.ForAttachment.of(this));
        }
        
        public FieldList<FieldDescription.InDefinedShape> getDeclaredFields() {
            return new FieldList.ForTokens(this, this.fieldTokens);
        }
        
        public MethodList<MethodDescription.InDefinedShape> getDeclaredMethods() {
            return new MethodList.ForTokens(this, this.methodTokens);
        }
        
        public TypeList.Generic getTypeVariables() {
            return TypeList.Generic.ForDetachedTypes.attachVariables(this, this.typeVariables);
        }
        
        public int getModifiers() {
            return this.modifiers;
        }
        
        public String getName() {
            return this.name;
        }
        
        public TypeDescription getNestHost() {
            return this.nestHost.represents(TargetType.class) ? this : this.nestHost;
        }
        
        public TypeList getNestMembers() {
            return this.nestHost.represents(TargetType.class) ? new TypeList.Explicit(CompoundList.of(this, (List<? extends Default>)this.nestMembers)) : this.nestHost.getNestMembers();
        }
        
        public RecordComponentList<RecordComponentDescription.InDefinedShape> getRecordComponents() {
            return new RecordComponentList.ForTokens(this, this.recordComponentTokens);
        }
        
        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming super class for given instance.")
        public boolean isRecord() {
            return this.record && this.superClass != null && this.getSuperClass().asErasure().equals(JavaType.RECORD.getTypeStub());
        }
        
        @Override
        public boolean isSealed() {
            return this.permittedSubclasses != null;
        }
        
        public TypeList getPermittedSubtypes() {
            return (this.permittedSubclasses == null) ? new TypeList.Empty() : new TypeList.Explicit(this.permittedSubclasses);
        }
        
        public TypeDescription validated() {
            if (!isValidIdentifier(this.getName().split("\\."))) {
                throw new IllegalStateException("Illegal type name: " + this.getName() + " for " + this);
            }
            if ((this.getModifiers() & 0xFFFD81E0) != 0x0) {
                throw new IllegalStateException("Illegal modifiers " + this.getModifiers() + " for " + this);
            }
            if (this.isPackageType() && this.getModifiers() != 5632) {
                throw new IllegalStateException("Illegal modifiers " + this.getModifiers() + " for package " + this);
            }
            final Generic superClass = this.getSuperClass();
            if (superClass != null) {
                if (!superClass.accept((Generic.Visitor<Boolean>)Generic.Visitor.Validator.SUPER_CLASS)) {
                    throw new IllegalStateException("Illegal super class " + superClass + " for " + this);
                }
                if (!superClass.accept((Generic.Visitor<Boolean>)Generic.Visitor.Validator.ForTypeAnnotations.INSTANCE)) {
                    throw new IllegalStateException("Illegal type annotations on super class " + superClass + " for " + this);
                }
                if (!superClass.asErasure().isVisibleTo(this)) {
                    throw new IllegalStateException("Invisible super type " + superClass + " for " + this);
                }
            }
            final Set<TypeDescription> interfaceErasures = new HashSet<TypeDescription>();
            for (final Generic interfaceType : this.getInterfaces()) {
                if (!interfaceType.accept((Generic.Visitor<Boolean>)Generic.Visitor.Validator.INTERFACE)) {
                    throw new IllegalStateException("Illegal interface " + interfaceType + " for " + this);
                }
                if (!interfaceType.accept((Generic.Visitor<Boolean>)Generic.Visitor.Validator.ForTypeAnnotations.INSTANCE)) {
                    throw new IllegalStateException("Illegal type annotations on interface " + interfaceType + " for " + this);
                }
                if (!interfaceErasures.add(interfaceType.asErasure())) {
                    throw new IllegalStateException("Already implemented interface " + interfaceType + " for " + this);
                }
                if (!interfaceType.asErasure().isVisibleTo(this)) {
                    throw new IllegalStateException("Invisible interface type " + interfaceType + " for " + this);
                }
            }
            final TypeList.Generic typeVariables = this.getTypeVariables();
            if (!typeVariables.isEmpty() && this.isAssignableTo(Throwable.class)) {
                throw new IllegalStateException("Cannot define throwable " + this + " to be generic");
            }
            final Set<String> typeVariableNames = new HashSet<String>();
            for (final Generic typeVariable : typeVariables) {
                final String variableSymbol = typeVariable.getSymbol();
                if (!typeVariableNames.add(variableSymbol)) {
                    throw new IllegalStateException("Duplicate type variable symbol '" + typeVariable + "' for " + this);
                }
                if (!isValidIdentifier(variableSymbol)) {
                    throw new IllegalStateException("Illegal type variable name '" + typeVariable + "' for " + this);
                }
                if (!Generic.Visitor.Validator.ForTypeAnnotations.ofFormalTypeVariable(typeVariable)) {
                    throw new IllegalStateException("Illegal type annotation on '" + typeVariable + "' for " + this);
                }
                boolean interfaceBound = false;
                final Set<Generic> bounds = new HashSet<Generic>();
                for (final Generic bound : typeVariable.getUpperBounds()) {
                    if (!bound.accept((Generic.Visitor<Boolean>)Generic.Visitor.Validator.TYPE_VARIABLE)) {
                        throw new IllegalStateException("Illegal type variable bound " + bound + " of " + typeVariable + " for " + this);
                    }
                    if (!bound.accept((Generic.Visitor<Boolean>)Generic.Visitor.Validator.ForTypeAnnotations.INSTANCE)) {
                        throw new IllegalStateException("Illegal type annotations on type variable " + bound + " for " + this);
                    }
                    if (!bounds.add(bound)) {
                        throw new IllegalStateException("Duplicate bound " + bound + " of " + typeVariable + " for " + this);
                    }
                    if (interfaceBound && (bound.getSort().isTypeVariable() || !bound.isInterface())) {
                        throw new IllegalStateException("Illegal interface bound " + bound + " of " + typeVariable + " for " + this);
                    }
                    interfaceBound = true;
                }
                if (!interfaceBound) {
                    throw new IllegalStateException("Type variable " + typeVariable + " for " + this + " does not define at least one bound");
                }
            }
            final TypeDescription enclosingType = this.getEnclosingType();
            if (enclosingType != null && (enclosingType.isArray() || enclosingType.isPrimitive())) {
                throw new IllegalStateException("Cannot define array type or primitive type " + enclosingType + " + as enclosing type for " + this);
            }
            final MethodDescription.InDefinedShape enclosingMethod = this.getEnclosingMethod();
            if (enclosingMethod != null && enclosingMethod.isTypeInitializer()) {
                throw new IllegalStateException("Cannot enclose type declaration in class initializer " + enclosingMethod);
            }
            final TypeDescription declaringType = this.getDeclaringType();
            if (declaringType != null) {
                if (declaringType.isPrimitive() || declaringType.isArray()) {
                    throw new IllegalStateException("Cannot define array type or primitive type " + declaringType + " as declaring type for " + this);
                }
            }
            else if (enclosingType == null && enclosingMethod == null && (this.isLocalType() || this.isAnonymousType())) {
                throw new IllegalStateException("Cannot define an anonymous or local class without a declaring type for " + this);
            }
            final Set<TypeDescription> declaredTypes = new HashSet<TypeDescription>();
            for (final TypeDescription declaredType : this.getDeclaredTypes()) {
                if (declaredType.isArray() || declaredType.isPrimitive()) {
                    throw new IllegalStateException("Cannot define array type or primitive type " + declaredType + " + as declared type for " + this);
                }
                if (!declaredTypes.add(declaredType)) {
                    throw new IllegalStateException("Duplicate definition of declared type " + declaredType);
                }
            }
            final TypeDescription nestHost = this.getNestHost();
            if (nestHost.equals(this)) {
                final Set<TypeDescription> nestMembers = new HashSet<TypeDescription>();
                for (final TypeDescription nestMember : this.getNestMembers()) {
                    if (nestMember.isArray() || nestMember.isPrimitive()) {
                        throw new IllegalStateException("Cannot define array type or primitive type " + nestMember + " + as nest member of " + this);
                    }
                    if (!nestMember.isSamePackage(this)) {
                        throw new IllegalStateException("Cannot define nest member " + nestMember + " + within different package then " + this);
                    }
                    if (!nestMembers.add(nestMember)) {
                        throw new IllegalStateException("Duplicate definition of nest member " + nestMember);
                    }
                }
            }
            else {
                if (nestHost.isArray() || nestHost.isPrimitive()) {
                    throw new IllegalStateException("Cannot define array type or primitive type " + nestHost + " + as nest host for " + this);
                }
                if (!nestHost.isSamePackage(this)) {
                    throw new IllegalStateException("Cannot define nest host " + nestHost + " + within different package then " + this);
                }
            }
            for (final TypeDescription permittedSubclass : this.getPermittedSubtypes()) {
                if (!permittedSubclass.isAssignableTo(this) || permittedSubclass.equals(this)) {
                    throw new IllegalStateException("Cannot assign permitted subclass " + permittedSubclass + " to " + this);
                }
            }
            final Set<TypeDescription> typeAnnotationTypes = new HashSet<TypeDescription>();
            for (final AnnotationDescription annotationDescription : this.getDeclaredAnnotations()) {
                if (!annotationDescription.isSupportedOn(ElementType.TYPE) && (!this.isAnnotation() || !annotationDescription.isSupportedOn(ElementType.ANNOTATION_TYPE)) && (!this.isPackageType() || !annotationDescription.isSupportedOn(ElementType.PACKAGE))) {
                    throw new IllegalStateException("Cannot add " + annotationDescription + " on " + this);
                }
                if (!typeAnnotationTypes.add(annotationDescription.getAnnotationType())) {
                    throw new IllegalStateException("Duplicate annotation " + annotationDescription + " for " + this);
                }
            }
            final Set<FieldDescription.SignatureToken> fieldSignatureTokens = new HashSet<FieldDescription.SignatureToken>();
            for (final FieldDescription.InDefinedShape fieldDescription : this.getDeclaredFields()) {
                final String fieldName = fieldDescription.getName();
                if (!fieldSignatureTokens.add(fieldDescription.asSignatureToken())) {
                    throw new IllegalStateException("Duplicate field definition for " + fieldDescription);
                }
                if (!isValidIdentifier(fieldName)) {
                    throw new IllegalStateException("Illegal field name for " + fieldDescription);
                }
                if ((fieldDescription.getModifiers() & 0xFFFDAF20) != 0x0) {
                    throw new IllegalStateException("Illegal field modifiers " + fieldDescription.getModifiers() + " for " + fieldDescription);
                }
                final Generic fieldType = fieldDescription.getType();
                if (!fieldType.accept((Generic.Visitor<Boolean>)Generic.Visitor.Validator.FIELD)) {
                    throw new IllegalStateException("Illegal field type " + fieldType + " for " + fieldDescription);
                }
                if (!fieldType.accept((Generic.Visitor<Boolean>)Generic.Visitor.Validator.ForTypeAnnotations.INSTANCE)) {
                    throw new IllegalStateException("Illegal type annotations on " + fieldType + " for " + this);
                }
                if (!fieldDescription.isSynthetic() && !fieldType.asErasure().isVisibleTo(this)) {
                    throw new IllegalStateException("Invisible field type " + fieldDescription.getType() + " for " + fieldDescription);
                }
                final Set<TypeDescription> fieldAnnotationTypes = new HashSet<TypeDescription>();
                for (final AnnotationDescription annotationDescription2 : fieldDescription.getDeclaredAnnotations()) {
                    if (!annotationDescription2.isSupportedOn(ElementType.FIELD)) {
                        throw new IllegalStateException("Cannot add " + annotationDescription2 + " on " + fieldDescription);
                    }
                    if (!fieldAnnotationTypes.add(annotationDescription2.getAnnotationType())) {
                        throw new IllegalStateException("Duplicate annotation " + annotationDescription2 + " for " + fieldDescription);
                    }
                }
            }
            final Set<MethodDescription.SignatureToken> methodSignatureTokens = new HashSet<MethodDescription.SignatureToken>();
            for (final MethodDescription.InDefinedShape methodDescription : this.getDeclaredMethods()) {
                if (!methodSignatureTokens.add(methodDescription.asSignatureToken())) {
                    throw new IllegalStateException("Duplicate method signature for " + methodDescription);
                }
                if ((methodDescription.getModifiers() & 0xFFFFE200) != 0x0) {
                    throw new IllegalStateException("Illegal modifiers " + methodDescription.getModifiers() + " for " + methodDescription);
                }
                if (methodDescription.isAbstract() && (methodDescription.getModifiers() & 0x800) != 0x0) {
                    throw new IllegalStateException("Cannot declare strict computations for " + methodDescription);
                }
                if (this.isInterface() && !methodDescription.isPublic() && !methodDescription.isPrivate()) {
                    throw new IllegalStateException("Methods declared by an interface must be public or private " + methodDescription);
                }
                final Set<String> methodTypeVariableNames = new HashSet<String>();
                for (final Generic typeVariable2 : methodDescription.getTypeVariables()) {
                    final String variableSymbol2 = typeVariable2.getSymbol();
                    if (!methodTypeVariableNames.add(variableSymbol2)) {
                        throw new IllegalStateException("Duplicate type variable symbol '" + typeVariable2 + "' for " + methodDescription);
                    }
                    if (!isValidIdentifier(variableSymbol2)) {
                        throw new IllegalStateException("Illegal type variable name '" + typeVariable2 + "' for " + methodDescription);
                    }
                    if (!Generic.Visitor.Validator.ForTypeAnnotations.ofFormalTypeVariable(typeVariable2)) {
                        throw new IllegalStateException("Illegal type annotation on '" + typeVariable2 + "' for " + methodDescription);
                    }
                    boolean interfaceBound2 = false;
                    final Set<Generic> bounds2 = new HashSet<Generic>();
                    for (final Generic bound2 : typeVariable2.getUpperBounds()) {
                        if (!bound2.accept((Generic.Visitor<Boolean>)Generic.Visitor.Validator.TYPE_VARIABLE)) {
                            throw new IllegalStateException("Illegal type variable bound " + bound2 + " of " + typeVariable2 + " for " + methodDescription);
                        }
                        if (!bound2.accept((Generic.Visitor<Boolean>)Generic.Visitor.Validator.ForTypeAnnotations.INSTANCE)) {
                            throw new IllegalStateException("Illegal type annotations on bound " + bound2 + " of " + typeVariable2 + " for " + this);
                        }
                        if (!bounds2.add(bound2)) {
                            throw new IllegalStateException("Duplicate bound " + bound2 + " of " + typeVariable2 + " for " + methodDescription);
                        }
                        if (interfaceBound2 && (bound2.getSort().isTypeVariable() || !bound2.isInterface())) {
                            throw new IllegalStateException("Illegal interface bound " + bound2 + " of " + typeVariable2 + " for " + methodDescription);
                        }
                        interfaceBound2 = true;
                    }
                    if (!interfaceBound2) {
                        throw new IllegalStateException("Type variable " + typeVariable2 + " for " + methodDescription + " does not define at least one bound");
                    }
                }
                final Generic returnType = methodDescription.getReturnType();
                if (methodDescription.isTypeInitializer()) {
                    throw new IllegalStateException("Illegal explicit declaration of a type initializer by " + this);
                }
                if (methodDescription.isConstructor()) {
                    if (!returnType.represents(Void.TYPE)) {
                        throw new IllegalStateException("A constructor must return void " + methodDescription);
                    }
                    if (!returnType.getDeclaredAnnotations().isEmpty()) {
                        throw new IllegalStateException("The void non-type must not be annotated for " + methodDescription);
                    }
                }
                else {
                    if (!isValidIdentifier(methodDescription.getInternalName())) {
                        throw new IllegalStateException("Illegal method name " + returnType + " for " + methodDescription);
                    }
                    if (!returnType.accept((Generic.Visitor<Boolean>)Generic.Visitor.Validator.METHOD_RETURN)) {
                        throw new IllegalStateException("Illegal return type " + returnType + " for " + methodDescription);
                    }
                    if (!returnType.accept((Generic.Visitor<Boolean>)Generic.Visitor.Validator.ForTypeAnnotations.INSTANCE)) {
                        throw new IllegalStateException("Illegal type annotations on return type " + returnType + " for " + methodDescription);
                    }
                    if (!methodDescription.isSynthetic() && !methodDescription.getReturnType().asErasure().isVisibleTo(this)) {
                        throw new IllegalStateException("Invisible return type " + methodDescription.getReturnType() + " for " + methodDescription);
                    }
                }
                final Set<String> parameterNames = new HashSet<String>();
                for (final ParameterDescription.InDefinedShape parameterDescription : methodDescription.getParameters()) {
                    final Generic parameterType = parameterDescription.getType();
                    if (!parameterType.accept((Generic.Visitor<Boolean>)Generic.Visitor.Validator.METHOD_PARAMETER)) {
                        throw new IllegalStateException("Illegal parameter type of " + parameterDescription + " for " + methodDescription);
                    }
                    if (!parameterType.accept((Generic.Visitor<Boolean>)Generic.Visitor.Validator.ForTypeAnnotations.INSTANCE)) {
                        throw new IllegalStateException("Illegal type annotations on parameter " + parameterDescription + " for " + methodDescription);
                    }
                    if (!methodDescription.isSynthetic() && !parameterType.asErasure().isVisibleTo(this)) {
                        throw new IllegalStateException("Invisible parameter type of " + parameterDescription + " for " + methodDescription);
                    }
                    if (parameterDescription.isNamed()) {
                        final String parameterName = parameterDescription.getName();
                        if (!parameterNames.add(parameterName)) {
                            throw new IllegalStateException("Duplicate parameter name of " + parameterDescription + " for " + methodDescription);
                        }
                        if (!isValidIdentifier(parameterName)) {
                            throw new IllegalStateException("Illegal parameter name of " + parameterDescription + " for " + methodDescription);
                        }
                    }
                    if (parameterDescription.hasModifiers() && (parameterDescription.getModifiers() & 0xFFFF6FEF) != 0x0) {
                        throw new IllegalStateException("Illegal modifiers of " + parameterDescription + " for " + methodDescription);
                    }
                    final Set<TypeDescription> parameterAnnotationTypes = new HashSet<TypeDescription>();
                    for (final AnnotationDescription annotationDescription3 : parameterDescription.getDeclaredAnnotations()) {
                        if (!annotationDescription3.isSupportedOn(ElementType.PARAMETER)) {
                            throw new IllegalStateException("Cannot add " + annotationDescription3 + " on " + parameterDescription);
                        }
                        if (!parameterAnnotationTypes.add(annotationDescription3.getAnnotationType())) {
                            throw new IllegalStateException("Duplicate annotation " + annotationDescription3 + " of " + parameterDescription + " for " + methodDescription);
                        }
                    }
                }
                for (final Generic exceptionType : methodDescription.getExceptionTypes()) {
                    if (!exceptionType.accept((Generic.Visitor<Boolean>)Generic.Visitor.Validator.EXCEPTION)) {
                        throw new IllegalStateException("Illegal exception type " + exceptionType + " for " + methodDescription);
                    }
                    if (!exceptionType.accept((Generic.Visitor<Boolean>)Generic.Visitor.Validator.ForTypeAnnotations.INSTANCE)) {
                        throw new IllegalStateException("Illegal type annotations on " + exceptionType + " for " + methodDescription);
                    }
                    if (!methodDescription.isSynthetic() && !exceptionType.asErasure().isVisibleTo(this)) {
                        throw new IllegalStateException("Invisible exception type " + exceptionType + " for " + methodDescription);
                    }
                }
                final Set<TypeDescription> methodAnnotationTypes = new HashSet<TypeDescription>();
                for (final AnnotationDescription annotationDescription4 : methodDescription.getDeclaredAnnotations()) {
                    if (!annotationDescription4.isSupportedOn(methodDescription.isMethod() ? ElementType.METHOD : ElementType.CONSTRUCTOR)) {
                        throw new IllegalStateException("Cannot add " + annotationDescription4 + " on " + methodDescription);
                    }
                    if (!methodAnnotationTypes.add(annotationDescription4.getAnnotationType())) {
                        throw new IllegalStateException("Duplicate annotation " + annotationDescription4 + " for " + methodDescription);
                    }
                }
                final AnnotationValue<?, ?> defaultValue = methodDescription.getDefaultValue();
                if (defaultValue != null && !methodDescription.isDefaultValue(defaultValue)) {
                    throw new IllegalStateException("Illegal default value " + defaultValue + "for " + methodDescription);
                }
                final Generic receiverType = methodDescription.getReceiverType();
                if (receiverType != null && !receiverType.accept((Generic.Visitor<Boolean>)Generic.Visitor.Validator.RECEIVER)) {
                    throw new IllegalStateException("Illegal receiver type " + receiverType + " for " + methodDescription);
                }
                if (methodDescription.isStatic()) {
                    if (receiverType != null) {
                        throw new IllegalStateException("Static method " + methodDescription + " defines a non-null receiver " + receiverType);
                    }
                    continue;
                }
                else if (methodDescription.isConstructor()) {
                    if (receiverType == null || !receiverType.asErasure().equals((enclosingType == null) ? this : enclosingType)) {
                        throw new IllegalStateException("Constructor " + methodDescription + " defines an illegal receiver " + receiverType);
                    }
                    continue;
                }
                else {
                    if (receiverType == null || !this.equals(receiverType.asErasure())) {
                        throw new IllegalStateException("Method " + methodDescription + " defines an illegal receiver " + receiverType);
                    }
                    continue;
                }
            }
            return this;
        }
        
        private static boolean isValidIdentifier(final String[] identifier) {
            if (identifier.length == 0) {
                return false;
            }
            for (final String part : identifier) {
                if (!isValidIdentifier(part)) {
                    return false;
                }
            }
            return true;
        }
        
        private static boolean isValidIdentifier(final String identifier) {
            if (Default.KEYWORDS.contains(identifier) || identifier.length() == 0 || (!Character.isJavaIdentifierStart(identifier.charAt(0)) && !Character.isUnicodeIdentifierStart(identifier.charAt(0)))) {
                return false;
            }
            if (identifier.equals("package-info")) {
                return true;
            }
            for (int index = 1; index < identifier.length(); ++index) {
                if (!Character.isJavaIdentifierPart(identifier.charAt(index)) && !Character.isUnicodeIdentifierPart(identifier.charAt(index))) {
                    return false;
                }
            }
            return true;
        }
        
        static {
            KEYWORDS = new HashSet<String>(Arrays.asList("abstract", "continue", "for", "new", "switch", "assert", "default", "goto", "package", "synchronized", "boolean", "do", "if", "private", "this", "break", "double", "implements", "protected", "throw", "byte", "else", "import", "public", "throws", "case", "enum", "instanceof", "return", "transient", "catch", "extends", "int", "short", "try", "char", "final", "interface", "static", "void", "class", "finally", "long", "strictfp", "volatile", "const", "float", "native", "super", "while"));
        }
    }
    
    public static class Frozen extends OfSimpleType implements WithFlexibleName
    {
        private final TypeDescription typeDescription;
        private final LoadedTypeInitializer loadedTypeInitializer;
        
        protected Frozen(final TypeDescription typeDescription, final LoadedTypeInitializer loadedTypeInitializer) {
            this.typeDescription = typeDescription;
            this.loadedTypeInitializer = loadedTypeInitializer;
        }
        
        public AnnotationList getDeclaredAnnotations() {
            return this.typeDescription.getDeclaredAnnotations();
        }
        
        public int getModifiers() {
            return this.typeDescription.getModifiers();
        }
        
        public TypeList.Generic getTypeVariables() {
            return this.typeDescription.getTypeVariables();
        }
        
        public String getName() {
            return this.typeDescription.getName();
        }
        
        @MaybeNull
        public Generic getSuperClass() {
            return this.typeDescription.getSuperClass();
        }
        
        public TypeList.Generic getInterfaces() {
            return this.typeDescription.getInterfaces();
        }
        
        public FieldList<FieldDescription.InDefinedShape> getDeclaredFields() {
            return this.typeDescription.getDeclaredFields();
        }
        
        public MethodList<MethodDescription.InDefinedShape> getDeclaredMethods() {
            return this.typeDescription.getDeclaredMethods();
        }
        
        public boolean isAnonymousType() {
            return this.typeDescription.isAnonymousType();
        }
        
        public boolean isLocalType() {
            return this.typeDescription.isLocalType();
        }
        
        @MaybeNull
        public PackageDescription getPackage() {
            return this.typeDescription.getPackage();
        }
        
        @MaybeNull
        public TypeDescription getEnclosingType() {
            return this.typeDescription.getEnclosingType();
        }
        
        @MaybeNull
        public TypeDescription getDeclaringType() {
            return this.typeDescription.getDeclaringType();
        }
        
        public TypeList getDeclaredTypes() {
            return this.typeDescription.getDeclaredTypes();
        }
        
        @MaybeNull
        public MethodDescription.InDefinedShape getEnclosingMethod() {
            return this.typeDescription.getEnclosingMethod();
        }
        
        @MaybeNull
        @Override
        public String getGenericSignature() {
            return this.typeDescription.getGenericSignature();
        }
        
        @Override
        public int getActualModifiers(final boolean superFlag) {
            return this.typeDescription.getActualModifiers(superFlag);
        }
        
        public TypeDescription getNestHost() {
            return this.typeDescription.getNestHost();
        }
        
        public TypeList getNestMembers() {
            return this.typeDescription.getNestMembers();
        }
        
        public RecordComponentList<RecordComponentDescription.InDefinedShape> getRecordComponents() {
            return this.typeDescription.getRecordComponents();
        }
        
        public boolean isRecord() {
            return this.typeDescription.isRecord();
        }
        
        @Override
        public boolean isSealed() {
            return this.typeDescription.isSealed();
        }
        
        public TypeList getPermittedSubtypes() {
            return this.typeDescription.getPermittedSubtypes();
        }
        
        public WithFlexibleName withField(final FieldDescription.Token token) {
            throw new IllegalStateException("Cannot define field for frozen type: " + this.typeDescription);
        }
        
        public WithFlexibleName withAuxiliaryField(final FieldDescription.Token token, final Object value) {
            throw new IllegalStateException("Cannot define auxiliary field for frozen type: " + this.typeDescription);
        }
        
        public WithFlexibleName withMethod(final MethodDescription.Token token) {
            throw new IllegalStateException("Cannot define method for frozen type: " + this.typeDescription);
        }
        
        public WithFlexibleName withRecordComponent(final RecordComponentDescription.Token token) {
            throw new IllegalStateException("Cannot define record component for frozen type: " + this.typeDescription);
        }
        
        public WithFlexibleName withModifiers(final int modifiers) {
            throw new IllegalStateException("Cannot change modifiers for frozen type: " + this.typeDescription);
        }
        
        public WithFlexibleName withInterfaces(final TypeList.Generic interfaceTypes) {
            throw new IllegalStateException("Cannot add interfaces for frozen type: " + this.typeDescription);
        }
        
        public WithFlexibleName withTypeVariable(final TypeVariableToken typeVariable) {
            throw new IllegalStateException("Cannot define type variable for frozen type: " + this.typeDescription);
        }
        
        public WithFlexibleName withAnnotations(final List<? extends AnnotationDescription> annotationDescriptions) {
            throw new IllegalStateException("Cannot add annotation to frozen type: " + this.typeDescription);
        }
        
        public WithFlexibleName withNestHost(final TypeDescription nestHost) {
            throw new IllegalStateException("Cannot set nest host of frozen type: " + this.typeDescription);
        }
        
        public WithFlexibleName withNestMembers(final TypeList nestMembers) {
            throw new IllegalStateException("Cannot add nest members to frozen type: " + this.typeDescription);
        }
        
        public WithFlexibleName withEnclosingType(@MaybeNull final TypeDescription enclosingType) {
            throw new IllegalStateException("Cannot set enclosing type of frozen type: " + this.typeDescription);
        }
        
        public WithFlexibleName withEnclosingMethod(final MethodDescription.InDefinedShape enclosingMethod) {
            throw new IllegalStateException("Cannot set enclosing method of frozen type: " + this.typeDescription);
        }
        
        public WithFlexibleName withDeclaringType(@MaybeNull final TypeDescription declaringType) {
            throw new IllegalStateException("Cannot add declaring type to frozen type: " + this.typeDescription);
        }
        
        public WithFlexibleName withDeclaredTypes(final TypeList declaredTypes) {
            throw new IllegalStateException("Cannot add declared types to frozen type: " + this.typeDescription);
        }
        
        public WithFlexibleName withPermittedSubclasses(@MaybeNull final TypeList permittedSubclasses) {
            throw new IllegalStateException("Cannot add permitted subclasses to frozen type: " + this.typeDescription);
        }
        
        public WithFlexibleName withLocalClass(final boolean localClass) {
            throw new IllegalStateException("Cannot define local class state for frozen type: " + this.typeDescription);
        }
        
        public WithFlexibleName withAnonymousClass(final boolean anonymousClass) {
            throw new IllegalStateException("Cannot define anonymous class state for frozen type: " + this.typeDescription);
        }
        
        public WithFlexibleName withRecord(final boolean record) {
            throw new IllegalStateException("Cannot define record state for frozen type: " + this.typeDescription);
        }
        
        public WithFlexibleName withInitializer(final LoadedTypeInitializer loadedTypeInitializer) {
            return new Frozen(this.typeDescription, new LoadedTypeInitializer.Compound(new LoadedTypeInitializer[] { this.loadedTypeInitializer, loadedTypeInitializer }));
        }
        
        public WithFlexibleName withInitializer(final ByteCodeAppender byteCodeAppender) {
            throw new IllegalStateException("Cannot add initializer to frozen type: " + this.typeDescription);
        }
        
        public WithFlexibleName withName(final String name) {
            throw new IllegalStateException("Cannot change name of frozen type: " + this.typeDescription);
        }
        
        public WithFlexibleName withTypeVariables(final ElementMatcher<? super Generic> matcher, final Transformer<TypeVariableToken> transformer) {
            throw new IllegalStateException("Cannot add type variables of frozen type: " + this.typeDescription);
        }
        
        public LoadedTypeInitializer getLoadedTypeInitializer() {
            return this.loadedTypeInitializer;
        }
        
        public TypeInitializer getTypeInitializer() {
            return TypeInitializer.None.INSTANCE;
        }
        
        @MaybeNull
        @Override
        public ClassFileVersion getClassFileVersion() {
            return this.typeDescription.getClassFileVersion();
        }
        
        public TypeDescription validated() {
            return this.typeDescription;
        }
    }
    
    public interface Prepareable
    {
        InstrumentedType prepare(final InstrumentedType p0);
        
        public enum NoOp implements Prepareable
        {
            INSTANCE;
            
            public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                return instrumentedType;
            }
        }
    }
    
    public interface WithFlexibleName extends InstrumentedType
    {
        WithFlexibleName withField(final FieldDescription.Token p0);
        
        WithFlexibleName withAuxiliaryField(final FieldDescription.Token p0, final Object p1);
        
        WithFlexibleName withMethod(final MethodDescription.Token p0);
        
        WithFlexibleName withRecordComponent(final RecordComponentDescription.Token p0);
        
        WithFlexibleName withModifiers(final int p0);
        
        WithFlexibleName withInterfaces(final TypeList.Generic p0);
        
        WithFlexibleName withNestHost(final TypeDescription p0);
        
        WithFlexibleName withNestMembers(final TypeList p0);
        
        WithFlexibleName withEnclosingType(@MaybeNull final TypeDescription p0);
        
        WithFlexibleName withEnclosingMethod(final MethodDescription.InDefinedShape p0);
        
        WithFlexibleName withDeclaringType(@MaybeNull final TypeDescription p0);
        
        WithFlexibleName withDeclaredTypes(final TypeList p0);
        
        WithFlexibleName withPermittedSubclasses(@MaybeNull final TypeList p0);
        
        WithFlexibleName withLocalClass(final boolean p0);
        
        WithFlexibleName withAnonymousClass(final boolean p0);
        
        WithFlexibleName withRecord(final boolean p0);
        
        WithFlexibleName withTypeVariable(final TypeVariableToken p0);
        
        WithFlexibleName withAnnotations(final List<? extends AnnotationDescription> p0);
        
        WithFlexibleName withInitializer(final LoadedTypeInitializer p0);
        
        WithFlexibleName withInitializer(final ByteCodeAppender p0);
        
        WithFlexibleName withName(final String p0);
        
        WithFlexibleName withTypeVariables(final ElementMatcher<? super Generic> p0, final Transformer<TypeVariableToken> p1);
    }
    
    public interface Factory
    {
        WithFlexibleName represent(final TypeDescription p0);
        
        WithFlexibleName subclass(final String p0, final int p1, final Generic p2);
        
        public enum Default implements Factory
        {
            MODIFIABLE {
                public WithFlexibleName represent(final TypeDescription typeDescription) {
                    return new InstrumentedType.Default(typeDescription.getName(), typeDescription.getModifiers(), typeDescription.getSuperClass(), (List<? extends TypeVariableToken>)typeDescription.getTypeVariables().asTokenList(ElementMatchers.is(typeDescription)), typeDescription.getInterfaces().accept(Generic.Visitor.Substitutor.ForDetachment.of(typeDescription)), (List<? extends FieldDescription.Token>)typeDescription.getDeclaredFields().asTokenList(ElementMatchers.is(typeDescription)), Collections.emptyMap(), (List<? extends MethodDescription.Token>)typeDescription.getDeclaredMethods().asTokenList(ElementMatchers.is(typeDescription)), (List<? extends RecordComponentDescription.Token>)typeDescription.getRecordComponents().asTokenList(ElementMatchers.is(typeDescription)), typeDescription.getDeclaredAnnotations(), TypeInitializer.None.INSTANCE, LoadedTypeInitializer.NoOp.INSTANCE, typeDescription.getDeclaringType(), typeDescription.getEnclosingMethod(), typeDescription.getEnclosingType(), typeDescription.getDeclaredTypes(), typeDescription.isSealed() ? typeDescription.getPermittedSubtypes() : TypeList.UNDEFINED, typeDescription.isAnonymousType(), typeDescription.isLocalType(), typeDescription.isRecord(), typeDescription.isNestHost() ? TargetType.DESCRIPTION : typeDescription.getNestHost(), typeDescription.isNestHost() ? ((FilterableList<Object, List<? extends TypeDescription>>)typeDescription.getNestMembers()).filter(ElementMatchers.not(ElementMatchers.is(typeDescription))) : Collections.emptyList());
                }
            }, 
            FROZEN {
                public WithFlexibleName represent(final TypeDescription typeDescription) {
                    return new Frozen(typeDescription, LoadedTypeInitializer.NoOp.INSTANCE);
                }
            };
            
            public WithFlexibleName subclass(final String name, final int modifiers, final Generic superClass) {
                return new InstrumentedType.Default(name, modifiers, superClass, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyMap(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), TypeInitializer.None.INSTANCE, LoadedTypeInitializer.NoOp.INSTANCE, TypeDescription.UNDEFINED, MethodDescription.UNDEFINED, TypeDescription.UNDEFINED, Collections.emptyList(), TypeList.UNDEFINED, false, false, false, TargetType.DESCRIPTION, Collections.emptyList());
            }
        }
    }
}
