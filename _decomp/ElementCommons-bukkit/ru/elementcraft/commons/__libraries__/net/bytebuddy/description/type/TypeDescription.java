// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.FilterableList;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.FieldComparator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.GraalImageCode;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.privilege.GetSystemPropertyAction;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaType;
import java.lang.reflect.GenericSignatureFormatError;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.signature.SignatureWriter;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.enumeration.EnumerationDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.dispatcher.JavaDispatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.AccessControllerPlugin;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.lang.reflect.AnnotatedElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.signature.SignatureVisitor;
import java.util.Set;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.CompoundList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Constructor;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.ParameterizedType;
import java.util.Collections;
import java.lang.reflect.WildcardType;
import java.lang.reflect.GenericArrayType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.TargetType;
import java.util.HashMap;
import java.util.Map;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.CachedReturnPlugin;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackSize;
import java.util.List;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import java.lang.reflect.InvocationHandler;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ModifierReviewable;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationSource;
import java.io.Serializable;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.AlwaysNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.TypeVariableSource;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ByteCodeElement;

public interface TypeDescription extends TypeDefinition, ByteCodeElement, TypeVariableSource
{
    @Deprecated
    public static final TypeDescription OBJECT = LazyProxy.of(Object.class);
    @Deprecated
    public static final TypeDescription STRING = LazyProxy.of(String.class);
    @Deprecated
    public static final TypeDescription CLASS = LazyProxy.of(Class.class);
    @Deprecated
    public static final TypeDescription THROWABLE = LazyProxy.of(Throwable.class);
    @Deprecated
    public static final TypeDescription VOID = LazyProxy.of(Void.TYPE);
    public static final TypeList.Generic ARRAY_INTERFACES = new TypeList.Generic.ForLoadedTypes(new Type[] { Cloneable.class, Serializable.class });
    @AlwaysNull
    public static final TypeDescription UNDEFINED = null;
    
    FieldList<FieldDescription.InDefinedShape> getDeclaredFields();
    
    MethodList<MethodDescription.InDefinedShape> getDeclaredMethods();
    
    RecordComponentList<RecordComponentDescription.InDefinedShape> getRecordComponents();
    
    boolean isInstance(final Object p0);
    
    boolean isAssignableFrom(final Class<?> p0);
    
    boolean isAssignableFrom(final TypeDescription p0);
    
    boolean isAssignableTo(final Class<?> p0);
    
    boolean isAssignableTo(final TypeDescription p0);
    
    boolean isInHierarchyWith(final Class<?> p0);
    
    boolean isInHierarchyWith(final TypeDescription p0);
    
    @MaybeNull
    TypeDescription getComponentType();
    
    @MaybeNull
    TypeDescription getDeclaringType();
    
    TypeList getDeclaredTypes();
    
    @MaybeNull
    MethodDescription.InDefinedShape getEnclosingMethod();
    
    @MaybeNull
    TypeDescription getEnclosingType();
    
    int getActualModifiers(final boolean p0);
    
    String getSimpleName();
    
    String getLongSimpleName();
    
    @MaybeNull
    String getCanonicalName();
    
    boolean isAnonymousType();
    
    boolean isLocalType();
    
    boolean isMemberType();
    
    @MaybeNull
    PackageDescription getPackage();
    
    AnnotationList getInheritedAnnotations();
    
    boolean isSamePackage(final TypeDescription p0);
    
    boolean isPrimitiveWrapper();
    
    boolean isAnnotationReturnType();
    
    boolean isAnnotationValue();
    
    boolean isAnnotationValue(final Object p0);
    
    boolean isPackageType();
    
    int getInnerClassCount();
    
    boolean isInnerClass();
    
    boolean isNestedClass();
    
    TypeDescription asBoxed();
    
    TypeDescription asUnboxed();
    
    @MaybeNull
    Object getDefaultValue();
    
    TypeDescription getNestHost();
    
    TypeList getNestMembers();
    
    boolean isNestHost();
    
    boolean isNestMateOf(final Class<?> p0);
    
    boolean isNestMateOf(final TypeDescription p0);
    
    boolean isCompileTimeConstant();
    
    TypeList getPermittedSubtypes();
    
    boolean isSealed();
    
    @MaybeNull
    ClassFileVersion getClassFileVersion();
    
    public interface Generic extends TypeDefinition, AnnotationSource
    {
        @Deprecated
        public static final Generic OBJECT = LazyProxy.of(Object.class);
        @Deprecated
        public static final Generic CLASS = LazyProxy.of(Class.class);
        @Deprecated
        public static final Generic VOID = LazyProxy.of(Void.TYPE);
        @Deprecated
        public static final Generic ANNOTATION = LazyProxy.of(Annotation.class);
        @AlwaysNull
        public static final Generic UNDEFINED = null;
        
        Generic asRawType();
        
        TypeList.Generic getUpperBounds();
        
        TypeList.Generic getLowerBounds();
        
        TypeList.Generic getTypeArguments();
        
        @MaybeNull
        Generic getOwnerType();
        
        @MaybeNull
        Generic findBindingOf(final Generic p0);
        
        TypeVariableSource getTypeVariableSource();
        
        String getSymbol();
        
        @MaybeNull
        Generic getComponentType();
        
        FieldList<FieldDescription.InGenericShape> getDeclaredFields();
        
        MethodList<MethodDescription.InGenericShape> getDeclaredMethods();
        
        RecordComponentList<RecordComponentDescription.InGenericShape> getRecordComponents();
        
         <T> T accept(final Visitor<T> p0);
        
        public abstract static class AbstractBase extends ModifierReviewable.AbstractBase implements Generic
        {
            public int getModifiers() {
                return this.asErasure().getModifiers();
            }
            
            public Generic asGenericType() {
                return this;
            }
            
            public Generic asRawType() {
                return this.asErasure().asGenericType();
            }
            
            public boolean represents(final Type type) {
                return this.equals(Sort.describe(type));
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class LazyProxy implements InvocationHandler
        {
            private final Class<?> type;
            
            protected LazyProxy(final Class<?> type) {
                this.type = type;
            }
            
            protected static Generic of(final Class<?> type) {
                return (Generic)Proxy.newProxyInstance(Generic.class.getClassLoader(), new Class[] { Generic.class }, new LazyProxy(type));
            }
            
            public Object invoke(final Object proxy, final Method method, @MaybeNull final Object[] argument) throws Throwable {
                try {
                    return method.invoke(OfNonGenericType.ForLoadedType.of(this.type), argument);
                }
                catch (final InvocationTargetException exception) {
                    throw exception.getTargetException();
                }
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.type.equals(((LazyProxy)o).type));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.type.hashCode();
            }
        }
        
        public abstract static class OfNonGenericType extends AbstractBase
        {
            private transient /* synthetic */ int hashCode;
            
            public Sort getSort() {
                return Sort.NON_GENERIC;
            }
            
            @MaybeNull
            public Generic getSuperClass() {
                final TypeDescription erasure = this.asErasure();
                final Generic superClass = erasure.getSuperClass();
                if (TypeDescription.AbstractBase.RAW_TYPES) {
                    return superClass;
                }
                return (superClass == null) ? Generic.UNDEFINED : new LazyProjection.WithResolvedErasure(superClass, new Visitor.ForRawType(erasure), Empty.INSTANCE);
            }
            
            public TypeList.Generic getInterfaces() {
                final TypeDescription erasure = this.asErasure();
                if (TypeDescription.AbstractBase.RAW_TYPES) {
                    return erasure.getInterfaces();
                }
                return new TypeList.Generic.ForDetachedTypes.WithResolvedErasure(erasure.getInterfaces(), new Visitor.ForRawType(erasure));
            }
            
            public FieldList<FieldDescription.InGenericShape> getDeclaredFields() {
                final TypeDescription erasure = this.asErasure();
                return new FieldList.TypeSubstituting(this, erasure.getDeclaredFields(), TypeDescription.AbstractBase.RAW_TYPES ? Visitor.NoOp.INSTANCE : new Visitor.ForRawType(erasure));
            }
            
            public MethodList<MethodDescription.InGenericShape> getDeclaredMethods() {
                final TypeDescription erasure = this.asErasure();
                return new MethodList.TypeSubstituting(this, erasure.getDeclaredMethods(), TypeDescription.AbstractBase.RAW_TYPES ? Visitor.NoOp.INSTANCE : new Visitor.ForRawType(erasure));
            }
            
            public RecordComponentList<RecordComponentDescription.InGenericShape> getRecordComponents() {
                final TypeDescription erasure = this.asErasure();
                return new RecordComponentList.TypeSubstituting(this, erasure.getRecordComponents(), TypeDescription.AbstractBase.RAW_TYPES ? Visitor.NoOp.INSTANCE : new Visitor.ForRawType(erasure));
            }
            
            public TypeList.Generic getTypeArguments() {
                throw new IllegalStateException("A non-generic type does not imply type arguments: " + this);
            }
            
            public Generic findBindingOf(final Generic typeVariable) {
                throw new IllegalStateException("A non-generic type does not imply type arguments: " + this);
            }
            
            public <T> T accept(final Visitor<T> visitor) {
                return visitor.onNonGenericType(this);
            }
            
            public String getTypeName() {
                return this.asErasure().getTypeName();
            }
            
            public TypeList.Generic getUpperBounds() {
                throw new IllegalStateException("A non-generic type does not imply upper type bounds: " + this);
            }
            
            public TypeList.Generic getLowerBounds() {
                throw new IllegalStateException("A non-generic type does not imply lower type bounds: " + this);
            }
            
            public TypeVariableSource getTypeVariableSource() {
                throw new IllegalStateException("A non-generic type does not imply a type variable source: " + this);
            }
            
            public String getSymbol() {
                throw new IllegalStateException("A non-generic type does not imply a symbol: " + this);
            }
            
            public StackSize getStackSize() {
                return this.asErasure().getStackSize();
            }
            
            public String getActualName() {
                return this.asErasure().getActualName();
            }
            
            public boolean isArray() {
                return this.asErasure().isArray();
            }
            
            public boolean isPrimitive() {
                return this.asErasure().isPrimitive();
            }
            
            public boolean isRecord() {
                return this.asErasure().isRecord();
            }
            
            @Override
            public boolean represents(final Type type) {
                return this.asErasure().represents(type);
            }
            
            public Iterator<TypeDefinition> iterator() {
                return new SuperClassIterator(this);
            }
            
            @CachedReturnPlugin.Enhance("hashCode")
            @Override
            public int hashCode() {
                int hashCode = (this.hashCode != 0) ? 0 : this.asErasure().hashCode();
                if (hashCode == 0) {
                    hashCode = this.hashCode;
                }
                else {
                    this.hashCode = hashCode;
                }
                return hashCode;
            }
            
            @SuppressFBWarnings(value = { "EQ_CHECK_FOR_OPERAND_NOT_COMPATIBLE_WITH_THIS" }, justification = "Type check is performed by erasure implementation.")
            @Override
            public boolean equals(@MaybeNull final Object other) {
                return this == other || this.asErasure().equals(other);
            }
            
            @Override
            public String toString() {
                return this.asErasure().toString();
            }
            
            public static class ForLoadedType extends OfNonGenericType
            {
                private static final Map<Class<?>, Generic> TYPE_CACHE;
                private final Class<?> type;
                private final AnnotationReader annotationReader;
                
                public ForLoadedType(final Class<?> type) {
                    this(type, AnnotationReader.NoOp.INSTANCE);
                }
                
                protected ForLoadedType(final Class<?> type, final AnnotationReader annotationReader) {
                    this.type = type;
                    this.annotationReader = annotationReader;
                }
                
                public static Generic of(final Class<?> type) {
                    final Generic typeDescription = ForLoadedType.TYPE_CACHE.get(type);
                    return (typeDescription == null) ? new ForLoadedType(type) : typeDescription;
                }
                
                public TypeDescription asErasure() {
                    return TypeDescription.ForLoadedType.of(this.type);
                }
                
                @MaybeNull
                public Generic getOwnerType() {
                    final Class<?> declaringClass = this.type.getDeclaringClass();
                    return (declaringClass == null) ? Generic.UNDEFINED : new ForLoadedType(declaringClass, this.annotationReader.ofOuterClass());
                }
                
                @MaybeNull
                public Generic getComponentType() {
                    final Class<?> componentType = this.type.getComponentType();
                    return (componentType == null) ? Generic.UNDEFINED : new ForLoadedType(componentType, this.annotationReader.ofComponentType());
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    return this.annotationReader.asList();
                }
                
                @Override
                public boolean represents(final Type type) {
                    return this.type == type || super.represents(type);
                }
                
                static {
                    (TYPE_CACHE = new HashMap<Class<?>, Generic>()).put(TargetType.class, new ForLoadedType(TargetType.class));
                    ForLoadedType.TYPE_CACHE.put(Class.class, new ForLoadedType(Class.class));
                    ForLoadedType.TYPE_CACHE.put(Throwable.class, new ForLoadedType(Throwable.class));
                    ForLoadedType.TYPE_CACHE.put(Annotation.class, new ForLoadedType(Annotation.class));
                    ForLoadedType.TYPE_CACHE.put(Object.class, new ForLoadedType(Object.class));
                    ForLoadedType.TYPE_CACHE.put(String.class, new ForLoadedType(String.class));
                    ForLoadedType.TYPE_CACHE.put(Boolean.class, new ForLoadedType(Boolean.class));
                    ForLoadedType.TYPE_CACHE.put(Byte.class, new ForLoadedType(Byte.class));
                    ForLoadedType.TYPE_CACHE.put(Short.class, new ForLoadedType(Short.class));
                    ForLoadedType.TYPE_CACHE.put(Character.class, new ForLoadedType(Character.class));
                    ForLoadedType.TYPE_CACHE.put(Integer.class, new ForLoadedType(Integer.class));
                    ForLoadedType.TYPE_CACHE.put(Long.class, new ForLoadedType(Long.class));
                    ForLoadedType.TYPE_CACHE.put(Float.class, new ForLoadedType(Float.class));
                    ForLoadedType.TYPE_CACHE.put(Double.class, new ForLoadedType(Double.class));
                    ForLoadedType.TYPE_CACHE.put(Void.TYPE, new ForLoadedType(Void.TYPE));
                    ForLoadedType.TYPE_CACHE.put(Boolean.TYPE, new ForLoadedType(Boolean.TYPE));
                    ForLoadedType.TYPE_CACHE.put(Byte.TYPE, new ForLoadedType(Byte.TYPE));
                    ForLoadedType.TYPE_CACHE.put(Short.TYPE, new ForLoadedType(Short.TYPE));
                    ForLoadedType.TYPE_CACHE.put(Character.TYPE, new ForLoadedType(Character.TYPE));
                    ForLoadedType.TYPE_CACHE.put(Integer.TYPE, new ForLoadedType(Integer.TYPE));
                    ForLoadedType.TYPE_CACHE.put(Long.TYPE, new ForLoadedType(Long.TYPE));
                    ForLoadedType.TYPE_CACHE.put(Float.TYPE, new ForLoadedType(Float.TYPE));
                    ForLoadedType.TYPE_CACHE.put(Double.TYPE, new ForLoadedType(Double.TYPE));
                }
            }
            
            public static class ForErasure extends OfNonGenericType
            {
                private final TypeDescription typeDescription;
                
                public ForErasure(final TypeDescription typeDescription) {
                    this.typeDescription = typeDescription;
                }
                
                public TypeDescription asErasure() {
                    return this.typeDescription;
                }
                
                @MaybeNull
                public Generic getOwnerType() {
                    final TypeDescription declaringType = this.typeDescription.getDeclaringType();
                    return (declaringType == null) ? Generic.UNDEFINED : declaringType.asGenericType();
                }
                
                @MaybeNull
                public Generic getComponentType() {
                    final TypeDescription componentType = this.typeDescription.getComponentType();
                    return (componentType == null) ? Generic.UNDEFINED : componentType.asGenericType();
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    return new AnnotationList.Empty();
                }
            }
            
            public static class Latent extends OfNonGenericType
            {
                private final TypeDescription typeDescription;
                @MaybeNull
                private final Generic declaringType;
                private final AnnotationSource annotationSource;
                
                public Latent(final TypeDescription typeDescription, final AnnotationSource annotationSource) {
                    this(typeDescription, typeDescription.getDeclaringType(), annotationSource);
                }
                
                private Latent(final TypeDescription typeDescription, @MaybeNull final TypeDescription declaringType, final AnnotationSource annotationSource) {
                    this(typeDescription, (declaringType == null) ? Generic.UNDEFINED : declaringType.asGenericType(), annotationSource);
                }
                
                protected Latent(final TypeDescription typeDescription, @MaybeNull final Generic declaringType, final AnnotationSource annotationSource) {
                    this.typeDescription = typeDescription;
                    this.declaringType = declaringType;
                    this.annotationSource = annotationSource;
                }
                
                @MaybeNull
                public Generic getOwnerType() {
                    return this.declaringType;
                }
                
                @MaybeNull
                public Generic getComponentType() {
                    final TypeDescription componentType = this.typeDescription.getComponentType();
                    return (componentType == null) ? Generic.UNDEFINED : componentType.asGenericType();
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    return this.annotationSource.getDeclaredAnnotations();
                }
                
                public TypeDescription asErasure() {
                    return this.typeDescription;
                }
            }
            
            public static class ForReifiedErasure extends OfNonGenericType
            {
                private final TypeDescription typeDescription;
                
                protected ForReifiedErasure(final TypeDescription typeDescription) {
                    this.typeDescription = typeDescription;
                }
                
                protected static Generic of(final TypeDescription typeDescription) {
                    return typeDescription.isGenerified() ? new ForReifiedErasure(typeDescription) : new ForErasure(typeDescription);
                }
                
                @MaybeNull
                @Override
                public Generic getSuperClass() {
                    final Generic superClass = this.typeDescription.getSuperClass();
                    return (superClass == null) ? Generic.UNDEFINED : new LazyProjection.WithResolvedErasure(superClass, Visitor.Reifying.INHERITING);
                }
                
                @Override
                public TypeList.Generic getInterfaces() {
                    return new TypeList.Generic.ForDetachedTypes.WithResolvedErasure(this.typeDescription.getInterfaces(), Visitor.Reifying.INHERITING);
                }
                
                @Override
                public FieldList<FieldDescription.InGenericShape> getDeclaredFields() {
                    return new FieldList.TypeSubstituting(this, this.typeDescription.getDeclaredFields(), Visitor.TypeErasing.INSTANCE);
                }
                
                @Override
                public MethodList<MethodDescription.InGenericShape> getDeclaredMethods() {
                    return new MethodList.TypeSubstituting(this, this.typeDescription.getDeclaredMethods(), Visitor.TypeErasing.INSTANCE);
                }
                
                public TypeDescription asErasure() {
                    return this.typeDescription;
                }
                
                @MaybeNull
                public Generic getOwnerType() {
                    final TypeDescription declaringType = this.typeDescription.getDeclaringType();
                    return (declaringType == null) ? Generic.UNDEFINED : of(declaringType);
                }
                
                @MaybeNull
                public Generic getComponentType() {
                    final TypeDescription componentType = this.typeDescription.getComponentType();
                    return (componentType == null) ? Generic.UNDEFINED : of(componentType);
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    return new AnnotationList.Empty();
                }
            }
        }
        
        public abstract static class OfGenericArray extends AbstractBase
        {
            private transient /* synthetic */ int hashCode;
            
            @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
            public Sort getSort() {
                return this.getComponentType().getSort().isNonGeneric() ? Sort.NON_GENERIC : Sort.GENERIC_ARRAY;
            }
            
            @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
            public TypeDescription asErasure() {
                return ArrayProjection.of(this.getComponentType().asErasure(), 1);
            }
            
            @MaybeNull
            public Generic getSuperClass() {
                return OfNonGenericType.ForLoadedType.of(Object.class);
            }
            
            public TypeList.Generic getInterfaces() {
                return TypeDescription.ARRAY_INTERFACES;
            }
            
            public FieldList<FieldDescription.InGenericShape> getDeclaredFields() {
                return new FieldList.Empty<FieldDescription.InGenericShape>();
            }
            
            public MethodList<MethodDescription.InGenericShape> getDeclaredMethods() {
                return new MethodList.Empty<MethodDescription.InGenericShape>();
            }
            
            public RecordComponentList<RecordComponentDescription.InGenericShape> getRecordComponents() {
                return new RecordComponentList.Empty<RecordComponentDescription.InGenericShape>();
            }
            
            public TypeList.Generic getUpperBounds() {
                throw new IllegalStateException("A generic array type does not imply upper type bounds: " + this);
            }
            
            public TypeList.Generic getLowerBounds() {
                throw new IllegalStateException("A generic array type does not imply lower type bounds: " + this);
            }
            
            public TypeVariableSource getTypeVariableSource() {
                throw new IllegalStateException("A generic array type does not imply a type variable source: " + this);
            }
            
            public TypeList.Generic getTypeArguments() {
                throw new IllegalStateException("A generic array type does not imply type arguments: " + this);
            }
            
            public Generic findBindingOf(final Generic typeVariable) {
                throw new IllegalStateException("A generic array type does not imply type arguments: " + this);
            }
            
            @MaybeNull
            public Generic getOwnerType() {
                return Generic.UNDEFINED;
            }
            
            public String getSymbol() {
                throw new IllegalStateException("A generic array type does not imply a symbol: " + this);
            }
            
            public String getTypeName() {
                return this.getSort().isNonGeneric() ? this.asErasure().getTypeName() : this.toString();
            }
            
            public String getActualName() {
                return this.getSort().isNonGeneric() ? this.asErasure().getActualName() : this.toString();
            }
            
            public boolean isArray() {
                return true;
            }
            
            public boolean isPrimitive() {
                return false;
            }
            
            public boolean isRecord() {
                return false;
            }
            
            public Iterator<TypeDefinition> iterator() {
                return new SuperClassIterator(this);
            }
            
            public <T> T accept(final Visitor<T> visitor) {
                return this.getSort().isNonGeneric() ? visitor.onNonGenericType(this) : visitor.onGenericArray(this);
            }
            
            public StackSize getStackSize() {
                return StackSize.SINGLE;
            }
            
            @CachedReturnPlugin.Enhance("hashCode")
            @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
            @Override
            public int hashCode() {
                int hashCode = (this.hashCode != 0) ? 0 : (this.getSort().isNonGeneric() ? this.asErasure().hashCode() : this.getComponentType().hashCode());
                if (hashCode == 0) {
                    hashCode = this.hashCode;
                }
                else {
                    this.hashCode = hashCode;
                }
                return hashCode;
            }
            
            @SuppressFBWarnings(value = { "EQ_CHECK_FOR_OPERAND_NOT_COMPATIBLE_WITH_THIS", "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Type check is performed by erasure implementation. Assuming component type for array type.")
            @Override
            public boolean equals(@MaybeNull final Object other) {
                if (this == other) {
                    return true;
                }
                if (this.getSort().isNonGeneric()) {
                    return this.asErasure().equals(other);
                }
                if (!(other instanceof Generic)) {
                    return false;
                }
                final Generic typeDescription = (Generic)other;
                return typeDescription.getSort().isGenericArray() && this.getComponentType().equals(typeDescription.getComponentType());
            }
            
            @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
            @Override
            public String toString() {
                return this.getSort().isNonGeneric() ? this.asErasure().toString() : (this.getComponentType().getTypeName() + "[]");
            }
            
            public static class ForLoadedType extends OfGenericArray
            {
                private final GenericArrayType genericArrayType;
                private final AnnotationReader annotationReader;
                
                public ForLoadedType(final GenericArrayType genericArrayType) {
                    this(genericArrayType, AnnotationReader.NoOp.INSTANCE);
                }
                
                protected ForLoadedType(final GenericArrayType genericArrayType, final AnnotationReader annotationReader) {
                    this.genericArrayType = genericArrayType;
                    this.annotationReader = annotationReader;
                }
                
                @MaybeNull
                public Generic getComponentType() {
                    return Sort.describeOrNull(this.genericArrayType.getGenericComponentType(), this.annotationReader.ofComponentType());
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    return this.annotationReader.asList();
                }
                
                @Override
                public boolean represents(final Type type) {
                    return this.genericArrayType == type || super.represents(type);
                }
            }
            
            public static class Latent extends OfGenericArray
            {
                private final Generic componentType;
                private final AnnotationSource annotationSource;
                
                public Latent(final Generic componentType, final AnnotationSource annotationSource) {
                    this.componentType = componentType;
                    this.annotationSource = annotationSource;
                }
                
                public Generic getComponentType() {
                    return this.componentType;
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    return this.annotationSource.getDeclaredAnnotations();
                }
            }
        }
        
        public abstract static class OfWildcardType extends AbstractBase
        {
            public static final String SYMBOL = "?";
            private transient /* synthetic */ int hashCode;
            
            public Sort getSort() {
                return Sort.WILDCARD;
            }
            
            public TypeDescription asErasure() {
                throw new IllegalStateException("A wildcard does not represent an erasable type: " + this);
            }
            
            @MaybeNull
            public Generic getSuperClass() {
                throw new IllegalStateException("A wildcard does not imply a super type definition: " + this);
            }
            
            public TypeList.Generic getInterfaces() {
                throw new IllegalStateException("A wildcard does not imply an interface type definition: " + this);
            }
            
            public FieldList<FieldDescription.InGenericShape> getDeclaredFields() {
                throw new IllegalStateException("A wildcard does not imply field definitions: " + this);
            }
            
            public MethodList<MethodDescription.InGenericShape> getDeclaredMethods() {
                throw new IllegalStateException("A wildcard does not imply method definitions: " + this);
            }
            
            public RecordComponentList<RecordComponentDescription.InGenericShape> getRecordComponents() {
                throw new IllegalStateException("A wildcard does not imply record component definitions: " + this);
            }
            
            public Generic getComponentType() {
                throw new IllegalStateException("A wildcard does not imply a component type: " + this);
            }
            
