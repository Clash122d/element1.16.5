// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.util.Formatter;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ElementSource;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Ordering;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import java.util.Iterator;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.inject.CreationException;
import ru.elementcraft.commons.__libraries__.com.google.inject.ProvisionException;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.TypeListenerBinding;
import java.util.Set;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.com.google.inject.Scope;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ScopeBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Multimap;
import java.util.Map;
import java.lang.reflect.Member;
import java.lang.reflect.Constructor;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.TypeConverterBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ErrorDetail;
import ru.elementcraft.commons.__libraries__.com.google.inject.Injector;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InterceptorBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.util.SourceProvider;
import ru.elementcraft.commons.__libraries__.com.google.inject.ConfigurationException;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Message;
import java.util.List;
import java.io.Serializable;

public final class Errors implements Serializable
{
    private final Errors root;
    private final Errors parent;
    private final Object source;
    private List<Message> errors;
    private static final String CONSTRUCTOR_RULES = "Injectable classes must have either one (and only one) constructor annotated with @Inject or a zero-argument constructor that is not private.";
    
    static <T> T checkNotNull(final T reference, final String name) {
        if (reference != null) {
            return reference;
        }
        final NullPointerException npe = new NullPointerException(name);
        throw new ConfigurationException(ImmutableSet.of(new Message(npe.toString(), npe)));
    }
    
    static void checkConfiguration(final boolean condition, final String format, final Object... args) {
        if (condition) {
            return;
        }
        throw new ConfigurationException(ImmutableSet.of(new Message(format(format, args))));
    }
    
    public Errors() {
        this.root = this;
        this.parent = null;
        this.source = SourceProvider.UNKNOWN_SOURCE;
    }
    
    public Errors(final Object source) {
        this.root = this;
        this.parent = null;
        this.source = source;
    }
    
    private Errors(final Errors parent, final Object source) {
        this.root = parent.root;
        this.parent = parent;
        this.source = source;
    }
    
    public Errors withSource(final Object source) {
        return (source == this.source || source == SourceProvider.UNKNOWN_SOURCE) ? this : new Errors(this, source);
    }
    
    public Errors aopDisabled(final InterceptorBinding binding) {
        return this.addMessage(ErrorId.AOP_DISABLED, "Binding interceptor is not supported when bytecode generation is disabled. \nInterceptor bound at: %s", binding.getSource());
    }
    
    public Errors missingImplementation(final Key<?> key) {
        return this.addMessage(ErrorId.MISSING_IMPLEMENTATION, "No implementation for %s was bound.", key);
    }
    
     <T> Errors missingImplementationWithHint(final Key<T> key, final Injector injector) {
        final MissingImplementationError<T> error = new MissingImplementationError<T>(key, injector, this.getSources());
        return this.addMessage(new Message(GuiceInternal.GUICE_INTERNAL, ErrorId.MISSING_IMPLEMENTATION, error));
    }
    
    public Errors jitDisabled(final Key<?> key) {
        return this.addMessage(ErrorId.JIT_DISABLED, "Explicit bindings are required and %s is not explicitly bound.", key);
    }
    
    public Errors jitDisabledInParent(final Key<?> key) {
        return this.addMessage(ErrorId.JIT_DISABLED_IN_PARENT, "Explicit bindings are required and %s would be bound in a parent injector.\nPlease add an explicit binding for it, either in the child or the parent.", key);
    }
    
    public Errors atInjectRequired(final TypeLiteral<?> type) {
        return this.addMessage(new Message(GuiceInternal.GUICE_INTERNAL, ErrorId.MISSING_CONSTRUCTOR, new MissingConstructorError(type, true, this.getSources())));
    }
    
    public Errors converterReturnedNull(final String stringValue, final Object source, final TypeLiteral<?> type, final TypeConverterBinding typeConverterBinding) {
        return this.addMessage(ErrorId.CONVERTER_RETURNED_NULL, "Received null converting '%s' (bound at %s) to %s\n using %s.", stringValue, convert(source), type, typeConverterBinding);
    }
    
