// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KCallable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KTypeParameter;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KVariance;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.full.KClassifiers;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.ClassBasedDeclarationContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KTypeProjection;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClassifier;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KMutableProperty2;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.MutablePropertyReference2;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty2;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference2;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KMutableProperty1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.MutablePropertyReference1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KMutableProperty0;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.MutablePropertyReference0;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty0;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference0;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.CallableReference;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.FunctionReference;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KFunction;
import xyz.jpenilla.announcerplus.lib.kotlin.Function;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.ReflectLambdaKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.FunctionBase;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Lambda;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KDeclarationContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.ReflectionFactory;

public class ReflectionFactoryImpl extends ReflectionFactory
{
    @Override
    public KClass createKotlinClass(final Class javaClass) {
        return new KClassImpl(javaClass);
    }
    
    @Override
    public KClass createKotlinClass(final Class javaClass, final String internalName) {
        return new KClassImpl(javaClass);
    }
    
    @Override
    public KDeclarationContainer getOrCreateKotlinPackage(final Class javaClass, final String moduleName) {
        return CachesKt.getOrCreateKotlinPackage((Class<Object>)javaClass);
    }
    
    @Override
    public KClass getOrCreateKotlinClass(final Class javaClass) {
        return CachesKt.getOrCreateKotlinClass((Class<Object>)javaClass);
    }
    
    @Override
    public KClass getOrCreateKotlinClass(final Class javaClass, final String internalName) {
        return CachesKt.getOrCreateKotlinClass((Class<Object>)javaClass);
    }
    
    @Override
    public String renderLambdaToString(final Lambda lambda) {
        return this.renderLambdaToString((FunctionBase)lambda);
    }
    
    @Override
    public String renderLambdaToString(final FunctionBase lambda) {
        final KFunction kFunction = ReflectLambdaKt.reflect((Function<?>)lambda);
        if (kFunction != null) {
            final KFunctionImpl impl = UtilKt.asKFunctionImpl(kFunction);
            if (impl != null) {
                return ReflectionObjectRenderer.INSTANCE.renderLambda(impl.getDescriptor());
            }
        }
        return super.renderLambdaToString(lambda);
    }
    
    @Override
    public KFunction function(final FunctionReference f) {
        return new KFunctionImpl(getOwner(f), f.getName(), f.getSignature(), f.getBoundReceiver());
    }
    
    @Override
    public KProperty0 property0(final PropertyReference0 p) {
        return new KProperty0Impl(getOwner(p), p.getName(), p.getSignature(), p.getBoundReceiver());
    }
    
    @Override
    public KMutableProperty0 mutableProperty0(final MutablePropertyReference0 p) {
        return new KMutableProperty0Impl(getOwner(p), p.getName(), p.getSignature(), p.getBoundReceiver());
    }
    
    @Override
    public KProperty1 property1(final PropertyReference1 p) {
        return new KProperty1Impl(getOwner(p), p.getName(), p.getSignature(), p.getBoundReceiver());
    }
    
    @Override
    public KMutableProperty1 mutableProperty1(final MutablePropertyReference1 p) {
        return new KMutableProperty1Impl(getOwner(p), p.getName(), p.getSignature(), p.getBoundReceiver());
    }
    
    @Override
    public KProperty2 property2(final PropertyReference2 p) {
        return new KProperty2Impl(getOwner(p), p.getName(), p.getSignature());
    }
    
    @Override
    public KMutableProperty2 mutableProperty2(final MutablePropertyReference2 p) {
        return new KMutableProperty2Impl(getOwner(p), p.getName(), p.getSignature());
    }
    
    private static KDeclarationContainerImpl getOwner(final CallableReference reference) {
        final KDeclarationContainer owner = reference.getOwner();
        return (owner instanceof KDeclarationContainerImpl) ? ((KDeclarationContainerImpl)owner) : EmptyContainerForLocal.INSTANCE;
    }
    
    @Override
    public KType typeOf(final KClassifier klass, final List<KTypeProjection> arguments, final boolean isMarkedNullable) {
        if (klass instanceof ClassBasedDeclarationContainer) {
            return CachesKt.getOrCreateKType(((ClassBasedDeclarationContainer)klass).getJClass(), arguments, isMarkedNullable);
        }
        return KClassifiers.createType(klass, arguments, isMarkedNullable, Collections.emptyList());
    }
    
    @Override
    public KTypeParameter typeParameter(final Object container, final String name, final KVariance variance, final boolean isReified) {
        List<KTypeParameter> typeParameters;
        if (container instanceof KClass) {
            typeParameters = ((KClass)container).getTypeParameters();
        }
        else {
            if (!(container instanceof KCallable)) {
                throw new IllegalArgumentException("Type parameter container must be a class or a callable: " + container);
            }
            typeParameters = ((KCallable)container).getTypeParameters();
        }
        for (final KTypeParameter typeParameter : typeParameters) {
            if (typeParameter.getName().equals(name)) {
                return typeParameter;
            }
        }
        throw new IllegalArgumentException("Type parameter " + name + " is not found in container: " + container);
    }
    
    @Override
    public void setUpperBounds(final KTypeParameter typeParameter, final List<KType> bounds) {
    }
    
    @Override
    public KType platformType(final KType lowerBound, final KType upperBound) {
        return TypeOfImplKt.createPlatformKType(lowerBound, upperBound);
    }
    
    @Override
    public KType mutableCollectionType(final KType type) {
        return TypeOfImplKt.createMutableCollectionKType(type);
    }
    
    @Override
    public KType nothingType(final KType type) {
        return TypeOfImplKt.createNothingType(type);
    }
    
    public static void clearCaches() {
        CachesKt.clearCaches();
        ModuleByClassLoaderKt.clearModuleByClassLoaderCache();
    }
}
