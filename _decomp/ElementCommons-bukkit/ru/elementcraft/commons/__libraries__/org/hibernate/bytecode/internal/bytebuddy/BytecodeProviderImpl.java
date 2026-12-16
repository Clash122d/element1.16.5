// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.internal.bytebuddy;

import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.BytecodeLazyAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CompositeTracker;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.primitive.PrimitiveUnboxingDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CompositeOwner;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Managed;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.reference.ReferenceTypeAwareAssigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.primitive.PrimitiveBoxingDelegate;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;
import java.util.Collections;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Label;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.LazyAttributeLoadingInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptable;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ByteBuddy;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.bytebuddy.EnhancerClassLocator;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.bytebuddy.EnhancerImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.Enhancer;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.EnhancementContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Setter;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Getter;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.SetterFieldImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.SetterMethodImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.GetterFieldImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.GetterMethodImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessEmbeddedImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import java.lang.reflect.Type;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.MethodCall;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.NamingStrategy;
import java.lang.reflect.Modifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.ReflectionOptimizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.ProxyFactoryFactory;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.pojo.bytebuddy.ByteBuddyProxyHelper;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.NamedElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.BytecodeProvider;

public class BytecodeProviderImpl implements BytecodeProvider
{
    private static final CoreMessageLogger LOG;
    private static final String INSTANTIATOR_PROXY_NAMING_SUFFIX = "HibernateInstantiator";
    private static final String OPTIMIZER_PROXY_NAMING_SUFFIX = "HibernateAccessOptimizer";
    private static final ElementMatcher.Junction<NamedElement> newInstanceMethodName;
    private static final ElementMatcher.Junction<NamedElement> getPropertyValuesMethodName;
    private static final ElementMatcher.Junction<NamedElement> setPropertyValuesMethodName;
    private static final ElementMatcher.Junction<NamedElement> getPropertyNamesMethodName;
    private static final Member EMBEDDED_MEMBER;
    private final ByteBuddyState byteBuddyState;
    private final ByteBuddyProxyHelper byteBuddyProxyHelper;
    
    public BytecodeProviderImpl() {
        this(ClassFileVersion.ofThisVm(ClassFileVersion.JAVA_V11));
    }
    
    public BytecodeProviderImpl(final ClassFileVersion targetCompatibleJVM) {
        this.byteBuddyState = new ByteBuddyState(targetCompatibleJVM);
        this.byteBuddyProxyHelper = new ByteBuddyProxyHelper(this.byteBuddyState);
    }
    
    @Override
    public ProxyFactoryFactory getProxyFactoryFactory() {
        return new ProxyFactoryFactoryImpl(this.byteBuddyState, this.byteBuddyProxyHelper);
    }
    
    @Override
    public ReflectionOptimizer getReflectionOptimizer(final Class clazz, final String[] getterNames, final String[] setterNames, final Class[] types) {
        Class<?> fastClass;
        if (!clazz.isInterface() && !Modifier.isAbstract(clazz.getModifiers())) {
            final Constructor<?> constructor = findConstructor(clazz);
            if (constructor == null || Modifier.isPrivate(constructor.getModifiers())) {
                fastClass = null;
            }
            else {
                fastClass = this.byteBuddyState.load((Class<?>)clazz, byteBuddy -> {
                    new NamingStrategy.SuffixingRandom("HibernateInstantiator", new NamingStrategy.SuffixingRandom.BaseNameResolver.ForFixedValue(clazz.getName()));
                    final NamingStrategy.SuffixingRandom namingStrategy;
                    return byteBuddy.with(namingStrategy).subclass(ReflectionOptimizer.InstantiationOptimizer.class).method(BytecodeProviderImpl.newInstanceMethodName).intercept(MethodCall.construct(constructor));
                });
            }
        }
        else {
            fastClass = null;
        }
        final Method[] getters = new Method[getterNames.length];
        final Method[] setters = new Method[setterNames.length];
        try {
            findAccessors(clazz, getterNames, setterNames, types, getters, setters);
        }
        catch (final InvalidPropertyAccessorException ex) {
            BytecodeProviderImpl.LOG.unableToGenerateReflectionOptimizer(clazz.getName(), ex.getMessage());
            return null;
        }
        final Class<?> bulkAccessor = this.byteBuddyState.load((Class<?>)clazz, byteBuddy -> {
            new NamingStrategy.SuffixingRandom("HibernateAccessOptimizer", new NamingStrategy.SuffixingRandom.BaseNameResolver.ForFixedValue(clazz.getName()));
            final NamingStrategy.SuffixingRandom namingStrategy2;
            byteBuddy.with(namingStrategy2).subclass(Object.class).implement(ReflectionOptimizer.AccessOptimizer.class).method(BytecodeProviderImpl.getPropertyValuesMethodName);
            new Implementation.Simple(new ByteCodeAppender[] { new GetPropertyValues(clazz, getterNames, getters) });
            final Implementation.Simple simple;
            final DynamicType.Builder.MethodDefinition.ImplementationDefinition<Object> implementationDefinition;
            implementationDefinition.intercept(simple).method(BytecodeProviderImpl.setPropertyValuesMethodName);
            new Implementation.Simple(new ByteCodeAppender[] { new SetPropertyValues(clazz, getterNames, setters) });
            final Implementation.Simple simple2;
            final DynamicType.Builder.MethodDefinition.ImplementationDefinition<Object> implementationDefinition2;
            return implementationDefinition2.intercept(simple2).method(BytecodeProviderImpl.getPropertyNamesMethodName).intercept(MethodCall.call(new CloningPropertyCall(getterNames)));
        });
        try {
            return new ReflectionOptimizerImpl((fastClass != null) ? ((ReflectionOptimizer.InstantiationOptimizer)fastClass.newInstance()) : null, (ReflectionOptimizer.AccessOptimizer)bulkAccessor.newInstance());
        }
        catch (final Exception exception) {
            throw new HibernateException(exception);
        }
    }
    