    public Errors conversionTypeError(final String stringValue, final Object source, final TypeLiteral<?> type, final TypeConverterBinding typeConverterBinding, final Object converted) {
        return this.addMessage(ErrorId.CONVERSION_TYPE_ERROR, "Type mismatch converting '%s' (bound at %s) to %s\n using %s.\n Converter returned %s.", stringValue, convert(source), type, typeConverterBinding, converted);
    }
    
    public Errors conversionError(final String stringValue, final Object source, final TypeLiteral<?> type, final TypeConverterBinding typeConverterBinding, final RuntimeException cause) {
        return this.errorInUserCode(cause, "Error converting '%s' (bound at %s) to %s\n using %s.\n Reason: %s", stringValue, convert(source), type, typeConverterBinding, cause);
    }
    
    public Errors ambiguousTypeConversion(final String stringValue, final Object source, final TypeLiteral<?> type, final TypeConverterBinding a, final TypeConverterBinding b) {
        return this.addMessage(ErrorId.AMBIGUOUS_TYPE_CONVERSION, "Multiple converters can convert '%s' (bound at %s) to %s:\n %s and\n %s.\n Please adjust your type converter configuration to avoid overlapping matches.", stringValue, convert(source), type, a, b);
    }
    
    public Errors bindingToProvider() {
        return this.addMessage(ErrorId.BINDING_TO_PROVIDER, "Binding to Provider is not allowed.", new Object[0]);
    }
    
    public Errors notASubtype(final Class<?> implementationType, final Class<?> type) {
        return this.addMessage(ErrorId.NOT_A_SUBTYPE, "%s doesn't extend %s.", implementationType, type);
    }
    
    public Errors recursiveImplementationType() {
        return this.addMessage(ErrorId.RECURSIVE_IMPLEMENTATION_TYPE, "@ImplementedBy points to the same class it annotates.", new Object[0]);
    }
    
    public Errors recursiveProviderType() {
        return this.addMessage(ErrorId.RECURSIVE_PROVIDER_TYPE, "@ProvidedBy points to the same class it annotates.", new Object[0]);
    }
    
    public Errors missingRuntimeRetention(final Class<? extends Annotation> annotation) {
        return this.addMessage(ErrorId.MISSING_RUNTIME_RETENTION, format("Please annotate %s with @Retention(RUNTIME).", annotation), new Object[0]);
    }
    
    public Errors missingScopeAnnotation(final Class<? extends Annotation> annotation) {
        return this.addMessage(ErrorId.MISSING_SCOPE_ANNOTATION, format("Please annotate %s with @ScopeAnnotation.", annotation), new Object[0]);
    }
    
    public Errors optionalConstructor(final Constructor<?> constructor) {
        return this.addMessage(ErrorId.OPTIONAL_CONSTRUCTOR, "%s is annotated @Inject(optional=true), but constructors cannot be optional.", constructor);
    }
    
    public Errors cannotBindToGuiceType(final String simpleName) {
        return this.addMessage(ErrorId.BINDING_TO_GUICE_TYPE, "Binding to core guice framework type is not allowed: %s.", simpleName);
    }
    
    public Errors scopeNotFound(final Class<? extends Annotation> scopeAnnotation) {
        return this.addMessage(new Message(GuiceInternal.GUICE_INTERNAL, ErrorId.SCOPE_NOT_FOUND, new ScopeNotFoundError(scopeAnnotation, this.getSources())));
    }
    
    public Errors scopeAnnotationOnAbstractType(final Class<? extends Annotation> scopeAnnotation, final Class<?> type, final Object source) {
        return this.addMessage(ErrorId.SCOPE_ANNOTATION_ON_ABSTRACT_TYPE, "%s is annotated with %s, but scope annotations are not supported for abstract types.\n Bound at %s.", type, scopeAnnotation, convert(source));
    }
    
    public Errors misplacedBindingAnnotation(final Member member, final Annotation bindingAnnotation) {
        return this.addMessage(ErrorId.MISPLACED_BINDING_ANNOTATION, "%s is annotated with %s, but binding annotations should be applied to its parameters instead.", member, bindingAnnotation);
    }
    
    public Errors missingConstructor(final TypeLiteral<?> type) {
        return this.addMessage(new Message(GuiceInternal.GUICE_INTERNAL, ErrorId.MISSING_CONSTRUCTOR, new MissingConstructorError(type, false, this.getSources())));
    }
    