            public TypeVariableSource getTypeVariableSource() {
                throw new IllegalStateException("A wildcard does not imply a type variable source: " + this);
            }
            
            public TypeList.Generic getTypeArguments() {
                throw new IllegalStateException("A wildcard does not imply type arguments: " + this);
            }
            
            public Generic findBindingOf(final Generic typeVariable) {
                throw new IllegalStateException("A wildcard does not imply type arguments: " + this);
            }
            
            public Generic getOwnerType() {
                throw new IllegalStateException("A wildcard does not imply an owner type: " + this);
            }
            
            public String getSymbol() {
                throw new IllegalStateException("A wildcard does not imply a symbol: " + this);
            }
            
            public String getTypeName() {
                return this.toString();
            }
            
            public String getActualName() {
                return this.toString();
            }
            
            public boolean isPrimitive() {
                return false;
            }
            
            public boolean isArray() {
                return false;
            }
            
            public boolean isRecord() {
                return false;
            }
            
            @Override
            public boolean represents(final Type type) {
                return this.equals(Sort.describe(type));
            }
            
            public Iterator<TypeDefinition> iterator() {
                throw new IllegalStateException("A wildcard does not imply a super type definition: " + this);
            }
            
            public <T> T accept(final Visitor<T> visitor) {
                return visitor.onWildcard(this);
            }
            
            public StackSize getStackSize() {
                throw new IllegalStateException("A wildcard does not imply an operand stack size: " + this);
            }
            
            @CachedReturnPlugin.Enhance("hashCode")
            @Override
            public int hashCode() {
                int n;
                if (this.hashCode != 0) {
                    n = 0;
                }
                else {
                    int lowerHash = 1;
                    int upperHash = 1;
                    for (final Generic lowerBound : this.getLowerBounds()) {
                        lowerHash = 31 * lowerHash + lowerBound.hashCode();
                    }
                    for (final Generic upperBound : this.getUpperBounds()) {
                        upperHash = 31 * upperHash + upperBound.hashCode();
                    }
                    n = (lowerHash ^ upperHash);
                }
                int hashCode = n;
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
                if (!(other instanceof Generic)) {
                    return false;
                }
                final Generic typeDescription = (Generic)other;
                return typeDescription.getSort().isWildcard() && this.getUpperBounds().equals(typeDescription.getUpperBounds()) && this.getLowerBounds().equals(typeDescription.getLowerBounds());
            }
            
            @Override
            public String toString() {
                final StringBuilder stringBuilder = new StringBuilder("?");
                TypeList.Generic bounds = this.getLowerBounds();
                if (!bounds.isEmpty()) {
                    stringBuilder.append(" super ");
                }
                else {
                    bounds = this.getUpperBounds();
                    if (((FilterableList<Generic, S>)bounds).getOnly().equals(OfNonGenericType.ForLoadedType.of(Object.class))) {
                        return "?";
                    }
                    stringBuilder.append(" extends ");
                }
                return stringBuilder.append(((FilterableList<Generic, S>)bounds).getOnly().getTypeName()).toString();
            }
            
            public static class ForLoadedType extends OfWildcardType
            {
                private final WildcardType wildcardType;
                private final AnnotationReader annotationReader;
                
                public ForLoadedType(final WildcardType wildcardType) {
                    this(wildcardType, AnnotationReader.NoOp.INSTANCE);
                }
                
                protected ForLoadedType(final WildcardType wildcardType, final AnnotationReader annotationReader) {
                    this.wildcardType = wildcardType;
                    this.annotationReader = annotationReader;
                }
                
                public TypeList.Generic getUpperBounds() {
                    return new WildcardUpperBoundTypeList(this.wildcardType.getUpperBounds(), this.annotationReader);
                }
                
                public TypeList.Generic getLowerBounds() {
                    return new WildcardLowerBoundTypeList(this.wildcardType.getLowerBounds(), this.annotationReader);
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    return this.annotationReader.asList();
                }
                
                @Override
                public boolean represents(final Type type) {
                    return this.wildcardType == type || super.represents(type);
                }
                
                protected static class WildcardUpperBoundTypeList extends TypeList.Generic.AbstractBase
                {
                    private final Type[] upperBound;
                    private final AnnotationReader annotationReader;
                    
                    protected WildcardUpperBoundTypeList(final Type[] upperBound, final AnnotationReader annotationReader) {
                        this.upperBound = upperBound;
                        this.annotationReader = annotationReader;
                    }
                    
                    @Override
                    public TypeDescription.Generic get(final int index) {
                        return Sort.describeOrNull(this.upperBound[index], this.annotationReader.ofWildcardUpperBoundType(index));
                    }
                    
                    @Override
                    public int size() {
                        return this.upperBound.length;
                    }
                }
                
                protected static class WildcardLowerBoundTypeList extends TypeList.Generic.AbstractBase
                {
                    private final Type[] lowerBound;
                    private final AnnotationReader annotationReader;
                    
                    protected WildcardLowerBoundTypeList(final Type[] lowerBound, final AnnotationReader annotationReader) {
                        this.lowerBound = lowerBound;
                        this.annotationReader = annotationReader;
                    }
                    
                    @Override
                    public TypeDescription.Generic get(final int index) {
                        return Sort.describeOrNull(this.lowerBound[index], this.annotationReader.ofWildcardLowerBoundType(index));
                    }
                    
                    @Override
                    public int size() {
                        return this.lowerBound.length;
                    }
                }
            }
            
            public static class Latent extends OfWildcardType
            {
                private final List<? extends Generic> upperBounds;
                private final List<? extends Generic> lowerBounds;
                private final AnnotationSource annotationSource;
                
                protected Latent(final List<? extends Generic> upperBounds, final List<? extends Generic> lowerBounds, final AnnotationSource annotationSource) {
                    this.upperBounds = upperBounds;
                    this.lowerBounds = lowerBounds;
                    this.annotationSource = annotationSource;
                }
                
                public static Generic unbounded(final AnnotationSource annotationSource) {
                    return new Latent(Collections.singletonList(OfNonGenericType.ForLoadedType.of(Object.class)), Collections.emptyList(), annotationSource);
                }
                
                public static Generic boundedAbove(final Generic upperBound, final AnnotationSource annotationSource) {
                    return new Latent(Collections.singletonList(upperBound), Collections.emptyList(), annotationSource);
                }
                
                public static Generic boundedBelow(final Generic lowerBound, final AnnotationSource annotationSource) {
                    return new Latent(Collections.singletonList(OfNonGenericType.ForLoadedType.of(Object.class)), Collections.singletonList(lowerBound), annotationSource);
                }
                
                public TypeList.Generic getUpperBounds() {
                    return new TypeList.Generic.Explicit(this.upperBounds);
                }
                
                public TypeList.Generic getLowerBounds() {
                    return new TypeList.Generic.Explicit(this.lowerBounds);
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    return this.annotationSource.getDeclaredAnnotations();
                }
            }
        }
        
        public abstract static class OfParameterizedType extends AbstractBase
        {
            private transient /* synthetic */ int hashCode;
            
            public Sort getSort() {
                return Sort.PARAMETERIZED;
            }
            
            @MaybeNull
            public Generic getSuperClass() {
                final Generic superClass = this.asErasure().getSuperClass();
                return (superClass == null) ? Generic.UNDEFINED : new LazyProjection.WithResolvedErasure(superClass, new Visitor.Substitutor.ForTypeVariableBinding(this));
            }
            
            public TypeList.Generic getInterfaces() {
                return new TypeList.Generic.ForDetachedTypes.WithResolvedErasure(this.asErasure().getInterfaces(), new Visitor.Substitutor.ForTypeVariableBinding(this));
            }
            
            public FieldList<FieldDescription.InGenericShape> getDeclaredFields() {
                return new FieldList.TypeSubstituting(this, this.asErasure().getDeclaredFields(), new Visitor.Substitutor.ForTypeVariableBinding(this));
            }
            
            public MethodList<MethodDescription.InGenericShape> getDeclaredMethods() {
                return new MethodList.TypeSubstituting(this, this.asErasure().getDeclaredMethods(), new Visitor.Substitutor.ForTypeVariableBinding(this));
            }
            
            public RecordComponentList<RecordComponentDescription.InGenericShape> getRecordComponents() {
                return new RecordComponentList.TypeSubstituting(this, this.asErasure().getRecordComponents(), new Visitor.Substitutor.ForTypeVariableBinding(this));
            }
            
            @MaybeNull
            public Generic findBindingOf(final Generic typeVariable) {
                Generic typeDescription = this;
                do {
                    final TypeList.Generic typeArguments = typeDescription.getTypeArguments();
                    final TypeList.Generic typeVariables = typeDescription.asErasure().getTypeVariables();
                    for (int index = 0; index < Math.min(typeArguments.size(), typeVariables.size()); ++index) {
                        if (typeVariable.equals(((List<Object>)typeVariables).get(index))) {
                            return typeArguments.get(index);
                        }
                    }
                    typeDescription = typeDescription.getOwnerType();
                } while (typeDescription != null && typeDescription.getSort().isParameterized());
                return Generic.UNDEFINED;
            }
            
            public TypeList.Generic getUpperBounds() {
                throw new IllegalStateException("A parameterized type does not imply upper bounds: " + this);
            }
            
            public TypeList.Generic getLowerBounds() {
                throw new IllegalStateException("A parameterized type does not imply lower bounds: " + this);
            }
            
            public Generic getComponentType() {
                throw new IllegalStateException("A parameterized type does not imply a component type: " + this);
            }
            
            public TypeVariableSource getTypeVariableSource() {
                throw new IllegalStateException("A parameterized type does not imply a type variable source: " + this);
            }
            
            public String getSymbol() {
                throw new IllegalStateException("A parameterized type does not imply a symbol: " + this);
            }
            
            public String getTypeName() {
                return this.toString();
            }
            
            public String getActualName() {
                return this.toString();
            }
            
            public boolean isPrimitive() {
                return false;
            }
            
            public boolean isArray() {
                return false;
            }
            
            public boolean isRecord() {
                return this.asErasure().isRecord();
            }
            
            @Override
            public boolean represents(final Type type) {
                return this.equals(Sort.describe(type));
            }
            
            public Iterator<TypeDefinition> iterator() {
                return new SuperClassIterator(this);
            }
            
            public <T> T accept(final Visitor<T> visitor) {
                return visitor.onParameterizedType(this);
            }
            
            public StackSize getStackSize() {
                return StackSize.SINGLE;
            }
            
            @CachedReturnPlugin.Enhance("hashCode")
            @Override
            public int hashCode() {
                int n;
                if (this.hashCode != 0) {
                    n = 0;
                }
                else {
                    int result = 1;
                    for (final Generic typeArgument : this.getTypeArguments()) {
                        result = 31 * result + typeArgument.hashCode();
                    }
                    final Generic ownerType = this.getOwnerType();
                    n = (result ^ ((ownerType == null) ? this.asErasure().hashCode() : ownerType.hashCode()));
                }
                int hashCode = n;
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
                if (!(other instanceof Generic)) {
                    return false;
                }
                final Generic typeDescription = (Generic)other;
                if (!typeDescription.getSort().isParameterized()) {
                    return false;
                }
                final Generic ownerType = this.getOwnerType();
                final Generic otherOwnerType = typeDescription.getOwnerType();
                return this.asErasure().equals(typeDescription.asErasure()) && (ownerType != null || otherOwnerType == null) && (ownerType == null || ownerType.equals(otherOwnerType)) && this.getTypeArguments().equals(typeDescription.getTypeArguments());
            }
            
            @Override
            public String toString() {
                final StringBuilder stringBuilder = new StringBuilder();
                RenderingDelegate.CURRENT.apply(stringBuilder, this.asErasure(), this.getOwnerType());
                final TypeList.Generic typeArguments = this.getTypeArguments();
                if (!typeArguments.isEmpty()) {
                    stringBuilder.append('<');
                    boolean multiple = false;
                    for (final Generic typeArgument : typeArguments) {
                        if (multiple) {
                            stringBuilder.append(", ");
                        }
                        stringBuilder.append(typeArgument.getTypeName());
                        multiple = true;
                    }
                    stringBuilder.append('>');
                }
                return stringBuilder.toString();
            }
            
            protected enum RenderingDelegate
            {
                FOR_LEGACY_VM {
                    @Override
                    protected void apply(final StringBuilder stringBuilder, final TypeDescription erasure, @MaybeNull final Generic ownerType) {
                        if (ownerType != null) {
                            stringBuilder.append(ownerType.getTypeName()).append('.').append(ownerType.getSort().isParameterized() ? erasure.getSimpleName() : erasure.getName());
                        }
                        else {
                            stringBuilder.append(erasure.getName());
                        }
                    }
                }, 
                FOR_JAVA_8_CAPABLE_VM {
                    @Override
                    protected void apply(final StringBuilder stringBuilder, final TypeDescription erasure, @MaybeNull final Generic ownerType) {
                        if (ownerType != null) {
                            stringBuilder.append(ownerType.getTypeName()).append('$');
                            if (ownerType.getSort().isParameterized()) {
                                stringBuilder.append(erasure.getName().replace(ownerType.asErasure().getName() + "$", ""));
                            }
                            else {
                                stringBuilder.append(erasure.getSimpleName());
                            }
                        }
                        else {
                            stringBuilder.append(erasure.getName());
                        }
                    }
                };
                
                protected static final RenderingDelegate CURRENT;
                
                protected abstract void apply(final StringBuilder p0, final TypeDescription p1, @MaybeNull final Generic p2);
                
                static {
                    CURRENT = (ClassFileVersion.ofThisVm(ClassFileVersion.JAVA_V5).isAtLeast(ClassFileVersion.JAVA_V8) ? RenderingDelegate.FOR_JAVA_8_CAPABLE_VM : RenderingDelegate.FOR_LEGACY_VM);
                }
            }
            
            public static class ForLoadedType extends OfParameterizedType
            {
                private final ParameterizedType parameterizedType;
                private final AnnotationReader annotationReader;
                
                public ForLoadedType(final ParameterizedType parameterizedType) {
                    this(parameterizedType, AnnotationReader.NoOp.INSTANCE);
                }
                
                protected ForLoadedType(final ParameterizedType parameterizedType, final AnnotationReader annotationReader) {
                    this.parameterizedType = parameterizedType;
                    this.annotationReader = annotationReader;
                }
                
                public TypeList.Generic getTypeArguments() {
                    return new ParameterArgumentTypeList(this.parameterizedType.getActualTypeArguments(), this.annotationReader);
                }
                
                @MaybeNull
                public Generic getOwnerType() {
                    final Type ownerType = this.parameterizedType.getOwnerType();
                    return (ownerType == null) ? Generic.UNDEFINED : Sort.describe(ownerType, this.annotationReader.ofOwnerType());
                }
                
                public TypeDescription asErasure() {
                    return TypeDescription.ForLoadedType.of((Class<?>)this.parameterizedType.getRawType());
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    return this.annotationReader.asList();
                }
                
                @Override
                public boolean represents(final Type type) {
                    return this.parameterizedType == type || super.represents(type);
                }
                
                protected static class ParameterArgumentTypeList extends TypeList.Generic.AbstractBase
                {
                    private final Type[] argumentType;
                    private final AnnotationReader annotationReader;
                    
                    protected ParameterArgumentTypeList(final Type[] argumentType, final AnnotationReader annotationReader) {
                        this.argumentType = argumentType;
                        this.annotationReader = annotationReader;
                    }
                    
                    @Override
                    public TypeDescription.Generic get(final int index) {
                        return Sort.describeOrNull(this.argumentType[index], this.annotationReader.ofTypeArgument(index));
                    }
                    
                    @Override
                    public int size() {
                        return this.argumentType.length;
                    }
                }
            }
            
            public static class Latent extends OfParameterizedType
            {
                private final TypeDescription rawType;
                @MaybeNull
                private final Generic ownerType;
                private final List<? extends Generic> parameters;
                private final AnnotationSource annotationSource;
                
                public Latent(final TypeDescription rawType, @MaybeNull final Generic ownerType, final List<? extends Generic> parameters, final AnnotationSource annotationSource) {
                    this.rawType = rawType;
                    this.ownerType = ownerType;
                    this.parameters = parameters;
                    this.annotationSource = annotationSource;
                }
                
                public TypeDescription asErasure() {
                    return this.rawType;
                }
                
                @MaybeNull
                public Generic getOwnerType() {
                    return this.ownerType;
                }
                
                public TypeList.Generic getTypeArguments() {
                    return new TypeList.Generic.Explicit(this.parameters);
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    return this.annotationSource.getDeclaredAnnotations();
                }
            }
            
            public static class ForReifiedType extends OfParameterizedType
            {
                private final Generic parameterizedType;
                
                protected ForReifiedType(final Generic parameterizedType) {
                    this.parameterizedType = parameterizedType;
                }
                
                @MaybeNull
                @Override
                public Generic getSuperClass() {
                    final Generic superClass = super.getSuperClass();
                    return (superClass == null) ? Generic.UNDEFINED : new LazyProjection.WithResolvedErasure(superClass, Visitor.Reifying.INHERITING);
                }
                
                @Override
                public TypeList.Generic getInterfaces() {
                    return new TypeList.Generic.ForDetachedTypes.WithResolvedErasure(super.getInterfaces(), Visitor.Reifying.INHERITING);
                }
                
                @Override
                public FieldList<FieldDescription.InGenericShape> getDeclaredFields() {
                    return new FieldList.TypeSubstituting(this, super.getDeclaredFields(), Visitor.TypeErasing.INSTANCE);
                }
                
                @Override
                public MethodList<MethodDescription.InGenericShape> getDeclaredMethods() {
                    return new MethodList.TypeSubstituting(this, super.getDeclaredMethods(), Visitor.TypeErasing.INSTANCE);
                }
                
                public TypeList.Generic getTypeArguments() {
                    return new TypeList.Generic.ForDetachedTypes(this.parameterizedType.getTypeArguments(), Visitor.TypeErasing.INSTANCE);
                }
                
                @MaybeNull
                public Generic getOwnerType() {
                    final Generic ownerType = this.parameterizedType.getOwnerType();
                    return (ownerType == null) ? Generic.UNDEFINED : ownerType.accept((Visitor<Generic>)Visitor.Reifying.INHERITING);
                }
                
                public TypeDescription asErasure() {
                    return this.parameterizedType.asErasure();
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    return new AnnotationList.Empty();
                }
            }
            
            public static class ForGenerifiedErasure extends OfParameterizedType
            {
                private final TypeDescription typeDescription;
                
                protected ForGenerifiedErasure(final TypeDescription typeDescription) {
                    this.typeDescription = typeDescription;
                }
                
                public static Generic of(final TypeDescription typeDescription) {
                    return typeDescription.isGenerified() ? new ForGenerifiedErasure(typeDescription) : new OfNonGenericType.ForErasure(typeDescription);
                }
                
                public TypeDescription asErasure() {
                    return this.typeDescription;
                }
                
                public TypeList.Generic getTypeArguments() {
                    return new TypeList.Generic.ForDetachedTypes(this.typeDescription.getTypeVariables(), Visitor.AnnotationStripper.INSTANCE);
                }
                
                @MaybeNull
                public Generic getOwnerType() {
                    final TypeDescription declaringType = this.typeDescription.getDeclaringType();
                    return (declaringType == null) ? Generic.UNDEFINED : of(declaringType);
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    return new AnnotationList.Empty();
                }
            }
        }
        
        public abstract static class OfTypeVariable extends AbstractBase
        {
            private transient /* synthetic */ int hashCode;
            
            public Sort getSort() {
                return Sort.VARIABLE;
            }
            
            public TypeDescription asErasure() {
                final TypeList.Generic upperBounds = this.getUpperBounds();
                return upperBounds.isEmpty() ? TypeDescription.ForLoadedType.of(Object.class) : upperBounds.get(0).asErasure();
            }
            
            @MaybeNull
            public Generic getSuperClass() {
                throw new IllegalStateException("A type variable does not imply a super type definition: " + this);
            }
            
            public TypeList.Generic getInterfaces() {
                throw new IllegalStateException("A type variable does not imply an interface type definition: " + this);
            }
            
            public FieldList<FieldDescription.InGenericShape> getDeclaredFields() {
                throw new IllegalStateException("A type variable does not imply field definitions: " + this);
            }
            
            public MethodList<MethodDescription.InGenericShape> getDeclaredMethods() {
                throw new IllegalStateException("A type variable does not imply method definitions: " + this);
            }
            
            public RecordComponentList<RecordComponentDescription.InGenericShape> getRecordComponents() {
                throw new IllegalStateException("A type variable does not imply record component definitions: " + this);
            }
            
            public Generic getComponentType() {
                throw new IllegalStateException("A type variable does not imply a component type: " + this);
            }
            
            public TypeList.Generic getTypeArguments() {
                throw new IllegalStateException("A type variable does not imply type arguments: " + this);
            }
            
            public Generic findBindingOf(final Generic typeVariable) {
                throw new IllegalStateException("A type variable does not imply type arguments: " + this);
            }
            
            public TypeList.Generic getLowerBounds() {
                throw new IllegalStateException("A type variable does not imply lower bounds: " + this);
            }
            
            public Generic getOwnerType() {
                throw new IllegalStateException("A type variable does not imply an owner type: " + this);
            }
            
            public String getTypeName() {
                return this.toString();
            }
            
            public String getActualName() {
                return this.getSymbol();
            }
            
            public <T> T accept(final Visitor<T> visitor) {
                return visitor.onTypeVariable(this);
            }
            
            public StackSize getStackSize() {
                return StackSize.SINGLE;
            }
            
            public boolean isArray() {
                return false;
            }
            
            public boolean isPrimitive() {
                return false;
            }
            
            public boolean isRecord() {
                return false;
            }
            
            @Override
            public boolean represents(final Type type) {
                return this.equals(Sort.describe(type));
            }
            
            public Iterator<TypeDefinition> iterator() {
                throw new IllegalStateException("A type variable does not imply a super type definition: " + this);
            }
            
            @CachedReturnPlugin.Enhance("hashCode")
            @Override
            public int hashCode() {
                int hashCode = (this.hashCode != 0) ? 0 : (this.getTypeVariableSource().hashCode() ^ this.getSymbol().hashCode());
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
                if (!(other instanceof Generic)) {
                    return false;
                }
                final Generic typeDescription = (Generic)other;
                return typeDescription.getSort().isTypeVariable() && this.getSymbol().equals(typeDescription.getSymbol()) && this.getTypeVariableSource().equals(typeDescription.getTypeVariableSource());
            }
            
            @Override
            public String toString() {
                return this.getSymbol();
            }
            
            public static class Symbolic extends AbstractBase
            {
                private final String symbol;
                private final AnnotationSource annotationSource;
                
                public Symbolic(final String symbol, final AnnotationSource annotationSource) {
                    this.symbol = symbol;
                    this.annotationSource = annotationSource;
                }
                
                public Sort getSort() {
                    return Sort.VARIABLE_SYMBOLIC;
                }
                
                public String getSymbol() {
                    return this.symbol;
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    return this.annotationSource.getDeclaredAnnotations();
                }
                
                public TypeDescription asErasure() {
                    throw new IllegalStateException("A symbolic type variable does not imply an erasure: " + this);
                }
                
                public TypeList.Generic getUpperBounds() {
                    throw new IllegalStateException("A symbolic type variable does not imply an upper type bound: " + this);
                }
                
                public TypeVariableSource getTypeVariableSource() {
                    throw new IllegalStateException("A symbolic type variable does not imply a variable source: " + this);
                }
                
                @MaybeNull
                public Generic getSuperClass() {
                    throw new IllegalStateException("A symbolic type variable does not imply a super type definition: " + this);
                }
                
                public TypeList.Generic getInterfaces() {
                    throw new IllegalStateException("A symbolic type variable does not imply an interface type definition: " + this);
                }
                
                public FieldList<FieldDescription.InGenericShape> getDeclaredFields() {
                    throw new IllegalStateException("A symbolic type variable does not imply field definitions: " + this);
                }
                
                public MethodList<MethodDescription.InGenericShape> getDeclaredMethods() {
                    throw new IllegalStateException("A symbolic type variable does not imply method definitions: " + this);
                }
                
                public RecordComponentList<RecordComponentDescription.InGenericShape> getRecordComponents() {
                    throw new IllegalStateException("A symbolic type variable does not imply record component definitions: " + this);
                }
                
                public Generic getComponentType() {
                    throw new IllegalStateException("A symbolic type variable does not imply a component type: " + this);
                }
                
                public TypeList.Generic getTypeArguments() {
                    throw new IllegalStateException("A symbolic type variable does not imply type arguments: " + this);
                }
                
                public Generic findBindingOf(final Generic typeVariable) {
                    throw new IllegalStateException("A symbolic type variable does not imply type arguments: " + this);
                }
                
                public TypeList.Generic getLowerBounds() {
                    throw new IllegalStateException("A symbolic type variable does not imply lower bounds: " + this);
                }
                
                public Generic getOwnerType() {
                    throw new IllegalStateException("A symbolic type variable does not imply an owner type: " + this);
                }
                
                public String getTypeName() {
                    return this.toString();
                }
                
                public String getActualName() {
                    return this.getSymbol();
                }
                
                public <T> T accept(final Visitor<T> visitor) {
                    return visitor.onTypeVariable(this);
                }
                
                public StackSize getStackSize() {
                    return StackSize.SINGLE;
                }
                
                public boolean isArray() {
                    return false;
                }
                
                public boolean isPrimitive() {
                    return false;
                }
                
                public boolean isRecord() {
                    return false;
                }
                
                @Override
                public boolean represents(final Type type) {
                    if (type == null) {
                        throw new NullPointerException();
                    }
                    return false;
                }
                
                public Iterator<TypeDefinition> iterator() {
                    throw new IllegalStateException("A symbolic type variable does not imply a super type definition: " + this);
                }
                
