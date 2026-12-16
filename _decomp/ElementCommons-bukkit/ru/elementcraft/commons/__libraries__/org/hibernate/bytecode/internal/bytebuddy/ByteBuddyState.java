// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.internal.bytebuddy;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.asm.MemberSubstitution;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.asm.AsmVisitorWrapper;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.ProxyConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PrimeAmongSecondarySupertypes;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.FieldAccessor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.MethodDelegation;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.securitymanager.SystemSecurityManager;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.TypeValidation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.TypeCache;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.bytebuddy.EnhancerImplConstants;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ByteBuddy;
import java.lang.invoke.MethodHandles;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public final class ByteBuddyState
{
    private static final CoreMessageLogger LOG;
    private static final MethodHandles.Lookup LOOKUP;
    private static final boolean DEBUG = false;
    private final ByteBuddy byteBuddy;
    private final ProxyDefinitionHelpers proxyDefinitionHelpers;
    private final ClassRewriter classRewriter;
    private final EnhancerImplConstants enhancerConstants;
    private final TypeCache<TypeCache.SimpleKey> proxyCache;
    private final TypeCache<TypeCache.SimpleKey> basicProxyCache;
    
    public ByteBuddyState() {
        this(ClassFileVersion.ofThisVm(ClassFileVersion.JAVA_V11));
    }
    
    ByteBuddyState(final ClassFileVersion classFileVersion) {
        this.proxyDefinitionHelpers = new ProxyDefinitionHelpers();
        this.enhancerConstants = new EnhancerImplConstants();
        this.byteBuddy = new ByteBuddy(classFileVersion).with(TypeValidation.DISABLED);
        this.proxyCache = new TypeCache<TypeCache.SimpleKey>(TypeCache.Sort.WEAK);
        this.basicProxyCache = new TypeCache<TypeCache.SimpleKey>(TypeCache.Sort.WEAK);
        if (SystemSecurityManager.isSecurityManagerEnabled()) {
            this.classRewriter = new SecurityManagerClassRewriter();
        }
        else {
            this.classRewriter = new StandardClassRewriter();
        }
    }
    
    public Class<?> loadProxy(final Class<?> referenceClass, final TypeCache.SimpleKey cacheKey, final Function<ByteBuddy, DynamicType.Builder<?>> makeProxyFunction) {
        return this.load(referenceClass, this.proxyCache, cacheKey, makeProxyFunction);
    }
    
    Class<?> loadBasicProxy(final Class<?> referenceClass, final TypeCache.SimpleKey cacheKey, final Function<ByteBuddy, DynamicType.Builder<?>> makeProxyFunction) {
        return this.load(referenceClass, this.basicProxyCache, cacheKey, makeProxyFunction);
    }
    
    public Class<?> load(final Class<?> referenceClass, final Function<ByteBuddy, DynamicType.Builder<?>> makeClassFunction) {
        final DynamicType.Unloaded<?> result = this.make(makeClassFunction.apply(this.byteBuddy));
        return result.load(referenceClass.getClassLoader(), resolveClassLoadingStrategy(referenceClass)).getLoaded();
    }
    
    public byte[] rewrite(final TypePool typePool, final String className, final Function<ByteBuddy, DynamicType.Builder<?>> rewriteClassFunction) {
        final DynamicType.Builder<?> builder = rewriteClassFunction.apply(this.byteBuddy);
        if (builder == null) {
            return null;
        }
        return this.make(typePool, builder).getBytes();
    }
    
    public ProxyDefinitionHelpers getProxyDefinitionHelpers() {
        return this.proxyDefinitionHelpers;
    }
    
    void clearState() {
        this.proxyCache.clear();
        this.basicProxyCache.clear();
    }
    
    private Class<?> load(final Class<?> referenceClass, final TypeCache<TypeCache.SimpleKey> cache, final TypeCache.SimpleKey cacheKey, final Function<ByteBuddy, DynamicType.Builder<?>> makeProxyFunction) {
        return cache.findOrInsert(referenceClass.getClassLoader(), cacheKey, () -> {
            final PrivilegedAction<Class<?>> delegateToPrivilegedAction = new PrivilegedAction<Class<?>>() {
                final /* synthetic */ Function val$makeProxyFunction;
                final /* synthetic */ Class val$referenceClass;
                
                @Override
                public Class<?> run() {
                    return ByteBuddyState.this.make(this.val$makeProxyFunction.apply(ByteBuddyState.this.byteBuddy)).load(this.val$referenceClass.getClassLoader(), ByteBuddyState.resolveClassLoadingStrategy(this.val$referenceClass)).getLoaded();
                }
            };
            return SystemSecurityManager.isSecurityManagerEnabled() ? AccessController.doPrivileged(delegateToPrivilegedAction) : delegateToPrivilegedAction.run();
        }, cache);
    }
    
    public DynamicType.Unloaded<?> make(final Function<ByteBuddy, DynamicType.Builder<?>> makeProxyFunction) {
        return this.make(makeProxyFunction.apply(this.byteBuddy));
    }
    
    public DynamicType.Unloaded<?> make(final TypePool typePool, final Function<ByteBuddy, DynamicType.Builder<?>> makeProxyFunction) {
        return this.make(typePool, makeProxyFunction.apply(this.byteBuddy));
    }
    
    private DynamicType.Unloaded<?> make(final DynamicType.Builder<?> builder) {
        return this.make(null, builder);
    }
    
    private DynamicType.Unloaded<?> make(final TypePool typePool, DynamicType.Builder<?> builder) {
        builder = this.classRewriter.installReflectionMethodVisitors(builder);
        DynamicType.Unloaded<?> unloadedClass;
        if (typePool != null) {
            unloadedClass = builder.make(typePool);
        }
        else {
            unloadedClass = builder.make();
        }
        this.classRewriter.registerAuthorizedClass(unloadedClass);
        return unloadedClass;
    }
    
    public EnhancerImplConstants getEnhancerConstants() {
        return this.enhancerConstants;
    }
    
    private static ClassLoadingStrategy<ClassLoader> resolveClassLoadingStrategy(final Class<?> originalClass) {
        try {
            return ClassLoadingStrategy.UsingLookup.of(MethodHandles.privateLookupIn(originalClass, ByteBuddyState.LOOKUP));
        }
        catch (final Throwable e) {
            throw new HibernateException(ByteBuddyState.LOG.bytecodeEnhancementFailedUnableToGetPrivateLookupFor(originalClass.getName()), e);
        }
    }
    
    static {
        LOG = CoreLogging.messageLogger(ByteBuddyState.class);
        LOOKUP = MethodHandles.lookup();
    }
    
    private static class GetDeclaredMethodAction implements PrivilegedAction<Method>
    {
        private final Class<?> clazz;
        private final String methodName;
        private final Class<?>[] parameterTypes;
        
        private GetDeclaredMethodAction(final Class<?> clazz, final String methodName, final Class<?>... parameterTypes) {
            this.clazz = clazz;
            this.methodName = methodName;
            this.parameterTypes = parameterTypes;
        }
        
        @Override
        public Method run() {
            try {
                final Method method = this.clazz.getDeclaredMethod(this.methodName, this.parameterTypes);
                return method;
            }
            catch (final NoSuchMethodException e) {
                throw new HibernateException("Unable to prepare getDeclaredMethod()/getMethod() substitution", e);
            }
        }
    }
    
    public static class ProxyDefinitionHelpers
    {
        private final ElementMatcher<? super MethodDescription> groovyGetMetaClassFilter;
        private final ElementMatcher<? super MethodDescription> virtualNotFinalizerFilter;
        private final ElementMatcher<? super MethodDescription> proxyNonInterceptedMethodFilter;
        private final List<ElementMatcher<? super MethodDescription>> toFullyIgnore;
        private final MethodDelegation delegateToInterceptorDispatcherMethodDelegation;
        private final FieldAccessor.PropertyConfigurable interceptorFieldAccessor;
        
        private ProxyDefinitionHelpers() {
            this.toFullyIgnore = new ArrayList<ElementMatcher<? super MethodDescription>>();
            this.groovyGetMetaClassFilter = ElementMatchers.isSynthetic().and(ElementMatchers.named("getMetaClass").and((ElementMatcher<? super Object>)ElementMatchers.returns(td -> "groovy.lang.MetaClass".equals(td.getName()))));
            this.virtualNotFinalizerFilter = ElementMatchers.isVirtual().and(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.isFinalizer()));
            this.proxyNonInterceptedMethodFilter = ElementMatchers.nameStartsWith("$$_hibernate_").and((ElementMatcher<? super Object>)ElementMatchers.isVirtual()).and(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.nameStartsWith("$$_hibernate_read_"))).and(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.nameStartsWith("$$_hibernate_write_")));
            for (final Method m : PrimeAmongSecondarySupertypes.class.getMethods()) {
                this.toFullyIgnore.add(ElementMatchers.isDeclaredBy(PrimeAmongSecondarySupertypes.class).and((ElementMatcher<? super Object>)ElementMatchers.named(m.getName())).and((ElementMatcher<? super Object>)ElementMatchers.takesNoArguments()));
                this.toFullyIgnore.add(ElementMatchers.isDeclaredBy(m.getReturnType()).and((ElementMatcher<? super Object>)ElementMatchers.named(m.getName())).and((ElementMatcher<? super Object>)ElementMatchers.takesNoArguments()));
            }
            final PrivilegedAction<MethodDelegation> delegateToInterceptorDispatcherMethodDelegationPrivilegedAction = new PrivilegedAction<MethodDelegation>() {
                @Override
                public MethodDelegation run() {
                    return MethodDelegation.to(ProxyConfiguration.InterceptorDispatcher.class);
                }
            };
            this.delegateToInterceptorDispatcherMethodDelegation = (SystemSecurityManager.isSecurityManagerEnabled() ? AccessController.doPrivileged(delegateToInterceptorDispatcherMethodDelegationPrivilegedAction) : delegateToInterceptorDispatcherMethodDelegationPrivilegedAction.run());
            final PrivilegedAction<FieldAccessor.PropertyConfigurable> interceptorFieldAccessorPrivilegedAction = new PrivilegedAction<FieldAccessor.PropertyConfigurable>() {
                @Override
                public FieldAccessor.PropertyConfigurable run() {
                    return FieldAccessor.ofField("$$_hibernate_interceptor").withAssigner(Assigner.DEFAULT, Assigner.Typing.DYNAMIC);
                }
            };
            this.interceptorFieldAccessor = (SystemSecurityManager.isSecurityManagerEnabled() ? AccessController.doPrivileged(interceptorFieldAccessorPrivilegedAction) : interceptorFieldAccessorPrivilegedAction.run());
        }
        
        public ElementMatcher<? super MethodDescription> getGroovyGetMetaClassFilter() {
            return this.groovyGetMetaClassFilter;
        }
        
        public ElementMatcher<? super MethodDescription> getVirtualNotFinalizerFilter() {
            return this.virtualNotFinalizerFilter;
        }
        
        public ElementMatcher<? super MethodDescription> getProxyNonInterceptedMethodFilter() {
            return this.proxyNonInterceptedMethodFilter;
        }
        
        public MethodDelegation getDelegateToInterceptorDispatcherMethodDelegation() {
            return this.delegateToInterceptorDispatcherMethodDelegation;
        }
        
        public FieldAccessor.PropertyConfigurable getInterceptorFieldAccessor() {
            return this.interceptorFieldAccessor;
        }
        
        public DynamicType.Builder<?> appendIgnoreAlsoAtEnd(DynamicType.Builder<?> builder) {
            for (final ElementMatcher<? super MethodDescription> m : this.toFullyIgnore) {
                builder = builder.ignoreAlso(m);
            }
            return builder;
        }
    }
    
    private static class SecurityManagerClassRewriter implements ClassRewriter
    {
        private final AsmVisitorWrapper.ForDeclaredMethods getDeclaredMethodMemberSubstitution;
        private final AsmVisitorWrapper.ForDeclaredMethods getMethodMemberSubstitution;
        
        private SecurityManagerClassRewriter() {
            this.getDeclaredMethodMemberSubstitution = getDeclaredMethodMemberSubstitution();
            this.getMethodMemberSubstitution = getMethodMemberSubstitution();
        }
        
        @Override
        public DynamicType.Builder<?> installReflectionMethodVisitors(DynamicType.Builder<?> builder) {
            builder = builder.visit(this.getDeclaredMethodMemberSubstitution);
            return builder.visit(this.getMethodMemberSubstitution);
        }
        
        @Override
        public void registerAuthorizedClass(final DynamicType.Unloaded<?> unloadedClass) {
            HibernateMethodLookupDispatcher.registerAuthorizedClass(unloadedClass.getTypeDescription().getName());
        }
        
        private static AsmVisitorWrapper.ForDeclaredMethods getDeclaredMethodMemberSubstitution() {
            return MemberSubstitution.relaxed().method(ElementMatchers.is(AccessController.doPrivileged((PrivilegedAction<Method>)new GetDeclaredMethodAction(Class.class, "getDeclaredMethod", (Class<?>[])new Class[] { String.class, Class[].class })))).replaceWith(AccessController.doPrivileged((PrivilegedAction<Method>)new GetDeclaredMethodAction(HibernateMethodLookupDispatcher.class, "getDeclaredMethod", (Class<?>[])new Class[] { Class.class, String.class, Class[].class }))).on(ElementMatchers.isTypeInitializer());
        }
        
        private static AsmVisitorWrapper.ForDeclaredMethods getMethodMemberSubstitution() {
            return MemberSubstitution.relaxed().method(ElementMatchers.is(AccessController.doPrivileged((PrivilegedAction<Method>)new GetDeclaredMethodAction(Class.class, "getMethod", (Class<?>[])new Class[] { String.class, Class[].class })))).replaceWith(AccessController.doPrivileged((PrivilegedAction<Method>)new GetDeclaredMethodAction(HibernateMethodLookupDispatcher.class, "getMethod", (Class<?>[])new Class[] { Class.class, String.class, Class[].class }))).on(ElementMatchers.isTypeInitializer());
        }
    }
    
    private static class StandardClassRewriter implements ClassRewriter
    {
        @Override
        public DynamicType.Builder<?> installReflectionMethodVisitors(final DynamicType.Builder<?> builder) {
            return builder;
        }
        
        @Override
        public void registerAuthorizedClass(final DynamicType.Unloaded<?> unloadedClass) {
        }
    }
    
    private interface ClassRewriter
    {
        DynamicType.Builder<?> installReflectionMethodVisitors(final DynamicType.Builder<?> p0);
        
        void registerAuthorizedClass(final DynamicType.Unloaded<?> p0);
    }
}