    @Override
    public ReflectionOptimizer getReflectionOptimizer(final Class<?> clazz, final Map<String, PropertyAccess> propertyAccessMap) {
        Class<?> fastClass;
        if (!clazz.isInterface() && !Modifier.isAbstract(clazz.getModifiers())) {
            final Constructor<?> constructor = findConstructor(clazz);
            if (constructor == null || Modifier.isPrivate(constructor.getModifiers())) {
                fastClass = null;
            }
            else {
                fastClass = this.byteBuddyState.load(clazz, byteBuddy -> {
                    new NamingStrategy.SuffixingRandom("HibernateInstantiator", new NamingStrategy.SuffixingRandom.BaseNameResolver.ForFixedValue(clazz.getName()));
                    final NamingStrategy.SuffixingRandom namingStrategy;
                    return byteBuddy.with(namingStrategy).subclass(ReflectionOptimizer.InstantiationOptimizer.class).method(BytecodeProviderImpl.newInstanceMethodName).intercept(MethodCall.construct(constructor));
                });
            }
        }
        else {
            fastClass = null;
        }
        final Member[] getters = new Member[propertyAccessMap.size()];
        final Member[] setters = new Member[propertyAccessMap.size()];
        try {
            findAccessors(clazz, propertyAccessMap, getters, setters);
        }
        catch (final InvalidPropertyAccessorException ex) {
            BytecodeProviderImpl.LOG.unableToGenerateReflectionOptimizer(clazz.getName(), ex.getMessage());
            return null;
        }
        final Class<?> superClass = this.determineAccessOptimizerSuperClass(clazz, getters, setters);
        final String[] propertyNames = propertyAccessMap.keySet().toArray(new String[0]);
        final Class<?> bulkAccessor = this.byteBuddyState.load(clazz, byteBuddy -> {
            new NamingStrategy.SuffixingRandom("HibernateAccessOptimizer", new NamingStrategy.SuffixingRandom.BaseNameResolver.ForFixedValue(clazz.getName()));
            final NamingStrategy.SuffixingRandom namingStrategy2;
            byteBuddy.with(namingStrategy2).subclass((Class<Object>)superClass).implement(ReflectionOptimizer.AccessOptimizer.class).method(BytecodeProviderImpl.getPropertyValuesMethodName);
            new Implementation.Simple(new ByteCodeAppender[] { new GetPropertyValues(clazz, propertyNames, getters) });
            final Implementation.Simple simple;
            final DynamicType.Builder.MethodDefinition.ImplementationDefinition<Object> implementationDefinition;
            implementationDefinition.intercept(simple).method(BytecodeProviderImpl.setPropertyValuesMethodName);
            new Implementation.Simple(new ByteCodeAppender[] { new SetPropertyValues(clazz, propertyNames, setters) });
            final Implementation.Simple simple2;
            final DynamicType.Builder.MethodDefinition.ImplementationDefinition<Object> implementationDefinition2;
            return implementationDefinition2.intercept(simple2).method(BytecodeProviderImpl.getPropertyNamesMethodName).intercept(MethodCall.call(new CloningPropertyCall(propertyNames)));
        });
        try {
            return new ReflectionOptimizerImpl((fastClass != null) ? ((ReflectionOptimizer.InstantiationOptimizer)fastClass.newInstance()) : null, (ReflectionOptimizer.AccessOptimizer)bulkAccessor.newInstance());
        }
        catch (final Exception exception) {
            throw new HibernateException(exception);
        }
    }
    
