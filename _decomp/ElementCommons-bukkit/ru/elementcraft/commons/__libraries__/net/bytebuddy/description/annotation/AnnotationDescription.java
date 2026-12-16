// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.privilege.SetAccessibleAction;
import java.lang.reflect.Type;
import java.lang.annotation.IncompleteAnnotationException;
import java.lang.annotation.AnnotationTypeMismatchException;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.AccessControllerPlugin;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.lang.annotation.Documented;
import java.lang.annotation.Inherited;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.enumeration.EnumerationDescription;
import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import java.util.Collections;
import java.lang.annotation.Target;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import java.lang.annotation.Retention;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.CachedReturnPlugin;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.lang.reflect.Proxy;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.lang.reflect.InvocationHandler;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import java.lang.annotation.ElementType;
import java.util.Set;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.AlwaysNull;

public interface AnnotationDescription
{
    @AlwaysNull
    public static final Loadable<?> UNDEFINED = null;
    
    AnnotationValue<?, ?> getValue(final String p0);
    
    AnnotationValue<?, ?> getValue(final MethodDescription.InDefinedShape p0);
    
    TypeDescription getAnnotationType();
    
     <T extends Annotation> Loadable<T> prepare(final Class<T> p0);
    
    RetentionPolicy getRetention();
    
    Set<ElementType> getElementTypes();
    
    boolean isSupportedOn(final ElementType p0);
    
    boolean isSupportedOn(final String p0);
    
    boolean isInherited();
    
    boolean isDocumented();
    
    public enum RenderingDispatcher
    {
        LEGACY_VM, 
        JAVA_14_CAPABLE_VM {
            @Override
            public void appendPrefix(final StringBuilder toString, final String key, final int count) {
                if (count > 1 || !key.equals("value")) {
                    super.appendPrefix(toString, key, count);
                }
            }
        }, 
        JAVA_19_CAPABLE_VM {
            @Override
            public void appendPrefix(final StringBuilder toString, final String key, final int count) {
                if (count > 1 || !key.equals("value")) {
                    super.appendPrefix(toString, key, count);
                }
            }
            
            @Override
            public void appendType(final StringBuilder toString, final TypeDescription typeDescription) {
                toString.append(typeDescription.getCanonicalName());
            }
        };
        
        public static final RenderingDispatcher CURRENT;
        
        public void appendPrefix(final StringBuilder toString, final String key, final int count) {
            toString.append(key).append('=');
        }
        
        public void appendType(final StringBuilder toString, final TypeDescription typeDescription) {
            toString.append(typeDescription.getName());
        }
        
        static {
            final ClassFileVersion classFileVersion = ClassFileVersion.ofThisVm(ClassFileVersion.JAVA_V5);
            if (classFileVersion.isAtLeast(ClassFileVersion.JAVA_V19)) {
                CURRENT = RenderingDispatcher.JAVA_19_CAPABLE_VM;
            }
            else if (classFileVersion.isAtLeast(ClassFileVersion.JAVA_V14)) {
                CURRENT = RenderingDispatcher.JAVA_14_CAPABLE_VM;
            }
            else {
                CURRENT = RenderingDispatcher.LEGACY_VM;
            }
        }
    }
    
    public static class AnnotationInvocationHandler<T extends Annotation> implements InvocationHandler
    {
        private static final String HASH_CODE = "hashCode";
        private static final String EQUALS = "equals";
        private static final String TO_STRING = "toString";
        private static final String ANNOTATION_TYPE = "annotationType";
        private static final Object[] NO_ARGUMENT;
        private final Class<? extends Annotation> annotationType;
        private final LinkedHashMap<Method, AnnotationValue.Loaded<?>> values;
        private transient /* synthetic */ int hashCode;
        
        protected AnnotationInvocationHandler(final Class<T> annotationType, final LinkedHashMap<Method, AnnotationValue.Loaded<?>> values) {
            this.annotationType = annotationType;
            this.values = values;
        }
        