                @Override
                public int hashCode() {
                    return this.symbol.hashCode();
                }
                
                @Override
                public boolean equals(@MaybeNull final Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Generic)) {
                        return false;
                    }
                    final Generic typeDescription = (Generic)other;
                    return typeDescription.getSort().isTypeVariable() && this.getSymbol().equals(typeDescription.getSymbol());
                }
                
                @Override
                public String toString() {
                    return this.getSymbol();
                }
            }
            
            public static class ForLoadedType extends OfTypeVariable
            {
                private final TypeVariable<?> typeVariable;
                private final AnnotationReader annotationReader;
                
                public ForLoadedType(final TypeVariable<?> typeVariable) {
                    this(typeVariable, AnnotationReader.NoOp.INSTANCE);
                }
                
                protected ForLoadedType(final TypeVariable<?> typeVariable, final AnnotationReader annotationReader) {
                    this.typeVariable = typeVariable;
                    this.annotationReader = annotationReader;
                }
                
                public TypeVariableSource getTypeVariableSource() {
                    final GenericDeclaration genericDeclaration = (GenericDeclaration)this.typeVariable.getGenericDeclaration();
                    if (genericDeclaration instanceof Class) {
                        return TypeDescription.ForLoadedType.of((Class<?>)genericDeclaration);
                    }
                    if (genericDeclaration instanceof Method) {
                        return new MethodDescription.ForLoadedMethod((Method)genericDeclaration);
                    }
                    if (genericDeclaration instanceof Constructor) {
                        return new MethodDescription.ForLoadedConstructor((Constructor<?>)genericDeclaration);
                    }
                    throw new IllegalStateException("Unknown declaration: " + genericDeclaration);
                }
                
                public TypeList.Generic getUpperBounds() {
                    return new TypeVariableBoundList(this.typeVariable.getBounds(), this.annotationReader);
                }
                
                public String getSymbol() {
                    return this.typeVariable.getName();
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    return this.annotationReader.asList();
                }
                
                @Override
                public boolean represents(final Type type) {
                    return this.typeVariable == type || super.represents(type);
                }
                
                protected static class TypeVariableBoundList extends TypeList.Generic.AbstractBase
                {
                    private final Type[] bound;
                    private final AnnotationReader annotationReader;
                    
                    protected TypeVariableBoundList(final Type[] bound, final AnnotationReader annotationReader) {
                        this.bound = bound;
                        this.annotationReader = annotationReader;
                    }
                    
                    @Override
                    public TypeDescription.Generic get(final int index) {
                        return Sort.describeOrNull(this.bound[index], this.annotationReader.ofTypeVariableBoundType(index));
                    }
                    
                    @Override
                    public int size() {
                        return this.bound.length;
                    }
                }
            }
            
            public static class WithAnnotationOverlay extends OfTypeVariable
            {
                private final Generic typeVariable;
                private final AnnotationSource annotationSource;
                
                public WithAnnotationOverlay(final Generic typeVariable, final AnnotationSource annotationSource) {
                    this.typeVariable = typeVariable;
                    this.annotationSource = annotationSource;
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    return this.annotationSource.getDeclaredAnnotations();
                }
                
                public TypeList.Generic getUpperBounds() {
                    return this.typeVariable.getUpperBounds();
                }
                
                public TypeVariableSource getTypeVariableSource() {
                    return this.typeVariable.getTypeVariableSource();
                }
                
                public String getSymbol() {
                    return this.typeVariable.getSymbol();
                }
            }
        }
        
        public abstract static class LazyProjection extends AbstractBase
        {
            private transient /* synthetic */ int hashCode;
            
            protected abstract Generic resolve();
            
            public Sort getSort() {
                return this.resolve().getSort();
            }
            
            public FieldList<FieldDescription.InGenericShape> getDeclaredFields() {
                return this.resolve().getDeclaredFields();
            }
            
            public MethodList<MethodDescription.InGenericShape> getDeclaredMethods() {
                return this.resolve().getDeclaredMethods();
            }
            
            public RecordComponentList<RecordComponentDescription.InGenericShape> getRecordComponents() {
                return this.resolve().getRecordComponents();
            }
            
            public TypeList.Generic getUpperBounds() {
                return this.resolve().getUpperBounds();
            }
            
            public TypeList.Generic getLowerBounds() {
                return this.resolve().getLowerBounds();
            }
            
            @MaybeNull
            public Generic getComponentType() {
                return this.resolve().getComponentType();
            }
            
            public TypeList.Generic getTypeArguments() {
                return this.resolve().getTypeArguments();
            }
            
            @MaybeNull
            public Generic findBindingOf(final Generic typeVariable) {
                return this.resolve().findBindingOf(typeVariable);
            }
            
            public TypeVariableSource getTypeVariableSource() {
                return this.resolve().getTypeVariableSource();
            }
            
            @MaybeNull
            public Generic getOwnerType() {
                return this.resolve().getOwnerType();
            }
            
            public String getTypeName() {
                return this.resolve().getTypeName();
            }
            
            public String getSymbol() {
                return this.resolve().getSymbol();
            }
            
            public String getActualName() {
                return this.resolve().getActualName();
            }
            
            public <T> T accept(final Visitor<T> visitor) {
                return this.resolve().accept(visitor);
            }
            
            public StackSize getStackSize() {
                return this.asErasure().getStackSize();
            }
            
            public boolean isArray() {
                return this.asErasure().isArray();
            }
            
            public boolean isPrimitive() {
                return this.asErasure().isPrimitive();
            }
            
            public boolean isRecord() {
                return this.asErasure().isRecord();
            }
            
            @Override
            public boolean represents(final Type type) {
                return this.resolve().represents(type);
            }
            
            @CachedReturnPlugin.Enhance("hashCode")
            @Override
            public int hashCode() {
                int hashCode = (this.hashCode != 0) ? 0 : this.resolve().hashCode();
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
                return this == other || (other instanceof TypeDefinition && this.resolve().equals(other));
            }
            
            @Override
            public String toString() {
                return this.resolve().toString();
            }
            
            public abstract static class WithLazyNavigation extends LazyProjection
            {
                @MaybeNull
                public Generic getSuperClass() {
                    return LazySuperClass.of(this);
                }
                
                public TypeList.Generic getInterfaces() {
                    return LazyInterfaceList.of((LazyProjection)this);
                }
                
                public Iterator<TypeDefinition> iterator() {
                    return new SuperClassIterator(this);
                }
                
                protected static class LazySuperClass extends WithLazyNavigation
                {
                    private final LazyProjection delegate;
                    private transient /* synthetic */ Generic resolved;
                    
                    protected LazySuperClass(final LazyProjection delegate) {
                        this.delegate = delegate;
                    }
                    
                    @MaybeNull
                    protected static Generic of(final LazyProjection delegate) {
                        return (delegate.asErasure().getSuperClass() == null) ? Generic.UNDEFINED : new LazySuperClass(delegate);
                    }
                    
                    public AnnotationList getDeclaredAnnotations() {
                        return this.resolve().getDeclaredAnnotations();
                    }
                    
                    @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming super class for given instance.")
                    public TypeDescription asErasure() {
                        return this.delegate.asErasure().getSuperClass().asErasure();
                    }
                    
                    @CachedReturnPlugin.Enhance("resolved")
                    @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming super class for given instance.")
                    @Override
                    protected Generic resolve() {
                        Generic resolved = (this.resolved != null) ? null : this.delegate.resolve().getSuperClass();
                        if (resolved == null) {
                            resolved = this.resolved;
                        }
                        else {
                            this.resolved = resolved;
                        }
                        return resolved;
                    }
                }
                
                protected static class LazyInterfaceType extends WithLazyNavigation
                {
                    private final LazyProjection delegate;
                    private final int index;
                    private final Generic rawInterface;
                    private transient /* synthetic */ Generic resolved;
                    
                    protected LazyInterfaceType(final LazyProjection delegate, final int index, final Generic rawInterface) {
                        this.delegate = delegate;
                        this.index = index;
                        this.rawInterface = rawInterface;
                    }
                    
                    public AnnotationList getDeclaredAnnotations() {
                        return this.resolve().getDeclaredAnnotations();
                    }
                    
                    public TypeDescription asErasure() {
                        return this.rawInterface.asErasure();
                    }
                    
                    @CachedReturnPlugin.Enhance("resolved")
                    @Override
                    protected Generic resolve() {
                        Generic resolved = (this.resolved != null) ? null : this.delegate.resolve().getInterfaces().get(this.index);
                        if (resolved == null) {
                            resolved = this.resolved;
                        }
                        else {
                            this.resolved = resolved;
                        }
                        return resolved;
                    }
                }
                
                protected static class LazyInterfaceList extends TypeList.Generic.AbstractBase
                {
                    private final LazyProjection delegate;
                    private final TypeList.Generic rawInterfaces;
                    
                    protected LazyInterfaceList(final LazyProjection delegate, final TypeList.Generic rawInterfaces) {
                        this.delegate = delegate;
                        this.rawInterfaces = rawInterfaces;
                    }
                    
                    protected static TypeList.Generic of(final LazyProjection delegate) {
                        return new LazyInterfaceList(delegate, delegate.asErasure().getInterfaces());
                    }
                    
                    @Override
                    public TypeDescription.Generic get(final int index) {
                        return new LazyInterfaceType(this.delegate, index, this.rawInterfaces.get(index));
                    }
                    
                    @Override
                    public int size() {
                        return this.rawInterfaces.size();
                    }
                }
                
                protected abstract static class OfAnnotatedElement extends WithLazyNavigation
                {
                    protected abstract AnnotationReader getAnnotationReader();
                    
                    public AnnotationList getDeclaredAnnotations() {
                        return this.getAnnotationReader().asList();
                    }
                }
            }
            
            public abstract static class WithEagerNavigation extends LazyProjection
            {
                @MaybeNull
                public Generic getSuperClass() {
                    return this.resolve().getSuperClass();
                }
                
                public TypeList.Generic getInterfaces() {
                    return this.resolve().getInterfaces();
                }
                
                public Iterator<TypeDefinition> iterator() {
                    return this.resolve().iterator();
                }
                
                protected abstract static class OfAnnotatedElement extends WithEagerNavigation
                {
                    protected abstract AnnotationReader getAnnotationReader();
                    
                    public AnnotationList getDeclaredAnnotations() {
                        return this.getAnnotationReader().asList();
                    }
                }
            }
            
            public static class ForLoadedSuperClass extends OfAnnotatedElement
            {
                private final Class<?> type;
                private transient /* synthetic */ Generic resolved;
                
                protected ForLoadedSuperClass(final Class<?> type) {
                    this.type = type;
                }
                
                @MaybeNull
                public static Generic of(final Class<?> type) {
                    return (type.getSuperclass() == null) ? Generic.UNDEFINED : new ForLoadedSuperClass(type);
                }
                
                @CachedReturnPlugin.Enhance("resolved")
                @Override
                protected Generic resolve() {
                    Generic resolved = (this.resolved != null) ? null : Sort.describe(this.type.getGenericSuperclass(), this.getAnnotationReader());
                    if (resolved == null) {
                        resolved = this.resolved;
                    }
                    else {
                        this.resolved = resolved;
                    }
                    return resolved;
                }
                
                public TypeDescription asErasure() {
                    return ForLoadedType.of(this.type.getSuperclass());
                }
                
                @Override
                protected AnnotationReader getAnnotationReader() {
                    return new AnnotationReader.Delegator.ForLoadedSuperClass(this.type);
                }
            }
            
            public static class ForLoadedFieldType extends OfAnnotatedElement
            {
                private final Field field;
                private transient /* synthetic */ Generic resolved;
                
                public ForLoadedFieldType(final Field field) {
                    this.field = field;
                }
                
                @CachedReturnPlugin.Enhance("resolved")
                @Override
                protected Generic resolve() {
                    Generic resolved = (this.resolved != null) ? null : Sort.describeOrNull(this.field.getGenericType(), this.getAnnotationReader());
                    if (resolved == null) {
                        resolved = this.resolved;
                    }
                    else {
                        this.resolved = resolved;
                    }
                    return resolved;
                }
                
                public TypeDescription asErasure() {
                    return ForLoadedType.of(this.field.getType());
                }
                
                @Override
                protected AnnotationReader getAnnotationReader() {
                    return new AnnotationReader.Delegator.ForLoadedField(this.field);
                }
            }
            
            public static class ForLoadedReturnType extends OfAnnotatedElement
            {
                private final Method method;
                private transient /* synthetic */ Generic resolved;
                
                public ForLoadedReturnType(final Method method) {
                    this.method = method;
                }
                
                @CachedReturnPlugin.Enhance("resolved")
                @Override
                protected Generic resolve() {
                    Generic resolved = (this.resolved != null) ? null : Sort.describeOrNull(this.method.getGenericReturnType(), this.getAnnotationReader());
                    if (resolved == null) {
                        resolved = this.resolved;
                    }
                    else {
                        this.resolved = resolved;
                    }
                    return resolved;
                }
                
                public TypeDescription asErasure() {
                    return ForLoadedType.of(this.method.getReturnType());
                }
                
                @Override
                protected AnnotationReader getAnnotationReader() {
                    return new AnnotationReader.Delegator.ForLoadedMethodReturnType(this.method);
                }
            }
            
            public static class OfConstructorParameter extends OfAnnotatedElement
            {
                private final Constructor<?> constructor;
                private final int index;
                private final Class<?>[] erasure;
                private transient /* synthetic */ Generic delegate;
                
                @SuppressFBWarnings(value = { "EI_EXPOSE_REP2" }, justification = "The array is not modified by class contract.")
                public OfConstructorParameter(final Constructor<?> constructor, final int index, final Class<?>[] erasure) {
                    this.constructor = constructor;
                    this.index = index;
                    this.erasure = erasure;
                }
                
                @CachedReturnPlugin.Enhance("delegate")
                @Override
                protected Generic resolve() {
                    Generic generic;
                    if (this.delegate != null) {
                        generic = null;
                    }
                    else {
                        final Type[] type = this.constructor.getGenericParameterTypes();
                        generic = ((this.erasure.length == type.length) ? Sort.describeOrNull(type[this.index], this.getAnnotationReader()) : OfNonGenericType.ForLoadedType.of(this.erasure[this.index]));
                    }
                    Generic delegate = generic;
                    if (delegate == null) {
                        delegate = this.delegate;
                    }
                    else {
                        this.delegate = delegate;
                    }
                    return delegate;
                }
                
                public TypeDescription asErasure() {
                    return ForLoadedType.of(this.erasure[this.index]);
                }
                
                @Override
                protected AnnotationReader getAnnotationReader() {
                    return new AnnotationReader.Delegator.ForLoadedExecutableParameterType(this.constructor, this.index);
                }
            }
            
            public static class OfMethodParameter extends OfAnnotatedElement
            {
                private final Method method;
                private final int index;
                private final Class<?>[] erasure;
                private transient /* synthetic */ Generic resolved;
                
                @SuppressFBWarnings(value = { "EI_EXPOSE_REP2" }, justification = "The array is not modified by class contract.")
                public OfMethodParameter(final Method method, final int index, final Class<?>[] erasure) {
                    this.method = method;
                    this.index = index;
                    this.erasure = erasure;
                }
                
                @CachedReturnPlugin.Enhance("resolved")
                @Override
                protected Generic resolve() {
                    Generic generic;
                    if (this.resolved != null) {
                        generic = null;
                    }
                    else {
                        final Type[] type = this.method.getGenericParameterTypes();
                        generic = ((this.erasure.length == type.length) ? Sort.describeOrNull(type[this.index], this.getAnnotationReader()) : OfNonGenericType.ForLoadedType.of(this.erasure[this.index]));
                    }
                    Generic resolved = generic;
                    if (resolved == null) {
                        resolved = this.resolved;
                    }
                    else {
                        this.resolved = resolved;
                    }
                    return resolved;
                }
                
                public TypeDescription asErasure() {
                    return ForLoadedType.of(this.erasure[this.index]);
                }
                
                @Override
                protected AnnotationReader getAnnotationReader() {
                    return new AnnotationReader.Delegator.ForLoadedExecutableParameterType(this.method, this.index);
                }
            }
            
            public static class OfRecordComponent extends OfAnnotatedElement
            {
                private final Object recordComponent;
                private transient /* synthetic */ Generic resolved;
                
                protected OfRecordComponent(final Object recordComponent) {
                    this.recordComponent = recordComponent;
                }
                
                @CachedReturnPlugin.Enhance("resolved")
                @Override
                protected Generic resolve() {
                    Generic resolved = (this.resolved != null) ? null : Sort.describeOrNull(RecordComponentDescription.ForLoadedRecordComponent.RECORD_COMPONENT.getGenericType(this.recordComponent), this.getAnnotationReader());
                    if (resolved == null) {
                        resolved = this.resolved;
                    }
                    else {
                        this.resolved = resolved;
                    }
                    return resolved;
                }
                
                public TypeDescription asErasure() {
                    return ForLoadedType.of(RecordComponentDescription.ForLoadedRecordComponent.RECORD_COMPONENT.getType(this.recordComponent));
                }
                
                @Override
                protected AnnotationReader getAnnotationReader() {
                    return new AnnotationReader.Delegator.ForLoadedRecordComponent(this.recordComponent);
                }
            }
            
            public static class WithResolvedErasure extends WithEagerNavigation
            {
                private final Generic delegate;
                private final Visitor<? extends Generic> visitor;
                private final AnnotationSource annotationSource;
                private transient /* synthetic */ Generic resolved;
                
                public WithResolvedErasure(final Generic delegate, final Visitor<? extends Generic> visitor) {
                    this(delegate, visitor, delegate);
                }
                
                public WithResolvedErasure(final Generic delegate, final Visitor<? extends Generic> visitor, final AnnotationSource annotationSource) {
                    this.delegate = delegate;
                    this.visitor = visitor;
                    this.annotationSource = annotationSource;
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    return this.annotationSource.getDeclaredAnnotations();
                }
                
                public TypeDescription asErasure() {
                    return this.delegate.asErasure();
                }
                