    private Class<?> determineAccessOptimizerSuperClass(final Class<?> clazz, final Member[] getters, final Member[] setters) {
        if (clazz.isInterface()) {
            return Object.class;
        }
        final List<ForeignPackageClassInfo> foreignPackageClassInfos = this.createForeignPackageClassInfos(clazz);
        final Iterator<ForeignPackageClassInfo> iterator = foreignPackageClassInfos.iterator();
        ForeignPackageClassInfo foreignPackageClassInfo = null;
        while (iterator.hasNext()) {
            foreignPackageClassInfo = iterator.next();
            for (int i = 0; i < getters.length; ++i) {
                final Member getter = getters[i];
                final Member setter = setters[i];
                if (getter.getDeclaringClass() == foreignPackageClassInfo.clazz && !Modifier.isPublic(getter.getModifiers())) {
                    foreignPackageClassInfo.getters.add(getter);
                }
                if (setter.getDeclaringClass() == foreignPackageClassInfo.clazz && !Modifier.isPublic(setter.getModifiers())) {
                    foreignPackageClassInfo.setters.add(setter);
                }
            }
            if (foreignPackageClassInfo.getters.isEmpty() && foreignPackageClassInfo.setters.isEmpty()) {
                iterator.remove();
            }
        }
        Class<?> superClass = Object.class;
        for (int j = foreignPackageClassInfos.size() - 1; j >= 0; --j) {
            final ForeignPackageClassInfo foreignPackageClassInfo2 = foreignPackageClassInfos.get(j);
            final Class<?> newSuperClass = superClass;
            superClass = this.byteBuddyState.load(foreignPackageClassInfo2.clazz, byteBuddy -> {
                new NamingStrategy.SuffixingRandom("HibernateAccessOptimizer", new NamingStrategy.SuffixingRandom.BaseNameResolver.ForFixedValue(foreignPackageClassInfo.clazz.getName()));
                final NamingStrategy.SuffixingRandom namingStrategy;
                DynamicType.Builder<?> builder = byteBuddy.with(namingStrategy).subclass((Class<?>)newSuperClass);
                foreignPackageClassInfo.getters.iterator();
                final Iterator iterator2;
                while (iterator2.hasNext()) {
                    final Member getter3 = iterator2.next();
                    Class<?> getterType;
                    if (getter3 instanceof Field) {
                        getterType = ((Field)getter3).getType();
                    }
                    else {
                        getterType = ((Method)getter3).getReturnType();
                    }
                    builder.defineMethod("get_" + getter3.getName(), (TypeDefinition)TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(getterType), 12).withParameter(foreignPackageClassInfo.clazz);
                    new Implementation.Simple(new ByteCodeAppender[] { new GetFieldOnArgument(getter3) });
                    final Implementation.Simple simple;
                    final DynamicType.Builder.MethodDefinition.ImplementationDefinition<Object> implementationDefinition;
                    builder = implementationDefinition.intercept(simple);
                }
                foreignPackageClassInfo.setters.iterator();
                final Iterator iterator3;
                while (iterator3.hasNext()) {
                    final Member setter3 = iterator3.next();
                    Class<?> setterType;
                    if (setter3 instanceof Field) {
                        setterType = ((Field)setter3).getType();
                    }
                    else {
                        setterType = ((Method)setter3).getParameterTypes()[0];
                    }
                    builder.defineMethod("set_" + setter3.getName(), (TypeDefinition)TypeDescription.Generic.VOID, 12).withParameter(foreignPackageClassInfo.clazz).withParameter(setterType);
                    new Implementation.Simple(new ByteCodeAppender[] { new SetFieldOnArgument(setter3) });
                    final Implementation.Simple simple2;
                    final DynamicType.Builder.MethodDefinition.ImplementationDefinition<Object> implementationDefinition2;
                    builder = implementationDefinition2.intercept(simple2);
                }
                return builder;
            });
            for (int k = 0; k < getters.length; ++k) {
                final Member getter2 = getters[k];
                final Member setter2 = setters[k];
                if (foreignPackageClassInfo2.getters.contains(getter2)) {
                    getters[k] = new ForeignPackageMember(superClass, getter2);
                }
                if (foreignPackageClassInfo2.setters.contains(setter2)) {
                    setters[k] = new ForeignPackageMember(superClass, setter2);
                }
            }
        }
        return superClass;
    }
    
    private List<ForeignPackageClassInfo> createForeignPackageClassInfos(final Class<?> clazz) {
        final List<ForeignPackageClassInfo> foreignPackageClassInfos = new ArrayList<ForeignPackageClassInfo>();
        for (Class<?> c = clazz.getSuperclass(); c != Object.class; c = c.getSuperclass()) {
            if (!c.getPackageName().equals(clazz.getPackageName())) {
                foreignPackageClassInfos.add(new ForeignPackageClassInfo(c));
            }
        }
        return foreignPackageClassInfos;
    }
    
    public ByteBuddyProxyHelper getByteBuddyProxyHelper() {
        return this.byteBuddyProxyHelper;
    }
    
    private static void findAccessors(final Class<?> clazz, final String[] getterNames, final String[] setterNames, final Class<?>[] types, final Method[] getters, final Method[] setters) {
        final int length = types.length;
        if (setterNames.length != length || getterNames.length != length) {
            throw new HibernateException("bad number of accessors");
        }
        final Class<?>[] getParam = new Class[0];
        final Class<?>[] setParam = { null };
        for (int i = 0; i < length; ++i) {
            if (getterNames[i] != null) {
                final Method getter = findAccessor(clazz, getterNames[i], getParam);
                if (getter.getReturnType() != types[i]) {
                    throw new HibernateException("wrong return type: " + getterNames[i]);
                }
                getters[i] = getter;
            }
            if (setterNames[i] != null) {
                setters[i] = ReflectHelper.setterMethodOrNullBySetterName(clazz, setterNames[i], types[i]);
                if (setters[i] == null) {
                    throw new HibernateException(String.format("cannot find an accessor [%s] on type [%s]", setterNames[i], clazz.getName()));
                }
                if (Modifier.isPrivate(setters[i].getModifiers())) {
                    throw new PrivateAccessorException("private accessor [" + setterNames[i]);
                }
            }
        }
    }
    