        public static <S extends Annotation> S of(@MaybeNull final ClassLoader classLoader, final Class<S> annotationType, final Map<String, ? extends AnnotationValue<?, ?>> values) {
            final LinkedHashMap<Method, AnnotationValue.Loaded<?>> loadedValues = new LinkedHashMap<Method, AnnotationValue.Loaded<?>>();
            for (final Method method : annotationType.getDeclaredMethods()) {
                final AnnotationValue<?, ?> annotationValue = (AnnotationValue<?, ?>)values.get(method.getName());
                if (annotationValue == null) {
                    final Object defaultValue = method.getDefaultValue();
                    loadedValues.put(method, ((defaultValue == null) ? new AnnotationValue.ForMissingValue<Object, Object>(new TypeDescription.ForLoadedType(method.getDeclaringClass()), method.getName()) : ForLoadedAnnotation.asValue(defaultValue, method.getReturnType())).load(classLoader));
                }
                else {
                    loadedValues.put(method, annotationValue.filter(new MethodDescription.ForLoadedMethod(method)).load(classLoader));
                }
            }
            return (S)Proxy.newProxyInstance(classLoader, new Class[] { annotationType }, new AnnotationInvocationHandler<Object>(annotationType, loadedValues));
        }
        
        public Object invoke(final Object proxy, final Method method, @MaybeNull final Object[] argument) {
            if (method.getDeclaringClass() == this.annotationType) {
                return this.values.get(method).resolve();
            }
            if (method.getName().equals("hashCode")) {
                return this.hashCodeRepresentation();
            }
            if (method.getName().equals("equals") && method.getParameterTypes().length == 1) {
                return this.equalsRepresentation(proxy, argument[0]);
            }
            if (method.getName().equals("toString")) {
                return this.toStringRepresentation();
            }
            if (method.getName().equals("annotationType")) {
                return this.annotationType;
            }
            throw new IllegalStateException("Unexpected method: " + method);
        }
        
        protected String toStringRepresentation() {
            final StringBuilder toString = new StringBuilder();
            toString.append('@');
            RenderingDispatcher.CURRENT.appendType(toString, TypeDescription.ForLoadedType.of(this.annotationType));
            toString.append('(');
            boolean firstMember = true;
            for (final Map.Entry<Method, AnnotationValue.Loaded<?>> entry : this.values.entrySet()) {
                if (!entry.getValue().getState().isDefined()) {
                    continue;
                }
                if (firstMember) {
                    firstMember = false;
                }
                else {
                    toString.append(", ");
                }
                RenderingDispatcher.CURRENT.appendPrefix(toString, entry.getKey().getName(), this.values.entrySet().size());
                toString.append(entry.getValue().toString());
            }
            toString.append(')');
            return toString.toString();
        }
        
        private int hashCodeRepresentation() {
            int hashCode = 0;
            for (final Map.Entry<Method, AnnotationValue.Loaded<?>> entry : this.values.entrySet()) {
                if (!entry.getValue().getState().isDefined()) {
                    continue;
                }
                hashCode += (127 * entry.getKey().getName().hashCode() ^ entry.getValue().hashCode());
            }
            return hashCode;
        }
        
        private boolean equalsRepresentation(final Object self, final Object other) {
            if (self == other) {
                return true;
            }
            if (!this.annotationType.isInstance(other)) {
                return false;
            }
            if (Proxy.isProxyClass(other.getClass())) {
                final InvocationHandler invocationHandler = Proxy.getInvocationHandler(other);
                if (invocationHandler instanceof AnnotationInvocationHandler) {
                    return invocationHandler.equals(this);
                }
            }
            try {
                for (final Map.Entry<Method, AnnotationValue.Loaded<?>> entry : this.values.entrySet()) {
                    try {
                        if (!entry.getValue().represents(entry.getKey().invoke(other, AnnotationInvocationHandler.NO_ARGUMENT))) {
                            return false;
                        }
                        continue;
                    }
                    catch (final RuntimeException exception) {
                        return false;
                    }
                }
                return true;
            }
            catch (final InvocationTargetException ignored) {
                return false;
            }
            catch (final IllegalAccessException exception2) {
                throw new IllegalStateException("Could not access annotation property", exception2);
            }
        }
        