    public Errors tooManyConstructors(final Class<?> implementation) {
        return this.addMessage(ErrorId.TOO_MANY_CONSTRUCTORS, "%s has more than one constructor annotated with @Inject. %s", implementation, "Injectable classes must have either one (and only one) constructor annotated with @Inject or a zero-argument constructor that is not private.");
    }
    
    public Errors constructorNotDefinedByType(final Constructor<?> constructor, final TypeLiteral<?> type) {
        return this.addMessage(ErrorId.CONSTRUCTOR_NOT_DEFINED_BY_TYPE, "%s does not define %s", type, constructor);
    }
    
    public <K, V> Errors duplicateMapKey(final Key<Map<K, V>> mapKey, final Multimap<K, Binding<V>> duplicates) {
        return this.addMessage(new Message(GuiceInternal.GUICE_INTERNAL, ErrorId.DUPLICATE_MAP_KEY, new DuplicateMapKeyError<Object, Object>((Key<Map<?, ?>>)mapKey, (Multimap<?, Binding<?>>)duplicates, this.getSources())));
    }
    
    public Errors duplicateScopes(final ScopeBinding existing, final Class<? extends Annotation> annotationType, final Scope scope) {
        return this.addMessage(ErrorId.DUPLICATE_SCOPES, "Scope %s is already bound to %s at %s.\n Cannot bind %s.", existing.getScope(), annotationType, existing.getSource(), scope);
    }
    
    public Errors voidProviderMethod() {
        return this.addMessage(ErrorId.VOID_PROVIDER_METHOD, "Provider methods must return a value. Do not return void.", new Object[0]);
    }
    
    public Errors missingConstantValues() {
        return this.addMessage(ErrorId.MISSING_CONSTANT_VALUES, "Missing constant value. Please call to(...).", new Object[0]);
    }
    
    public Errors cannotInjectInnerClass(final Class<?> type) {
        return this.addMessage(ErrorId.INJECT_INNER_CLASS, "Injecting into inner classes is not supported.  Please use a 'static' class (top-level or nested) instead of %s.", type);
    }
    
    public Errors cannotInjectLocalClass(final Class<?> type) {
        return this.addMessage(ErrorId.INJECT_LOCAL_CLASS, "Injecting into local classes is not supported.  Please use a non-local class instead of %s.", type);
    }
    
    public Errors duplicateBindingAnnotations(final Member member, final Class<? extends Annotation> a, final Class<? extends Annotation> b) {
        return this.addMessage(ErrorId.DUPLICATE_BINDING_ANNOTATIONS, "%s has more than one annotation annotated with @BindingAnnotation: %s and %s", member, a, b);
    }
    
    public Errors staticInjectionOnInterface(final Class<?> clazz) {
        return this.addMessage(ErrorId.STATIC_INJECTION_ON_INTERFACE, "%s is an interface, but interfaces have no static injection points.", clazz);
    }
    
    public Errors cannotInjectFinalField(final Field field) {
        return this.addMessage(ErrorId.INJECT_FINAL_FIELD, "Injected field %s cannot be final.", field);
    }
    
    public Errors atTargetIsMissingParameter(final Annotation bindingAnnotation, final String parameterName, final Class<?> clazz) {
        return this.addMessage(ErrorId.AT_TARGET_IS_MISSING_PARAMETER, "Binding annotation %s must have PARAMETER listed in its @Targets. It was used on constructor parameter %s in %s.", bindingAnnotation, parameterName, clazz);
    }
    
    public Errors cannotInjectAbstractMethod(final Method method) {
        return this.addMessage(ErrorId.INJECT_ABSTRACT_METHOD, "Injected method %s cannot be abstract.", method);
    }
    
    public Errors cannotInjectMethodWithTypeParameters(final Method method) {
        return this.addMessage(ErrorId.INJECT_METHOD_WITH_TYPE_PARAMETER, "Injected method %s cannot declare type parameters of its own.", method);
    }
    
    public Errors duplicateScopeAnnotations(final Class<? extends Annotation> a, final Class<? extends Annotation> b) {
        return this.addMessage(ErrorId.DUPLICATE_SCOPE_ANNOTATIONS, "More than one scope annotation was found: %s and %s.", a, b);
    }
    