    private static void findAccessors(final Class<?> clazz, final Map<String, PropertyAccess> propertyAccessMap, final Member[] getters, final Member[] setters) {
        int i = 0;
        for (final Map.Entry<String, PropertyAccess> entry : propertyAccessMap.entrySet()) {
            final PropertyAccess propertyAccess = entry.getValue();
            if (propertyAccess instanceof PropertyAccessEmbeddedImpl) {
                getters[i] = BytecodeProviderImpl.EMBEDDED_MEMBER;
                setters[i] = BytecodeProviderImpl.EMBEDDED_MEMBER;
                ++i;
            }
            else {
                final Getter getter = propertyAccess.getGetter();
                if (getter == null) {
                    throw new InvalidPropertyAccessorException("invalid getter for property [" + (String)entry.getKey());
                }
                final Setter setter = propertyAccess.getSetter();
                if (setter == null) {
                    throw new InvalidPropertyAccessorException(String.format("cannot find a setter for [%s] on type [%s]", entry.getKey(), clazz.getName()));
                }
                Member getterMember;
                if (getter instanceof GetterMethodImpl) {
                    getterMember = getter.getMethod();
                }
                else {
                    if (!(getter instanceof GetterFieldImpl)) {
                        throw new InvalidPropertyAccessorException(String.format("cannot find a getter for [%s] on type [%s]", entry.getKey(), clazz.getName()));
                    }
                    getterMember = ((GetterFieldImpl)getter).getField();
                }
                Member setterMember;
                if (setter instanceof SetterMethodImpl) {
                    setterMember = setter.getMethod();
                }
                else {
                    if (!(setter instanceof SetterFieldImpl)) {
                        throw new InvalidPropertyAccessorException(String.format("cannot find a setter for [%s] on type [%s]", entry.getKey(), clazz.getName()));
                    }
                    setterMember = ((SetterFieldImpl)setter).getField();
                    if (Modifier.isFinal(setterMember.getModifiers())) {
                        throw new InvalidPropertyAccessorException("final accessor [" + setterMember.getName());
                    }
                }
                if (Modifier.isPrivate(getterMember.getModifiers())) {
                    throw new PrivateAccessorException("private accessor [" + getterMember.getName());
                }
                if (Modifier.isPrivate(setterMember.getModifiers())) {
                    throw new PrivateAccessorException("private accessor [" + setterMember.getName());
                }
                getters[i] = getterMember;
                setters[i] = setterMember;
                ++i;
            }
        }
    }
    
    private static Method findAccessor(final Class<?> containerClazz, final String name, final Class<?>[] params) throws PrivateAccessorException {
        Class<?> clazz = containerClazz;
        try {
            return clazz.getMethod(name, params);
        }
        catch (final NoSuchMethodException ex) {
            while (true) {
                try {
                    final Method method = clazz.getDeclaredMethod(name, params);
                    if (Modifier.isPrivate(method.getModifiers())) {
                        throw new PrivateAccessorException("private accessor [" + name);
                    }
                    return method;
                }
                catch (final NoSuchMethodException e) {
                    clazz = clazz.getSuperclass();
                    if (clazz == null) {
                        throw new HibernateException(String.format("cannot find an accessor [%s] on type [%s]", name, containerClazz.getName()));
                    }
                    continue;
                }
                break;
            }
        }
    }
    
    private static Constructor<?> findConstructor(final Class<?> clazz) {
        try {
            return clazz.getDeclaredConstructor((Class<?>[])new Class[0]);
        }
        catch (final NoSuchMethodException e) {
            return null;
        }
    }
    
    @Override
    public Enhancer getEnhancer(final EnhancementContext enhancementContext) {
        return new EnhancerImpl(enhancementContext, this.byteBuddyState);
    }
    
    public Enhancer getEnhancer(final EnhancementContext enhancementContext, final EnhancerClassLocator classLocator) {
        return new EnhancerImpl(enhancementContext, this.byteBuddyState, classLocator);
    }
    
    @Override
    public void resetCaches() {
        this.byteBuddyState.clearState();
    }
    
    static {
        LOG = CoreLogging.messageLogger(BytecodeProviderImpl.class);
        newInstanceMethodName = ElementMatchers.named("newInstance");
        getPropertyValuesMethodName = ElementMatchers.named("getPropertyValues");
        setPropertyValuesMethodName = ElementMatchers.named("setPropertyValues");
        getPropertyNamesMethodName = ElementMatchers.named("getPropertyNames");
        EMBEDDED_MEMBER = new Member() {
            @Override
            public Class<?> getDeclaringClass() {
                return null;
            }
            
            @Override
            public String getName() {
                return null;
            }
            
            @Override
            public int getModifiers() {
                return 0;
            }
            
            @Override
            public boolean isSynthetic() {
                return false;
            }
        };
    }
    
    private static class ForeignPackageClassInfo
    {
        final Class<?> clazz;
        final List<Member> getters;
        final List<Member> setters;
        
        public ForeignPackageClassInfo(final Class<?> clazz) {
            this.getters = new ArrayList<Member>();
            this.setters = new ArrayList<Member>();
            this.clazz = clazz;
        }
    }
    
    private static class ForeignPackageMember implements Member
    {
        private final Class<?> foreignPackageAccessor;
        private final Member member;
        
