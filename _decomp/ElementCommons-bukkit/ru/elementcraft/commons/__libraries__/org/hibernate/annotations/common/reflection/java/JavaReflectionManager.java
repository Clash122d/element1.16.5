// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.AnnotationReader;
import java.lang.reflect.AnnotatedElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics.TypeUtils;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XPackage;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics.TypeEnvironmentFactory;
import java.lang.reflect.ParameterizedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics.TypeSwitch;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XMethod;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics.IdentityTypeEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics.TypeEnvironment;
import java.lang.reflect.Member;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.MetadataProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.MetadataProviderInjector;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.ReflectionManager;

public final class JavaReflectionManager implements ReflectionManager, MetadataProviderInjector
{
    private static final boolean METADATA_CACHE_DIAGNOSTICS;
    private MetadataProvider metadataProvider;
    private final AtomicBoolean empty;
    private final TypeEnvironmentMap<Class, JavaXClass> xClasses;
    private Map<Package, JavaXPackage> packagesToXPackages;
    private final TypeEnvironmentMap<Member, JavaXProperty> xProperties;
    private final TypeEnvironmentMap<Member, JavaXMethod> xMethods;
    
    public JavaReflectionManager() {
        this.empty = new AtomicBoolean(true);
        this.xClasses = new TypeEnvironmentMap<Class, JavaXClass>(this::javaXClassConstruction);
        this.xProperties = new TypeEnvironmentMap<Member, JavaXProperty>(this::javaXPropertyConstruction);
        this.xMethods = new TypeEnvironmentMap<Member, JavaXMethod>(this::javaJavaXMethodConstruction);
    }
    
    @Override
    public MetadataProvider getMetadataProvider() {
        if (this.metadataProvider == null) {
            this.setMetadataProvider(new JavaMetadataProvider());
        }
        return this.metadataProvider;
    }
    
    @Override
    public void setMetadataProvider(final MetadataProvider metadataProvider) {
        this.metadataProvider = metadataProvider;
    }
    
    private JavaXClass javaXClassConstruction(final Class classType, final TypeEnvironment typeEnvironment) {
        this.used();
        return new JavaXClass(classType, typeEnvironment, this);
    }
    
    private JavaXProperty javaXPropertyConstruction(final Member member, final TypeEnvironment typeEnvironment) {
        this.used();
        return JavaXProperty.create(member, typeEnvironment, this);
    }
    
    private JavaXMethod javaJavaXMethodConstruction(final Member member, final TypeEnvironment typeEnvironment) {
        this.used();
        return JavaXMethod.create(member, typeEnvironment, this);
    }
    
    @Override
    public XClass toXClass(final Class clazz) {
        return this.toXClass(clazz, IdentityTypeEnvironment.INSTANCE);
    }
    
    @Override
    public Class toClass(final XClass xClazz) {
        if (!(xClazz instanceof JavaXClass)) {
            throw new IllegalArgumentException("XClass not coming from this ReflectionManager implementation");
        }
        return (Class)((JavaXClass)xClazz).toAnnotatedElement();
    }
    
    @Override
    public Method toMethod(final XMethod xMethod) {
        if (!(xMethod instanceof JavaXMethod)) {
            throw new IllegalArgumentException("XMethod not coming from this ReflectionManager implementation");
        }
        return (Method)((JavaXAnnotatedElement)xMethod).toAnnotatedElement();
    }
    
    XClass toXClass(final Type t, final TypeEnvironment context) {
        return new TypeSwitch<XClass>() {
            @Override
            public XClass caseClass(final Class classType) {
                return JavaReflectionManager.this.xClasses.getOrCompute(context, classType);
            }
            
            @Override
            public XClass caseParameterizedType(final ParameterizedType parameterizedType) {
                return JavaReflectionManager.this.toXClass(parameterizedType.getRawType(), TypeEnvironmentFactory.getEnvironment(parameterizedType, context));
            }
        }.doSwitch(context.bind(t));
    }
    
    @Override
    public XPackage toXPackage(final Package pkg) {
        final Map<Package, JavaXPackage> packagesToXPackagesMap = this.getPackagesToXPackagesMap();
        JavaXPackage xPackage = packagesToXPackagesMap.get(pkg);
        if (xPackage == null) {
            xPackage = new JavaXPackage(pkg, this);
            this.used();
            packagesToXPackagesMap.put(pkg, xPackage);
        }
        return xPackage;
    }
    