                @CachedReturnPlugin.Enhance("resolved")
                @Override
                protected Generic resolve() {
                    Generic resolved = (this.resolved != null) ? null : this.delegate.accept(this.visitor);
                    if (resolved == null) {
                        resolved = this.resolved;
                    }
                    else {
                        this.resolved = resolved;
                    }
                    return resolved;
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public abstract static class Builder
        {
            @AlwaysNull
            private static final Type UNDEFINED;
            protected final List<? extends AnnotationDescription> annotations;
            
            protected Builder(final List<? extends AnnotationDescription> annotations) {
                this.annotations = annotations;
            }
            
            public static Builder of(final Type type) {
                return of(Sort.describe(type));
            }
            
            public static Builder of(final Generic typeDescription) {
                return typeDescription.accept((Generic.Visitor<Builder>)Visitor.INSTANCE);
            }
            
            public static Builder rawType(final Class<?> type) {
                return rawType(ForLoadedType.of(type));
            }
            
            public static Builder rawType(final TypeDescription type) {
                return new OfNonGenericType(type);
            }
            
            public static Builder rawType(final Class<?> type, @MaybeNull final Generic ownerType) {
                return rawType(ForLoadedType.of(type), ownerType);
            }
            
            public static Builder rawType(final TypeDescription type, @MaybeNull final Generic ownerType) {
                final TypeDescription declaringType = type.getDeclaringType();
                if (declaringType == null && ownerType != null) {
                    throw new IllegalArgumentException(type + " does not have a declaring type: " + ownerType);
                }
                if (declaringType != null && (ownerType == null || !declaringType.equals(ownerType.asErasure()))) {
                    throw new IllegalArgumentException(ownerType + " is not the declaring type of " + type);
                }
                return new OfNonGenericType(type, ownerType);
            }
            
            public static Generic unboundWildcard() {
                return unboundWildcard((Collection<? extends AnnotationDescription>)Collections.emptySet());
            }
            
            public static Generic unboundWildcard(final Annotation... annotation) {
                return unboundWildcard(Arrays.asList(annotation));
            }
            
            public static Generic unboundWildcard(final List<? extends Annotation> annotations) {
                return unboundWildcard((Collection<? extends AnnotationDescription>)new AnnotationList.ForLoadedAnnotations(annotations));
            }
            
            public static Generic unboundWildcard(final AnnotationDescription... annotation) {
                return unboundWildcard(Arrays.asList(annotation));
            }
            
            public static Generic unboundWildcard(final Collection<? extends AnnotationDescription> annotations) {
                return OfWildcardType.Latent.unbounded(new Explicit(new ArrayList<AnnotationDescription>(annotations)));
            }
            
            public static Builder typeVariable(final String symbol) {
                return new OfTypeVariable(symbol);
            }
            
            public static Builder parameterizedType(final Class<?> rawType, final Type... parameter) {
                return parameterizedType(rawType, Arrays.asList(parameter));
            }
            
            public static Builder parameterizedType(final Class<?> rawType, final List<? extends Type> parameters) {
                return parameterizedType(rawType, Builder.UNDEFINED, parameters);
            }
            
            public static Builder parameterizedType(final Class<?> rawType, @MaybeNull final Type ownerType, final List<? extends Type> parameters) {
                return parameterizedType(ForLoadedType.of(rawType), (ownerType == null) ? null : Sort.describe(ownerType), (Collection<? extends TypeDefinition>)new TypeList.Generic.ForLoadedTypes(parameters));
            }
            
            public static Builder parameterizedType(final TypeDescription rawType, final TypeDefinition... parameter) {
                return parameterizedType(rawType, Arrays.asList(parameter));
            }
            
            public static Builder parameterizedType(final TypeDescription rawType, final Collection<? extends TypeDefinition> parameters) {
                return parameterizedType(rawType, Generic.UNDEFINED, parameters);
            }
            
            public static Builder parameterizedType(final TypeDescription rawType, @MaybeNull Generic ownerType, final Collection<? extends TypeDefinition> parameters) {
                final TypeDescription declaringType = rawType.getDeclaringType();
                if (ownerType == null && declaringType != null && rawType.isStatic()) {
                    ownerType = declaringType.asGenericType();
                }
                if (!rawType.represents(TargetType.class)) {
                    if (!rawType.isGenerified()) {
                        throw new IllegalArgumentException(rawType + " is not a parameterized type");
                    }
                    if (ownerType == null && declaringType != null && !rawType.isStatic()) {
                        throw new IllegalArgumentException(rawType + " requires an owner type");
                    }
                    if (ownerType != null && !ownerType.asErasure().equals(declaringType)) {
                        throw new IllegalArgumentException(ownerType + " does not represent required owner for " + rawType);
                    }
                    if (ownerType != null && (rawType.isStatic() ^ ownerType.getSort().isNonGeneric())) {
                        throw new IllegalArgumentException(ownerType + " does not define the correct parameters for owning " + rawType);
                    }
                    if (rawType.getTypeVariables().size() != parameters.size()) {
                        throw new IllegalArgumentException(parameters + " does not contain number of required parameters for " + rawType);
                    }
                }
                return new OfParameterizedType(rawType, ownerType, (List<? extends Generic>)new TypeList.Generic.Explicit(new ArrayList<TypeDefinition>(parameters)));
            }
            
            public Generic asWildcardUpperBound() {
                return this.asWildcardUpperBound((Collection<? extends AnnotationDescription>)Collections.emptySet());
            }
            
            public Generic asWildcardUpperBound(final Annotation... annotation) {
                return this.asWildcardUpperBound(Arrays.asList(annotation));
            }
            
            public Generic asWildcardUpperBound(final List<? extends Annotation> annotations) {
                return this.asWildcardUpperBound((Collection<? extends AnnotationDescription>)new AnnotationList.ForLoadedAnnotations(annotations));
            }
            
            public Generic asWildcardUpperBound(final AnnotationDescription... annotation) {
                return this.asWildcardUpperBound(Arrays.asList(annotation));
            }
            
            public Generic asWildcardUpperBound(final Collection<? extends AnnotationDescription> annotations) {
                return OfWildcardType.Latent.boundedAbove(this.build(), new Explicit(new ArrayList<AnnotationDescription>(annotations)));
            }
            
            public Generic asWildcardLowerBound() {
                return this.asWildcardLowerBound((Collection<? extends AnnotationDescription>)Collections.emptySet());
            }
            
            public Generic asWildcardLowerBound(final Annotation... annotation) {
                return this.asWildcardLowerBound(Arrays.asList(annotation));
            }
            
            public Generic asWildcardLowerBound(final List<? extends Annotation> annotations) {
                return this.asWildcardLowerBound((Collection<? extends AnnotationDescription>)new AnnotationList.ForLoadedAnnotations(annotations));
            }
            
            public Generic asWildcardLowerBound(final AnnotationDescription... annotation) {
                return this.asWildcardLowerBound(Arrays.asList(annotation));
            }
            
            public Generic asWildcardLowerBound(final Collection<? extends AnnotationDescription> annotations) {
                return OfWildcardType.Latent.boundedBelow(this.build(), new Explicit(new ArrayList<AnnotationDescription>(annotations)));
            }
            
            public Builder asArray() {
                return this.asArray(1);
            }
            
            public Builder asArray(int arity) {
                if (arity < 1) {
                    throw new IllegalArgumentException("Cannot define an array of a non-positive arity: " + arity);
                }
                Generic typeDescription = this.build();
                while (--arity > 0) {
                    typeDescription = new OfGenericArray.Latent(typeDescription, Empty.INSTANCE);
                }
                return new OfGenericArrayType(typeDescription);
            }
            
            public Builder annotate(final Annotation... annotation) {
                return this.annotate(Arrays.asList(annotation));
            }
            
            public Builder annotate(final List<? extends Annotation> annotations) {
                return this.annotate((Collection<? extends AnnotationDescription>)new AnnotationList.ForLoadedAnnotations(annotations));
            }
            
            public Builder annotate(final AnnotationDescription... annotation) {
                return this.annotate(Arrays.asList(annotation));
            }
            
            public Builder annotate(final Collection<? extends AnnotationDescription> annotations) {
                return this.doAnnotate(new ArrayList<AnnotationDescription>(annotations));
            }
            
            protected abstract Builder doAnnotate(final List<? extends AnnotationDescription> p0);
            
            public Generic build() {
                return this.doBuild();
            }
            
            public Generic build(final Annotation... annotation) {
                return this.build(Arrays.asList(annotation));
            }
            
            public Generic build(final List<? extends Annotation> annotations) {
                return this.build((Collection<? extends AnnotationDescription>)new AnnotationList.ForLoadedAnnotations(annotations));
            }
            
            public Generic build(final AnnotationDescription... annotation) {
                return this.build(Arrays.asList(annotation));
            }
            
            public Generic build(final Collection<? extends AnnotationDescription> annotations) {
                return this.doAnnotate(new ArrayList<AnnotationDescription>(annotations)).doBuild();
            }
            
            protected abstract Generic doBuild();
            
            static {
                UNDEFINED = null;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.annotations.equals(((Builder)o).annotations));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.annotations.hashCode();
            }
            
            protected enum Visitor implements Generic.Visitor<Builder>
            {
                INSTANCE;
                
                @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
                public Builder onGenericArray(final Generic genericArray) {
                    return new OfGenericArrayType(genericArray.getComponentType(), genericArray.getDeclaredAnnotations());
                }
                
                public Builder onWildcard(final Generic wildcard) {
                    throw new IllegalArgumentException("Cannot resolve wildcard type " + wildcard + " to builder");
                }
                
                public Builder onParameterizedType(final Generic parameterizedType) {
                    return new Builder.OfParameterizedType(parameterizedType.asErasure(), parameterizedType.getOwnerType(), parameterizedType.getTypeArguments(), parameterizedType.getDeclaredAnnotations());
                }
                
                public Builder onTypeVariable(final Generic typeVariable) {
                    return new Builder.OfTypeVariable(typeVariable.getSymbol(), typeVariable.getDeclaredAnnotations());
                }
                
                @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
                public Builder onNonGenericType(final Generic typeDescription) {
                    return typeDescription.isArray() ? typeDescription.getComponentType().accept((Generic.Visitor<Builder>)this).asArray().annotate(typeDescription.getDeclaredAnnotations()) : new Builder.OfNonGenericType(typeDescription.asErasure(), typeDescription.getOwnerType(), typeDescription.getDeclaredAnnotations());
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class OfNonGenericType extends Builder
            {
                private final TypeDescription typeDescription;
                @MaybeNull
                @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                private final Generic ownerType;
                
                protected OfNonGenericType(final TypeDescription typeDescription) {
                    this(typeDescription, typeDescription.getDeclaringType());
                }
                
                protected OfNonGenericType(final TypeDescription typeDescription, @MaybeNull final TypeDescription ownerType) {
                    this(typeDescription, (ownerType == null) ? Generic.UNDEFINED : ownerType.asGenericType());
                }
                
                protected OfNonGenericType(final TypeDescription typeDescription, @MaybeNull final Generic ownerType) {
                    this(typeDescription, ownerType, Collections.emptyList());
                }
                
                protected OfNonGenericType(final TypeDescription typeDescription, @MaybeNull final Generic ownerType, final List<? extends AnnotationDescription> annotations) {
                    super(annotations);
                    this.ownerType = ownerType;
                    this.typeDescription = typeDescription;
                }
                
                @Override
                protected Builder doAnnotate(final List<? extends AnnotationDescription> annotations) {
                    return new OfNonGenericType(this.typeDescription, this.ownerType, CompoundList.of(this.annotations, annotations));
                }
                
                @Override
                protected Generic doBuild() {
                    if (this.typeDescription.represents(Void.TYPE) && !this.annotations.isEmpty()) {
                        throw new IllegalArgumentException("The void non-type cannot be annotated");
                    }
                    return new Generic.OfNonGenericType.Latent(this.typeDescription, this.ownerType, new Explicit(this.annotations));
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
                    if (!this.typeDescription.equals(((OfNonGenericType)o).typeDescription)) {
                        return false;
                    }
                    final Generic ownerType = this.ownerType;
                    final Generic ownerType2 = ((OfNonGenericType)o).ownerType;
                    final Generic generic2;
                    final Generic generic = generic2 = ownerType;
                    if (ownerType2 != null) {
                        if (generic2 != null) {
                            if (!generic.equals(ownerType2)) {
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
                    final int n = (super.hashCode() * 31 + this.typeDescription.hashCode()) * 31;
                    final Generic ownerType = this.ownerType;
                    if (ownerType != null) {
                        final int n2 = n + ownerType.hashCode();
                    }
                    return n;
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class OfParameterizedType extends Builder
            {
                private final TypeDescription rawType;
                @MaybeNull
                @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                private final Generic ownerType;
                private final List<? extends Generic> parameterTypes;
                
                protected OfParameterizedType(final TypeDescription rawType, @MaybeNull final Generic ownerType, final List<? extends Generic> parameterTypes) {
                    this(rawType, ownerType, parameterTypes, Collections.emptyList());
                }
                
                protected OfParameterizedType(final TypeDescription rawType, @MaybeNull final Generic ownerType, final List<? extends Generic> parameterTypes, final List<? extends AnnotationDescription> annotations) {
                    super(annotations);
                    this.rawType = rawType;
                    this.ownerType = ownerType;
                    this.parameterTypes = parameterTypes;
                }
                
                @Override
                protected Builder doAnnotate(final List<? extends AnnotationDescription> annotations) {
                    return new OfParameterizedType(this.rawType, this.ownerType, this.parameterTypes, CompoundList.of(this.annotations, annotations));
                }
                
                @Override
                protected Generic doBuild() {
                    return new Generic.OfParameterizedType.Latent(this.rawType, this.ownerType, this.parameterTypes, new Explicit(this.annotations));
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
                    if (!this.rawType.equals(((OfParameterizedType)o).rawType)) {
                        return false;
                    }
                    final Generic ownerType = this.ownerType;
                    final Generic ownerType2 = ((OfParameterizedType)o).ownerType;
                    final Generic generic2;
                    final Generic generic = generic2 = ownerType;
                    if (ownerType2 != null) {
                        if (generic2 != null) {
                            if (!generic.equals(ownerType2)) {
                                return false;
                            }
                            return this.parameterTypes.equals(((OfParameterizedType)o).parameterTypes);
                        }
                    }
                    else if (generic2 == null) {
                        return this.parameterTypes.equals(((OfParameterizedType)o).parameterTypes);
                    }
                    return false;
                }
                
                @Override
                public int hashCode() {
                    final int n = (super.hashCode() * 31 + this.rawType.hashCode()) * 31;
                    final Generic ownerType = this.ownerType;
                    if (ownerType != null) {
                        final int n2 = n + ownerType.hashCode();
                    }
                    return n * 31 + this.parameterTypes.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class OfGenericArrayType extends Builder
            {
                private final Generic componentType;
                
                protected OfGenericArrayType(final Generic componentType) {
                    this(componentType, Collections.emptyList());
                }
                
                protected OfGenericArrayType(final Generic componentType, final List<? extends AnnotationDescription> annotations) {
                    super(annotations);
                    this.componentType = componentType;
                }
                
                @Override
                protected Builder doAnnotate(final List<? extends AnnotationDescription> annotations) {
                    return new OfGenericArrayType(this.componentType, CompoundList.of(this.annotations, annotations));
                }
                
                @Override
                protected Generic doBuild() {
                    return new OfGenericArray.Latent(this.componentType, new Explicit(this.annotations));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.componentType.equals(((OfGenericArrayType)o).componentType)));
                }
                
                @Override
                public int hashCode() {
                    return super.hashCode() * 31 + this.componentType.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class OfTypeVariable extends Builder
            {
                private final String symbol;
                
                protected OfTypeVariable(final String symbol) {
                    this(symbol, Collections.emptyList());
                }
                
                protected OfTypeVariable(final String symbol, final List<? extends AnnotationDescription> annotations) {
                    super(annotations);
                    this.symbol = symbol;
                }
                
                @Override
                protected Builder doAnnotate(final List<? extends AnnotationDescription> annotations) {
                    return new OfTypeVariable(this.symbol, CompoundList.of(this.annotations, annotations));
                }
                
                @Override
                protected Generic doBuild() {
                    return new Generic.OfTypeVariable.Symbolic(this.symbol, new Explicit(this.annotations));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.symbol.equals(((OfTypeVariable)o).symbol)));
                }
                
                @Override
                public int hashCode() {
                    return super.hashCode() * 31 + this.symbol.hashCode();
                }
            }
        }
        
        public interface Visitor<T>
        {
            T onGenericArray(final Generic p0);
            
            T onWildcard(final Generic p0);
            
            T onParameterizedType(final Generic p0);
            
            T onTypeVariable(final Generic p0);
            
            T onNonGenericType(final Generic p0);
            
            public enum NoOp implements Visitor<Generic>
            {
                INSTANCE;
                
                public Generic onGenericArray(final Generic genericArray) {
                    return genericArray;
                }
                
                public Generic onWildcard(final Generic wildcard) {
                    return wildcard;
                }
                
                public Generic onParameterizedType(final Generic parameterizedType) {
                    return parameterizedType;
                }
                
                public Generic onTypeVariable(final Generic typeVariable) {
                    return typeVariable;
                }
                
                public Generic onNonGenericType(final Generic typeDescription) {
                    return typeDescription;
                }
            }
            
            public enum TypeErasing implements Visitor<Generic>
            {
                INSTANCE;
                
                public Generic onGenericArray(final Generic genericArray) {
                    return genericArray.asRawType();
                }
                
                public Generic onWildcard(final Generic wildcard) {
                    throw new IllegalArgumentException("Cannot erase a wildcard type: " + wildcard);
                }
                
                public Generic onParameterizedType(final Generic parameterizedType) {
                    return parameterizedType.asRawType();
                }
                
                public Generic onTypeVariable(final Generic typeVariable) {
                    return typeVariable.asRawType();
                }
                
                public Generic onNonGenericType(final Generic typeDescription) {
                    return typeDescription.asRawType();
                }
            }
            
            public enum AnnotationStripper implements Visitor<Generic>
            {
                INSTANCE;
                
                @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
                public Generic onGenericArray(final Generic genericArray) {
                    return new OfGenericArray.Latent(genericArray.getComponentType().accept((Visitor<Generic>)this), Empty.INSTANCE);
                }
                
                public Generic onWildcard(final Generic wildcard) {
                    return new OfWildcardType.Latent(wildcard.getUpperBounds().accept(this), wildcard.getLowerBounds().accept(this), Empty.INSTANCE);
                }
                
                public Generic onParameterizedType(final Generic parameterizedType) {
                    final Generic ownerType = parameterizedType.getOwnerType();
                    return new OfParameterizedType.Latent(parameterizedType.asErasure(), (ownerType == null) ? Generic.UNDEFINED : ownerType.accept((Visitor<Generic>)this), parameterizedType.getTypeArguments().accept(this), Empty.INSTANCE);
                }
                
                public Generic onTypeVariable(final Generic typeVariable) {
                    return new NonAnnotatedTypeVariable(typeVariable);
                }
                
                @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
                public Generic onNonGenericType(final Generic typeDescription) {
                    return typeDescription.isArray() ? new OfGenericArray.Latent(this.onNonGenericType(typeDescription.getComponentType()), Empty.INSTANCE) : new OfNonGenericType.Latent(typeDescription.asErasure(), Empty.INSTANCE);
                }
                
                protected static class NonAnnotatedTypeVariable extends OfTypeVariable
                {
                    private final Generic typeVariable;
                    
                    protected NonAnnotatedTypeVariable(final Generic typeVariable) {
                        this.typeVariable = typeVariable;
                    }
                    
                    public TypeList.Generic getUpperBounds() {
                        return this.typeVariable.getUpperBounds();
                    }
                    
                    public TypeVariableSource getTypeVariableSource() {
                        return this.typeVariable.getTypeVariableSource();
                    }
                    
                    public String getSymbol() {
                        return this.typeVariable.getSymbol();
                    }
                    
                    public AnnotationList getDeclaredAnnotations() {
                        return new AnnotationList.Empty();
                    }
                }
            }
            
            public enum Assigner implements Visitor<Dispatcher>
            {
                INSTANCE;
                
                public Dispatcher onGenericArray(final Generic genericArray) {
                    return new Dispatcher.ForGenericArray(genericArray);
                }
                
                public Dispatcher onWildcard(final Generic wildcard) {
                    throw new IllegalArgumentException("A wildcard is not a first level type: " + this);
                }
                
                public Dispatcher onParameterizedType(final Generic parameterizedType) {
                    return new Dispatcher.ForParameterizedType(parameterizedType);
                }
                
                public Dispatcher onTypeVariable(final Generic typeVariable) {
                    return new Dispatcher.ForTypeVariable(typeVariable);
                }
                
                public Dispatcher onNonGenericType(final Generic typeDescription) {
                    return new Dispatcher.ForNonGenericType(typeDescription.asErasure());
                }
                
                public interface Dispatcher
                {
                    boolean isAssignableFrom(final Generic p0);
                    
                    public abstract static class AbstractBase implements Dispatcher, Visitor<Boolean>
                    {
                        public boolean isAssignableFrom(final Generic typeDescription) {
                            return typeDescription.accept((Visitor<Boolean>)this);
                        }
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance
                    public static class ForNonGenericType extends AbstractBase
                    {
                        private final TypeDescription typeDescription;
                        
                        protected ForNonGenericType(final TypeDescription typeDescription) {
                            this.typeDescription = typeDescription;
                        }
                        
                        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
                        public Boolean onGenericArray(final Generic genericArray) {
                            return this.typeDescription.isArray() ? genericArray.getComponentType().accept((Visitor<Boolean>)new ForNonGenericType(this.typeDescription.getComponentType())) : (this.typeDescription.represents(Object.class) || TypeDescription.ARRAY_INTERFACES.contains(this.typeDescription.asGenericType()));
                        }
                        
                        public Boolean onWildcard(final Generic wildcard) {
                            throw new IllegalArgumentException("A wildcard is not a first-level type: " + wildcard);
                        }
                        
                        public Boolean onParameterizedType(final Generic parameterizedType) {
                            if (this.typeDescription.equals(parameterizedType.asErasure())) {
                                return true;
                            }
                            final Generic superClass = parameterizedType.getSuperClass();
                            if (superClass != null && this.isAssignableFrom(superClass)) {
                                return true;
                            }
                            for (final Generic interfaceType : parameterizedType.getInterfaces()) {
                                if (this.isAssignableFrom(interfaceType)) {
                                    return true;
                                }
                            }
                            return this.typeDescription.represents(Object.class);
                        }
                        
                        public Boolean onTypeVariable(final Generic typeVariable) {
                            for (final Generic upperBound : typeVariable.getUpperBounds()) {
                                if (this.isAssignableFrom(upperBound)) {
                                    return true;
                                }
                            }
                            return false;
                        }
                        
                        public Boolean onNonGenericType(final Generic typeDescription) {
                            return this.typeDescription.isAssignableFrom(typeDescription.asErasure());
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((ForNonGenericType)o).typeDescription));
                        }
                        
                        @Override
                        public int hashCode() {
                            return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
                        }
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance
                    public static class ForTypeVariable extends AbstractBase
                    {
                        private final Generic typeVariable;
                        
                        protected ForTypeVariable(final Generic typeVariable) {
                            this.typeVariable = typeVariable;
                        }
                        
                        public Boolean onGenericArray(final Generic genericArray) {
                            return false;
                        }
                        
                        public Boolean onWildcard(final Generic wildcard) {
                            throw new IllegalArgumentException("A wildcard is not a first-level type: " + wildcard);
                        }
                        
                        public Boolean onParameterizedType(final Generic parameterizedType) {
                            return false;
                        }
                        
                        public Boolean onTypeVariable(final Generic typeVariable) {
                            if (typeVariable.equals(this.typeVariable)) {
                                return true;
                            }
                            for (final Generic upperBound : typeVariable.getUpperBounds()) {
                                if (this.isAssignableFrom(upperBound)) {
                                    return true;
                                }
                            }
                            return false;
                        }
                        
                        public Boolean onNonGenericType(final Generic typeDescription) {
                            return false;
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return this == o || (o != null && this.getClass() == o.getClass() && this.typeVariable.equals(((ForTypeVariable)o).typeVariable));
                        }
                        
                        @Override
                        public int hashCode() {
                            return this.getClass().hashCode() * 31 + this.typeVariable.hashCode();
                        }
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance
                    public static class ForParameterizedType extends AbstractBase
                    {
                        private final Generic parameterizedType;
                        
                        protected ForParameterizedType(final Generic parameterizedType) {
                            this.parameterizedType = parameterizedType;
                        }
                        
                        public Boolean onGenericArray(final Generic genericArray) {
                            return false;
                        }
                        
                        public Boolean onWildcard(final Generic wildcard) {
                            throw new IllegalArgumentException("A wildcard is not a first-level type: " + wildcard);
                        }
                        
                        public Boolean onParameterizedType(final Generic parameterizedType) {
                            if (this.parameterizedType.asErasure().equals(parameterizedType.asErasure())) {
                                final Generic fromOwner = this.parameterizedType.getOwnerType();
                                final Generic toOwner = parameterizedType.getOwnerType();
                                if (fromOwner != null && toOwner != null && !fromOwner.accept((Visitor<Dispatcher>)Assigner.INSTANCE).isAssignableFrom(toOwner)) {
                                    return false;
                                }
                                final TypeList.Generic fromArguments = this.parameterizedType.getTypeArguments();
                                final TypeList.Generic toArguments = parameterizedType.getTypeArguments();
                                if (fromArguments.size() == toArguments.size()) {
                                    for (int index = 0; index < fromArguments.size(); ++index) {
                                        if (!fromArguments.get(index).accept((Visitor<Dispatcher>)ParameterAssigner.INSTANCE).isAssignableFrom(toArguments.get(index))) {
                                            return false;
                                        }
                                    }
                                    return true;
                                }
                                throw new IllegalArgumentException("Incompatible generic types: " + parameterizedType + " and " + this.parameterizedType);
                            }
                            else {
                                final Generic superClass = parameterizedType.getSuperClass();
                                if (superClass != null && this.isAssignableFrom(superClass)) {
                                    return true;
                                }
                                for (final Generic interfaceType : parameterizedType.getInterfaces()) {
                                    if (this.isAssignableFrom(interfaceType)) {
                                        return true;
                                    }
                                }
                                return false;
                            }
                        }
                        
                        public Boolean onTypeVariable(final Generic typeVariable) {
                            for (final Generic upperBound : typeVariable.getUpperBounds()) {
                                if (this.isAssignableFrom(upperBound)) {
                                    return true;
                                }
                            }
                            return false;
                        }
                        
                        public Boolean onNonGenericType(final Generic typeDescription) {
                            if (this.parameterizedType.asErasure().equals(typeDescription.asErasure())) {
                                return true;
                            }
                            final Generic superClass = typeDescription.getSuperClass();
                            if (superClass != null && this.isAssignableFrom(superClass)) {
                                return true;
                            }
                            for (final Generic interfaceType : typeDescription.getInterfaces()) {
                                if (this.isAssignableFrom(interfaceType)) {
                                    return true;
                                }
                            }
                            return false;
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return this == o || (o != null && this.getClass() == o.getClass() && this.parameterizedType.equals(((ForParameterizedType)o).parameterizedType));
                        }
                        
                        @Override
                        public int hashCode() {
                            return this.getClass().hashCode() * 31 + this.parameterizedType.hashCode();
                        }
                        
                        protected enum ParameterAssigner implements Visitor<Dispatcher>
                        {
                            INSTANCE;
                            
                            public Dispatcher onGenericArray(final Generic genericArray) {
                                return new InvariantBinding(genericArray);
                            }
                            
                            public Dispatcher onWildcard(final Generic wildcard) {
                                final TypeList.Generic lowerBounds = wildcard.getLowerBounds();
                                return lowerBounds.isEmpty() ? new CovariantBinding(((FilterableList<Generic, S>)wildcard.getUpperBounds()).getOnly()) : new ContravariantBinding(((FilterableList<Generic, S>)lowerBounds).getOnly());
                            }
                            
                            public Dispatcher onParameterizedType(final Generic parameterizedType) {
                                return new InvariantBinding(parameterizedType);
                            }
                            
                            public Dispatcher onTypeVariable(final Generic typeVariable) {
                                return new InvariantBinding(typeVariable);
                            }
                            
                            public Dispatcher onNonGenericType(final Generic typeDescription) {
                                return new InvariantBinding(typeDescription);
                            }
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            protected static class InvariantBinding implements Dispatcher
                            {
                                private final Generic typeDescription;
                                
                                protected InvariantBinding(final Generic typeDescription) {
                                    this.typeDescription = typeDescription;
                                }
                                
                                public boolean isAssignableFrom(final Generic typeDescription) {
                                    return typeDescription.equals(this.typeDescription);
                                }
                                
                                @Override
                                public boolean equals(@MaybeNull final Object o) {
                                    return this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((InvariantBinding)o).typeDescription));
                                }
                                
                                @Override
                                public int hashCode() {
                                    return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
                                }
                            }
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            protected static class CovariantBinding implements Dispatcher
                            {
                                private final Generic upperBound;
                                
                                protected CovariantBinding(final Generic upperBound) {
                                    this.upperBound = upperBound;
                                }
                                
                                public boolean isAssignableFrom(final Generic typeDescription) {
                                    if (typeDescription.getSort().isWildcard()) {
                                        return typeDescription.getLowerBounds().isEmpty() && this.upperBound.accept((Visitor<Dispatcher>)Assigner.INSTANCE).isAssignableFrom(((FilterableList<Generic, S>)typeDescription.getUpperBounds()).getOnly());
                                    }
                                    return this.upperBound.accept((Visitor<Dispatcher>)Assigner.INSTANCE).isAssignableFrom(typeDescription);
                                }
                                
                                @Override
                                public boolean equals(@MaybeNull final Object o) {
                                    return this == o || (o != null && this.getClass() == o.getClass() && this.upperBound.equals(((CovariantBinding)o).upperBound));
                                }
                                
                                @Override
                                public int hashCode() {
                                    return this.getClass().hashCode() * 31 + this.upperBound.hashCode();
                                }
                            }
                            
                            @HashCodeAndEqualsPlugin.Enhance
                            protected static class ContravariantBinding implements Dispatcher
                            {
                                private final Generic lowerBound;
                                
                                protected ContravariantBinding(final Generic lowerBound) {
                                    this.lowerBound = lowerBound;
                                }
                                
                                public boolean isAssignableFrom(final Generic typeDescription) {
                                    if (typeDescription.getSort().isWildcard()) {
                                        final TypeList.Generic lowerBounds = typeDescription.getLowerBounds();
                                        return !lowerBounds.isEmpty() && ((FilterableList<Generic, S>)lowerBounds).getOnly().accept((Visitor<Dispatcher>)Assigner.INSTANCE).isAssignableFrom(this.lowerBound);
                                    }
                                    return typeDescription.getSort().isWildcard() || typeDescription.accept((Visitor<Dispatcher>)Assigner.INSTANCE).isAssignableFrom(this.lowerBound);
                                }
                                
                                @Override
                                public boolean equals(@MaybeNull final Object o) {
                                    return this == o || (o != null && this.getClass() == o.getClass() && this.lowerBound.equals(((ContravariantBinding)o).lowerBound));
                                }
                                
                                @Override
                                public int hashCode() {
                                    return this.getClass().hashCode() * 31 + this.lowerBound.hashCode();
                                }
                            }
                        }
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance
                    public static class ForGenericArray extends AbstractBase
                    {
                        private final Generic genericArray;
                        
                        protected ForGenericArray(final Generic genericArray) {
                            this.genericArray = genericArray;
                        }
                        
                        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
                        public Boolean onGenericArray(final Generic genericArray) {
                            return this.genericArray.getComponentType().accept((Visitor<Dispatcher>)Assigner.INSTANCE).isAssignableFrom(genericArray.getComponentType());
                        }
                        
                        public Boolean onWildcard(final Generic wildcard) {
                            throw new IllegalArgumentException("A wildcard is not a first-level type: " + wildcard);
                        }
                        
                        public Boolean onParameterizedType(final Generic parameterizedType) {
                            return false;
                        }
                        
                        public Boolean onTypeVariable(final Generic typeVariable) {
                            return false;
                        }
                        
                        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
                        public Boolean onNonGenericType(final Generic typeDescription) {
                            return typeDescription.isArray() && this.genericArray.getComponentType().accept((Visitor<Dispatcher>)Assigner.INSTANCE).isAssignableFrom(typeDescription.getComponentType());
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return this == o || (o != null && this.getClass() == o.getClass() && this.genericArray.equals(((ForGenericArray)o).genericArray));
                        }
                        
                        @Override
                        public int hashCode() {
                            return this.getClass().hashCode() * 31 + this.genericArray.hashCode();
                        }
                    }
                }
            }
            
            public enum Validator implements Visitor<Boolean>
            {
                SUPER_CLASS(false, false, false, false) {
                    @Override
                    public Boolean onNonGenericType(final Generic typeDescription) {
                        return super.onNonGenericType(typeDescription) && !typeDescription.isInterface();
                    }
                    
                    @Override
                    public Boolean onParameterizedType(final Generic parameterizedType) {
                        return !parameterizedType.isInterface();
                    }
                }, 
                INTERFACE(false, false, false, false) {
                    @Override
                    public Boolean onNonGenericType(final Generic typeDescription) {
                        return super.onNonGenericType(typeDescription) && typeDescription.isInterface();
                    }
                    
                    @Override
                    public Boolean onParameterizedType(final Generic parameterizedType) {
                        return parameterizedType.isInterface();
                    }
                }, 
                TYPE_VARIABLE(false, false, true, false), 
                FIELD(true, true, true, false), 
                METHOD_RETURN(true, true, true, true), 
                METHOD_PARAMETER(true, true, true, false), 
                EXCEPTION(false, false, true, false) {
                    @Override
                    public Boolean onParameterizedType(final Generic parameterizedType) {
                        return false;
                    }
                    
                    @Override
                    public Boolean onTypeVariable(final Generic typeVariable) {
                        for (final Generic bound : typeVariable.getUpperBounds()) {
                            if (bound.accept((Visitor<Boolean>)this)) {
                                return true;
                            }
                        }
                        return false;
                    }
                    
                    @Override
                    public Boolean onNonGenericType(final Generic typeDescription) {
                        return typeDescription.asErasure().isAssignableTo(Throwable.class);
                    }
                }, 
                RECEIVER(false, false, false, false);
                
                private final boolean acceptsArray;
                private final boolean acceptsPrimitive;
                private final boolean acceptsVariable;
                private final boolean acceptsVoid;
                
                private Validator(final boolean acceptsArray, final boolean acceptsPrimitive, final boolean acceptsVariable, final boolean acceptsVoid) {
                    this.acceptsArray = acceptsArray;
                    this.acceptsPrimitive = acceptsPrimitive;
                    this.acceptsVariable = acceptsVariable;
                    this.acceptsVoid = acceptsVoid;
                }
                
                public Boolean onGenericArray(final Generic genericArray) {
                    return this.acceptsArray;
                }
                
                public Boolean onWildcard(final Generic wildcard) {
                    return false;
                }
                
                public Boolean onParameterizedType(final Generic parameterizedType) {
                    return true;
                }
                
                public Boolean onTypeVariable(final Generic typeVariable) {
                    return this.acceptsVariable;
                }
                
                public Boolean onNonGenericType(final Generic typeDescription) {
                    return (this.acceptsArray || !typeDescription.isArray()) && (this.acceptsPrimitive || !typeDescription.isPrimitive()) && (this.acceptsVoid || !typeDescription.represents(Void.TYPE));
                }
                
                public enum ForTypeAnnotations implements Visitor<Boolean>
                {
                    INSTANCE;
                    
                    private static final String TYPE_USE = "TYPE_USE";
                    private static final String TYPE_PARAMETER = "TYPE_PARAMETER";
                    
                    public static boolean ofFormalTypeVariable(final Generic typeVariable) {
                        final Set<TypeDescription> annotationTypes = new HashSet<TypeDescription>();
                        for (final AnnotationDescription annotationDescription : typeVariable.getDeclaredAnnotations()) {
                            if (!annotationDescription.isSupportedOn("TYPE_PARAMETER") || !annotationTypes.add(annotationDescription.getAnnotationType())) {
                                return false;
                            }
                        }
                        return true;
                    }
                    
                    @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
                    public Boolean onGenericArray(final Generic genericArray) {
                        return this.isValid(genericArray) && genericArray.getComponentType().accept((Visitor<Boolean>)this);
                    }
                    
                    public Boolean onWildcard(final Generic wildcard) {
                        if (!this.isValid(wildcard)) {
                            return false;
                        }
                        final TypeList.Generic lowerBounds = wildcard.getLowerBounds();
                        return ((FilterableList<Generic, S>)(lowerBounds.isEmpty() ? wildcard.getUpperBounds() : lowerBounds)).getOnly().accept((Visitor<Boolean>)this);
                    }
                    
                    public Boolean onParameterizedType(final Generic parameterizedType) {
                        if (!this.isValid(parameterizedType)) {
                            return false;
                        }
                        final Generic ownerType = parameterizedType.getOwnerType();
                        if (ownerType != null && !ownerType.accept((Visitor<Boolean>)this)) {
                            return false;
                        }
                        for (final Generic typeArgument : parameterizedType.getTypeArguments()) {
                            if (!typeArgument.accept((Visitor<Boolean>)this)) {
                                return false;
                            }
                        }
                        return true;
                    }
                    
                    public Boolean onTypeVariable(final Generic typeVariable) {
                        return this.isValid(typeVariable);
                    }
                    
                    @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
                    public Boolean onNonGenericType(final Generic typeDescription) {
                        return this.isValid(typeDescription) && (!typeDescription.isArray() || typeDescription.getComponentType().accept((Visitor<Boolean>)this));
                    }
                    
                    private boolean isValid(final Generic typeDescription) {
                        final Set<TypeDescription> annotationTypes = new HashSet<TypeDescription>();
                        for (final AnnotationDescription annotationDescription : typeDescription.getDeclaredAnnotations()) {
                            if (!annotationDescription.isSupportedOn("TYPE_USE") || !annotationTypes.add(annotationDescription.getAnnotationType())) {
                                return false;
                            }
                        }
                        return true;
                    }
                }
            }
            
            public enum Reifying implements Visitor<Generic>
            {
                INITIATING {
                    public Generic onParameterizedType(final Generic parameterizedType) {
                        return parameterizedType;
                    }
                }, 
                INHERITING {
                    public Generic onParameterizedType(final Generic parameterizedType) {
                        return new OfParameterizedType.ForReifiedType(parameterizedType);
                    }
                };
                
                public Generic onGenericArray(final Generic genericArray) {
                    throw new IllegalArgumentException("Cannot reify a generic array: " + genericArray);
                }
                
                public Generic onWildcard(final Generic wildcard) {
                    throw new IllegalArgumentException("Cannot reify a wildcard: " + wildcard);
                }
                
                public Generic onTypeVariable(final Generic typeVariable) {
                    throw new IllegalArgumentException("Cannot reify a type variable: " + typeVariable);
                }
                
                public Generic onNonGenericType(final Generic typeDescription) {
                    final TypeDescription erasure = typeDescription.asErasure();
                    return erasure.isGenerified() ? new OfNonGenericType.ForReifiedErasure(erasure) : typeDescription;
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForSignatureVisitor implements Visitor<SignatureVisitor>
            {
                private static final int ONLY_CHARACTER = 0;
                protected final SignatureVisitor signatureVisitor;
                
                public ForSignatureVisitor(final SignatureVisitor signatureVisitor) {
                    this.signatureVisitor = signatureVisitor;
                }
                
                @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
                public SignatureVisitor onGenericArray(final Generic genericArray) {
                    genericArray.getComponentType().accept((Visitor<Object>)new ForSignatureVisitor(this.signatureVisitor.visitArrayType()));
                    return this.signatureVisitor;
                }
                
                public SignatureVisitor onWildcard(final Generic wildcard) {
                    throw new IllegalStateException("Unexpected wildcard: " + wildcard);
                }
                
                public SignatureVisitor onParameterizedType(final Generic parameterizedType) {
                    this.onOwnableType(parameterizedType);
                    this.signatureVisitor.visitEnd();
                    return this.signatureVisitor;
                }
                
                private void onOwnableType(final Generic ownableType) {
                    final Generic ownerType = ownableType.getOwnerType();
                    if (ownerType != null && ownerType.getSort().isParameterized()) {
                        this.onOwnableType(ownerType);
                        this.signatureVisitor.visitInnerClassType(ownableType.asErasure().getSimpleName());
                    }
                    else {
                        this.signatureVisitor.visitClassType(ownableType.asErasure().getInternalName());
                    }
                    for (final Generic typeArgument : ownableType.getTypeArguments()) {
                        typeArgument.accept((Visitor<Object>)new OfTypeArgument(this.signatureVisitor));
                    }
                }
                
                public SignatureVisitor onTypeVariable(final Generic typeVariable) {
                    this.signatureVisitor.visitTypeVariable(typeVariable.getSymbol());
                    return this.signatureVisitor;
                }
                
                @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
                public SignatureVisitor onNonGenericType(final Generic typeDescription) {
                    if (typeDescription.isArray()) {
                        typeDescription.getComponentType().accept((Visitor<Object>)new ForSignatureVisitor(this.signatureVisitor.visitArrayType()));
                    }
                    else if (typeDescription.isPrimitive()) {
                        this.signatureVisitor.visitBaseType(typeDescription.asErasure().getDescriptor().charAt(0));
                    }
                    else {
                        this.signatureVisitor.visitClassType(typeDescription.asErasure().getInternalName());
                        this.signatureVisitor.visitEnd();
                    }
                    return this.signatureVisitor;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.signatureVisitor.equals(((ForSignatureVisitor)o).signatureVisitor));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.signatureVisitor.hashCode();
                }
                
                protected static class OfTypeArgument extends ForSignatureVisitor
                {
                    protected OfTypeArgument(final SignatureVisitor signatureVisitor) {
                        super(signatureVisitor);
                    }
                    
                    @Override
                    public SignatureVisitor onWildcard(final Generic wildcard) {
                        final TypeList.Generic upperBounds = wildcard.getUpperBounds();
                        final TypeList.Generic lowerBounds = wildcard.getLowerBounds();
                        if (lowerBounds.isEmpty() && ((FilterableList<Generic, S>)upperBounds).getOnly().represents(Object.class)) {
                            this.signatureVisitor.visitTypeArgument();
                        }
                        else if (!lowerBounds.isEmpty()) {
                            ((FilterableList<Generic, S>)lowerBounds).getOnly().accept((Visitor<Object>)new ForSignatureVisitor(this.signatureVisitor.visitTypeArgument('-')));
                        }
                        else {
                            ((FilterableList<Generic, S>)upperBounds).getOnly().accept((Visitor<Object>)new ForSignatureVisitor(this.signatureVisitor.visitTypeArgument('+')));
                        }
                        return this.signatureVisitor;
                    }
                    
                    @Override
                    public SignatureVisitor onGenericArray(final Generic genericArray) {
                        genericArray.accept((Visitor<Object>)new ForSignatureVisitor(this.signatureVisitor.visitTypeArgument('=')));
                        return this.signatureVisitor;
                    }
                    
                    @Override
                    public SignatureVisitor onParameterizedType(final Generic parameterizedType) {
                        parameterizedType.accept((Visitor<Object>)new ForSignatureVisitor(this.signatureVisitor.visitTypeArgument('=')));
                        return this.signatureVisitor;
                    }
                    
                    @Override
                    public SignatureVisitor onTypeVariable(final Generic typeVariable) {
                        typeVariable.accept((Visitor<Object>)new ForSignatureVisitor(this.signatureVisitor.visitTypeArgument('=')));
                        return this.signatureVisitor;
                    }
                    
                    @Override
                    public SignatureVisitor onNonGenericType(final Generic typeDescription) {
                        typeDescription.accept((Visitor<Object>)new ForSignatureVisitor(this.signatureVisitor.visitTypeArgument('=')));
                        return this.signatureVisitor;
                    }
                }
            }
            
            public abstract static class Substitutor implements Visitor<Generic>
            {
                public Generic onParameterizedType(final Generic parameterizedType) {
                    final Generic ownerType = parameterizedType.getOwnerType();
                    List<Generic> typeArguments;
                    if (TypeDescription.AbstractBase.RAW_TYPES) {
                        typeArguments = Collections.emptyList();
                    }
                    else {
                        typeArguments = new ArrayList<Generic>(parameterizedType.getTypeArguments().size());
                        for (final Generic typeArgument : parameterizedType.getTypeArguments()) {
                            typeArguments.add(typeArgument.accept((Visitor<Generic>)this));
                        }
                    }
                    return new OfParameterizedType.Latent(parameterizedType.asRawType().accept((Visitor<Generic>)this).asErasure(), (ownerType == null) ? Generic.UNDEFINED : ownerType.accept((Visitor<Generic>)this), typeArguments, parameterizedType);
                }
                
                @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
                public Generic onGenericArray(final Generic genericArray) {
                    return new OfGenericArray.Latent(genericArray.getComponentType().accept((Visitor<Generic>)this), genericArray);
                }
                
                public Generic onWildcard(final Generic wildcard) {
                    return new OfWildcardType.Latent(wildcard.getUpperBounds().accept(this), wildcard.getLowerBounds().accept(this), wildcard);
                }
                
                @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
                public Generic onNonGenericType(final Generic typeDescription) {
                    return typeDescription.isArray() ? new OfGenericArray.Latent(typeDescription.getComponentType().accept((Visitor<Generic>)this), typeDescription) : this.onSimpleType(typeDescription);
                }
                
                protected abstract Generic onSimpleType(final Generic p0);
                
                public abstract static class WithoutTypeSubstitution extends Substitutor
                {
                    @Override
                    public Generic onNonGenericType(final Generic typeDescription) {
                        return typeDescription;
                    }
                    
                    @Override
                    protected Generic onSimpleType(final Generic typeDescription) {
                        return typeDescription;
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForAttachment extends Substitutor
                {
                    private final TypeDescription declaringType;
                    private final TypeVariableSource typeVariableSource;
                    
                    protected ForAttachment(final TypeDefinition declaringType, final TypeVariableSource typeVariableSource) {
                        this(declaringType.asErasure(), typeVariableSource);
                    }
                    
                    protected ForAttachment(final TypeDescription declaringType, final TypeVariableSource typeVariableSource) {
                        this.declaringType = declaringType;
                        this.typeVariableSource = typeVariableSource;
                    }
                    
                    public static ForAttachment of(final TypeDescription typeDescription) {
                        return new ForAttachment(typeDescription, typeDescription);
                    }
                    
                    @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming declaring type for type member.")
                    public static ForAttachment of(final FieldDescription fieldDescription) {
                        return new ForAttachment(fieldDescription.getDeclaringType(), fieldDescription.getDeclaringType().asErasure());
                    }
                    
                    public static ForAttachment of(final MethodDescription methodDescription) {
                        return new ForAttachment(methodDescription.getDeclaringType(), methodDescription);
                    }
                    
                    public static ForAttachment of(final ParameterDescription parameterDescription) {
                        return new ForAttachment(parameterDescription.getDeclaringMethod().getDeclaringType(), parameterDescription.getDeclaringMethod());
                    }
                    
                    public static ForAttachment of(final RecordComponentDescription recordComponentDescription) {
                        return new ForAttachment(recordComponentDescription.getDeclaringType(), recordComponentDescription.getDeclaringType().asErasure());
                    }
                    
                    public Generic onTypeVariable(final Generic typeVariable) {
                        return new OfTypeVariable.WithAnnotationOverlay(this.typeVariableSource.findExpectedVariable(typeVariable.getSymbol()), typeVariable);
                    }
                    
                    @Override
                    protected Generic onSimpleType(final Generic typeDescription) {
                        return typeDescription.represents(TargetType.class) ? new OfNonGenericType.Latent(this.declaringType, typeDescription) : typeDescription;
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.declaringType.equals(((ForAttachment)o).declaringType) && this.typeVariableSource.equals(((ForAttachment)o).typeVariableSource));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.declaringType.hashCode()) * 31 + this.typeVariableSource.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForDetachment extends Substitutor
                {
                    private final ElementMatcher<? super TypeDescription> typeMatcher;
                    
                    public ForDetachment(final ElementMatcher<? super TypeDescription> typeMatcher) {
                        this.typeMatcher = typeMatcher;
                    }
                    
                    public static Visitor<Generic> of(final TypeDefinition typeDefinition) {
                        return new ForDetachment(ElementMatchers.is(typeDefinition));
                    }
                    
                    public Generic onTypeVariable(final Generic typeVariable) {
                        return new OfTypeVariable.Symbolic(typeVariable.getSymbol(), typeVariable);
                    }
                    
                    @Override
                    protected Generic onSimpleType(final Generic typeDescription) {
                        return this.typeMatcher.matches(typeDescription.asErasure()) ? new OfNonGenericType.Latent(TargetType.DESCRIPTION, typeDescription.getOwnerType(), typeDescription) : typeDescription;
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.typeMatcher.equals(((ForDetachment)o).typeMatcher));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.typeMatcher.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForTypeVariableBinding extends WithoutTypeSubstitution
                {
                    private final Generic parameterizedType;
                    
                    protected ForTypeVariableBinding(final Generic parameterizedType) {
                        this.parameterizedType = parameterizedType;
                    }
                    
                    public Generic onTypeVariable(final Generic typeVariable) {
                        return typeVariable.getTypeVariableSource().accept((TypeVariableSource.Visitor<Generic>)new TypeVariableSubstitutor(typeVariable));
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.parameterizedType.equals(((ForTypeVariableBinding)o).parameterizedType));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.parameterizedType.hashCode();
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                    protected class TypeVariableSubstitutor implements TypeVariableSource.Visitor<Generic>
                    {
                        private final Generic typeVariable;
                        final /* synthetic */ ForTypeVariableBinding this$0;
                        
                        protected TypeVariableSubstitutor(final Generic typeVariable) {
                            this.typeVariable = typeVariable;
                        }
                        
                        public Generic onType(final TypeDescription typeDescription) {
                            final Generic typeArgument = ForTypeVariableBinding.this.parameterizedType.findBindingOf(this.typeVariable);
                            return (typeArgument == null) ? this.typeVariable.asRawType() : typeArgument;
                        }
                        
                        public Generic onMethod(final MethodDescription.InDefinedShape methodDescription) {
                            return new RetainedMethodTypeVariable(this.typeVariable);
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return this == o || (o != null && this.getClass() == o.getClass() && this.typeVariable.equals(((TypeVariableSubstitutor)o).typeVariable) && ForTypeVariableBinding.this.equals(((TypeVariableSubstitutor)o).this$0));
                        }
                        
                        @Override
                        public int hashCode() {
                            return (this.getClass().hashCode() * 31 + this.typeVariable.hashCode()) * 31 + ForTypeVariableBinding.this.hashCode();
                        }
                    }
                    
                    protected class RetainedMethodTypeVariable extends OfTypeVariable
                    {
                        private final Generic typeVariable;
                        
                        protected RetainedMethodTypeVariable(final Generic typeVariable) {
                            this.typeVariable = typeVariable;
                        }
                        
                        public TypeList.Generic getUpperBounds() {
                            return this.typeVariable.getUpperBounds().accept(ForTypeVariableBinding.this);
                        }
                        
                        public TypeVariableSource getTypeVariableSource() {
                            return this.typeVariable.getTypeVariableSource();
                        }
                        
                        public String getSymbol() {
                            return this.typeVariable.getSymbol();
                        }
                        
                        public AnnotationList getDeclaredAnnotations() {
                            return this.typeVariable.getDeclaredAnnotations();
                        }
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForTokenNormalization extends Substitutor
                {
                    private final TypeDescription typeDescription;
                    
                    public ForTokenNormalization(final TypeDescription typeDescription) {
                        this.typeDescription = typeDescription;
                    }
                    
                    @Override
                    protected Generic onSimpleType(final Generic typeDescription) {
                        return typeDescription.represents(TargetType.class) ? new OfNonGenericType.Latent(this.typeDescription, typeDescription) : typeDescription;
                    }
                    
                    public Generic onTypeVariable(final Generic typeVariable) {
                        return new OfTypeVariable.Symbolic(typeVariable.getSymbol(), typeVariable);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((ForTokenNormalization)o).typeDescription));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForReplacement extends Substitutor
                {
                    private final TypeDescription typeDescription;
                    
                    public ForReplacement(final TypeDescription typeDescription) {
                        this.typeDescription = typeDescription;
                    }
                    
                    public Generic onTypeVariable(final Generic typeVariable) {
                        return typeVariable;
                    }
                    
                    @Override
                    protected Generic onSimpleType(final Generic typeDescription) {
                        return typeDescription.asErasure().equals(this.typeDescription) ? new OfNonGenericType.Latent(this.typeDescription, typeDescription) : typeDescription;
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((ForReplacement)o).typeDescription));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
                    }
                }
            }
            
            public static class ForRawType implements Visitor<Generic>
            {
                private final TypeDescription declaringType;
                
                public ForRawType(final TypeDescription declaringType) {
                    this.declaringType = declaringType;
                }
                
                public Generic onGenericArray(final Generic genericArray) {
                    return this.declaringType.isGenerified() ? new OfNonGenericType.Latent(genericArray.asErasure(), genericArray) : genericArray;
                }
                
                public Generic onWildcard(final Generic wildcard) {
                    throw new IllegalStateException("Did not expect wildcard on top-level: " + wildcard);
                }
                
                public Generic onParameterizedType(final Generic parameterizedType) {
                    return this.declaringType.isGenerified() ? new OfNonGenericType.Latent(parameterizedType.asErasure(), parameterizedType) : parameterizedType;
                }
                
                public Generic onTypeVariable(final Generic typeVariable) {
                    return this.declaringType.isGenerified() ? new OfNonGenericType.Latent(typeVariable.asErasure(), typeVariable) : typeVariable;
                }
                
                public Generic onNonGenericType(final Generic typeDescription) {
                    return typeDescription;
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Reducing implements Visitor<TypeDescription>
            {
                private final TypeDescription declaringType;
                private final List<? extends TypeVariableToken> typeVariableTokens;
                
                public Reducing(final TypeDescription declaringType, final TypeVariableToken... typeVariableToken) {
                    this(declaringType, Arrays.asList((TypeVariableToken[])typeVariableToken));
                }
                
                public Reducing(final TypeDescription declaringType, final List<? extends TypeVariableToken> typeVariableTokens) {
                    this.declaringType = declaringType;
                    this.typeVariableTokens = typeVariableTokens;
                }
                
                @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
                public TypeDescription onGenericArray(final Generic genericArray) {
                    Generic targetType = genericArray;
                    int arity = 0;
                    do {
                        targetType = targetType.getComponentType();
                        ++arity;
                    } while (targetType.isArray());
                    if (targetType.getSort().isTypeVariable()) {
                        for (final TypeVariableToken typeVariableToken : this.typeVariableTokens) {
                            if (targetType.getSymbol().equals(typeVariableToken.getSymbol())) {
                                return ArrayProjection.of(typeVariableToken.getBounds().get(0).accept((Visitor<TypeDescription>)this), arity);
                            }
                        }
                        return TargetType.resolve(ArrayProjection.of(this.declaringType.findExpectedVariable(targetType.getSymbol()).asErasure(), arity), this.declaringType);
                    }
                    return TargetType.resolve(genericArray.asErasure(), this.declaringType);
                }
                
                public TypeDescription onWildcard(final Generic wildcard) {
                    throw new IllegalStateException("A wildcard cannot be a top-level type: " + wildcard);
                }
                
                public TypeDescription onParameterizedType(final Generic parameterizedType) {
                    return TargetType.resolve(parameterizedType.asErasure(), this.declaringType);
                }
                
                public TypeDescription onTypeVariable(final Generic typeVariable) {
                    for (final TypeVariableToken typeVariableToken : this.typeVariableTokens) {
                        if (typeVariable.getSymbol().equals(typeVariableToken.getSymbol())) {
                            return typeVariableToken.getBounds().get(0).accept((Visitor<TypeDescription>)this);
                        }
                    }
                    return TargetType.resolve(this.declaringType.findExpectedVariable(typeVariable.getSymbol()).asErasure(), this.declaringType);
                }
                
                public TypeDescription onNonGenericType(final Generic typeDescription) {
                    return TargetType.resolve(typeDescription.asErasure(), this.declaringType);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.declaringType.equals(((Reducing)o).declaringType) && this.typeVariableTokens.equals(((Reducing)o).typeVariableTokens));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.declaringType.hashCode()) * 31 + this.typeVariableTokens.hashCode();
                }
            }
        }
        
        public interface AnnotationReader
        {
            AnnotatedElement resolve();
            
            AnnotationList asList();
            
            AnnotationReader ofWildcardUpperBoundType(final int p0);
            
            AnnotationReader ofWildcardLowerBoundType(final int p0);
            
            AnnotationReader ofTypeVariableBoundType(final int p0);
            
            AnnotationReader ofTypeArgument(final int p0);
            
            AnnotationReader ofOwnerType();
            
            AnnotationReader ofOuterClass();
            
            AnnotationReader ofComponentType();
            
            public enum NoOp implements AnnotationReader, AnnotatedElement
            {
                INSTANCE;
                
                public AnnotatedElement resolve() {
                    return this;
                }
                
                public AnnotationList asList() {
                    return new AnnotationList.Empty();
                }
                
                public AnnotationReader ofWildcardUpperBoundType(final int index) {
                    return this;
                }
                
                public AnnotationReader ofWildcardLowerBoundType(final int index) {
                    return this;
                }
                
                public AnnotationReader ofTypeVariableBoundType(final int index) {
                    return this;
                }
                
                public AnnotationReader ofTypeArgument(final int index) {
                    return this;
                }
                
                public AnnotationReader ofOwnerType() {
                    return this;
                }
                
                public AnnotationReader ofOuterClass() {
                    return this;
                }
                
                public AnnotationReader ofComponentType() {
                    return this;
                }
                
                public boolean isAnnotationPresent(final Class<? extends Annotation> annotationClass) {
                    throw new IllegalStateException("Cannot resolve annotations for no-op reader: " + this);
                }
                
                public <T extends Annotation> T getAnnotation(final Class<T> annotationClass) {
                    throw new IllegalStateException("Cannot resolve annotations for no-op reader: " + this);
                }
                
                public Annotation[] getAnnotations() {
                    throw new IllegalStateException("Cannot resolve annotations for no-op reader: " + this);
                }
                
                public Annotation[] getDeclaredAnnotations() {
                    return new Annotation[0];
                }
            }
            
            public abstract static class Delegator implements AnnotationReader
            {
                private static final boolean ACCESS_CONTROLLER;
                
                @AccessControllerPlugin.Enhance
                static <T> T doPrivileged(final PrivilegedAction<T> action) {
                    if (Delegator.ACCESS_CONTROLLER) {
                        return AccessController.doPrivileged(action);
                    }
                    return action.run();
                }
                
                public AnnotationReader ofWildcardUpperBoundType(final int index) {
                    return new ForWildcardUpperBoundType(this, index);
                }
                
                public AnnotationReader ofWildcardLowerBoundType(final int index) {
                    return new ForWildcardLowerBoundType(this, index);
                }
                
                public AnnotationReader ofTypeVariableBoundType(final int index) {
                    return new ForTypeVariableBoundType(this, index);
                }
                
                public AnnotationReader ofTypeArgument(final int index) {
                    return new ForTypeArgument(this, index);
                }
                
                public AnnotationReader ofOwnerType() {
                    return new ForOwnerType(this);
                }
                
                public AnnotationReader ofOuterClass() {
                    return new ForOwnerType(this);
                }
                
                public AnnotationReader ofComponentType() {
                    return new ForComponentType(this);
                }
                
                public AnnotationList asList() {
                    return new AnnotationList.ForLoadedAnnotations(this.resolve().getDeclaredAnnotations());
                }
                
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
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class Simple extends Delegator
                {
                    private final AnnotatedElement annotatedElement;
                    
                    public Simple(final AnnotatedElement annotatedElement) {
                        this.annotatedElement = annotatedElement;
                    }
                    
                    public AnnotatedElement resolve() {
                        return this.annotatedElement;
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.annotatedElement.equals(((Simple)o).annotatedElement));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.annotatedElement.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected abstract static class Chained extends Delegator
                {
                    protected final AnnotationReader annotationReader;
                    
                    protected Chained(final AnnotationReader annotationReader) {
                        this.annotationReader = annotationReader;
                    }
                    
                    public AnnotatedElement resolve() {
                        return this.resolve(this.annotationReader.resolve());
                    }
                    
                    protected abstract AnnotatedElement resolve(final AnnotatedElement p0);
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.annotationReader.equals(((Chained)o).annotationReader));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.annotationReader.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForLoadedTypeVariable extends Delegator
                {
                    private final TypeVariable<?> typeVariable;
                    
                    public ForLoadedTypeVariable(final TypeVariable<?> typeVariable) {
                        this.typeVariable = typeVariable;
                    }
                    
                    @SuppressFBWarnings(value = { "BC_VACUOUS_INSTANCEOF" }, justification = "Cast is required for JVMs before Java 8.")
                    public AnnotatedElement resolve() {
                        return (this.typeVariable instanceof AnnotatedElement) ? this.typeVariable : NoOp.INSTANCE;
                    }
                    
                    @Override
                    public AnnotationReader ofTypeVariableBoundType(final int index) {
                        return new ForTypeVariableBoundType.OfFormalTypeVariable(this.typeVariable, index);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.typeVariable.equals(((ForLoadedTypeVariable)o).typeVariable));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.typeVariable.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                public static class ForLoadedSuperClass extends Delegator
                {
                    private final Class<?> type;
                    
                    public ForLoadedSuperClass(final Class<?> type) {
                        this.type = type;
                    }
                    
                    public AnnotatedElement resolve() {
                        final AnnotatedElement element = ForLoadedType.DISPATCHER.getAnnotatedSuperclass(this.type);
                        return (element == null) ? NoOp.INSTANCE : element;
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.type.equals(((ForLoadedSuperClass)o).type));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.type.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                public static class ForLoadedInterface extends Delegator
                {
                    private final Class<?> type;
                    private final int index;
                    
                    public ForLoadedInterface(final Class<?> type, final int index) {
                        this.type = type;
                        this.index = index;
                    }
                    
                    public AnnotatedElement resolve() {
                        final AnnotatedElement[] element = ForLoadedType.DISPATCHER.getAnnotatedInterfaces(this.type);
                        return (element.length == 0) ? NoOp.INSTANCE : element[this.index];
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.index == ((ForLoadedInterface)o).index && this.type.equals(((ForLoadedInterface)o).type));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.type.hashCode()) * 31 + this.index;
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                public static class ForLoadedField extends Delegator
                {
                    protected static final Dispatcher DISPATCHER;
                    private final Field field;
                    
                    public ForLoadedField(final Field field) {
                        this.field = field;
                    }
                    
                    public AnnotatedElement resolve() {
                        final AnnotatedElement element = ForLoadedField.DISPATCHER.getAnnotatedType(this.field);
                        return (element == null) ? NoOp.INSTANCE : element;
                    }
                    
                    static {
                        DISPATCHER = Delegator.doPrivileged((PrivilegedAction<Dispatcher>)JavaDispatcher.of((Class<T>)Dispatcher.class));
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.field.equals(((ForLoadedField)o).field));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.field.hashCode();
                    }
                    
                    @JavaDispatcher.Proxied("java.lang.reflect.Field")
                    protected interface Dispatcher
                    {
                        @MaybeNull
                        @JavaDispatcher.Defaults
                        @JavaDispatcher.Proxied("getAnnotatedType")
                        AnnotatedElement getAnnotatedType(final Field p0);
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                public static class ForLoadedMethodReturnType extends Delegator
                {
                    protected static final Dispatcher DISPATCHER;
                    private final Method method;
                    
                    public ForLoadedMethodReturnType(final Method method) {
                        this.method = method;
                    }
                    
                    public AnnotatedElement resolve() {
                        final AnnotatedElement element = ForLoadedMethodReturnType.DISPATCHER.getAnnotatedReturnType(this.method);
                        return (element == null) ? NoOp.INSTANCE : element;
                    }
                    
                    static {
                        DISPATCHER = Delegator.doPrivileged((PrivilegedAction<Dispatcher>)JavaDispatcher.of((Class<T>)Dispatcher.class));
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.method.equals(((ForLoadedMethodReturnType)o).method));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.method.hashCode();
                    }
                    
                    @JavaDispatcher.Proxied("java.lang.reflect.Method")
                    protected interface Dispatcher
                    {
                        @MaybeNull
                        @JavaDispatcher.Defaults
                        @JavaDispatcher.Proxied("getAnnotatedReturnType")
                        AnnotatedElement getAnnotatedReturnType(final Method p0);
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                public static class ForLoadedExecutableParameterType extends Delegator
                {
                    protected static final Dispatcher DISPATCHER;
                    private final AccessibleObject executable;
                    private final int index;
                    
                    public ForLoadedExecutableParameterType(final AccessibleObject executable, final int index) {
                        this.executable = executable;
                        this.index = index;
                    }
                    
                    public AnnotatedElement resolve() {
                        final AnnotatedElement[] element = ForLoadedExecutableParameterType.DISPATCHER.getAnnotatedParameterTypes(this.executable);
                        return (element.length == 0) ? NoOp.INSTANCE : element[this.index];
                    }
                    
                    static {
                        DISPATCHER = Delegator.doPrivileged((PrivilegedAction<Dispatcher>)JavaDispatcher.of((Class<T>)Dispatcher.class));
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.index == ((ForLoadedExecutableParameterType)o).index && this.executable.equals(((ForLoadedExecutableParameterType)o).executable));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.executable.hashCode()) * 31 + this.index;
                    }
                    
                    @JavaDispatcher.Proxied("java.lang.reflect.Executable")
                    protected interface Dispatcher
                    {
                        @JavaDispatcher.Defaults
                        @JavaDispatcher.Proxied("getAnnotatedParameterTypes")
                        AnnotatedElement[] getAnnotatedParameterTypes(final Object p0);
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                public static class ForLoadedExecutableExceptionType extends Delegator
                {
                    protected static final Dispatcher DISPATCHER;
                    private final AccessibleObject executable;
                    private final int index;
                    
                    public ForLoadedExecutableExceptionType(final AccessibleObject executable, final int index) {
                        this.executable = executable;
                        this.index = index;
                    }
                    
                    public AnnotatedElement resolve() {
                        final AnnotatedElement[] element = ForLoadedExecutableExceptionType.DISPATCHER.getAnnotatedExceptionTypes(this.executable);
                        return (element.length == 0) ? NoOp.INSTANCE : element[this.index];
                    }
                    
                    static {
                        DISPATCHER = Delegator.doPrivileged((PrivilegedAction<Dispatcher>)JavaDispatcher.of((Class<T>)Dispatcher.class));
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.index == ((ForLoadedExecutableExceptionType)o).index && this.executable.equals(((ForLoadedExecutableExceptionType)o).executable));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.executable.hashCode()) * 31 + this.index;
                    }
                    
                    @JavaDispatcher.Proxied("java.lang.reflect.Executable")
                    protected interface Dispatcher
                    {
                        @JavaDispatcher.Defaults
                        @JavaDispatcher.Proxied("getAnnotatedExceptionTypes")
                        AnnotatedElement[] getAnnotatedExceptionTypes(final Object p0);
                    }
                }
                
                public static class ForLoadedRecordComponent extends Delegator
                {
                    private final Object recordComponent;
                    
                    public ForLoadedRecordComponent(final Object recordComponent) {
                        this.recordComponent = recordComponent;
                    }
                    
                    public AnnotatedElement resolve() {
                        return RecordComponentDescription.ForLoadedRecordComponent.RECORD_COMPONENT.getAnnotatedType(this.recordComponent);
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForWildcardUpperBoundType extends Chained
            {
                private static final AnnotatedWildcardType ANNOTATED_WILDCARD_TYPE;
                private final int index;
                
                protected ForWildcardUpperBoundType(final AnnotationReader annotationReader, final int index) {
                    super(annotationReader);
                    this.index = index;
                }
                
                @Override
                protected AnnotatedElement resolve(final AnnotatedElement annotatedElement) {
                    if (!ForWildcardUpperBoundType.ANNOTATED_WILDCARD_TYPE.isInstance(annotatedElement)) {
                        return NoOp.INSTANCE;
                    }
                    try {
                        final AnnotatedElement[] annotatedUpperBound = ForWildcardUpperBoundType.ANNOTATED_WILDCARD_TYPE.getAnnotatedUpperBounds(annotatedElement);
                        return (annotatedUpperBound.length == 0) ? NoOp.INSTANCE : annotatedUpperBound[this.index];
                    }
                    catch (final ClassCastException ignored) {
                        return NoOp.INSTANCE;
                    }
                }
                
                static {
                    ANNOTATED_WILDCARD_TYPE = Delegator.doPrivileged((PrivilegedAction<AnnotatedWildcardType>)JavaDispatcher.of((Class<T>)AnnotatedWildcardType.class));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.index == ((ForWildcardUpperBoundType)o).index));
                }
                
                @Override
                public int hashCode() {
                    return super.hashCode() * 31 + this.index;
                }
                
                @JavaDispatcher.Proxied("java.lang.reflect.AnnotatedWildcardType")
                protected interface AnnotatedWildcardType
                {
                    @JavaDispatcher.Instance
                    @JavaDispatcher.Proxied("isInstance")
                    boolean isInstance(final AnnotatedElement p0);
                    
                    @JavaDispatcher.Proxied("getAnnotatedUpperBounds")
                    AnnotatedElement[] getAnnotatedUpperBounds(final AnnotatedElement p0);
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForWildcardLowerBoundType extends Chained
            {
                private static final AnnotatedWildcardType ANNOTATED_WILDCARD_TYPE;
                private final int index;
                
                protected ForWildcardLowerBoundType(final AnnotationReader annotationReader, final int index) {
                    super(annotationReader);
                    this.index = index;
                }
                
                @Override
                protected AnnotatedElement resolve(final AnnotatedElement annotatedElement) {
                    if (!ForWildcardLowerBoundType.ANNOTATED_WILDCARD_TYPE.isInstance(annotatedElement)) {
                        return NoOp.INSTANCE;
                    }
                    try {
                        return ForWildcardLowerBoundType.ANNOTATED_WILDCARD_TYPE.getAnnotatedLowerBounds(annotatedElement)[this.index];
                    }
                    catch (final ClassCastException ignored) {
                        return NoOp.INSTANCE;
                    }
                }
                
                static {
                    ANNOTATED_WILDCARD_TYPE = Delegator.doPrivileged((PrivilegedAction<AnnotatedWildcardType>)JavaDispatcher.of((Class<T>)AnnotatedWildcardType.class));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.index == ((ForWildcardLowerBoundType)o).index));
                }
                
                @Override
                public int hashCode() {
                    return super.hashCode() * 31 + this.index;
                }
                
                @JavaDispatcher.Proxied("java.lang.reflect.AnnotatedWildcardType")
                protected interface AnnotatedWildcardType
                {
                    @JavaDispatcher.Instance
                    @JavaDispatcher.Proxied("isInstance")
                    boolean isInstance(final AnnotatedElement p0);
                    
                    @JavaDispatcher.Proxied("getAnnotatedLowerBounds")
                    AnnotatedElement[] getAnnotatedLowerBounds(final AnnotatedElement p0);
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForTypeVariableBoundType extends Chained
            {
                private static final AnnotatedTypeVariable ANNOTATED_TYPE_VARIABLE;
                private final int index;
                
                protected ForTypeVariableBoundType(final AnnotationReader annotationReader, final int index) {
                    super(annotationReader);
                    this.index = index;
                }
                
                @Override
                protected AnnotatedElement resolve(final AnnotatedElement annotatedElement) {
                    if (!ForTypeVariableBoundType.ANNOTATED_TYPE_VARIABLE.isInstance(annotatedElement)) {
                        return NoOp.INSTANCE;
                    }
                    try {
                        return ForTypeVariableBoundType.ANNOTATED_TYPE_VARIABLE.getAnnotatedBounds(annotatedElement)[this.index];
                    }
                    catch (final ClassCastException ignored) {
                        return NoOp.INSTANCE;
                    }
                }
                
                static {
                    ANNOTATED_TYPE_VARIABLE = Delegator.doPrivileged((PrivilegedAction<AnnotatedTypeVariable>)JavaDispatcher.of((Class<T>)AnnotatedTypeVariable.class));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.index == ((ForTypeVariableBoundType)o).index));
                }
                
                @Override
                public int hashCode() {
                    return super.hashCode() * 31 + this.index;
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected static class OfFormalTypeVariable extends Delegator
                {
                    private static final FormalTypeVariable TYPE_VARIABLE;
                    private final TypeVariable<?> typeVariable;
                    private final int index;
                    
                    protected OfFormalTypeVariable(final TypeVariable<?> typeVariable, final int index) {
                        this.typeVariable = typeVariable;
                        this.index = index;
                    }
                    
                    public AnnotatedElement resolve() {
                        try {
                            final AnnotatedElement[] annotatedBound = OfFormalTypeVariable.TYPE_VARIABLE.getAnnotatedBounds(this.typeVariable);
                            return (annotatedBound.length == 0) ? NoOp.INSTANCE : annotatedBound[this.index];
                        }
                        catch (final ClassCastException ignored) {
                            return NoOp.INSTANCE;
                        }
                    }
                    
                    static {
                        TYPE_VARIABLE = Delegator.doPrivileged((PrivilegedAction<FormalTypeVariable>)JavaDispatcher.of((Class<T>)FormalTypeVariable.class));
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.index == ((OfFormalTypeVariable)o).index && this.typeVariable.equals(((OfFormalTypeVariable)o).typeVariable));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.typeVariable.hashCode()) * 31 + this.index;
                    }
                    
                    @JavaDispatcher.Proxied("java.lang.reflect.TypeVariable")
                    protected interface FormalTypeVariable
                    {
                        @JavaDispatcher.Defaults
                        @JavaDispatcher.Proxied("getAnnotatedBounds")
                        AnnotatedElement[] getAnnotatedBounds(final Object p0);
                    }
                }
                
                @JavaDispatcher.Proxied("java.lang.reflect.AnnotatedTypeVariable")
                protected interface AnnotatedTypeVariable
                {
                    @JavaDispatcher.Instance
                    @JavaDispatcher.Proxied("isInstance")
                    boolean isInstance(final AnnotatedElement p0);
                    
                    @JavaDispatcher.Proxied("getAnnotatedBounds")
                    AnnotatedElement[] getAnnotatedBounds(final AnnotatedElement p0);
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForTypeArgument extends Chained
            {
                private static final AnnotatedParameterizedType ANNOTATED_PARAMETERIZED_TYPE;
                private final int index;
                
                protected ForTypeArgument(final AnnotationReader annotationReader, final int index) {
                    super(annotationReader);
                    this.index = index;
                }
                
                @Override
                protected AnnotatedElement resolve(final AnnotatedElement annotatedElement) {
                    if (!ForTypeArgument.ANNOTATED_PARAMETERIZED_TYPE.isInstance(annotatedElement)) {
                        return NoOp.INSTANCE;
                    }
                    try {
                        return ForTypeArgument.ANNOTATED_PARAMETERIZED_TYPE.getAnnotatedActualTypeArguments(annotatedElement)[this.index];
                    }
                    catch (final ClassCastException ignored) {
                        return NoOp.INSTANCE;
                    }
                }
                
                static {
                    ANNOTATED_PARAMETERIZED_TYPE = Delegator.doPrivileged((PrivilegedAction<AnnotatedParameterizedType>)JavaDispatcher.of((Class<T>)AnnotatedParameterizedType.class));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.index == ((ForTypeArgument)o).index));
                }
                
                @Override
                public int hashCode() {
                    return super.hashCode() * 31 + this.index;
                }
                
                @JavaDispatcher.Proxied("java.lang.reflect.AnnotatedParameterizedType")
                protected interface AnnotatedParameterizedType
                {
                    @JavaDispatcher.Instance
                    @JavaDispatcher.Proxied("isInstance")
                    boolean isInstance(final AnnotatedElement p0);
                    
                    @JavaDispatcher.Proxied("getAnnotatedActualTypeArguments")
                    AnnotatedElement[] getAnnotatedActualTypeArguments(final AnnotatedElement p0);
                }
            }
            
            public static class ForComponentType extends Chained
            {
                private static final AnnotatedParameterizedType ANNOTATED_PARAMETERIZED_TYPE;
                
                protected ForComponentType(final AnnotationReader annotationReader) {
                    super(annotationReader);
                }
                
                @Override
                protected AnnotatedElement resolve(final AnnotatedElement annotatedElement) {
                    if (!ForComponentType.ANNOTATED_PARAMETERIZED_TYPE.isInstance(annotatedElement)) {
                        return NoOp.INSTANCE;
                    }
                    try {
                        return ForComponentType.ANNOTATED_PARAMETERIZED_TYPE.getAnnotatedGenericComponentType(annotatedElement);
                    }
                    catch (final ClassCastException ignored) {
                        return NoOp.INSTANCE;
                    }
                }
                
                static {
                    ANNOTATED_PARAMETERIZED_TYPE = Delegator.doPrivileged((PrivilegedAction<AnnotatedParameterizedType>)JavaDispatcher.of((Class<T>)AnnotatedParameterizedType.class));
                }
                
                @JavaDispatcher.Proxied("java.lang.reflect.AnnotatedArrayType")
                protected interface AnnotatedParameterizedType
                {
                    @JavaDispatcher.Instance
                    @JavaDispatcher.Proxied("isInstance")
                    boolean isInstance(final AnnotatedElement p0);
                    
                    @JavaDispatcher.Proxied("getAnnotatedGenericComponentType")
                    AnnotatedElement getAnnotatedGenericComponentType(final AnnotatedElement p0);
                }
            }
            
            public static class ForOwnerType extends Chained
            {
                private static final AnnotatedType ANNOTATED_TYPE;
                
                protected ForOwnerType(final AnnotationReader annotationReader) {
                    super(annotationReader);
                }
                
                @Override
                protected AnnotatedElement resolve(final AnnotatedElement annotatedElement) {
                    try {
                        final AnnotatedElement annotatedOwnerType = ForOwnerType.ANNOTATED_TYPE.getAnnotatedOwnerType(annotatedElement);
                        return (annotatedOwnerType == null) ? NoOp.INSTANCE : annotatedOwnerType;
                    }
                    catch (final ClassCastException ignored) {
                        return NoOp.INSTANCE;
                    }
                }
                
                static {
                    ANNOTATED_TYPE = Delegator.doPrivileged((PrivilegedAction<AnnotatedType>)JavaDispatcher.of((Class<T>)AnnotatedType.class));
                }
                
                @JavaDispatcher.Proxied("java.lang.reflect.AnnotatedType")
                protected interface AnnotatedType
                {
                    @MaybeNull
                    @JavaDispatcher.Defaults
                    @JavaDispatcher.Proxied("getAnnotatedOwnerType")
                    AnnotatedElement getAnnotatedOwnerType(final AnnotatedElement p0);
                }
            }
        }
    }
    
    public abstract static class AbstractBase extends TypeVariableSource.AbstractBase implements TypeDescription
    {
        public static final boolean RAW_TYPES;
        private transient /* synthetic */ int hashCode;
        private static final boolean ACCESS_CONTROLLER;
        
        @AccessControllerPlugin.Enhance
        private static <T> T doPrivileged(final PrivilegedAction<T> action) {
            if (AbstractBase.ACCESS_CONTROLLER) {
                return AccessController.doPrivileged(action);
            }
            return action.run();
        }
        
        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
        private static boolean isAssignable(final TypeDescription sourceType, final TypeDescription targetType) {
            if (sourceType.equals(targetType)) {
                return true;
            }
            if (targetType.isArray()) {
                return sourceType.isArray() ? isAssignable(sourceType.getComponentType(), targetType.getComponentType()) : (sourceType.represents(Object.class) || AbstractBase.ARRAY_INTERFACES.contains(sourceType.asGenericType()));
            }
            if (sourceType.represents(Object.class)) {
                return !targetType.isPrimitive();
            }
            final Generic superClass = targetType.getSuperClass();
            if (superClass != null && sourceType.isAssignableFrom(superClass.asErasure())) {
                return true;
            }
            if (sourceType.isInterface()) {
                for (final TypeDescription interfaceType : targetType.getInterfaces().asErasures()) {
                    if (sourceType.isAssignableFrom(interfaceType)) {
                        return true;
                    }
                }
            }
            return false;
        }
        
        public boolean isAssignableFrom(final Class<?> type) {
            return this.isAssignableFrom(ForLoadedType.of(type));
        }
        
        public boolean isAssignableFrom(final TypeDescription typeDescription) {
            return isAssignable(this, typeDescription);
        }
        
        public boolean isAssignableTo(final Class<?> type) {
            return this.isAssignableTo(ForLoadedType.of(type));
        }
        
        public boolean isAssignableTo(final TypeDescription typeDescription) {
            return isAssignable(typeDescription, this);
        }
        
        public boolean isInHierarchyWith(final Class<?> type) {
            return this.isAssignableTo(type) || this.isAssignableFrom(type);
        }
        
        public boolean isInHierarchyWith(final TypeDescription typeDescription) {
            return this.isAssignableTo(typeDescription) || this.isAssignableFrom(typeDescription);
        }
        
        public TypeDescription asErasure() {
            return this;
        }
        
        public Generic asGenericType() {
            return new Generic.OfNonGenericType.ForErasure(this);
        }
        
        public Sort getSort() {
            return Sort.NON_GENERIC;
        }
        
        public boolean isInstance(final Object value) {
            return this.isAssignableFrom(value.getClass());
        }
        
        public boolean isAnnotationValue(final Object value) {
            if ((this.represents(Class.class) && value instanceof TypeDescription) || (value instanceof AnnotationDescription && ((AnnotationDescription)value).getAnnotationType().equals(this)) || (value instanceof EnumerationDescription && ((EnumerationDescription)value).getEnumerationType().equals(this)) || (this.represents(String.class) && value instanceof String) || (this.represents(Boolean.TYPE) && value instanceof Boolean) || (this.represents(Byte.TYPE) && value instanceof Byte) || (this.represents(Short.TYPE) && value instanceof Short) || (this.represents(Character.TYPE) && value instanceof Character) || (this.represents(Integer.TYPE) && value instanceof Integer) || (this.represents(Long.TYPE) && value instanceof Long) || (this.represents(Float.TYPE) && value instanceof Float) || (this.represents(Double.TYPE) && value instanceof Double) || (this.represents(String[].class) && value instanceof String[]) || (this.represents(boolean[].class) && value instanceof boolean[]) || (this.represents(byte[].class) && value instanceof byte[]) || (this.represents(short[].class) && value instanceof short[]) || (this.represents(char[].class) && value instanceof char[]) || (this.represents(int[].class) && value instanceof int[]) || (this.represents(long[].class) && value instanceof long[]) || (this.represents(float[].class) && value instanceof float[]) || (this.represents(double[].class) && value instanceof double[]) || (this.represents(Class[].class) && value instanceof TypeDescription[])) {
                return true;
            }
            if (this.isAssignableTo(Annotation[].class) && value instanceof AnnotationDescription[]) {
                for (final AnnotationDescription annotationDescription : (AnnotationDescription[])value) {
                    if (!annotationDescription.getAnnotationType().equals(this.getComponentType())) {
                        return false;
                    }
                }
                return true;
            }
            if (this.isAssignableTo(Enum[].class) && value instanceof EnumerationDescription[]) {
                for (final EnumerationDescription enumerationDescription : (EnumerationDescription[])value) {
                    if (!enumerationDescription.getEnumerationType().equals(this.getComponentType())) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        
        public String getInternalName() {
            return this.getName().replace('.', '/');
        }
        
        public int getActualModifiers(final boolean superFlag) {
            final int actualModifiers = this.getModifiers() | (this.getDeclaredAnnotations().isAnnotationPresent(Deprecated.class) ? 131072 : 0) | (this.isRecord() ? 65536 : 0) | (superFlag ? 32 : 0);
            if (this.isPrivate()) {
                return actualModifiers & 0xFFFFFFF5;
            }
            if (this.isProtected()) {
                return (actualModifiers & 0xFFFFFFF3) | 0x1;
            }
            return actualModifiers & 0xFFFFFFF7;
        }
        
        @MaybeNull
        public String getGenericSignature() {
            try {
                final SignatureWriter signatureWriter = new SignatureWriter();
                boolean generic = false;
                for (final Generic typeVariable : this.getTypeVariables()) {
                    signatureWriter.visitFormalTypeParameter(typeVariable.getSymbol());
                    for (final Generic upperBound : typeVariable.getUpperBounds()) {
                        upperBound.accept((Generic.Visitor<Object>)new Generic.Visitor.ForSignatureVisitor(upperBound.asErasure().isInterface() ? signatureWriter.visitInterfaceBound() : signatureWriter.visitClassBound()));
                    }
                    generic = true;
                }
                Generic superClass = this.getSuperClass();
                if (superClass == null) {
                    superClass = Generic.OfNonGenericType.ForLoadedType.of(Object.class);
                }
                superClass.accept((Generic.Visitor<Object>)new Generic.Visitor.ForSignatureVisitor(signatureWriter.visitSuperclass()));
                generic = (generic || !superClass.getSort().isNonGeneric());
                for (final Generic interfaceType : this.getInterfaces()) {
                    interfaceType.accept((Generic.Visitor<Object>)new Generic.Visitor.ForSignatureVisitor(signatureWriter.visitInterface()));
                    generic = (generic || !interfaceType.getSort().isNonGeneric());
                }
                return generic ? signatureWriter.toString() : AbstractBase.NON_GENERIC_SIGNATURE;
            }
            catch (final GenericSignatureFormatError ignored) {
                return AbstractBase.NON_GENERIC_SIGNATURE;
            }
        }
        
        public boolean isSamePackage(final TypeDescription typeDescription) {
            final PackageDescription thisPackage = this.getPackage();
            final PackageDescription otherPackage = typeDescription.getPackage();
            return (thisPackage == null || otherPackage == null) ? (thisPackage == otherPackage) : thisPackage.equals(otherPackage);
        }
        
        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
        public boolean isVisibleTo(final TypeDescription typeDescription) {
            return this.isPrimitive() || (this.isArray() ? this.getComponentType().isVisibleTo(typeDescription) : (this.isPublic() || this.isProtected() || this.isSamePackage(typeDescription)));
        }
        
        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
        public boolean isAccessibleTo(final TypeDescription typeDescription) {
            return this.isPrimitive() || (this.isArray() ? this.getComponentType().isVisibleTo(typeDescription) : (this.isPublic() || this.isSamePackage(typeDescription)));
        }
        
        public AnnotationList getInheritedAnnotations() {
            final Generic superClass = this.getSuperClass();
            final AnnotationList declaredAnnotations = this.getDeclaredAnnotations();
            if (superClass == null) {
                return declaredAnnotations;
            }
            final Set<TypeDescription> annotationTypes = new HashSet<TypeDescription>();
            for (final AnnotationDescription annotationDescription : declaredAnnotations) {
                annotationTypes.add(annotationDescription.getAnnotationType());
            }
            return new AnnotationList.Explicit(CompoundList.of((List<? extends AnnotationDescription>)declaredAnnotations, (List<? extends AnnotationDescription>)superClass.asErasure().getInheritedAnnotations().inherited(annotationTypes)));
        }
        
        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
        public String getActualName() {
            if (this.isArray()) {
                TypeDescription typeDescription = this;
                int dimensions = 0;
                do {
                    ++dimensions;
                    typeDescription = typeDescription.getComponentType();
                } while (typeDescription.isArray());
                final StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(typeDescription.getActualName());
                for (int i = 0; i < dimensions; ++i) {
                    stringBuilder.append("[]");
                }
                return stringBuilder.toString();
            }
            return this.getName();
        }
        
        public String getLongSimpleName() {
            final TypeDescription declaringType = this.getDeclaringType();
            return (declaringType == null) ? this.getSimpleName() : (declaringType.getLongSimpleName() + "." + this.getSimpleName());
        }
        
        public boolean isPrimitiveWrapper() {
            return this.represents(Boolean.class) || this.represents(Byte.class) || this.represents(Short.class) || this.represents(Character.class) || this.represents(Integer.class) || this.represents(Long.class) || this.represents(Float.class) || this.represents(Double.class);
        }
        
        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
        public boolean isAnnotationReturnType() {
            return this.isPrimitive() || this.represents(String.class) || (this.isAssignableTo(Enum.class) && !this.represents(Enum.class)) || (this.isAssignableTo(Annotation.class) && !this.represents(Annotation.class)) || this.represents(Class.class) || (this.isArray() && !this.getComponentType().isArray() && this.getComponentType().isAnnotationReturnType());
        }
        
        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
        public boolean isAnnotationValue() {
            return this.isPrimitive() || this.represents(String.class) || this.isAssignableTo(TypeDescription.class) || this.isAssignableTo(AnnotationDescription.class) || this.isAssignableTo(EnumerationDescription.class) || (this.isArray() && !this.getComponentType().isArray() && this.getComponentType().isAnnotationValue());
        }
        
        @SuppressFBWarnings(value = { "EC_UNRELATED_CLASS_AND_INTERFACE" }, justification = "Fits equality contract for type definitions.")
        public boolean represents(final Type type) {
            return this.equals(Sort.describe(type));
        }
        
        public String getTypeName() {
            return this.getName();
        }
        
        @MaybeNull
        public TypeVariableSource getEnclosingSource() {
            final MethodDescription enclosingMethod = this.getEnclosingMethod();
            return (enclosingMethod == null) ? (this.isStatic() ? TypeVariableSource.UNDEFINED : this.getEnclosingType()) : enclosingMethod;
        }
        
        public boolean isInferrable() {
            return false;
        }
        
        public <T> T accept(final Visitor<T> visitor) {
            return visitor.onType(this);
        }
        
        public boolean isPackageType() {
            return this.getSimpleName().equals("package-info");
        }
        
        public boolean isGenerified() {
            if (!this.getTypeVariables().isEmpty()) {
                return true;
            }
            if (!this.isStatic()) {
                final TypeDescription declaringType = this.getDeclaringType();
                if (declaringType != null && declaringType.isGenerified()) {
                    return true;
                }
            }
            try {
                final MethodDescription.InDefinedShape enclosingMethod = this.getEnclosingMethod();
                return enclosingMethod != null && enclosingMethod.isGenerified();
            }
            catch (final Throwable ignored) {
                return false;
            }
        }
        
        public int getInnerClassCount() {
            if (this.isStatic()) {
                return 0;
            }
            final TypeDescription declaringType = this.getDeclaringType();
            return (declaringType == null) ? 0 : (declaringType.getInnerClassCount() + 1);
        }
        
        public boolean isInnerClass() {
            return !this.isStatic() && this.isNestedClass();
        }
        
        public boolean isNestedClass() {
            return this.getDeclaringType() != null;
        }
        
        public TypeDescription asBoxed() {
            if (this.represents(Boolean.TYPE)) {
                return ForLoadedType.of(Boolean.class);
            }
            if (this.represents(Byte.TYPE)) {
                return ForLoadedType.of(Byte.class);
            }
            if (this.represents(Short.TYPE)) {
                return ForLoadedType.of(Short.class);
            }
            if (this.represents(Character.TYPE)) {
                return ForLoadedType.of(Character.class);
            }
            if (this.represents(Integer.TYPE)) {
                return ForLoadedType.of(Integer.class);
            }
            if (this.represents(Long.TYPE)) {
                return ForLoadedType.of(Long.class);
            }
            if (this.represents(Float.TYPE)) {
                return ForLoadedType.of(Float.class);
            }
            if (this.represents(Double.TYPE)) {
                return ForLoadedType.of(Double.class);
            }
            return this;
        }
        
        public TypeDescription asUnboxed() {
            if (this.represents(Boolean.class)) {
                return ForLoadedType.of(Boolean.TYPE);
            }
            if (this.represents(Byte.class)) {
                return ForLoadedType.of(Byte.TYPE);
            }
            if (this.represents(Short.class)) {
                return ForLoadedType.of(Short.TYPE);
            }
            if (this.represents(Character.class)) {
                return ForLoadedType.of(Character.TYPE);
            }
            if (this.represents(Integer.class)) {
                return ForLoadedType.of(Integer.TYPE);
            }
            if (this.represents(Long.class)) {
                return ForLoadedType.of(Long.TYPE);
            }
            if (this.represents(Float.class)) {
                return ForLoadedType.of(Float.TYPE);
            }
            if (this.represents(Double.class)) {
                return ForLoadedType.of(Double.TYPE);
            }
            return this;
        }
        
        @MaybeNull
        public Object getDefaultValue() {
            if (this.represents(Boolean.TYPE)) {
                return false;
            }
            if (this.represents(Byte.TYPE)) {
                return 0;
            }
            if (this.represents(Short.TYPE)) {
                return 0;
            }
            if (this.represents(Character.TYPE)) {
                return '\0';
            }
            if (this.represents(Integer.TYPE)) {
                return 0;
            }
            if (this.represents(Long.TYPE)) {
                return 0L;
            }
            if (this.represents(Float.TYPE)) {
                return 0.0f;
            }
            if (this.represents(Double.TYPE)) {
                return 0.0;
            }
            return null;
        }
        
        public boolean isNestHost() {
            return this.equals(this.getNestHost());
        }
        
        public boolean isNestMateOf(final Class<?> type) {
            return this.isNestMateOf(ForLoadedType.of(type));
        }
        
        public boolean isNestMateOf(final TypeDescription typeDescription) {
            return this.getNestHost().equals(typeDescription.getNestHost());
        }
        
        public boolean isMemberType() {
            return !this.isLocalType() && !this.isAnonymousType() && this.getDeclaringType() != null;
        }
        
        public boolean isCompileTimeConstant() {
            return this.represents(Integer.TYPE) || this.represents(Long.TYPE) || this.represents(Float.TYPE) || this.represents(Double.TYPE) || this.represents(String.class) || this.represents(Class.class) || this.equals(JavaType.METHOD_TYPE.getTypeStub()) || this.equals(JavaType.METHOD_HANDLE.getTypeStub());
        }
        
        public boolean isSealed() {
            return !this.isPrimitive() && !this.isArray() && !this.getPermittedSubtypes().isEmpty();
        }
        
        @MaybeNull
        public ClassFileVersion getClassFileVersion() {
            return null;
        }
        
        public Iterator<TypeDefinition> iterator() {
            return new SuperClassIterator(this);
        }
        
        @CachedReturnPlugin.Enhance("hashCode")
        @Override
        public int hashCode() {
            int hashCode = (this.hashCode != 0) ? 0 : this.getName().hashCode();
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
            if (!(other instanceof TypeDefinition)) {
                return false;
            }
            final TypeDefinition typeDefinition = (TypeDefinition)other;
            return typeDefinition.getSort().isNonGeneric() && this.getName().equals(typeDefinition.asErasure().getName());
        }
        
        @Override
        public String toString() {
            return (this.isPrimitive() ? "" : ((this.isInterface() ? "interface" : "class") + " ")) + this.getName();
        }
        
        @Override
        protected String toSafeString() {
            return this.toString();
        }
        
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
            boolean rawTypes;
            try {
                rawTypes = Boolean.parseBoolean(doPrivileged((PrivilegedAction<String>)new GetSystemPropertyAction("ru.elementcraft.commons.__libraries__.net.bytebuddy.raw")));
            }
            catch (final Exception ignored) {
                rawTypes = false;
            }
            RAW_TYPES = rawTypes;
        }
        
        public abstract static class OfSimpleType extends AbstractBase
        {
            public boolean isPrimitive() {
                return false;
            }
            
            public boolean isArray() {
                return false;
            }
            
            @MaybeNull
            public TypeDescription getComponentType() {
                return TypeDescription.UNDEFINED;
            }
            
            public String getDescriptor() {
                return "L" + this.getInternalName() + ";";
            }
            
            @MaybeNull
            public String getCanonicalName() {
                if (this.isAnonymousType() || this.isLocalType()) {
                    return OfSimpleType.NO_NAME;
                }
                final String internalName = this.getInternalName();
                final TypeDescription enclosingType = this.getEnclosingType();
                if (enclosingType != null && internalName.startsWith(enclosingType.getInternalName() + "$")) {
                    return enclosingType.getCanonicalName() + "." + internalName.substring(enclosingType.getInternalName().length() + 1);
                }
                return this.getName();
            }
            
            public String getSimpleName() {
                final String internalName = this.getInternalName();
                final TypeDescription enclosingType = this.getEnclosingType();
                int simpleNameIndex;
                if (enclosingType != null && internalName.startsWith(enclosingType.getInternalName() + "$")) {
                    simpleNameIndex = enclosingType.getInternalName().length() + 1;
                }
                else {
                    simpleNameIndex = internalName.lastIndexOf(47);
                    if (simpleNameIndex == -1) {
                        return internalName;
                    }
                }
                while (simpleNameIndex < internalName.length() && !Character.isJavaIdentifierStart(internalName.charAt(simpleNameIndex))) {
                    ++simpleNameIndex;
                }
                return internalName.substring(simpleNameIndex);
            }
            
            public StackSize getStackSize() {
                return StackSize.SINGLE;
            }
            
            public abstract static class WithDelegation extends OfSimpleType
            {
                protected abstract TypeDescription delegate();
                
                public Generic getSuperClass() {
                    return this.delegate().getSuperClass();
                }
                
                public TypeList.Generic getInterfaces() {
                    return this.delegate().getInterfaces();
                }
                
                public FieldList<FieldDescription.InDefinedShape> getDeclaredFields() {
                    return this.delegate().getDeclaredFields();
                }
                
                public MethodList<MethodDescription.InDefinedShape> getDeclaredMethods() {
                    return this.delegate().getDeclaredMethods();
                }
                
                @MaybeNull
                public TypeDescription getDeclaringType() {
                    return this.delegate().getDeclaringType();
                }
                
                @MaybeNull
                public MethodDescription.InDefinedShape getEnclosingMethod() {
                    return this.delegate().getEnclosingMethod();
                }
                
                @MaybeNull
                public TypeDescription getEnclosingType() {
                    return this.delegate().getEnclosingType();
                }
                
                public TypeList getDeclaredTypes() {
                    return this.delegate().getDeclaredTypes();
                }
                
                public boolean isAnonymousType() {
                    return this.delegate().isAnonymousType();
                }
                
                public boolean isLocalType() {
                    return this.delegate().isLocalType();
                }
                
                @MaybeNull
                public PackageDescription getPackage() {
                    return this.delegate().getPackage();
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    return this.delegate().getDeclaredAnnotations();
                }
                
                public TypeList.Generic getTypeVariables() {
                    return this.delegate().getTypeVariables();
                }
                
                public int getModifiers() {
                    return this.delegate().getModifiers();
                }
                
                @MaybeNull
                @Override
                public String getGenericSignature() {
                    return this.delegate().getGenericSignature();
                }
                
                @Override
                public int getActualModifiers(final boolean superFlag) {
                    return this.delegate().getActualModifiers(superFlag);
                }
                
                public TypeDescription getNestHost() {
                    return this.delegate().getNestHost();
                }
                
                public TypeList getNestMembers() {
                    return this.delegate().getNestMembers();
                }
                
                public RecordComponentList<RecordComponentDescription.InDefinedShape> getRecordComponents() {
                    return this.delegate().getRecordComponents();
                }
                
                public boolean isRecord() {
                    return this.delegate().isRecord();
                }
                
                @Override
                public boolean isSealed() {
                    return this.delegate().isSealed();
                }
                
                public TypeList getPermittedSubtypes() {
                    return this.delegate().getPermittedSubtypes();
                }
                
                @MaybeNull
                @Override
                public ClassFileVersion getClassFileVersion() {
                    return this.delegate().getClassFileVersion();
                }
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class LazyProxy implements InvocationHandler
    {
        private final Class<?> type;
        
        protected LazyProxy(final Class<?> type) {
            this.type = type;
        }
        
        protected static TypeDescription of(final Class<?> type) {
            return (TypeDescription)Proxy.newProxyInstance(TypeDescription.class.getClassLoader(), new Class[] { TypeDescription.class }, new LazyProxy(type));
        }
        
        public Object invoke(final Object proxy, final Method method, @MaybeNull final Object[] argument) throws Throwable {
            try {
                return method.invoke(ForLoadedType.of(this.type), argument);
            }
            catch (final InvocationTargetException exception) {
                throw exception.getTargetException();
            }
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.type.equals(((LazyProxy)o).type));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.type.hashCode();
        }
    }
    
    @SuppressFBWarnings(value = { "SE_TRANSIENT_FIELD_NOT_RESTORED" }, justification = "Field is only used as a cache store and is implicitly recomputed")
    public static class ForLoadedType extends AbstractBase implements Serializable
    {
        private static final long serialVersionUID = 1L;
        private static final Dispatcher DISPATCHER;
        private static final Map<Class<?>, TypeDescription> TYPE_CACHE;
        private final Class<?> type;
        private transient /* synthetic */ FieldList declaredFields;
        private transient /* synthetic */ MethodList declaredMethods;
        private transient /* synthetic */ AnnotationList declaredAnnotations;
        private transient /* synthetic */ ClassFileVersion classFileVersion;
        private static final boolean ACCESS_CONTROLLER;
        
        public ForLoadedType(final Class<?> type) {
            this.type = type;
        }
        
        @AccessControllerPlugin.Enhance
        private static <T> T doPrivileged(final PrivilegedAction<T> action) {
            if (ForLoadedType.ACCESS_CONTROLLER) {
                return AccessController.doPrivileged(action);
            }
            return action.run();
        }
        
        public static String getName(final Class<?> type) {
            final String name = type.getName();
            final int anonymousLoaderIndex = name.indexOf(47);
            return (anonymousLoaderIndex == -1) ? name : name.substring(0, anonymousLoaderIndex);
        }
        
        public static TypeDescription of(final Class<?> type) {
            final TypeDescription typeDescription = ForLoadedType.TYPE_CACHE.get(type);
            return (typeDescription == null) ? new ForLoadedType(type) : typeDescription;
        }
        
        @Override
        public boolean isAssignableFrom(final Class<?> type) {
            return this.type.isAssignableFrom(type) || super.isAssignableFrom(type);
        }
        
        @Override
        public boolean isAssignableFrom(final TypeDescription typeDescription) {
            return (typeDescription instanceof ForLoadedType && this.type.isAssignableFrom(((ForLoadedType)typeDescription).type)) || super.isAssignableFrom(typeDescription);
        }
        
        @Override
        public boolean isAssignableTo(final Class<?> type) {
            return type.isAssignableFrom(this.type) || super.isAssignableTo(type);
        }
        
        @Override
        public boolean isAssignableTo(final TypeDescription typeDescription) {
            return (typeDescription instanceof ForLoadedType && ((ForLoadedType)typeDescription).type.isAssignableFrom(this.type)) || super.isAssignableTo(typeDescription);
        }
        
        @Override
        public boolean isInHierarchyWith(final Class<?> type) {
            return type.isAssignableFrom(this.type) || this.type.isAssignableFrom(type) || super.isInHierarchyWith(type);
        }
        
        @Override
        public boolean isInHierarchyWith(final TypeDescription typeDescription) {
            return (typeDescription instanceof ForLoadedType && (((ForLoadedType)typeDescription).type.isAssignableFrom(this.type) || this.type.isAssignableFrom(((ForLoadedType)typeDescription).type))) || super.isInHierarchyWith(typeDescription);
        }
        
        @Override
        public boolean represents(final Type type) {
            return type == this.type || super.represents(type);
        }
        
        @MaybeNull
        public TypeDescription getComponentType() {
            final Class<?> componentType = this.type.getComponentType();
            return (componentType == null) ? TypeDescription.UNDEFINED : of(componentType);
        }
        
        public boolean isArray() {
            return this.type.isArray();
        }
        
        public boolean isPrimitive() {
            return this.type.isPrimitive();
        }
        
        @Override
        public boolean isAnnotation() {
            return this.type.isAnnotation();
        }
        
        @MaybeNull
        public Generic getSuperClass() {
            if (ForLoadedType.RAW_TYPES) {
                return (this.type.getSuperclass() == null) ? Generic.UNDEFINED : Generic.OfNonGenericType.ForLoadedType.of(this.type.getSuperclass());
            }
            return Generic.LazyProjection.ForLoadedSuperClass.of(this.type);
        }
        
        public TypeList.Generic getInterfaces() {
            if (ForLoadedType.RAW_TYPES) {
                return this.isArray() ? ForLoadedType.ARRAY_INTERFACES : new TypeList.Generic.ForLoadedTypes((Type[])this.type.getInterfaces());
            }
            return this.isArray() ? ForLoadedType.ARRAY_INTERFACES : new TypeList.Generic.OfLoadedInterfaceTypes(this.type);
        }
        
        @MaybeNull
        public TypeDescription getDeclaringType() {
            final Class<?> declaringType = this.type.getDeclaringClass();
            return (declaringType == null) ? TypeDescription.UNDEFINED : of(declaringType);
        }
        
        @MaybeNull
        public MethodDescription.InDefinedShape getEnclosingMethod() {
            final Method enclosingMethod = this.type.getEnclosingMethod();
            final Constructor<?> enclosingConstructor = this.type.getEnclosingConstructor();
            if (enclosingMethod != null) {
                return new MethodDescription.ForLoadedMethod(enclosingMethod);
            }
            if (enclosingConstructor != null) {
                return new MethodDescription.ForLoadedConstructor(enclosingConstructor);
            }
            return MethodDescription.UNDEFINED;
        }
        
        public TypeDescription getEnclosingType() {
            final Class<?> enclosingType = this.type.getEnclosingClass();
            return (enclosingType == null) ? TypeDescription.UNDEFINED : of(enclosingType);
        }
        
        public TypeList getDeclaredTypes() {
            return new TypeList.ForLoadedTypes(this.type.getDeclaredClasses());
        }
        
        public String getSimpleName() {
            final String simpleName = this.type.getSimpleName();
            final int anonymousLoaderIndex = simpleName.indexOf(47);
            if (anonymousLoaderIndex == -1) {
                return simpleName;
            }
            final StringBuilder normalized = new StringBuilder(simpleName.substring(0, anonymousLoaderIndex));
            for (Class<?> type = this.type; type.isArray(); type = type.getComponentType()) {
                normalized.append("[]");
            }
            return normalized.toString();
        }
        
        public boolean isAnonymousType() {
            return this.type.isAnonymousClass();
        }
        
        public boolean isLocalType() {
            return this.type.isLocalClass();
        }
        
        @Override
        public boolean isMemberType() {
            return this.type.isMemberClass();
        }
        
        @CachedReturnPlugin.Enhance("declaredFields")
        public FieldList<FieldDescription.InDefinedShape> getDeclaredFields() {
            FieldList declaredFields = (this.declaredFields != null) ? null : new FieldList.ForLoadedFields((Field[])GraalImageCode.getCurrent().sorted(this.type.getDeclaredFields(), FieldComparator.INSTANCE));
            if (declaredFields == null) {
                declaredFields = this.declaredFields;
            }
            else {
                this.declaredFields = declaredFields;
            }
            return declaredFields;
        }
        
        @CachedReturnPlugin.Enhance("declaredMethods")
        public MethodList<MethodDescription.InDefinedShape> getDeclaredMethods() {
            MethodList declaredMethods = (this.declaredMethods != null) ? null : new MethodList.ForLoadedMethods(this.type);
            if (declaredMethods == null) {
                declaredMethods = this.declaredMethods;
            }
            else {
                this.declaredMethods = declaredMethods;
            }
            return declaredMethods;
        }
        
        @MaybeNull
        public PackageDescription getPackage() {
            if (this.type.isArray() || this.type.isPrimitive()) {
                return PackageDescription.UNDEFINED;
            }
            final Package aPackage = this.type.getPackage();
            if (aPackage == null) {
                final String name = this.type.getName();
                final int index = name.lastIndexOf(46);
                return (index == -1) ? PackageDescription.DEFAULT : new PackageDescription.Simple(name.substring(0, index));
            }
            return new PackageDescription.ForLoadedPackage(aPackage);
        }
        
        public StackSize getStackSize() {
            return StackSize.of(this.type);
        }
        
        public String getName() {
            return getName(this.type);
        }
        
        @MaybeNull
        public String getCanonicalName() {
            final String canonicalName = this.type.getCanonicalName();
            if (canonicalName == null) {
                return ForLoadedType.NO_NAME;
            }
            final int anonymousLoaderIndex = canonicalName.indexOf(47);
            if (anonymousLoaderIndex == -1) {
                return canonicalName;
            }
            final StringBuilder normalized = new StringBuilder(canonicalName.substring(0, anonymousLoaderIndex));
            for (Class<?> type = this.type; type.isArray(); type = type.getComponentType()) {
                normalized.append("[]");
            }
            return normalized.toString();
        }
        
        public String getDescriptor() {
            final String name = this.type.getName();
            final int anonymousLoaderIndex = name.indexOf(47);
            return (anonymousLoaderIndex == -1) ? ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getDescriptor(this.type) : ("L" + name.substring(0, anonymousLoaderIndex).replace('.', '/') + ";");
        }
        
        public int getModifiers() {
            return this.type.getModifiers();
        }
        
        public TypeList.Generic getTypeVariables() {
            if (ForLoadedType.RAW_TYPES) {
                return new TypeList.Generic.Empty();
            }
            return TypeList.Generic.ForLoadedTypes.OfTypeVariables.of((GenericDeclaration)this.type);
        }
        
        @CachedReturnPlugin.Enhance("declaredAnnotations")
        public AnnotationList getDeclaredAnnotations() {
            AnnotationList declaredAnnotations = (this.declaredAnnotations != null) ? null : new AnnotationList.ForLoadedAnnotations(this.type.getDeclaredAnnotations());
            if (declaredAnnotations == null) {
                declaredAnnotations = this.declaredAnnotations;
            }
            else {
                this.declaredAnnotations = declaredAnnotations;
            }
            return declaredAnnotations;
        }
        
        @Override
        public Generic asGenericType() {
            return Generic.OfNonGenericType.ForLoadedType.of(this.type);
        }
        
        public TypeDescription getNestHost() {
            final Class<?> host = ForLoadedType.DISPATCHER.getNestHost(this.type);
            return (host == null) ? this : of(host);
        }
        
        public TypeList getNestMembers() {
            final Class<?>[] member = ForLoadedType.DISPATCHER.getNestMembers(this.type);
            return new TypeList.ForLoadedTypes((member.length == 0) ? new Class[] { this.type } : member);
        }
        
        @Override
        public boolean isNestHost() {
            final Class<?> host = ForLoadedType.DISPATCHER.getNestHost(this.type);
            return host == null || host == this.type;
        }
        
        @Override
        public boolean isNestMateOf(final Class<?> type) {
            return ForLoadedType.DISPATCHER.isNestmateOf(this.type, type) || super.isNestMateOf(of(type));
        }
        
        @Override
        public boolean isNestMateOf(final TypeDescription typeDescription) {
            return (typeDescription instanceof ForLoadedType && ForLoadedType.DISPATCHER.isNestmateOf(this.type, ((ForLoadedType)typeDescription).type)) || super.isNestMateOf(typeDescription);
        }
        
        public RecordComponentList<RecordComponentDescription.InDefinedShape> getRecordComponents() {
            final Object[] recordComponent = ForLoadedType.DISPATCHER.getRecordComponents(this.type);
            return (RecordComponentList<RecordComponentDescription.InDefinedShape>)((recordComponent == null) ? new RecordComponentList.Empty<RecordComponentDescription.InDefinedShape>() : new RecordComponentList.ForLoadedRecordComponents(recordComponent));
        }
        
        public boolean isRecord() {
            return ForLoadedType.DISPATCHER.isRecord(this.type);
        }
        
        @Override
        public boolean isSealed() {
            return ForLoadedType.DISPATCHER.isSealed(this.type);
        }
        
        public TypeList getPermittedSubtypes() {
            final Class<?>[] permittedSubclass = ForLoadedType.DISPATCHER.getPermittedSubclasses(this.type);
            return (permittedSubclass == null) ? new TypeList.Empty() : new TypeList.ForLoadedTypes(permittedSubclass);
        }
        
        @MaybeNull
        @CachedReturnPlugin.Enhance("classFileVersion")
        @Override
        public ClassFileVersion getClassFileVersion() {
            ClassFileVersion of;
            if (this.classFileVersion != null) {
                of = null;
            }
            else {
                try {
                    of = ClassFileVersion.of(this.type);
                }
                catch (final Throwable ignored) {
                    of = null;
                }
            }
            ClassFileVersion classFileVersion = of;
            if (classFileVersion == null) {
                classFileVersion = this.classFileVersion;
            }
            else {
                this.classFileVersion = classFileVersion;
            }
            return classFileVersion;
        }
        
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
            DISPATCHER = doPrivileged((PrivilegedAction<Dispatcher>)JavaDispatcher.of((Class<T>)Dispatcher.class));
            (TYPE_CACHE = new HashMap<Class<?>, TypeDescription>()).put(TargetType.class, new ForLoadedType(TargetType.class));
            ForLoadedType.TYPE_CACHE.put(Class.class, new ForLoadedType(Class.class));
            ForLoadedType.TYPE_CACHE.put(Throwable.class, new ForLoadedType(Throwable.class));
            ForLoadedType.TYPE_CACHE.put(Annotation.class, new ForLoadedType(Annotation.class));
            ForLoadedType.TYPE_CACHE.put(Object.class, new ForLoadedType(Object.class));
            ForLoadedType.TYPE_CACHE.put(String.class, new ForLoadedType(String.class));
            ForLoadedType.TYPE_CACHE.put(Boolean.class, new ForLoadedType(Boolean.class));
            ForLoadedType.TYPE_CACHE.put(Byte.class, new ForLoadedType(Byte.class));
            ForLoadedType.TYPE_CACHE.put(Short.class, new ForLoadedType(Short.class));
            ForLoadedType.TYPE_CACHE.put(Character.class, new ForLoadedType(Character.class));
            ForLoadedType.TYPE_CACHE.put(Integer.class, new ForLoadedType(Integer.class));
            ForLoadedType.TYPE_CACHE.put(Long.class, new ForLoadedType(Long.class));
            ForLoadedType.TYPE_CACHE.put(Float.class, new ForLoadedType(Float.class));
            ForLoadedType.TYPE_CACHE.put(Double.class, new ForLoadedType(Double.class));
            ForLoadedType.TYPE_CACHE.put(Void.TYPE, new ForLoadedType(Void.TYPE));
            ForLoadedType.TYPE_CACHE.put(Boolean.TYPE, new ForLoadedType(Boolean.TYPE));
            ForLoadedType.TYPE_CACHE.put(Byte.TYPE, new ForLoadedType(Byte.TYPE));
            ForLoadedType.TYPE_CACHE.put(Short.TYPE, new ForLoadedType(Short.TYPE));
            ForLoadedType.TYPE_CACHE.put(Character.TYPE, new ForLoadedType(Character.TYPE));
            ForLoadedType.TYPE_CACHE.put(Integer.TYPE, new ForLoadedType(Integer.TYPE));
            ForLoadedType.TYPE_CACHE.put(Long.TYPE, new ForLoadedType(Long.TYPE));
            ForLoadedType.TYPE_CACHE.put(Float.TYPE, new ForLoadedType(Float.TYPE));
            ForLoadedType.TYPE_CACHE.put(Double.TYPE, new ForLoadedType(Double.TYPE));
        }
        
        @JavaDispatcher.Defaults
        @JavaDispatcher.Proxied("java.lang.Class")
        protected interface Dispatcher
        {
            @MaybeNull
            @JavaDispatcher.Proxied("getAnnotatedSuperclass")
            AnnotatedElement getAnnotatedSuperclass(final Class<?> p0);
            
            @JavaDispatcher.Proxied("getAnnotatedInterfaces")
            AnnotatedElement[] getAnnotatedInterfaces(final Class<?> p0);
            
            @MaybeNull
            @JavaDispatcher.Proxied("getNestHost")
            Class<?> getNestHost(final Class<?> p0);
            
            @JavaDispatcher.Proxied("getNestMembers")
            Class<?>[] getNestMembers(final Class<?> p0);
            
            @JavaDispatcher.Proxied("isNestmateOf")
            boolean isNestmateOf(final Class<?> p0, final Class<?> p1);
            
            @JavaDispatcher.Proxied("isSealed")
            boolean isSealed(final Class<?> p0);
            
            @MaybeNull
            @JavaDispatcher.Proxied("getPermittedSubclasses")
            Class<?>[] getPermittedSubclasses(final Class<?> p0);
            
            @JavaDispatcher.Proxied("isRecord")
            boolean isRecord(final Class<?> p0);
            
            @MaybeNull
            @JavaDispatcher.Proxied("getRecordComponents")
            Object[] getRecordComponents(final Class<?> p0);
        }
    }
    
    public static class ArrayProjection extends AbstractBase
    {
        private static final int ARRAY_IMPLIED = 1040;
        private static final int ARRAY_EXCLUDED = 8712;
        private final TypeDescription componentType;
        private final int arity;
        
        protected ArrayProjection(final TypeDescription componentType, final int arity) {
            this.componentType = componentType;
            this.arity = arity;
        }
        
        public static TypeDescription of(final TypeDescription componentType) {
            return of(componentType, 1);
        }
        
        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
        public static TypeDescription of(TypeDescription componentType, int arity) {
            if (arity < 0) {
                throw new IllegalArgumentException("Arrays cannot have a negative arity");
            }
            while (componentType.isArray()) {
                componentType = componentType.getComponentType();
                ++arity;
            }
            return (arity == 0) ? componentType : new ArrayProjection(componentType, arity);
        }
        
        public boolean isArray() {
            return true;
        }
        
        @MaybeNull
        public TypeDescription getComponentType() {
            return (this.arity == 1) ? this.componentType : new ArrayProjection(this.componentType, this.arity - 1);
        }
        
        public boolean isPrimitive() {
            return false;
        }
        
        @MaybeNull
        public Generic getSuperClass() {
            return Generic.OfNonGenericType.ForLoadedType.of(Object.class);
        }
        
        public TypeList.Generic getInterfaces() {
            return ArrayProjection.ARRAY_INTERFACES;
        }
        
        @MaybeNull
        public MethodDescription.InDefinedShape getEnclosingMethod() {
            return MethodDescription.UNDEFINED;
        }
        
        @MaybeNull
        public TypeDescription getEnclosingType() {
            return TypeDescription.UNDEFINED;
        }
        
        public TypeList getDeclaredTypes() {
            return new TypeList.Empty();
        }
        
        public String getSimpleName() {
            final StringBuilder stringBuilder = new StringBuilder(this.componentType.getSimpleName());
            for (int i = 0; i < this.arity; ++i) {
                stringBuilder.append("[]");
            }
            return stringBuilder.toString();
        }
        
        @MaybeNull
        public String getCanonicalName() {
            final String canonicalName = this.componentType.getCanonicalName();
            if (canonicalName == null) {
                return ArrayProjection.NO_NAME;
            }
            final StringBuilder stringBuilder = new StringBuilder(canonicalName);
            for (int i = 0; i < this.arity; ++i) {
                stringBuilder.append("[]");
            }
            return stringBuilder.toString();
        }
        
        public boolean isAnonymousType() {
            return false;
        }
        
        public boolean isLocalType() {
            return false;
        }
        
        @Override
        public boolean isMemberType() {
            return false;
        }
        
        public FieldList<FieldDescription.InDefinedShape> getDeclaredFields() {
            return new FieldList.Empty<FieldDescription.InDefinedShape>();
        }
        
        public MethodList<MethodDescription.InDefinedShape> getDeclaredMethods() {
            return new MethodList.Empty<MethodDescription.InDefinedShape>();
        }
        
        public StackSize getStackSize() {
            return StackSize.SINGLE;
        }
        
        public AnnotationList getDeclaredAnnotations() {
            return new AnnotationList.Empty();
        }
        
        @Override
        public AnnotationList getInheritedAnnotations() {
            return new AnnotationList.Empty();
        }
        
        @MaybeNull
        public PackageDescription getPackage() {
            return PackageDescription.UNDEFINED;
        }
        
        public String getName() {
            final String descriptor = this.componentType.getDescriptor();
            final StringBuilder stringBuilder = new StringBuilder(descriptor.length() + this.arity);
            for (int index = 0; index < this.arity; ++index) {
                stringBuilder.append('[');
            }
            for (int index = 0; index < descriptor.length(); ++index) {
                final char character = descriptor.charAt(index);
                stringBuilder.append((character == '/') ? '.' : character);
            }
            return stringBuilder.toString();
        }
        
        public String getDescriptor() {
            final StringBuilder stringBuilder = new StringBuilder();
            for (int i = 0; i < this.arity; ++i) {
                stringBuilder.append('[');
            }
            return stringBuilder.append(this.componentType.getDescriptor()).toString();
        }
        
        @AlwaysNull
        public TypeDescription getDeclaringType() {
            return TypeDescription.UNDEFINED;
        }
        
        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
        public int getModifiers() {
            return (this.getComponentType().getModifiers() & 0xFFFFDDF7) | 0x410;
        }
        
        public TypeList.Generic getTypeVariables() {
            return new TypeList.Generic.Empty();
        }
        
        public TypeDescription getNestHost() {
            return this;
        }
        
        public TypeList getNestMembers() {
            return new TypeList.Explicit(new TypeDescription[] { this });
        }
        
        public RecordComponentList<RecordComponentDescription.InDefinedShape> getRecordComponents() {
            return new RecordComponentList.Empty<RecordComponentDescription.InDefinedShape>();
        }
        
        public boolean isRecord() {
            return false;
        }
        
        public TypeList getPermittedSubtypes() {
            return new TypeList.Empty();
        }
    }
    
    public static class Latent extends OfSimpleType
    {
        private final String name;
        private final int modifiers;
        @MaybeNull
        private final Generic superClass;
        private final List<? extends Generic> interfaces;
        
        public Latent(final String name, final int modifiers, @MaybeNull final Generic superClass, final Generic... anInterface) {
            this(name, modifiers, superClass, Arrays.asList(anInterface));
        }
        
        public Latent(final String name, final int modifiers, @MaybeNull final Generic superClass, final List<? extends Generic> interfaces) {
            this.name = name;
            this.modifiers = modifiers;
            this.superClass = superClass;
            this.interfaces = interfaces;
        }
        
        @MaybeNull
        public Generic getSuperClass() {
            return this.superClass;
        }
        
        public TypeList.Generic getInterfaces() {
            return new TypeList.Generic.Explicit(this.interfaces);
        }
        
        public MethodDescription.InDefinedShape getEnclosingMethod() {
            throw new IllegalStateException("Cannot resolve enclosing method of a latent type description: " + this);
        }
        
        public TypeDescription getEnclosingType() {
            throw new IllegalStateException("Cannot resolve enclosing type of a latent type description: " + this);
        }
        
        public TypeList getDeclaredTypes() {
            throw new IllegalStateException("Cannot resolve inner types of a latent type description: " + this);
        }
        
        public boolean isAnonymousType() {
            throw new IllegalStateException("Cannot resolve anonymous type property of a latent type description: " + this);
        }
        
        public boolean isLocalType() {
            throw new IllegalStateException("Cannot resolve local class property of a latent type description: " + this);
        }
        
        public FieldList<FieldDescription.InDefinedShape> getDeclaredFields() {
            throw new IllegalStateException("Cannot resolve declared fields of a latent type description: " + this);
        }
        
        public MethodList<MethodDescription.InDefinedShape> getDeclaredMethods() {
            throw new IllegalStateException("Cannot resolve declared methods of a latent type description: " + this);
        }
        
        @MaybeNull
        public PackageDescription getPackage() {
            final String name = this.getName();
            final int index = name.lastIndexOf(46);
            return (index == -1) ? PackageDescription.DEFAULT : new PackageDescription.Simple(name.substring(0, index));
        }
        
        public AnnotationList getDeclaredAnnotations() {
            throw new IllegalStateException("Cannot resolve declared annotations of a latent type description: " + this);
        }
        
        public TypeDescription getDeclaringType() {
            throw new IllegalStateException("Cannot resolve declared type of a latent type description: " + this);
        }
        
        public int getModifiers() {
            return this.modifiers;
        }
        
        public String getName() {
            return this.name;
        }
        
        public TypeList.Generic getTypeVariables() {
            throw new IllegalStateException("Cannot resolve type variables of a latent type description: " + this);
        }
        
        public TypeDescription getNestHost() {
            throw new IllegalStateException("Cannot resolve nest host of a latent type description: " + this);
        }
        
        public TypeList getNestMembers() {
            throw new IllegalStateException("Cannot resolve nest mates of a latent type description: " + this);
        }
        
        public RecordComponentList<RecordComponentDescription.InDefinedShape> getRecordComponents() {
            throw new IllegalStateException("Cannot resolve record components of a latent type description: " + this);
        }
        
        public boolean isRecord() {
            throw new IllegalStateException("Cannot resolve record attribute of a latent type description: " + this);
        }
        
        public TypeList getPermittedSubtypes() {
            throw new IllegalStateException("Cannot resolve permitted subclasses of a latent type description: " + this);
        }
    }
    
    public static class ForPackageDescription extends OfSimpleType
    {
        private final PackageDescription packageDescription;
        
        public ForPackageDescription(final PackageDescription packageDescription) {
            this.packageDescription = packageDescription;
        }
        
        @MaybeNull
        public Generic getSuperClass() {
            return Generic.OfNonGenericType.ForLoadedType.of(Object.class);
        }
        
        public TypeList.Generic getInterfaces() {
            return new TypeList.Generic.Empty();
        }
        
        @MaybeNull
        public MethodDescription.InDefinedShape getEnclosingMethod() {
            return MethodDescription.UNDEFINED;
        }
        
        @MaybeNull
        public TypeDescription getEnclosingType() {
            return TypeDescription.UNDEFINED;
        }
        
        public boolean isAnonymousType() {
            return false;
        }
        
        public boolean isLocalType() {
            return false;
        }
        
        public TypeList getDeclaredTypes() {
            return new TypeList.Empty();
        }
        
        public FieldList<FieldDescription.InDefinedShape> getDeclaredFields() {
            return new FieldList.Empty<FieldDescription.InDefinedShape>();
        }
        
        public MethodList<MethodDescription.InDefinedShape> getDeclaredMethods() {
            return new MethodList.Empty<MethodDescription.InDefinedShape>();
        }
        
        public PackageDescription getPackage() {
            return this.packageDescription;
        }
        
        public AnnotationList getDeclaredAnnotations() {
            return this.packageDescription.getDeclaredAnnotations();
        }
        
        @MaybeNull
        public TypeDescription getDeclaringType() {
            return TypeDescription.UNDEFINED;
        }
        
        public TypeList.Generic getTypeVariables() {
            return new TypeList.Generic.Empty();
        }
        
        public int getModifiers() {
            return 5632;
        }
        
        public String getName() {
            return this.packageDescription.getName() + "." + "package-info";
        }
        
        public TypeDescription getNestHost() {
            return this;
        }
        
        public TypeList getNestMembers() {
            return new TypeList.Explicit(new TypeDescription[] { this });
        }
        
        public RecordComponentList<RecordComponentDescription.InDefinedShape> getRecordComponents() {
            return new RecordComponentList.Empty<RecordComponentDescription.InDefinedShape>();
        }
        
        public boolean isRecord() {
            return false;
        }
        
        public TypeList getPermittedSubtypes() {
            return new TypeList.Empty();
        }
    }
    
    public static class SuperTypeLoading extends AbstractBase
    {
        private final TypeDescription delegate;
        @MaybeNull
        private final ClassLoader classLoader;
        private final ClassLoadingDelegate classLoadingDelegate;
        
        public SuperTypeLoading(final TypeDescription delegate, @MaybeNull final ClassLoader classLoader) {
            this(delegate, classLoader, ClassLoadingDelegate.Simple.INSTANCE);
        }
        
        public SuperTypeLoading(final TypeDescription delegate, @MaybeNull final ClassLoader classLoader, final ClassLoadingDelegate classLoadingDelegate) {
            this.delegate = delegate;
            this.classLoader = classLoader;
            this.classLoadingDelegate = classLoadingDelegate;
        }
        
        public AnnotationList getDeclaredAnnotations() {
            return this.delegate.getDeclaredAnnotations();
        }
        
        public int getModifiers() {
            return this.delegate.getModifiers();
        }
        
        public TypeList.Generic getTypeVariables() {
            return this.delegate.getTypeVariables();
        }
        
        public String getDescriptor() {
            return this.delegate.getDescriptor();
        }
        
        public String getName() {
            return this.delegate.getName();
        }
        
        @MaybeNull
        public Generic getSuperClass() {
            final Generic superClass = this.delegate.getSuperClass();
            return (superClass == null) ? Generic.UNDEFINED : new ClassLoadingTypeProjection(superClass, this.classLoader, this.classLoadingDelegate);
        }
        
        public TypeList.Generic getInterfaces() {
            return new ClassLoadingTypeList(this.delegate.getInterfaces(), this.classLoader, this.classLoadingDelegate);
        }
        
        public FieldList<FieldDescription.InDefinedShape> getDeclaredFields() {
            return this.delegate.getDeclaredFields();
        }
        
        public MethodList<MethodDescription.InDefinedShape> getDeclaredMethods() {
            return this.delegate.getDeclaredMethods();
        }
        
        public StackSize getStackSize() {
            return this.delegate.getStackSize();
        }
        
        public boolean isArray() {
            return this.delegate.isArray();
        }
        
        public boolean isPrimitive() {
            return this.delegate.isPrimitive();
        }
        
        @MaybeNull
        public TypeDescription getComponentType() {
            return this.delegate.getComponentType();
        }
        
        @MaybeNull
        public TypeDescription getDeclaringType() {
            return this.delegate.getDeclaringType();
        }
        
        public TypeList getDeclaredTypes() {
            return this.delegate.getDeclaredTypes();
        }
        
        @MaybeNull
        public MethodDescription.InDefinedShape getEnclosingMethod() {
            return this.delegate.getEnclosingMethod();
        }
        
        @MaybeNull
        public TypeDescription getEnclosingType() {
            return this.delegate.getEnclosingType();
        }
        
        public String getSimpleName() {
            return this.delegate.getSimpleName();
        }
        
        @MaybeNull
        public String getCanonicalName() {
            return this.delegate.getCanonicalName();
        }
        
        public boolean isAnonymousType() {
            return this.delegate.isAnonymousType();
        }
        
        public boolean isLocalType() {
            return this.delegate.isLocalType();
        }
        
        @MaybeNull
        public PackageDescription getPackage() {
            return this.delegate.getPackage();
        }
        
        public TypeDescription getNestHost() {
            return this.delegate.getNestHost();
        }
        
        public TypeList getNestMembers() {
            return this.delegate.getNestMembers();
        }
        
        public RecordComponentList<RecordComponentDescription.InDefinedShape> getRecordComponents() {
            return this.delegate.getRecordComponents();
        }
        
        public boolean isRecord() {
            return this.delegate.isRecord();
        }
        
        @Override
        public boolean isSealed() {
            return this.delegate.isSealed();
        }
        
        public TypeList getPermittedSubtypes() {
            return this.delegate.getPermittedSubtypes();
        }
        
        @MaybeNull
        @Override
        public ClassFileVersion getClassFileVersion() {
            return this.delegate.getClassFileVersion();
        }
        
        protected static class ClassLoadingTypeProjection extends LazyProjection
        {
            private final Generic delegate;
            @MaybeNull
            private final ClassLoader classLoader;
            private final ClassLoadingDelegate classLoadingDelegate;
            private transient /* synthetic */ TypeDescription erasure;
            private transient /* synthetic */ Generic superClass;
            private transient /* synthetic */ TypeList.Generic interfaces;
            
            protected ClassLoadingTypeProjection(final Generic delegate, @MaybeNull final ClassLoader classLoader, final ClassLoadingDelegate classLoadingDelegate) {
                this.delegate = delegate;
                this.classLoader = classLoader;
                this.classLoadingDelegate = classLoadingDelegate;
            }
            
            public AnnotationList getDeclaredAnnotations() {
                return this.delegate.getDeclaredAnnotations();
            }
            
            @CachedReturnPlugin.Enhance("erasure")
            public TypeDescription asErasure() {
                TypeDescription typeDescription;
                if (this.erasure != null) {
                    typeDescription = null;
                }
                else {
                    try {
                        typeDescription = ForLoadedType.of(this.classLoadingDelegate.load(this.delegate.asErasure().getName(), this.classLoader));
                    }
                    catch (final ClassNotFoundException ignored) {
                        typeDescription = this.delegate.asErasure();
                    }
                }
                TypeDescription erasure = typeDescription;
                if (erasure == null) {
                    erasure = this.erasure;
                }
                else {
                    this.erasure = erasure;
                }
                return erasure;
            }
            
            @Override
            protected Generic resolve() {
                return this.delegate;
            }
            
            @MaybeNull
            @CachedReturnPlugin.Enhance("superClass")
            public Generic getSuperClass() {
                Generic undefined;
                if (this.superClass != null) {
                    undefined = null;
                }
                else {
                    final Generic superClass = this.delegate.getSuperClass();
                    if (superClass == null) {
                        undefined = Generic.UNDEFINED;
                    }
                    else {
                        try {
                            undefined = new ClassLoadingTypeProjection(superClass, this.classLoadingDelegate.load(this.delegate.asErasure().getName(), this.classLoader).getClassLoader(), this.classLoadingDelegate);
                        }
                        catch (final ClassNotFoundException ignored) {
                            undefined = superClass;
                        }
                    }
                }
                Generic superClass2 = undefined;
                if (superClass2 == null) {
                    superClass2 = this.superClass;
                }
                else {
                    this.superClass = superClass2;
                }
                return superClass2;
            }
            
            @CachedReturnPlugin.Enhance("interfaces")
            public TypeList.Generic getInterfaces() {
                TypeList.Generic generic;
                if (this.interfaces != null) {
                    generic = null;
                }
                else {
                    final TypeList.Generic interfaces = this.delegate.getInterfaces();
                    try {
                        generic = new ClassLoadingTypeList(interfaces, this.classLoadingDelegate.load(this.delegate.asErasure().getName(), this.classLoader).getClassLoader(), this.classLoadingDelegate);
                    }
                    catch (final ClassNotFoundException ignored) {
                        generic = interfaces;
                    }
                }
                TypeList.Generic interfaces2 = generic;
                if (interfaces2 == null) {
                    interfaces2 = this.interfaces;
                }
                else {
                    this.interfaces = interfaces2;
                }
                return interfaces2;
            }
            
            public Iterator<TypeDefinition> iterator() {
                return new SuperClassIterator(this);
            }
        }
        
        protected static class ClassLoadingTypeList extends TypeList.Generic.AbstractBase
        {
            private final TypeList.Generic delegate;
            @MaybeNull
            private final ClassLoader classLoader;
            private final ClassLoadingDelegate classLoadingDelegate;
            
            protected ClassLoadingTypeList(final TypeList.Generic delegate, @MaybeNull final ClassLoader classLoader, final ClassLoadingDelegate classLoadingDelegate) {
                this.delegate = delegate;
                this.classLoader = classLoader;
                this.classLoadingDelegate = classLoadingDelegate;
            }
            
            @Override
            public TypeDescription.Generic get(final int index) {
                return new ClassLoadingTypeProjection(this.delegate.get(index), this.classLoader, this.classLoadingDelegate);
            }
            
            @Override
            public int size() {
                return this.delegate.size();
            }
        }
        
        public interface ClassLoadingDelegate
        {
            Class<?> load(final String p0, @MaybeNull final ClassLoader p1) throws ClassNotFoundException;
            
            public enum Simple implements ClassLoadingDelegate
            {
                INSTANCE;
                
                public Class<?> load(final String name, @MaybeNull final ClassLoader classLoader) throws ClassNotFoundException {
                    return Class.forName(name, false, classLoader);
                }
            }
        }
    }
}