        public ForeignPackageMember(final Class<?> foreignPackageAccessor, final Member member) {
            this.foreignPackageAccessor = foreignPackageAccessor;
            this.member = member;
        }
        
        public Class<?> getForeignPackageAccessor() {
            return this.foreignPackageAccessor;
        }
        
        public Member getMember() {
            return this.member;
        }
        
        @Override
        public Class<?> getDeclaringClass() {
            return this.member.getDeclaringClass();
        }
        
        @Override
        public String getName() {
            return this.member.getName();
        }
        
        @Override
        public int getModifiers() {
            return this.member.getModifiers();
        }
        
        @Override
        public boolean isSynthetic() {
            return this.member.isSynthetic();
        }
    }
    
    private static class GetFieldOnArgument implements ByteCodeAppender
    {
        private final Member getterMember;
        
        public GetFieldOnArgument(final Member getterMember) {
            this.getterMember = getterMember;
        }
        
        @Override
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
            methodVisitor.visitVarInsn(25, 0);
            Class<?> type;
            if (this.getterMember instanceof Method) {
                final Method getter = (Method)this.getterMember;
                type = getter.getReturnType();
                methodVisitor.visitMethodInsn(getter.getDeclaringClass().isInterface() ? 185 : 182, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(getter.getDeclaringClass()), getter.getName(), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(getter), getter.getDeclaringClass().isInterface());
            }
            else {
                final Field getter2 = (Field)this.getterMember;
                type = getter2.getType();
                methodVisitor.visitFieldInsn(180, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(getter2.getDeclaringClass()), getter2.getName(), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getDescriptor(type));
            }
            methodVisitor.visitInsn(this.getReturnOpCode(type));
            return new Size(2, instrumentedMethod.getStackSize());
        }
        