    private Map<Package, JavaXPackage> getPackagesToXPackagesMap() {
        if (this.packagesToXPackages == null) {
            this.packagesToXPackages = new HashMap<Package, JavaXPackage>(8, 0.5f);
        }
        return this.packagesToXPackages;
    }
    
    XProperty getXProperty(final Member member, final TypeEnvironment context) {
        return this.xProperties.getOrCompute(context, member);
    }
    
    XMethod getXMethod(final Member member, final TypeEnvironment context) {
        return this.xMethods.getOrCompute(context, member);
    }
    
    TypeEnvironment getTypeEnvironment(final Type t) {
        return new TypeSwitch<TypeEnvironment>() {
            @Override
            public TypeEnvironment caseClass(final Class classType) {
                return TypeEnvironmentFactory.getEnvironment(classType);
            }
            
            @Override
            public TypeEnvironment caseParameterizedType(final ParameterizedType parameterizedType) {
                return TypeEnvironmentFactory.getEnvironment(parameterizedType);
            }
            
            @Override
            public TypeEnvironment defaultCase(final Type type) {
                return IdentityTypeEnvironment.INSTANCE;
            }
        }.doSwitch(t);
    }
    
    public JavaXType toXType(final TypeEnvironment context, final Type propType) {
        final Type boundType = this.toApproximatingEnvironment(context).bind(propType);
        if (TypeUtils.isArray(boundType)) {
            return new JavaXArrayType(propType, context, this);
        }
        if (TypeUtils.isCollection(boundType)) {
            return new JavaXCollectionType(propType, context, this);
        }
        if (TypeUtils.isSimple(boundType)) {
            return new JavaXSimpleType(propType, context, this);
        }
        throw new IllegalArgumentException("No PropertyTypeExtractor available for type void ");
    }
    
    @Override
    public Type toType(final XClass xClazz) {
        if (!(xClazz instanceof JavaXClass)) {
            throw new IllegalArgumentException("XClass not coming from this ReflectionManager implementation");
        }
        final JavaXClass javaXClazz = (JavaXClass)xClazz;
        final Class<?> clazz = javaXClazz.toClass();
        final Type[] typeArguments = clazz.getTypeParameters();
        if (typeArguments.length == 0) {
            return clazz;
        }
        return javaXClazz.getTypeEnvironment().bind(new ParameterizedType() {
            @Override
            public Type[] getActualTypeArguments() {
                return typeArguments;
            }
            
            @Override
            public Type getRawType() {
                return clazz;
            }
            
            @Override
            public Type getOwnerType() {
                return null;
            }
        });
    }
    
    @Override
    public boolean equals(final XClass class1, final Class class2) {
        if (class1 == null) {
            return class2 == null;
        }
        return ((JavaXClass)class1).toClass().equals(class2);
    }
    
    public TypeEnvironment toApproximatingEnvironment(final TypeEnvironment context) {
        return TypeEnvironmentFactory.toApproximatingEnvironment(context);
    }
    
    @Override
    public AnnotationReader buildAnnotationReader(final AnnotatedElement annotatedElement) {
        return this.getMetadataProvider().getAnnotationReader(annotatedElement);
    }
    
    @Override
    public Map getDefaults() {
        return this.getMetadataProvider().getDefaults();
    }
    
    @Override
    public void reset() {
        final boolean wasEmpty = this.empty.getAndSet(true);
        if (!wasEmpty) {
            this.xClasses.clear();
            this.packagesToXPackages = null;
            this.xProperties.clear();
            this.xMethods.clear();
            if (JavaReflectionManager.METADATA_CACHE_DIAGNOSTICS) {
                new RuntimeException("Diagnostics message : Caches now empty").printStackTrace();
            }
        }
        if (this.metadataProvider != null) {
            this.metadataProvider.reset();
        }
    }
    
    private void used() {
        final boolean wasEmpty = this.empty.getAndSet(false);
        if (wasEmpty && JavaReflectionManager.METADATA_CACHE_DIAGNOSTICS) {
            new RuntimeException("Diagnostics message : Caches now being used").printStackTrace();
        }
    }
    
    static {
        METADATA_CACHE_DIAGNOSTICS = Boolean.getBoolean("ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.METADATA_CACHE_DIAGNOSTICS");
    }
}