        @CachedReturnPlugin.Enhance("hashCode")
        @Override
        public int hashCode() {
            int n;
            if (this.hashCode != 0) {
                n = 0;
            }
            else {
                int result = this.annotationType.hashCode();
                result = 31 * result + this.values.hashCode();
                for (final Map.Entry<Method, ?> entry : this.values.entrySet()) {
                    result = 31 * result + entry.getValue().hashCode();
                }
                n = result;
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
            if (!(other instanceof AnnotationInvocationHandler)) {
                return false;
            }
            final AnnotationInvocationHandler<?> that = (AnnotationInvocationHandler<?>)other;
            if (!this.annotationType.equals(that.annotationType)) {
                return false;
            }
            for (final Map.Entry<Method, AnnotationValue.Loaded<?>> entry : this.values.entrySet()) {
                if (!entry.getValue().equals(that.values.get(entry.getKey()))) {
                    return false;
                }
            }
            return true;
        }
        
        static {
            NO_ARGUMENT = new Object[0];
        }
    }
    
    public abstract static class AbstractBase implements AnnotationDescription
    {
        private static final Set<ElementType> DEFAULT_TARGET;
        private static final MethodDescription.InDefinedShape RETENTION_VALUE;
        private static final MethodDescription.InDefinedShape TARGET_VALUE;
        private transient /* synthetic */ int hashCode;
        
        public AnnotationValue<?, ?> getValue(final String property) {
            final MethodList<MethodDescription.InDefinedShape> candidates = this.getAnnotationType().getDeclaredMethods().filter(ElementMatchers.named(property).and((ElementMatcher<? super Object>)ElementMatchers.takesArguments(0)).and((ElementMatcher<? super Object>)ElementMatchers.isPublic()).and(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.isStatic())));
            if (candidates.size() == 1) {
                return this.getValue(candidates.getOnly());
            }
            throw new IllegalArgumentException("Unknown property of " + this.getAnnotationType() + ": " + property);
        }
        
        public RetentionPolicy getRetention() {
            final Loadable<Retention> retention = this.getAnnotationType().getDeclaredAnnotations().ofType(Retention.class);
            return (retention == null) ? RetentionPolicy.CLASS : retention.getValue(AbstractBase.RETENTION_VALUE).load(ClassLoadingStrategy.BOOTSTRAP_LOADER).resolve((Class<? extends RetentionPolicy>)RetentionPolicy.class);
        }
        
        public Set<ElementType> getElementTypes() {
            final Loadable<Target> target = this.getAnnotationType().getDeclaredAnnotations().ofType(Target.class);
            return (target == null) ? Collections.unmodifiableSet((Set<? extends ElementType>)AbstractBase.DEFAULT_TARGET) : new HashSet<ElementType>((Collection<? extends ElementType>)Arrays.asList((Object[])target.getValue(AbstractBase.TARGET_VALUE).load(ClassLoadingStrategy.BOOTSTRAP_LOADER).resolve((Class<? extends Object[]>)ElementType[].class)));
        }
        
        public boolean isSupportedOn(final ElementType elementType) {
            return this.isSupportedOn(elementType.name());
        }
        
        public boolean isSupportedOn(final String elementType) {
            final Loadable<Target> target = this.getAnnotationType().getDeclaredAnnotations().ofType(Target.class);
            if (target == null) {
                if (elementType.equals("TYPE_USE")) {
                    return true;
                }
                for (final ElementType candidate : AbstractBase.DEFAULT_TARGET) {
                    if (candidate.name().equals(elementType)) {
                        return true;
                    }
                }
            }
            else {
                for (final EnumerationDescription enumerationDescription : target.getValue(AbstractBase.TARGET_VALUE).resolve((Class<? extends EnumerationDescription[]>)EnumerationDescription[].class)) {
                    if (enumerationDescription.getValue().equals(elementType)) {
                        return true;
                    }
                }
            }
            return false;
        }
        
        public boolean isInherited() {
            return this.getAnnotationType().getDeclaredAnnotations().isAnnotationPresent(Inherited.class);
        }
        
        public boolean isDocumented() {
            return this.getAnnotationType().getDeclaredAnnotations().isAnnotationPresent(Documented.class);
        }
        