        private int getReturnOpCode(final Class<?> type) {
            if (!type.isPrimitive()) {
                return 176;
            }
            final String typeName = type.getTypeName();
            switch (typeName) {
                case "long": {
                    return 173;
                }
                case "float": {
                    return 174;
                }
                case "double": {
                    return 175;
                }
                default: {
                    return 172;
                }
            }
        }
    }
    
    private static class SetFieldOnArgument implements ByteCodeAppender
    {
        private final Member setterMember;
        
        public SetFieldOnArgument(final Member setterMember) {
            this.setterMember = setterMember;
        }
        
        @Override
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
            methodVisitor.visitVarInsn(25, 0);
            Class<?> type;
            if (this.setterMember instanceof Method) {
                final Method setter = (Method)this.setterMember;
                type = setter.getParameterTypes()[0];
                methodVisitor.visitVarInsn(this.getLoadOpCode(type), 1);
                methodVisitor.visitMethodInsn(setter.getDeclaringClass().isInterface() ? 185 : 182, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(setter.getDeclaringClass()), setter.getName(), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(Void.TYPE), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(type)), setter.getDeclaringClass().isInterface());
                if (setter.getReturnType() != Void.TYPE) {
                    final String typeName = setter.getReturnType().getTypeName();
                    switch (typeName) {
                        case "long":
                        case "double": {
                            methodVisitor.visitInsn(88);
                            break;
                        }
                        default: {
                            methodVisitor.visitInsn(87);
                            break;
                        }
                    }
                }
            }
            else {
                final Field setter2 = (Field)this.setterMember;
                type = setter2.getType();
                methodVisitor.visitVarInsn(this.getLoadOpCode(type), 1);
                methodVisitor.visitFieldInsn(181, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(setter2.getDeclaringClass()), setter2.getName(), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getDescriptor(type));
            }
            methodVisitor.visitInsn(177);
            return new Size(this.is64BitType(type) ? 3 : 2, instrumentedMethod.getStackSize());
        }
        
        private int getLoadOpCode(final Class<?> type) {
            if (!type.isPrimitive()) {
                return 25;
            }
            final String typeName = type.getTypeName();
            switch (typeName) {
                case "long": {
                    return 22;
                }
                case "float": {
                    return 23;
                }
                case "double": {
                    return 24;
                }
                default: {
                    return 21;
                }
            }
        }
        
        private boolean is64BitType(final Class<?> type) {
            return type == Long.TYPE || type == Double.TYPE;
        }
    }
    
    private static class GetPropertyValues implements ByteCodeAppender
    {
        private final Class<?> clazz;
        private final String[] propertyNames;
        private final Member[] getters;
        private final boolean persistentAttributeInterceptable;
        
        public GetPropertyValues(final Class<?> clazz, final String[] propertyNames, final Member[] getters) {
            this.clazz = clazz;
            this.propertyNames = propertyNames;
            this.getters = getters;
            this.persistentAttributeInterceptable = PersistentAttributeInterceptable.class.isAssignableFrom(clazz);
        }
        
        @Override
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
            if (this.persistentAttributeInterceptable) {
                methodVisitor.visitVarInsn(25, 1);
                methodVisitor.visitTypeInsn(192, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.clazz));
                methodVisitor.visitMethodInsn(182, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.clazz), "$$_hibernate_getInterceptor", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(PersistentAttributeInterceptor.class), new ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type[0]), false);
                methodVisitor.visitInsn(89);
                methodVisitor.visitTypeInsn(193, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(LazyAttributeLoadingInterceptor.class));
                final Label instanceofFalseLabel = new Label();
                methodVisitor.visitJumpInsn(153, instanceofFalseLabel);
                methodVisitor.visitTypeInsn(192, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(LazyAttributeLoadingInterceptor.class));
                methodVisitor.visitVarInsn(58, 2);
                final Label instanceofEndLabel = new Label();
                methodVisitor.visitJumpInsn(167, instanceofEndLabel);
                methodVisitor.visitLabel(instanceofFalseLabel);
                implementationContext.getFrameGeneration().full(methodVisitor, Arrays.asList(TypeDescription.ForLoadedType.of(PersistentAttributeInterceptor.class)), Arrays.asList(implementationContext.getInstrumentedType(), TypeDescription.ForLoadedType.of(Object.class)));
                methodVisitor.visitInsn(87);
                methodVisitor.visitInsn(1);
                methodVisitor.visitVarInsn(58, 2);
                methodVisitor.visitLabel(instanceofEndLabel);
                implementationContext.getFrameGeneration().full(methodVisitor, Collections.emptyList(), Arrays.asList(implementationContext.getInstrumentedType(), TypeDescription.ForLoadedType.of(Object.class), TypeDescription.ForLoadedType.of(LazyAttributeLoadingInterceptor.class)));
            }
            methodVisitor.visitLdcInsn(this.getters.length);
            methodVisitor.visitTypeInsn(189, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(Object.class));
            for (int index = 0; index < this.getters.length; ++index) {
                final Member getterMember = this.getters[index];
                methodVisitor.visitInsn(89);
                methodVisitor.visitLdcInsn(index);
                final Label arrayStoreLabel = new Label();
                if (getterMember == BytecodeProviderImpl.EMBEDDED_MEMBER) {
                    methodVisitor.visitVarInsn(25, 1);
                }
                else {
                    if (this.persistentAttributeInterceptable) {
                        final Label extractValueLabel = new Label();
                        methodVisitor.visitVarInsn(25, 2);
                        methodVisitor.visitJumpInsn(198, extractValueLabel);
                        methodVisitor.visitVarInsn(25, 2);
                        methodVisitor.visitLdcInsn(this.propertyNames[index]);
                        methodVisitor.visitMethodInsn(182, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(LazyAttributeLoadingInterceptor.class), "isAttributeLoaded", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(Boolean.TYPE), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(String.class)), false);
                        methodVisitor.visitJumpInsn(154, extractValueLabel);
                        methodVisitor.visitFieldInsn(178, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(LazyPropertyInitializer.class), "UNFETCHED_PROPERTY", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getDescriptor(Serializable.class));
                        methodVisitor.visitJumpInsn(167, arrayStoreLabel);
                        methodVisitor.visitLabel(extractValueLabel);
                        implementationContext.getFrameGeneration().full(methodVisitor, Arrays.asList(TypeDescription.ForLoadedType.of(Object[].class), TypeDescription.ForLoadedType.of(Object[].class), TypeDescription.ForLoadedType.of(Integer.TYPE)), Arrays.asList(implementationContext.getInstrumentedType(), TypeDescription.ForLoadedType.of(Object.class), TypeDescription.ForLoadedType.of(LazyAttributeLoadingInterceptor.class)));
                    }
                    methodVisitor.visitVarInsn(25, 1);
                    methodVisitor.visitTypeInsn(192, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.clazz));
                    Class<?> type;
                    if (getterMember instanceof Method) {
                        final Method getter = (Method)getterMember;
                        type = getter.getReturnType();
                        methodVisitor.visitMethodInsn(getter.getDeclaringClass().isInterface() ? 185 : 182, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(getter.getDeclaringClass()), getter.getName(), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(getter), getter.getDeclaringClass().isInterface());
                    }
                    else if (getterMember instanceof Field) {
                        final Field getter2 = (Field)getterMember;
                        type = getter2.getType();
                        methodVisitor.visitFieldInsn(180, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(getter2.getDeclaringClass()), getter2.getName(), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getDescriptor(type));
                    }
                    else {
                        assert getterMember instanceof ForeignPackageMember;
                        final ForeignPackageMember foreignPackageMember = (ForeignPackageMember)getterMember;
                        final Member underlyingMember = foreignPackageMember.getMember();
                        if (underlyingMember instanceof Method) {
                            final Method getter3 = (Method)underlyingMember;
                            type = getter3.getReturnType();
                        }
                        else {
                            final Field getter4 = (Field)underlyingMember;
                            type = getter4.getType();
                        }
                        methodVisitor.visitMethodInsn(184, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(foreignPackageMember.getForeignPackageAccessor()), "get_" + getterMember.getName(), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(type), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(underlyingMember.getDeclaringClass())), false);
                    }
                    if (type.isPrimitive()) {
                        PrimitiveBoxingDelegate.forPrimitive(new TypeDescription.ForLoadedType(type)).assignBoxedTo(TypeDescription.Generic.OBJECT, ReferenceTypeAwareAssigner.INSTANCE, Assigner.Typing.STATIC).apply(methodVisitor, implementationContext);
                    }
                }
                if (this.persistentAttributeInterceptable) {
                    methodVisitor.visitLabel(arrayStoreLabel);
                    implementationContext.getFrameGeneration().full(methodVisitor, Arrays.asList(TypeDescription.ForLoadedType.of(Object[].class), TypeDescription.ForLoadedType.of(Object[].class), TypeDescription.ForLoadedType.of(Integer.TYPE), TypeDescription.ForLoadedType.of(Object.class)), Arrays.asList(implementationContext.getInstrumentedType(), TypeDescription.ForLoadedType.of(Object.class), TypeDescription.ForLoadedType.of(LazyAttributeLoadingInterceptor.class)));
                }
                methodVisitor.visitInsn(83);
            }
            methodVisitor.visitInsn(176);
            return new Size(6, instrumentedMethod.getStackSize() + 1);
        }
    }
    
    private static class SetPropertyValues implements ByteCodeAppender
    {
        private final Class<?> clazz;
        private final String[] propertyNames;
        private final Member[] setters;
        private final boolean enhanced;
        
        public SetPropertyValues(final Class<?> clazz, final String[] propertyNames, final Member[] setters) {
            this.clazz = clazz;
            this.propertyNames = propertyNames;
            this.setters = setters;
            this.enhanced = Managed.class.isAssignableFrom(clazz);
        }
        
        @Override
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
            final boolean persistentAttributeInterceptable = PersistentAttributeInterceptable.class.isAssignableFrom(this.clazz);
            final boolean compositeOwner = CompositeOwner.class.isAssignableFrom(this.clazz);
            Label currentLabel = null;
            Label nextLabel = new Label();
            for (int index = 0; index < this.setters.length; ++index) {
                final Member setterMember = this.setters[index];
                if (this.enhanced && currentLabel != null) {
                    methodVisitor.visitLabel(currentLabel);
                    implementationContext.getFrameGeneration().same(methodVisitor, instrumentedMethod.getParameters().asTypeList());
                }
                if (setterMember != BytecodeProviderImpl.EMBEDDED_MEMBER) {
                    methodVisitor.visitVarInsn(25, 1);
                    methodVisitor.visitTypeInsn(192, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.clazz));
                    methodVisitor.visitVarInsn(25, 2);
                    methodVisitor.visitLdcInsn(index);
                    methodVisitor.visitInsn(50);
                    if (this.enhanced) {
                        methodVisitor.visitInsn(89);
                        methodVisitor.visitFieldInsn(178, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(LazyPropertyInitializer.class), "UNFETCHED_PROPERTY", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getDescriptor(Serializable.class));
                        final Label setterLabel = new Label();
                        methodVisitor.visitJumpInsn(166, setterLabel);
                        methodVisitor.visitInsn(87);
                        methodVisitor.visitInsn(87);
                        methodVisitor.visitJumpInsn(167, nextLabel);
                        methodVisitor.visitLabel(setterLabel);
                        implementationContext.getFrameGeneration().full(methodVisitor, Arrays.asList(TypeDescription.ForLoadedType.of(this.clazz), TypeDescription.ForLoadedType.of(Object.class)), Arrays.asList(implementationContext.getInstrumentedType(), TypeDescription.ForLoadedType.of(Object.class), TypeDescription.ForLoadedType.of(Object[].class)));
                    }
                    Class<?> type;
                    if (setterMember instanceof Method) {
                        final Method setter = (Method)setterMember;
                        type = setter.getParameterTypes()[0];
                    }
                    else if (setterMember instanceof Field) {
                        final Field field = (Field)setterMember;
                        type = field.getType();
                    }
                    else {
                        final ForeignPackageMember foreignPackageMember = (ForeignPackageMember)setterMember;
                        final Member underlyingMember = foreignPackageMember.getMember();
                        if (underlyingMember instanceof Method) {
                            final Method setter2 = (Method)underlyingMember;
                            type = setter2.getParameterTypes()[0];
                        }
                        else {
                            final Field field2 = (Field)underlyingMember;
                            type = field2.getType();
                        }
                    }
                    if (type.isPrimitive()) {
                        PrimitiveUnboxingDelegate.forReferenceType(TypeDescription.Generic.OBJECT).assignUnboxedTo(new TypeDescription.Generic.OfNonGenericType.ForLoadedType(type), ReferenceTypeAwareAssigner.INSTANCE, Assigner.Typing.DYNAMIC).apply(methodVisitor, implementationContext);
                    }
                    else {
                        methodVisitor.visitTypeInsn(192, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(type));
                    }
                    if (setterMember instanceof Method) {
                        final Method setter = (Method)setterMember;
                        methodVisitor.visitMethodInsn(setter.getDeclaringClass().isInterface() ? 185 : 182, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(setter.getDeclaringClass()), setter.getName(), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(setter), setter.getDeclaringClass().isInterface());
                        if (setter.getReturnType() != Void.TYPE) {
                            final String typeName = setter.getReturnType().getTypeName();
                            switch (typeName) {
                                case "long":
                                case "double": {
                                    methodVisitor.visitInsn(88);
                                    break;
                                }
                                default: {
                                    methodVisitor.visitInsn(87);
                                    break;
                                }
                            }
                        }
                    }
                    else if (setterMember instanceof Field) {
                        final Field field = (Field)setterMember;
                        methodVisitor.visitFieldInsn(181, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(field.getDeclaringClass()), field.getName(), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getDescriptor(type));
                    }
                    else {
                        final ForeignPackageMember foreignPackageMember = (ForeignPackageMember)setterMember;
                        methodVisitor.visitMethodInsn(184, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(foreignPackageMember.getForeignPackageAccessor()), "set_" + setterMember.getName(), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(Void.TYPE), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(foreignPackageMember.getMember().getDeclaringClass()), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(type)), false);
                    }
                    if (this.enhanced) {
                        final boolean compositeTracker = CompositeTracker.class.isAssignableFrom(type);
                        if (compositeOwner && (compositeTracker || !Modifier.isFinal(type.getModifiers()))) {
                            methodVisitor.visitVarInsn(25, 2);
                            methodVisitor.visitLdcInsn(index);
                            methodVisitor.visitInsn(50);
                            methodVisitor.visitInsn(89);
                            final Label compositeTrackerFalseLabel = new Label();
                            String compositeTrackerType;
                            boolean isInterface;
                            if (compositeTracker) {
                                compositeTrackerType = ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(type);
                                isInterface = false;
                                methodVisitor.visitJumpInsn(198, compositeTrackerFalseLabel);
                            }
                            else {
                                methodVisitor.visitTypeInsn(193, compositeTrackerType = ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(CompositeTracker.class));
                                isInterface = true;
                                methodVisitor.visitJumpInsn(153, compositeTrackerFalseLabel);
                            }
                            methodVisitor.visitTypeInsn(192, compositeTrackerType);
                            methodVisitor.visitLdcInsn(this.propertyNames[index]);
                            methodVisitor.visitVarInsn(25, 1);
                            methodVisitor.visitTypeInsn(192, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.clazz));
                            methodVisitor.visitMethodInsn(isInterface ? 185 : 182, compositeTrackerType, "$$_hibernate_setOwner", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(Void.TYPE), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(String.class), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(CompositeOwner.class)), isInterface);
                            final Label compositeTrackerEndLabel = new Label();
                            methodVisitor.visitJumpInsn(167, compositeTrackerEndLabel);
                            methodVisitor.visitLabel(compositeTrackerFalseLabel);
                            implementationContext.getFrameGeneration().full(methodVisitor, Arrays.asList(TypeDescription.ForLoadedType.of(Object.class)), Arrays.asList(implementationContext.getInstrumentedType(), TypeDescription.ForLoadedType.of(Object.class), TypeDescription.ForLoadedType.of(Object[].class)));
                            methodVisitor.visitInsn(87);
                            methodVisitor.visitLabel(compositeTrackerEndLabel);
                            implementationContext.getFrameGeneration().same(methodVisitor, instrumentedMethod.getParameters().asTypeList());
                        }
                        if (persistentAttributeInterceptable) {
                            methodVisitor.visitVarInsn(25, 1);
                            methodVisitor.visitTypeInsn(192, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.clazz));
                            methodVisitor.visitMethodInsn(182, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.clazz), "$$_hibernate_getInterceptor", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(PersistentAttributeInterceptor.class), new ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type[0]), false);
                            methodVisitor.visitInsn(89);
                            methodVisitor.visitTypeInsn(193, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(BytecodeLazyAttributeInterceptor.class));
                            final Label instanceofFalseLabel = new Label();
                            methodVisitor.visitJumpInsn(153, instanceofFalseLabel);
                            methodVisitor.visitTypeInsn(192, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(BytecodeLazyAttributeInterceptor.class));
                            methodVisitor.visitLdcInsn(this.propertyNames[index]);
                            methodVisitor.visitMethodInsn(185, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(BytecodeLazyAttributeInterceptor.class), "attributeInitialized", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(Void.TYPE), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(String.class)), true);
                            final Label instanceofEndLabel = new Label();
                            methodVisitor.visitJumpInsn(167, instanceofEndLabel);
                            methodVisitor.visitLabel(instanceofFalseLabel);
                            implementationContext.getFrameGeneration().full(methodVisitor, Arrays.asList(TypeDescription.ForLoadedType.of(PersistentAttributeInterceptor.class)), Arrays.asList(implementationContext.getInstrumentedType(), TypeDescription.ForLoadedType.of(Object.class), TypeDescription.ForLoadedType.of(Object[].class)));
                            methodVisitor.visitInsn(87);
                            methodVisitor.visitLabel(instanceofEndLabel);
                            implementationContext.getFrameGeneration().same(methodVisitor, instrumentedMethod.getParameters().asTypeList());
                        }
                        currentLabel = nextLabel;
                        nextLabel = new Label();
                    }
                }
            }
            if (currentLabel != null) {
                methodVisitor.visitLabel(currentLabel);
                implementationContext.getFrameGeneration().same(methodVisitor, instrumentedMethod.getParameters().asTypeList());
            }
            methodVisitor.visitInsn(177);
            return new Size(4, instrumentedMethod.getStackSize());
        }
    }
    
    public static class CloningPropertyCall implements Callable<String[]>
    {
        private final String[] propertyNames;
        
        private CloningPropertyCall(final String[] propertyNames) {
            this.propertyNames = propertyNames;
        }
        
        @Override
        public String[] call() {
            return this.propertyNames.clone();
        }
    }
}