    public Errors recursiveBinding(final Key<?> key, final Key<?> linkedKey) {
        return this.addMessage(ErrorId.RECURSIVE_BINDING, "Binding points to itself. Key: %s", Messages.convert(key));
    }
    
    Errors bindingAlreadySet(final Binding<?> binding, final Binding<?> original) {
        final BindingAlreadySetError error = new BindingAlreadySetError(binding, original, this.getSources());
        return this.addMessage(new Message(GuiceInternal.GUICE_INTERNAL, ErrorId.BINDING_ALREADY_SET, error));
    }
    
    public Errors bindingAlreadySet(final Key<?> key, final Object source) {
        return this.addMessage(ErrorId.BINDING_ALREADY_SET, "A binding to %s was already configured at %s.", key, convert(source));
    }
    
    public Errors jitBindingAlreadySet(final Key<?> key) {
        return this.addMessage(ErrorId.JIT_BINDING_ALREADY_SET, "A just-in-time binding to %s was already configured on a parent injector.", key);
    }
    
    public Errors childBindingAlreadySet(final Key<?> key, final Set<Object> sources) {
        final Message message = new Message(GuiceInternal.GUICE_INTERNAL, ErrorId.CHILD_BINDING_ALREADY_SET, new ChildBindingAlreadySetError(key, sources, this.getSources()));
        return this.addMessage(message);
    }
    
    public Errors errorCheckingDuplicateBinding(final Key<?> key, final Object source, final Throwable t) {
        return this.addMessage(ErrorId.OTHER, "A binding to %s was already configured at %s and an error was thrown while checking duplicate bindings.  Error: %s", key, convert(source), t);
    }
    
    public Errors requestInjectionWithDifferentTypes(final Object instance, final TypeLiteral<?> type1, final Object type1Source, final TypeLiteral<?> type2) {
        return this.addMessage(ErrorId.REQUEST_INJECTION_WITH_DIFFERENT_TYPES, "Cannot request injection on one instance with two different types. requestInjection was already called for instance %s at %s (with type %s), which is different than type %s.", instance.getClass().getName() + "@" + System.identityHashCode(instance), type1Source, type1, type2);
    }
    
    public Errors errorNotifyingTypeListener(final TypeListenerBinding listener, final TypeLiteral<?> type, final Throwable cause) {
        return this.errorInUserCode(cause, "Error notifying TypeListener %s (bound at %s) of %s.\n Reason: %s", listener.getListener(), convert(listener.getSource()), type, cause);
    }
    
    public Errors exposedButNotBound(final Key<?> key) {
        return this.addMessage(ErrorId.EXPOSED_BUT_NOT_BOUND, "Could not expose() %s, it must be explicitly bound.", key);
    }
    
    public Errors keyNotFullySpecified(final TypeLiteral<?> typeLiteral) {
        return this.addMessage(ErrorId.KEY_NOT_FULLY_SPECIFIED, "%s cannot be used as a key; It is not fully specified.", typeLiteral);
    }
    
    public Errors errorEnhancingClass(final Class<?> clazz, final Throwable cause) {
        return this.errorInUserCode(cause, "Unable to method intercept: %s", clazz);
    }
    
    public static Collection<Message> getMessagesFromThrowable(final Throwable throwable) {
        if (throwable instanceof ProvisionException) {
            return ((ProvisionException)throwable).getErrorMessages();
        }
        if (throwable instanceof ConfigurationException) {
            return ((ConfigurationException)throwable).getErrorMessages();
        }
        if (throwable instanceof CreationException) {
            return ((CreationException)throwable).getErrorMessages();
        }
        return (Collection<Message>)ImmutableSet.of();
    }
    
    public Errors errorInUserCode(final Throwable cause, final String messageFormat, final Object... arguments) {
        final Collection<Message> messages = getMessagesFromThrowable(cause);
        if (!messages.isEmpty()) {
            return this.merge(messages);
        }
        return this.addMessage(ErrorId.ERROR_IN_USER_CODE, cause, messageFormat, arguments);
    }
    
    public Errors cannotInjectRawProvider() {
        return this.addMessage(ErrorId.INJECT_RAW_PROVIDER, "Cannot inject a Provider that has no type parameter", new Object[0]);
    }
    
