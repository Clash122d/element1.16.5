// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ObjectArrays;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.DeclaredMembers;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;
import java.util.Collections;
import java.util.logging.Level;
import java.util.Set;
import java.util.stream.Stream;
import java.lang.reflect.Modifier;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Iterables;
import java.util.function.Consumer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.MoreTypes;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.util.Classes;
import java.lang.reflect.AnnotatedElement;
import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import java.util.function.Predicate;
import java.lang.reflect.AnnotatedType;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.Nullability;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.ErrorsException;
import ru.elementcraft.commons.__libraries__.com.google.inject.ConfigurationException;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.Annotations;
import java.lang.reflect.Field;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.KotlinSupport;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.Errors;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import java.lang.reflect.Member;
import java.util.logging.Logger;

public final class InjectionPoint
{
    private static final Logger logger;
    private final boolean optional;
    private final Member member;
    private final TypeLiteral<?> declaringType;
    private final ImmutableList<Dependency<?>> dependencies;
    
    InjectionPoint(final TypeLiteral<?> declaringType, final Method method, final boolean optional) {
        this.member = method;
        this.declaringType = declaringType;
        this.optional = optional;
        this.dependencies = this.forMember(new Errors(method), method, declaringType, method.getAnnotatedParameterTypes(), method.getParameterAnnotations(), KotlinSupport.getInstance().getIsParameterKotlinNullablePredicate(method));
    }
    
    InjectionPoint(final TypeLiteral<?> declaringType, final Constructor<?> constructor) {
        this.member = constructor;
        this.declaringType = declaringType;
        this.optional = false;
        final Errors errors = new Errors(constructor);
        KotlinSupport.getInstance().checkConstructorParameterAnnotations(constructor, errors);
        this.dependencies = this.forMember(errors, constructor, declaringType, constructor.getAnnotatedParameterTypes(), constructor.getParameterAnnotations(), KotlinSupport.getInstance().getIsParameterKotlinNullablePredicate(constructor));
    }
    
    InjectionPoint(final TypeLiteral<?> declaringType, final Field field, final boolean optional) {
        this.member = field;
        this.declaringType = declaringType;
        this.optional = optional;
        final Annotation[] annotations = getAnnotations(field);
        final Annotation[] typeUseAnnotations = field.getAnnotatedType().getAnnotations();
        final Errors errors = new Errors(field);
        Key<?> key = null;
        try {
            key = Annotations.getKey(declaringType.getFieldType(field), field, annotations, errors);
        }
        catch (final ConfigurationException e) {
            errors.merge(e.getErrorMessages());
        }
        catch (final ErrorsException e2) {
            errors.merge(e2.getErrors());
        }
        errors.throwConfigurationExceptionIfErrorsExist();
        final boolean allowsNull = Nullability.hasNullableAnnotation(annotations) || Nullability.hasNullableAnnotation(typeUseAnnotations) || KotlinSupport.getInstance().isNullable(field);
        this.dependencies = ImmutableList.of(this.newDependency(key, allowsNull, -1));
    }
    
    private ImmutableList<Dependency<?>> forMember(final Errors errors, final Member member, final TypeLiteral<?> type, final AnnotatedType[] annotatedTypes, final Annotation[][] parameterAnnotationsPerParameter, final Predicate<Integer> isParameterKotlinNullable) {
        final List<Dependency<?>> dependencies = (List<Dependency<?>>)Lists.newArrayList();
        int index = 0;
        for (final TypeLiteral<?> parameterType : type.getParameterTypes(member)) {
            try {
                final Annotation[] typeAnnotations = annotatedTypes[index].getAnnotations();
                final Annotation[] parameterAnnotations = parameterAnnotationsPerParameter[index];
                final Key<?> key = Annotations.getKey(parameterType, member, parameterAnnotations, errors);
                final boolean isNullable = Nullability.hasNullableAnnotation(parameterAnnotations) || Nullability.hasNullableAnnotation(typeAnnotations) || isParameterKotlinNullable.test(index);
                dependencies.add(this.newDependency(key, isNullable, index));
                ++index;
            }
            catch (final ConfigurationException e) {
                errors.merge(e.getErrorMessages());
            }
            catch (final ErrorsException e2) {
                errors.merge(e2.getErrors());
            }
        }
        errors.throwConfigurationExceptionIfErrorsExist();
        return ImmutableList.copyOf((Collection<? extends Dependency<?>>)dependencies);
    }
    
    private <T> Dependency<T> newDependency(final Key<T> key, final boolean allowsNull, final int parameterIndex) {
        return new Dependency<T>(this, key, allowsNull, parameterIndex);
    }
    