        @CachedReturnPlugin.Enhance("hashCode")
        @Override
        public int hashCode() {
            int n;
            if (this.hashCode != 0) {
                n = 0;
            }
            else {
                int hashCode = 0;
                for (final MethodDescription.InDefinedShape methodDescription : this.getAnnotationType().getDeclaredMethods()) {
                    hashCode += 31 * this.getValue(methodDescription).hashCode();
                }
                n = hashCode;
            }
            int hashCode2 = n;
            if (hashCode2 == 0) {
                hashCode2 = this.hashCode;
            }
            else {
                this.hashCode = hashCode2;
            }
            return hashCode2;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AnnotationDescription)) {
                return false;
            }
            final AnnotationDescription annotationDescription = (AnnotationDescription)other;
            final TypeDescription annotationType = this.getAnnotationType();
            if (!annotationDescription.getAnnotationType().equals(annotationType)) {
                return false;
            }
            for (final MethodDescription.InDefinedShape methodDescription : annotationType.getDeclaredMethods()) {
                if (!this.getValue(methodDescription).equals(annotationDescription.getValue(methodDescription))) {
                    return false;
                }
            }
            return true;
        }
        
        @Override
        public String toString() {
            final TypeDescription annotationType = this.getAnnotationType();
            final StringBuilder toString = new StringBuilder().append('@');
            RenderingDispatcher.CURRENT.appendType(toString, annotationType);
            toString.append('(');
            boolean firstMember = true;
            for (final MethodDescription.InDefinedShape methodDescription : annotationType.getDeclaredMethods()) {
                final AnnotationValue<?, ?> value = this.getValue(methodDescription);
                if (value.getState() == AnnotationValue.State.UNDEFINED) {
                    continue;
                }
                if (firstMember) {
                    firstMember = false;
                }
                else {
                    toString.append(", ");
                }
                RenderingDispatcher.CURRENT.appendPrefix(toString, methodDescription.getName(), annotationType.getDeclaredMethods().size());
                toString.append(value);
            }
            return toString.append(')').toString();
        }
        
        static {
            DEFAULT_TARGET = new HashSet<ElementType>();
            for (final ElementType elementType : ElementType.values()) {
                if (!elementType.name().equals("TYPE_PARAMETER")) {
                    AbstractBase.DEFAULT_TARGET.add(elementType);
                }
            }
            RETENTION_VALUE = (MethodDescription.InDefinedShape)TypeDescription.ForLoadedType.of(Retention.class).getDeclaredMethods().filter(ElementMatchers.named("value")).getOnly();
            TARGET_VALUE = (MethodDescription.InDefinedShape)TypeDescription.ForLoadedType.of(Target.class).getDeclaredMethods().filter(ElementMatchers.named("value")).getOnly();
        }
    }
    
    public static class ForLoadedAnnotation<S extends Annotation> extends AbstractBase implements Loadable<S>
    {
        private static final Object[] NO_ARGUMENT;
        private final S annotation;
        private final Class<S> annotationType;
        private static final boolean ACCESS_CONTROLLER;
        
        protected ForLoadedAnnotation(final S annotation) {
            this(annotation, (Class<Annotation>)annotation.annotationType());
        }
        
        private ForLoadedAnnotation(final S annotation, final Class<S> annotationType) {
            this.annotation = annotation;
            this.annotationType = annotationType;
        }
        
        @AccessControllerPlugin.Enhance
        private static <T> T doPrivileged(final PrivilegedAction<T> action) {
            if (ForLoadedAnnotation.ACCESS_CONTROLLER) {
                return AccessController.doPrivileged(action);
            }
            return action.run();
        }
        
        public static <U extends Annotation> Loadable<U> of(final U annotation) {
            return new ForLoadedAnnotation<U>(annotation);
        }
        
        public S load() {
            return (this.annotationType == this.annotation.annotationType()) ? this.annotation : AnnotationInvocationHandler.of(this.annotationType.getClassLoader(), this.annotationType, asValue(this.annotation));
        }
        
        private static Map<String, AnnotationValue<?, ?>> asValue(final Annotation annotation) {
            final Map<String, AnnotationValue<?, ?>> annotationValues = new HashMap<String, AnnotationValue<?, ?>>();
            for (final Method property : annotation.annotationType().getDeclaredMethods()) {
                try {
                    annotationValues.put(property.getName(), asValue(property.invoke(annotation, ForLoadedAnnotation.NO_ARGUMENT), property.getReturnType()));
                }
                catch (final InvocationTargetException exception) {
                    final Throwable cause = exception.getTargetException();
                    if (cause instanceof TypeNotPresentException) {
                        annotationValues.put(property.getName(), new AnnotationValue.ForMissingType<Object, Object>(((TypeNotPresentException)cause).typeName()));
                    }
                    else if (cause instanceof EnumConstantNotPresentException) {
                        annotationValues.put(property.getName(), new AnnotationValue.ForEnumerationDescription.WithUnknownConstant<Object>(new TypeDescription.ForLoadedType(((EnumConstantNotPresentException)cause).enumType()), ((EnumConstantNotPresentException)cause).constantName()));
                    }
                    else if (cause instanceof AnnotationTypeMismatchException) {
                        annotationValues.put(property.getName(), new AnnotationValue.ForMismatchedType<Object, Object>(new MethodDescription.ForLoadedMethod(((AnnotationTypeMismatchException)cause).element()), ((AnnotationTypeMismatchException)cause).foundType()));
                    }
                    else if (!(cause instanceof IncompleteAnnotationException)) {
                        throw new IllegalStateException("Cannot read " + property, cause);
                    }
                }
                catch (final IllegalAccessException exception2) {
                    throw new IllegalStateException("Cannot access " + property, exception2);
                }
            }
            return annotationValues;
        }
        
        public static AnnotationValue<?, ?> asValue(final Object value, final Class<?> type) {
            if (Enum.class.isAssignableFrom(type)) {
                return AnnotationValue.ForEnumerationDescription.of(new EnumerationDescription.ForLoadedEnumeration((Enum<?>)value));
            }
            if (Enum[].class.isAssignableFrom(type)) {
                final Enum<?>[] element = (Enum<?>[])value;
                final EnumerationDescription[] enumerationDescription = new EnumerationDescription[element.length];
                int index = 0;
                for (final Enum<?> anElement : element) {
                    enumerationDescription[index++] = new EnumerationDescription.ForLoadedEnumeration(anElement);
                }
                return AnnotationValue.ForDescriptionArray.of(TypeDescription.ForLoadedType.of(type.getComponentType()), enumerationDescription);
            }
            if (Annotation.class.isAssignableFrom(type)) {
                return AnnotationValue.ForAnnotationDescription.of(TypeDescription.ForLoadedType.of(type), asValue((Annotation)value));
            }
            if (Annotation[].class.isAssignableFrom(type)) {
                final Annotation[] element2 = (Annotation[])value;
                final AnnotationDescription[] annotationDescription = new AnnotationDescription[element2.length];
                int index = 0;
                for (final Annotation anElement2 : element2) {
                    annotationDescription[index++] = new Latent(TypeDescription.ForLoadedType.of(type.getComponentType()), asValue(anElement2));
                }
                return AnnotationValue.ForDescriptionArray.of(TypeDescription.ForLoadedType.of(type.getComponentType()), annotationDescription);
            }
            if (Class.class.isAssignableFrom(type)) {
                return AnnotationValue.ForTypeDescription.of(TypeDescription.ForLoadedType.of((Class<?>)value));
            }
            if (Class[].class.isAssignableFrom(type)) {
                final Class<?>[] element3 = (Class<?>[])value;
                final TypeDescription[] typeDescription = new TypeDescription[element3.length];
                int index = 0;
                for (final Class<?> anElement3 : element3) {
                    typeDescription[index++] = TypeDescription.ForLoadedType.of(anElement3);
                }
                return AnnotationValue.ForDescriptionArray.of(typeDescription);
            }
            return AnnotationValue.ForConstant.of(value);
        }
        
        @SuppressFBWarnings(value = { "REC_CATCH_EXCEPTION" }, justification = "Exception should always be wrapped for clarity.")
        public AnnotationValue<?, ?> getValue(final MethodDescription.InDefinedShape property) {
            if (!property.getDeclaringType().represents(this.annotation.annotationType())) {
                throw new IllegalArgumentException(property + " does not represent " + this.annotation.annotationType());
            }
            try {
                final boolean accessible = property.getDeclaringType().isPublic();
                Method method = (property instanceof MethodDescription.ForLoadedMethod) ? ((MethodDescription.ForLoadedMethod)property).getLoadedMethod() : null;
                if (method == null || method.getDeclaringClass() != this.annotation.annotationType() || (!accessible && !method.isAccessible())) {
                    method = this.annotation.annotationType().getMethod(property.getName(), (Class<?>[])new Class[0]);
                    if (!accessible) {
                        doPrivileged(new SetAccessibleAction<Object>(method));
                    }
                }
                return asValue(method.invoke(this.annotation, ForLoadedAnnotation.NO_ARGUMENT), method.getReturnType()).filter(property);
            }
            catch (final InvocationTargetException exception) {
                final Throwable cause = exception.getTargetException();
                if (cause instanceof TypeNotPresentException) {
                    return new AnnotationValue.ForMissingType<Object, Object>(((TypeNotPresentException)cause).typeName());
                }
                if (cause instanceof EnumConstantNotPresentException) {
                    return new AnnotationValue.ForEnumerationDescription.WithUnknownConstant<Object>(new TypeDescription.ForLoadedType(((EnumConstantNotPresentException)cause).enumType()), ((EnumConstantNotPresentException)cause).constantName());
                }
                if (cause instanceof AnnotationTypeMismatchException) {
                    return new AnnotationValue.ForMismatchedType<Object, Object>(new MethodDescription.ForLoadedMethod(((AnnotationTypeMismatchException)cause).element()), ((AnnotationTypeMismatchException)cause).foundType());
                }
                if (cause instanceof IncompleteAnnotationException) {
                    return new AnnotationValue.ForMissingValue<Object, Object>(new TypeDescription.ForLoadedType(((IncompleteAnnotationException)cause).annotationType()), ((IncompleteAnnotationException)cause).elementName());
                }
                throw new IllegalStateException("Error reading annotation property " + property, cause);
            }
            catch (final Exception exception2) {
                throw new IllegalStateException("Cannot access annotation property " + property, exception2);
            }
        }
        
        public <T extends Annotation> Loadable<T> prepare(final Class<T> annotationType) {
            if (!this.annotation.annotationType().getName().equals(annotationType.getName())) {
                throw new IllegalArgumentException(annotationType + " does not represent " + this.annotation.annotationType());
            }
            return (annotationType == this.annotation.annotationType()) ? this : new ForLoadedAnnotation<T>(this.annotation, (Class<Annotation>)annotationType);
        }
        
        public TypeDescription getAnnotationType() {
            return TypeDescription.ForLoadedType.of(this.annotation.annotationType());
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
            NO_ARGUMENT = new Object[0];
        }
    }
    
    public static class Latent extends AbstractBase
    {
        private final TypeDescription annotationType;
        private final Map<String, ? extends AnnotationValue<?, ?>> annotationValues;
        
        protected Latent(final TypeDescription annotationType, final Map<String, ? extends AnnotationValue<?, ?>> annotationValues) {
            this.annotationType = annotationType;
            this.annotationValues = annotationValues;
        }
        
        public AnnotationValue<?, ?> getValue(final MethodDescription.InDefinedShape property) {
            if (!property.getDeclaringType().equals(this.annotationType)) {
                throw new IllegalArgumentException("Not a property of " + this.annotationType + ": " + property);
            }
            final AnnotationValue<?, ?> value = (AnnotationValue<?, ?>)this.annotationValues.get(property.getName());
            if (value != null) {
                return value.filter(property);
            }
            final AnnotationValue<?, ?> defaultValue = property.getDefaultValue();
            return (defaultValue == null) ? new AnnotationValue.ForMissingValue<Object, Object>(this.annotationType, property.getName()) : defaultValue;
        }
        
        public TypeDescription getAnnotationType() {
            return this.annotationType;
        }
        
        public <T extends Annotation> Loadable<T> prepare(final Class<T> annotationType) {
            if (!this.annotationType.represents(annotationType)) {
                throw new IllegalArgumentException(annotationType + " does not represent " + this.annotationType);
            }
            return new Loadable<T>(annotationType);
        }
        
        protected class Loadable<S extends Annotation> extends AbstractBase implements AnnotationDescription.Loadable<S>
        {
            private final Class<S> annotationType;
            
            protected Loadable(final Class<S> annotationType) {
                this.annotationType = annotationType;
            }
            
            public S load() {
                return AnnotationInvocationHandler.of(this.annotationType.getClassLoader(), this.annotationType, Latent.this.annotationValues);
            }
            
            public AnnotationValue<?, ?> getValue(final MethodDescription.InDefinedShape property) {
                return Latent.this.getValue(property);
            }
            
            public TypeDescription getAnnotationType() {
                return TypeDescription.ForLoadedType.of(this.annotationType);
            }
            
            public <T extends Annotation> AnnotationDescription.Loadable<T> prepare(final Class<T> annotationType) {
                return Latent.this.prepare(annotationType);
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Builder
    {
        private final TypeDescription annotationType;
        private final Map<String, AnnotationValue<?, ?>> annotationValues;
        
        protected Builder(final TypeDescription annotationType, final Map<String, AnnotationValue<?, ?>> annotationValues) {
            this.annotationType = annotationType;
            this.annotationValues = annotationValues;
        }
        
        public static Builder ofType(final Class<? extends Annotation> annotationType) {
            return ofType(TypeDescription.ForLoadedType.of(annotationType));
        }
        
        public static Builder ofType(final TypeDescription annotationType) {
            if (!annotationType.isAnnotation()) {
                throw new IllegalArgumentException("Not an annotation type: " + annotationType);
            }
            return new Builder(annotationType, Collections.emptyMap());
        }
        
        public Builder define(final String property, final AnnotationValue<?, ?> value) {
            final MethodList<MethodDescription.InDefinedShape> methodDescriptions = this.annotationType.getDeclaredMethods().filter(ElementMatchers.named(property));
            if (methodDescriptions.isEmpty()) {
                throw new IllegalArgumentException(this.annotationType + " does not define a property named " + property);
            }
            final Map<String, AnnotationValue<?, ?>> annotationValues = new HashMap<String, AnnotationValue<?, ?>>(this.annotationValues);
            if (annotationValues.put(methodDescriptions.getOnly().getName(), value) != null) {
                throw new IllegalArgumentException("Property already defined: " + property);
            }
            return new Builder(this.annotationType, annotationValues);
        }
        
        public Builder define(final String property, final Enum<?> value) {
            return this.define(property, new EnumerationDescription.ForLoadedEnumeration(value));
        }
        
        public Builder define(final String property, final TypeDescription enumerationType, final String value) {
            return this.define(property, new EnumerationDescription.Latent(enumerationType, value));
        }
        
        public Builder define(final String property, final EnumerationDescription value) {
            return this.define(property, AnnotationValue.ForEnumerationDescription.of(value));
        }
        
        public Builder define(final String property, final Annotation annotation) {
            return this.define(property, new ForLoadedAnnotation<Object>(annotation));
        }
        
        public Builder define(final String property, final AnnotationDescription annotationDescription) {
            return this.define(property, new AnnotationValue.ForAnnotationDescription<Object>(annotationDescription));
        }
        
        public Builder define(final String property, final Class<?> type) {
            return this.define(property, TypeDescription.ForLoadedType.of(type));
        }
        
        public Builder define(final String property, final TypeDescription typeDescription) {
            return this.define(property, AnnotationValue.ForTypeDescription.of(typeDescription));
        }
        
        public <T extends Enum<?>> Builder defineEnumerationArray(final String property, final Class<T> enumerationType, final T... value) {
            final EnumerationDescription[] enumerationDescription = new EnumerationDescription[value.length];
            int index = 0;
            for (final T aValue : value) {
                enumerationDescription[index++] = new EnumerationDescription.ForLoadedEnumeration(aValue);
            }
            return this.defineEnumerationArray(property, TypeDescription.ForLoadedType.of(enumerationType), enumerationDescription);
        }
        
        public Builder defineEnumerationArray(final String property, final TypeDescription enumerationType, final String... value) {
            if (!enumerationType.isEnum()) {
                throw new IllegalArgumentException("Not an enumeration type: " + enumerationType);
            }
            final EnumerationDescription[] enumerationDescription = new EnumerationDescription[value.length];
            for (int i = 0; i < value.length; ++i) {
                enumerationDescription[i] = new EnumerationDescription.Latent(enumerationType, value[i]);
            }
            return this.defineEnumerationArray(property, enumerationType, enumerationDescription);
        }
        
        public Builder defineEnumerationArray(final String property, final TypeDescription enumerationType, final EnumerationDescription... value) {
            return this.define(property, AnnotationValue.ForDescriptionArray.of(enumerationType, value));
        }
        
        public <T extends Annotation> Builder defineAnnotationArray(final String property, final Class<T> annotationType, final T... annotation) {
            return this.defineAnnotationArray(property, TypeDescription.ForLoadedType.of(annotationType), (AnnotationDescription[])new AnnotationList.ForLoadedAnnotations((Annotation[])annotation).toArray(new AnnotationDescription[0]));
        }
        
        public Builder defineAnnotationArray(final String property, final TypeDescription annotationType, final AnnotationDescription... annotationDescription) {
            return this.define(property, AnnotationValue.ForDescriptionArray.of(annotationType, annotationDescription));
        }
        
        public Builder defineTypeArray(final String property, final Class<?>... type) {
            return this.defineTypeArray(property, (TypeDescription[])new TypeList.ForLoadedTypes(type).toArray(new TypeDescription[0]));
        }
        
        public Builder defineTypeArray(final String property, final TypeDescription... typeDescription) {
            return this.define(property, AnnotationValue.ForDescriptionArray.of(typeDescription));
        }
        
        public Builder define(final String property, final boolean value) {
            return this.define(property, AnnotationValue.ForConstant.of(value));
        }
        
        public Builder define(final String property, final byte value) {
            return this.define(property, AnnotationValue.ForConstant.of(value));
        }
        
        public Builder define(final String property, final char value) {
            return this.define(property, AnnotationValue.ForConstant.of(value));
        }
        
        public Builder define(final String property, final short value) {
            return this.define(property, AnnotationValue.ForConstant.of(value));
        }
        
        public Builder define(final String property, final int value) {
            return this.define(property, AnnotationValue.ForConstant.of(value));
        }
        
        public Builder define(final String property, final long value) {
            return this.define(property, AnnotationValue.ForConstant.of(value));
        }
        
        public Builder define(final String property, final float value) {
            return this.define(property, AnnotationValue.ForConstant.of(value));
        }
        
        public Builder define(final String property, final double value) {
            return this.define(property, AnnotationValue.ForConstant.of(value));
        }
        
        public Builder define(final String property, final String value) {
            return this.define(property, AnnotationValue.ForConstant.of(value));
        }
        
        public Builder defineArray(final String property, final boolean... value) {
            return this.define(property, AnnotationValue.ForConstant.of(value));
        }
        
        public Builder defineArray(final String property, final byte... value) {
            return this.define(property, AnnotationValue.ForConstant.of(value));
        }
        
        public Builder defineArray(final String property, final char... value) {
            return this.define(property, AnnotationValue.ForConstant.of(value));
        }
        
        public Builder defineArray(final String property, final short... value) {
            return this.define(property, AnnotationValue.ForConstant.of(value));
        }
        
        public Builder defineArray(final String property, final int... value) {
            return this.define(property, AnnotationValue.ForConstant.of(value));
        }
        
        public Builder defineArray(final String property, final long... value) {
            return this.define(property, AnnotationValue.ForConstant.of(value));
        }
        
        public Builder defineArray(final String property, final float... value) {
            return this.define(property, AnnotationValue.ForConstant.of(value));
        }
        
        public Builder defineArray(final String property, final double... value) {
            return this.define(property, AnnotationValue.ForConstant.of(value));
        }
        
        public Builder defineArray(final String property, final String... value) {
            return this.define(property, AnnotationValue.ForConstant.of(value));
        }
        
        public AnnotationDescription build() {
            for (final MethodDescription.InDefinedShape methodDescription : this.annotationType.getDeclaredMethods()) {
                final AnnotationValue<?, ?> annotationValue = this.annotationValues.get(methodDescription.getName());
                if (annotationValue == null && methodDescription.getDefaultValue() == null) {
                    throw new IllegalStateException("No value or default value defined for " + methodDescription.getName());
                }
                if (annotationValue != null && annotationValue.filter(methodDescription).getState() != AnnotationValue.State.RESOLVED) {
                    throw new IllegalStateException("Illegal annotation value for " + methodDescription + ": " + annotationValue);
                }
            }
            return new Latent(this.annotationType, this.annotationValues);
        }
        
        public AnnotationDescription build(final boolean validated) {
            return validated ? this.build() : new Latent(this.annotationType, this.annotationValues);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.annotationType.equals(((Builder)o).annotationType) && this.annotationValues.equals(((Builder)o).annotationValues));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.annotationType.hashCode()) * 31 + this.annotationValues.hashCode();
        }
    }
    
    public interface Loadable<S extends Annotation> extends AnnotationDescription
    {
        S load();
    }
}
