// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.util.Map;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.com.google.inject.Guice;
import ru.elementcraft.commons.__libraries__.com.google.inject.ProvisionException;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.UnmodifiableIterator;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.util.SourceProvider;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.util.StackTraceElements;
import java.util.logging.Level;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provides;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InjectionListener;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import ru.elementcraft.commons.__libraries__.com.google.inject.MembersInjector;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Provider;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Message;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;
import java.util.Set;
import java.util.logging.Logger;

public final class InternalProvisionException extends Exception
{
    private static final Logger logger;
    private static final Set<Dependency<?>> warnedDependencies;
    private final List<Object> sourcesToPrepend;
    private final ImmutableList<Message> errors;
    
    public static InternalProvisionException circularDependenciesDisabled(final Class<?> expectedType) {
        return create(ErrorId.CIRCULAR_PROXY_DISABLED, "Found a circular dependency involving %s, and circular dependencies are disabled.", expectedType);
    }
    
    public static InternalProvisionException cannotProxyClass(final Class<?> expectedType) {
        return create(ErrorId.CAN_NOT_PROXY_CLASS, "Tried proxying %s to support a circular dependency, but it is not an interface.", expectedType);
    }
    
    public static InternalProvisionException create(final ErrorId errorId, final String format, final Object... arguments) {
        return new InternalProvisionException(Messages.create(errorId, format, arguments));
    }
    
    public static InternalProvisionException errorInUserCode(final ErrorId errorId, final Throwable cause, final String messageFormat, final Object... arguments) {
        final Collection<Message> messages = Errors.getMessagesFromThrowable(cause);
        if (!messages.isEmpty()) {
            return new InternalProvisionException(messages);
        }
        return new InternalProvisionException(Messages.create(errorId, cause, messageFormat, arguments));
    }
    
    public static InternalProvisionException subtypeNotProvided(final Class<? extends Provider<?>> providerType, final Class<?> type) {
        return create(ErrorId.SUBTYPE_NOT_PROVIDED, "%s doesn't provide instances of %s.", providerType, type);
    }
    
    public static InternalProvisionException errorInProvider(final Throwable cause) {
        return errorInUserCode(ErrorId.ERROR_IN_CUSTOM_PROVIDER, cause, "%s", cause);
    }
    
    public static InternalProvisionException errorInjectingMethod(final Throwable cause) {
        return errorInUserCode(ErrorId.ERROR_INJECTING_METHOD, cause, "%s", cause);
    }
    
    public static InternalProvisionException errorInjectingConstructor(final Throwable cause) {
        return errorInUserCode(ErrorId.ERROR_INJECTING_CONSTRUCTOR, cause, "%s", cause);
    }
    
    public static InternalProvisionException errorInUserInjector(final MembersInjector<?> listener, final TypeLiteral<?> type, final RuntimeException cause) {
        return errorInUserCode(ErrorId.ERROR_IN_USER_INJECTOR, cause, "Error injecting %s using %s.\n Reason: %s", type, listener, cause);
    }
    
    public static InternalProvisionException jitDisabled(final Key<?> key) {
        return create(ErrorId.JIT_DISABLED, "Explicit bindings are required and %s is not explicitly bound.", key);
    }
    
    public static InternalProvisionException errorNotifyingInjectionListener(final InjectionListener<?> listener, final TypeLiteral<?> type, final RuntimeException cause) {
        return errorInUserCode(ErrorId.OTHER, cause, "Error notifying InjectionListener %s of %s.\n Reason: %s", listener, type, cause);
    }
    
    static void onNullInjectedIntoNonNullableDependency(final Object source, final Dependency<?> dependency) throws InternalProvisionException {
        if (dependency.getInjectionPoint().getMember() instanceof Method) {
            final Method annotated = (Method)dependency.getInjectionPoint().getMember();
            if (annotated.isAnnotationPresent(Provides.class)) {
                switch (InternalFlags.getNullableProvidesOption()) {
                    case IGNORE: {
                        return;
                    }
                    case WARN: {
                        if (InternalProvisionException.warnedDependencies.add(dependency)) {
                            InternalProvisionException.logger.log(Level.WARNING, "Guice injected null into {0} (a {1}), please mark it @Nullable. Use -Dguice_check_nullable_provides_params=ERROR to turn this into an error.", new Object[] { SourceFormatter.getParameterName(dependency), Messages.convert(dependency.getKey()) });
                        }
                        return;
                    }
                }
            }
        }
        final String parameterName = (dependency.getParameterIndex() != -1) ? SourceFormatter.getParameterName(dependency) : "";
        final Object memberStackTraceElement = StackTraceElements.forMember(dependency.getInjectionPoint().getMember());
        final Object formattedDependency = parameterName.isEmpty() ? memberStackTraceElement : ("the " + parameterName + " of " + memberStackTraceElement);
        throw create(ErrorId.NULL_INJECTED_INTO_NON_NULLABLE, "null returned by binding at %s\n but %s is not @Nullable", source, formattedDependency).addSource(source);
    }
    
    InternalProvisionException(final Message error) {
        this(ImmutableList.of(error));
    }
    
    private InternalProvisionException(final Iterable<Message> errors) {
        this.sourcesToPrepend = new ArrayList<Object>();
        this.errors = ImmutableList.copyOf((Iterable<? extends Message>)errors);
        Preconditions.checkArgument(!this.errors.isEmpty(), (Object)"Can't create a provision exception with no errors");
    }
    
    InternalProvisionException addSource(final Object source) {
        if (source == SourceProvider.UNKNOWN_SOURCE) {
            return this;
        }
        final int sz = this.sourcesToPrepend.size();
        if (sz > 0 && this.sourcesToPrepend.get(sz - 1) == source) {
            return this;
        }
        this.sourcesToPrepend.add(source);
        return this;
    }
    
    ImmutableList<Message> getErrors() {
        final ImmutableList.Builder<Message> builder = ImmutableList.builder();
        final List<Object> newSources = Lists.reverse(this.sourcesToPrepend);
        for (final Message error : this.errors) {
            builder.add(Messages.mergeSources(newSources, error));
        }
        return builder.build();
    }
    
    public ProvisionException toProvisionException() {
        final ProvisionException exception = new ProvisionException(this.getErrors());
        return exception;
    }
    
    static {
        logger = Logger.getLogger(Guice.class.getName());
        warnedDependencies = Collections.newSetFromMap(new ConcurrentHashMap<Dependency<?>, Boolean>());
    }
}