    public Member getMember() {
        return this.member;
    }
    
    public List<Dependency<?>> getDependencies() {
        return this.dependencies;
    }
    
    public boolean isOptional() {
        return this.optional;
    }
    
    public boolean isToolable() {
        return ((AnnotatedElement)this.member).isAnnotationPresent(Toolable.class);
    }
    
    public TypeLiteral<?> getDeclaringType() {
        return this.declaringType;
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof InjectionPoint && this.member.equals(((InjectionPoint)o).member) && this.declaringType.equals(((InjectionPoint)o).declaringType);
    }
    
    @Override
    public int hashCode() {
        return this.member.hashCode() ^ this.declaringType.hashCode();
    }
    
    @Override
    public String toString() {
        return Classes.toString(this.member);
    }
    
    public static <T> InjectionPoint forConstructor(final Constructor<T> constructor) {
        return new InjectionPoint(TypeLiteral.get(constructor.getDeclaringClass()), constructor);
    }
    
    public static <T> InjectionPoint forConstructor(final Constructor<T> constructor, final TypeLiteral<? extends T> type) {
        if (type.getRawType() != constructor.getDeclaringClass()) {
            new Errors(type).constructorNotDefinedByType(constructor, type).throwConfigurationExceptionIfErrorsExist();
        }
        return new InjectionPoint(type, constructor);
    }
    
    public static InjectionPoint forConstructorOf(final TypeLiteral<?> type) {
        return forConstructorOf(type, false);
    }
    
    public static InjectionPoint forConstructorOf(final TypeLiteral<?> type, final boolean atInjectRequired) {
        final Class<?> rawType = MoreTypes.getRawType(type.getType());
        final Errors errors = new Errors(rawType);
        final List<Constructor<?>> atInjectConstructors = Arrays.stream(rawType.getDeclaredConstructors()).filter(InjectionPoint::isInjectableConstructor).collect((Collector<? super Constructor<?>, ?, List<Constructor<?>>>)Collectors.toList());
        Constructor<?> injectableConstructor = null;
        final Stream<Object> filter = atInjectConstructors.stream().filter(constructor -> constructor.isAnnotationPresent(Inject.class)).filter(constructor -> constructor.getAnnotation(Inject.class).optional());
        final Errors obj = errors;
        Objects.requireNonNull(obj);
        filter.forEach((Consumer<? super Object>)obj::optionalConstructor);
        if (atInjectConstructors.size() > 1) {
            errors.tooManyConstructors(rawType);
        }
        else {
            injectableConstructor = Iterables.getOnlyElement(atInjectConstructors, (Constructor<?>)null);
            if (injectableConstructor != null) {
                checkForMisplacedBindingAnnotations(injectableConstructor, errors);
            }
        }
        if (atInjectRequired && injectableConstructor == null) {
            errors.atInjectRequired(type);
        }
        errors.throwConfigurationExceptionIfErrorsExist();
        if (injectableConstructor != null) {
            return new InjectionPoint(type, injectableConstructor);
        }
        try {
            final Constructor<?> noArgConstructor = rawType.getDeclaredConstructor((Class<?>[])new Class[0]);
            if (Modifier.isPrivate(noArgConstructor.getModifiers()) && !Modifier.isPrivate(rawType.getModifiers())) {
                errors.missingConstructor(type);
                throw new ConfigurationException(errors.getMessages());
            }
            checkForMisplacedBindingAnnotations(noArgConstructor, errors);
            return new InjectionPoint(type, noArgConstructor);
        }
        catch (final NoSuchMethodException e) {
            errors.missingConstructor(type);
            throw new ConfigurationException(errors.getMessages());
        }
    }
    
    private static boolean isInjectableConstructor(final Constructor<?> constructor) {
        return constructor.isAnnotationPresent(Inject.class) || constructor.isAnnotationPresent(ru.elementcraft.commons.__libraries__.jakarta.inject.Inject.class);
    }
    
    public static InjectionPoint forConstructorOf(final Class<?> type) {
        return forConstructorOf(TypeLiteral.get(type));
    }
    
    public static <T> InjectionPoint forMethod(final Method method, final TypeLiteral<T> type) {
        return new InjectionPoint(type, method, false);
    }
    