    public Errors cannotInjectRawMembersInjector() {
        return this.addMessage(ErrorId.INJECT_RAW_MEMBERS_INJECTOR, "Cannot inject a MembersInjector that has no type parameter", new Object[0]);
    }
    
    public Errors cannotInjectTypeLiteralOf(final Type unsupportedType) {
        return this.addMessage(ErrorId.OTHER, "Cannot inject a TypeLiteral of %s", unsupportedType);
    }
    
    public Errors cannotInjectRawTypeLiteral() {
        return this.addMessage(ErrorId.INJECT_RAW_TYPE_LITERAL, "Cannot inject a TypeLiteral that has no type parameter", new Object[0]);
    }
    
    public void throwCreationExceptionIfErrorsExist() {
        if (!this.hasErrors()) {
            return;
        }
        final CreationException exception = new CreationException(this.getMessages());
        throw exception;
    }
    
    public void throwConfigurationExceptionIfErrorsExist() {
        if (!this.hasErrors()) {
            return;
        }
        final ConfigurationException exception = new ConfigurationException(this.getMessages());
        throw exception;
    }
    
    public void throwProvisionExceptionIfErrorsExist() {
        if (!this.hasErrors()) {
            return;
        }
        final ProvisionException exception = new ProvisionException(this.getMessages());
        throw exception;
    }
    
    public Errors merge(final Collection<Message> messages) {
        final List<Object> sources = this.getSources();
        for (final Message message : messages) {
            this.addMessage(Messages.mergeSources(sources, message));
        }
        return this;
    }
    
    public Errors merge(final Errors moreErrors) {
        if (moreErrors.root == this.root || moreErrors.root.errors == null) {
            return this;
        }
        this.merge(moreErrors.root.errors);
        return this;
    }
    
    public Errors merge(final InternalProvisionException ipe) {
        this.merge(ipe.getErrors());
        return this;
    }
    
    private List<Object> getSources() {
        final List<Object> sources = Lists.newArrayList();
        for (Errors e = this; e != null; e = e.parent) {
            if (e.source != SourceProvider.UNKNOWN_SOURCE) {
                sources.add(0, e.source);
            }
        }
        return sources;
    }
    
    public void throwIfNewErrors(final int expectedSize) throws ErrorsException {
        if (this.size() == expectedSize) {
            return;
        }
        throw this.toException();
    }
    
    public ErrorsException toException() {
        return new ErrorsException(this);
    }
    
    public boolean hasErrors() {
        return this.root.errors != null;
    }
    
    public Errors addMessage(final String messageFormat, final Object... arguments) {
        return this.addMessage(ErrorId.OTHER, null, messageFormat, arguments);
    }
    
    public Errors addMessage(final ErrorId errorId, final String messageFormat, final Object... arguments) {
        return this.addMessage(errorId, null, messageFormat, arguments);
    }
    
    private Errors addMessage(final ErrorId errorId, final Throwable cause, final String messageFormat, final Object... arguments) {
        this.addMessage(Messages.create(errorId, cause, this.getSources(), messageFormat, arguments));
        return this;
    }
    
    public Errors addMessage(final Message message) {
        if (this.root.errors == null) {
            this.root.errors = (List<Message>)Lists.newArrayList();
        }
        this.root.errors.add(message);
        return this;
    }
    
    public static String format(final String messageFormat, final Object... arguments) {
        return Messages.format(messageFormat, arguments);
    }
    
    public List<Message> getMessages() {
        if (this.root.errors == null) {
            return (List<Message>)ImmutableList.of();
        }
        return new Ordering<Message>(this) {
            @Override
            public int compare(final Message a, final Message b) {
                return a.getSource().compareTo(b.getSource());
            }
        }.sortedCopy(this.root.errors);
    }
    
    public int size() {
        return (this.root.errors == null) ? 0 : this.root.errors.size();
    }
    
    public static Object convert(final Object o) {
        return Messages.convert(o);
    }
    
    public static Object convert(final Object o, final ElementSource source) {
        return Messages.convert(o, source);
    }
    
    public static void formatSource(final Formatter formatter, final Object source) {
        formatter.format("  ", new Object[0]);
        new SourceFormatter(source, formatter, false).format();
    }
}