    public static Set<InjectionPoint> forStaticMethodsAndFields(final TypeLiteral<?> type) {
        final Errors errors = new Errors();
        Set<InjectionPoint> result;
        if (type.getRawType().isInterface()) {
            errors.staticInjectionOnInterface(type.getRawType());
            result = null;
        }
        else {
            result = getInjectionPoints(type, true, errors);
        }
        if (errors.hasErrors()) {
            throw new ConfigurationException(errors.getMessages()).withPartialValue(result);
        }
        return result;
    }
    
    public static Set<InjectionPoint> forStaticMethodsAndFields(final Class<?> type) {
        return forStaticMethodsAndFields(TypeLiteral.get(type));
    }
    
    public static Set<InjectionPoint> forInstanceMethodsAndFields(final TypeLiteral<?> type) {
        final Errors errors = new Errors();
        final Set<InjectionPoint> result = getInjectionPoints(type, false, errors);
        if (errors.hasErrors()) {
            throw new ConfigurationException(errors.getMessages()).withPartialValue(result);
        }
        return result;
    }
    
    public static Set<InjectionPoint> forInstanceMethodsAndFields(final Class<?> type) {
        return forInstanceMethodsAndFields(TypeLiteral.get(type));
    }
    
    private static boolean checkForMisplacedBindingAnnotations(final Member member, final Errors errors) {
        final Annotation misplacedBindingAnnotation = Annotations.findBindingAnnotation(errors, member, ((AnnotatedElement)member).getAnnotations());
        if (misplacedBindingAnnotation == null) {
            return false;
        }
        if (member instanceof Method) {
            try {
                if (member.getDeclaringClass().getDeclaredField(member.getName()) != null) {
                    return false;
                }
            }
            catch (final NoSuchFieldException ex) {}
        }
        errors.misplacedBindingAnnotation(member, misplacedBindingAnnotation);
        return true;
    }
    
    static Annotation getAtInject(final AnnotatedElement member) {
        final Annotation a = member.getAnnotation(ru.elementcraft.commons.__libraries__.jakarta.inject.Inject.class);
        return (a == null) ? member.getAnnotation(Inject.class) : a;
    }
    
    private static Set<InjectionPoint> getInjectionPoints(final TypeLiteral<?> type, final boolean statics, final Errors errors) {
        final InjectableMembers injectableMembers = new InjectableMembers();
        OverrideIndex overrideIndex = null;
        final List<TypeLiteral<?>> hierarchy = hierarchyFor(type);
        int i;
        for (int topIndex = i = hierarchy.size() - 1; i >= 0; --i) {
            if (overrideIndex != null && i < topIndex) {
                if (i == 0) {
                    overrideIndex.position = Position.BOTTOM;
                }
                else {
                    overrideIndex.position = Position.MIDDLE;
                }
            }
            final TypeLiteral<?> current = hierarchy.get(i);
            for (final Field field : getDeclaredFields(current)) {
                if (Modifier.isStatic(field.getModifiers()) == statics) {
                    final Annotation atInject = getAtInject(field);
                    if (atInject != null) {
                        final InjectableField injectableField = new InjectableField(current, field, atInject);
                        if (injectableField.specInject && Modifier.isFinal(field.getModifiers())) {
                            errors.cannotInjectFinalField(field);
                        }
                        injectableMembers.add(injectableField);
                    }
                }
            }
            for (final Method method : getDeclaredMethods(current)) {
                if (isEligibleForInjection(method, statics)) {
                    final Annotation atInject = getAtInject(method);
                    if (atInject != null) {
                        final InjectableMethod injectableMethod = new InjectableMethod(current, method, atInject);
                        if (checkForMisplacedBindingAnnotations(method, errors) || !isValidMethod(injectableMethod, errors)) {
                            if (overrideIndex != null) {
                                final boolean removed = overrideIndex.removeIfOverriddenBy(method, false, injectableMethod);
                                if (removed) {
                                    InjectionPoint.logger.log(Level.WARNING, "Method: {0} is not a valid injectable method (because it either has misplaced binding annotations or specifies type parameters) but is overriding a method that is valid. Because it is not valid, the method will not be injected. To fix this, make the method a valid injectable method.", method);
                                }
                            }
                        }
                        else if (statics) {
                            injectableMembers.add(injectableMethod);
                        }
                        else {
                            if (overrideIndex == null) {
                                overrideIndex = new OverrideIndex(injectableMembers);
                            }
                            else {
                                overrideIndex.removeIfOverriddenBy(method, true, injectableMethod);
                            }
                            overrideIndex.add(injectableMethod);
                        }
                    }
                    else if (overrideIndex != null) {
                        final boolean removed2 = overrideIndex.removeIfOverriddenBy(method, false, null);
                        if (removed2) {
                            InjectionPoint.logger.log(Level.WARNING, "Method: {0} is not annotated with @Inject but is overriding a method that is annotated with @jakarta.inject.Inject.Because it is not annotated with @Inject, the method will not be injected. To fix this, annotate the method with @Inject.", method);
                        }
                    }
                }
            }
        }
        if (injectableMembers.isEmpty()) {
            return Collections.emptySet();
        }
        final ImmutableSet.Builder<InjectionPoint> builder = ImmutableSet.builder();
        for (InjectableMember im = injectableMembers.head; im != null; im = im.next) {
            try {
                builder.add(im.toInjectionPoint());
            }
            catch (final ConfigurationException ignorable) {
                if (!im.optional) {
                    errors.merge(ignorable.getErrorMessages());
                }
            }
        }
        return builder.build();
    }
    
    private static Field[] getDeclaredFields(final TypeLiteral<?> type) {
        return DeclaredMembers.getDeclaredFields(type.getRawType());
    }
    
    private static Method[] getDeclaredMethods(final TypeLiteral<?> type) {
        return DeclaredMembers.getDeclaredMethods(type.getRawType());
    }
    
    private static boolean isEligibleForInjection(final Method method, final boolean statics) {
        return Modifier.isStatic(method.getModifiers()) == statics && !method.isBridge() && !method.isSynthetic();
    }
    
    private static boolean isValidMethod(final InjectableMethod injectableMethod, final Errors errors) {
        boolean result = true;
        if (injectableMethod.specInject) {
            final Method method = injectableMethod.method;
            if (Modifier.isAbstract(method.getModifiers())) {
                errors.cannotInjectAbstractMethod(method);
                result = false;
            }
            if (method.getTypeParameters().length > 0) {
                errors.cannotInjectMethodWithTypeParameters(method);
                result = false;
            }
        }
        return result;
    }
    
    private static List<TypeLiteral<?>> hierarchyFor(final TypeLiteral<?> type) {
        final List<TypeLiteral<?>> hierarchy = new ArrayList<TypeLiteral<?>>();
        for (TypeLiteral<?> current = type; current.getRawType() != Object.class; current = current.getSupertype(current.getRawType().getSuperclass())) {
            hierarchy.add(current);
        }
        return hierarchy;
    }
    
    private static boolean overrides(final Method a, final Method b) {
        final int modifiers = b.getModifiers();
        return Modifier.isPublic(modifiers) || Modifier.isProtected(modifiers) || (!Modifier.isPrivate(modifiers) && a.getDeclaringClass().getPackage().equals(b.getDeclaringClass().getPackage()));
    }
    
    public static Annotation[] getAnnotations(final Field field) {
        final Annotation[] javaAnnotations = field.getAnnotations();
        final Annotation[] kotlinAnnotations = KotlinSupport.getInstance().getAnnotations(field);
        if (kotlinAnnotations.length == 0) {
            return javaAnnotations;
        }
        return ObjectArrays.concat(javaAnnotations, kotlinAnnotations, Annotation.class);
    }
    
    static {
        logger = Logger.getLogger(InjectionPoint.class.getName());
    }
    
    abstract static class InjectableMember
    {
        final TypeLiteral<?> declaringType;
        final boolean optional;
        final boolean specInject;
        InjectableMember previous;
        InjectableMember next;
        
        InjectableMember(final TypeLiteral<?> declaringType, final Annotation atInject) {
            this.declaringType = declaringType;
            if (atInject.annotationType() == ru.elementcraft.commons.__libraries__.jakarta.inject.Inject.class) {
                this.optional = false;
                this.specInject = true;
                return;
            }
            this.specInject = false;
            this.optional = ((Inject)atInject).optional();
        }
        
        abstract InjectionPoint toInjectionPoint();
    }
    
    static class InjectableField extends InjectableMember
    {
        final Field field;
        
        InjectableField(final TypeLiteral<?> declaringType, final Field field, final Annotation atInject) {
            super(declaringType, atInject);
            this.field = field;
        }
        
        @Override
        InjectionPoint toInjectionPoint() {
            return new InjectionPoint(this.declaringType, this.field, this.optional);
        }
    }
    
    static class InjectableMethod extends InjectableMember
    {
        final Method method;
        boolean overrodeGuiceInject;
        
        InjectableMethod(final TypeLiteral<?> declaringType, final Method method, final Annotation atInject) {
            super(declaringType, atInject);
            this.method = method;
        }
        
        @Override
        InjectionPoint toInjectionPoint() {
            return new InjectionPoint(this.declaringType, this.method, this.optional);
        }
        
        public boolean isFinal() {
            return Modifier.isFinal(this.method.getModifiers());
        }
    }
    
    static class InjectableMembers
    {
        InjectableMember head;
        InjectableMember tail;
        
        void add(final InjectableMember member) {
            if (this.head == null) {
                this.tail = member;
                this.head = member;
            }
            else {
                member.previous = this.tail;
                this.tail.next = member;
                this.tail = member;
            }
        }
        
        void remove(final InjectableMember member) {
            if (member.previous != null) {
                member.previous.next = member.next;
            }
            if (member.next != null) {
                member.next.previous = member.previous;
            }
            if (this.head == member) {
                this.head = member.next;
            }
            if (this.tail == member) {
                this.tail = member.previous;
            }
        }
        
        boolean isEmpty() {
            return this.head == null;
        }
    }
    
    enum Position
    {
        TOP, 
        MIDDLE, 
        BOTTOM;
    }
    
    static class OverrideIndex
    {
        final InjectableMembers injectableMembers;
        Map<Signature, List<InjectableMethod>> bySignature;
        Position position;
        Method lastMethod;
        Signature lastSignature;
        
        OverrideIndex(final InjectableMembers injectableMembers) {
            this.position = Position.TOP;
            this.injectableMembers = injectableMembers;
        }
        
        boolean removeIfOverriddenBy(final Method method, final boolean alwaysRemove, final InjectableMethod injectableMethod) {
            if (this.position == Position.TOP) {
                return false;
            }
            if (this.bySignature == null) {
                this.bySignature = new HashMap<Signature, List<InjectableMethod>>();
                for (InjectableMember member = this.injectableMembers.head; member != null; member = member.next) {
                    if (member instanceof InjectableMethod) {
                        final InjectableMethod im = (InjectableMethod)member;
                        if (!im.isFinal()) {
                            final List<InjectableMethod> methods = new ArrayList<InjectableMethod>();
                            methods.add(im);
                            this.bySignature.put(new Signature(im.method), methods);
                        }
                    }
                }
            }
            this.lastMethod = method;
            final Signature lastSignature = new Signature(method);
            this.lastSignature = lastSignature;
            final Signature signature = lastSignature;
            final List<InjectableMethod> methods2 = this.bySignature.get(signature);
            boolean removed = false;
            if (methods2 != null) {
                final Iterator<InjectableMethod> iterator = methods2.iterator();
                while (iterator.hasNext()) {
                    final InjectableMethod possiblyOverridden = iterator.next();
                    if (overrides(method, possiblyOverridden.method)) {
                        final boolean wasGuiceInject = !possiblyOverridden.specInject || possiblyOverridden.overrodeGuiceInject;
                        if (injectableMethod != null) {
                            injectableMethod.overrodeGuiceInject = wasGuiceInject;
                        }
                        if (!alwaysRemove && wasGuiceInject) {
                            continue;
                        }
                        removed = true;
                        iterator.remove();
                        this.injectableMembers.remove(possiblyOverridden);
                    }
                }
            }
            return removed;
        }
        
        void add(final InjectableMethod injectableMethod) {
            this.injectableMembers.add(injectableMethod);
            if (this.position == Position.BOTTOM || injectableMethod.isFinal()) {
                return;
            }
            if (this.bySignature != null) {
                final Signature signature = (injectableMethod.method == this.lastMethod) ? this.lastSignature : new Signature(injectableMethod.method);
                this.bySignature.computeIfAbsent(signature, k -> new ArrayList()).add(injectableMethod);
            }
        }
    }
    
    static class Signature
    {
        final String name;
        final Class<?>[] parameterTypes;
        final int hash;
        
        Signature(final Method method) {
            this.name = method.getName();
            this.parameterTypes = method.getParameterTypes();
            int h = this.name.hashCode();
            h = h * 31 + this.parameterTypes.length;
            for (final Class<?> parameterType : this.parameterTypes) {
                h = h * 31 + parameterType.hashCode();
            }
            this.hash = h;
        }
        
        @Override
        public int hashCode() {
            return this.hash;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (!(o instanceof Signature)) {
                return false;
            }
            final Signature other = (Signature)o;
            if (!this.name.equals(other.name)) {
                return false;
            }
            if (this.parameterTypes.length != other.parameterTypes.length) {
                return false;
            }
            for (int i = 0; i < this.parameterTypes.length; ++i) {
                if (this.parameterTypes[i] != other.parameterTypes[i]) {
                    return false;
                }
            }
            return true;
        }
    }
}
