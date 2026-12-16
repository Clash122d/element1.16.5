// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.implementation.injector;

import ru.elementcraft.commons.__libraries__.panda_std.function.ThrowingBiFunction;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.litecommands.injector.Injectable;
import java.lang.reflect.Parameter;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.litecommands.injector.MissingBindException;
import java.util.Collections;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.litecommands.injector.InjectSuppressedException;
import java.util.function.Function;
import java.util.ArrayList;
import java.lang.reflect.Executable;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.litecommands.injector.InjectorSettings;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collector;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import ru.elementcraft.commons.__libraries__.litecommands.injector.Inject;
import java.util.Arrays;
import java.lang.reflect.Constructor;
import java.util.LinkedHashSet;
import ru.elementcraft.commons.__libraries__.panda_std.Result;
import ru.elementcraft.commons.__libraries__.litecommands.injector.InjectException;
import ru.elementcraft.commons.__libraries__.litecommands.shared.ReflectFormat;
import ru.elementcraft.commons.__libraries__.litecommands.injector.InjectCausedException;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import ru.elementcraft.commons.__libraries__.litecommands.injector.InvokeContext;
import ru.elementcraft.commons.__libraries__.litecommands.injector.Injector;

class CommandInjector<SENDER> implements Injector<SENDER>
{
    private final InjectorContextProcessor<SENDER> processor;
    
    public CommandInjector(final LiteInjectorSettings<SENDER> processor) {
        this.processor = new InjectorContextProcessor<SENDER>(processor.duplicate());
    }
    
    @Override
    public <T> T createInstance(final Class<T> type, final InvokeContext<SENDER> context) {
        return this.createInstance0(type, context, false).orThrow(exception -> {
            new InjectCausedException("Can't create new instance of class " + ReflectFormat.singleClass(type), exception);
            return;
        }).orThrow(() -> {
            new InjectException("Can't create new instance of class " + ReflectFormat.singleClass(type));
            return;
        });
    }
    
    @Override
    public <T> T createInstance(final Class<T> type) {
        return this.createInstance(type, null);
    }
    
    private <T> Result<Option<T>, InjectException> createInstance0(final Class<T> type, final InvokeContext<SENDER> context, final boolean onlyWitInjectAnnotation) {
        if (type.isInterface()) {
            return Result.ok(Option.none());
        }
        final LinkedHashSet<Constructor<?>> sortedConstructors = Arrays.stream(type.getDeclaredConstructors()).filter(constructor -> constructor.isAnnotationPresent(Inject.class)).collect((Collector<? super Constructor<?>, ?, LinkedHashSet<Constructor<?>>>)Collectors.toCollection((Supplier<R>)LinkedHashSet::new));
        if (!onlyWitInjectAnnotation) {
            final List<Constructor<?>> withOutInject = Arrays.stream(type.getDeclaredConstructors()).filter(constructor -> !constructor.isAnnotationPresent(Inject.class)).collect((Collector<? super Constructor<?>, ?, List<Constructor<?>>>)Collectors.toList());
            sortedConstructors.addAll((Collection<?>)withOutInject);
        }
        final Constructor<?>[] constructorsArray = sortedConstructors.toArray(new Constructor[0]);
        if (constructorsArray.length == 0) {
            return Result.error(new InjectException("Did you forget the @Inject annotation in front of the constructor of class " + type + "?"));
        }
        return this.invokeExecutables(constructorsArray, context, (constructor, arg) -> type.cast(constructor.newInstance(arg)));
    }
    
    @Override
    public Object invokeMethod(final Method method, final Object instance, final InvokeContext<SENDER> context) {
        return this.invokeExecutables(new Method[] { method }, context, (m, arg) -> m.invoke(instance, arg)).orThrow(exception -> exception).orNull();
    }
    
    @Override
    public Object invokeMethod(final Method method, final Object instance) {
        return this.invokeMethod(method, instance, null);
    }
    
    @Override
    public InjectorSettings<SENDER> settings() {
        return this.processor.settings().duplicate();
    }
    
    private <T extends Executable, R> Result<Option<R>, InjectException> invokeExecutables(final T[] executables, @Nullable final InvokeContext<SENDER> context, final Invoker<T, R> invoker) {
        final List<InjectException> errors = new ArrayList<InjectException>();
        for (final T executable : executables) {
            final Result<Option<R>, InjectException> result = this.invokeExecutable(executable, context, invoker);
            if (result.isOk()) {
                return (Result<Option<R>, InjectException>)Result.ok(result.get());
            }
            errors.add(result.getError());
        }
        if (errors.size() == 1) {
            return Result.error(errors.get(0));
        }
        final InjectSuppressedException exception = new InjectSuppressedException("Can not execute: " + Arrays.stream(executables).map((Function<? super T, ?>)ReflectFormat::docsExecutable).collect((Collector<? super Object, ?, String>)Collectors.joining(", ")), errors);
        for (final Exception error : errors) {
            exception.addSuppressed(error);
        }
        return (Result<Option<R>, InjectException>)Result.error(exception);
    }
    
    private <T extends Executable, R> Result<Option<R>, InjectException> invokeExecutable(final T executable, final InvokeContext<SENDER> context, final Invoker<T, R> invoker) {
        final boolean useContext = context != null;
        final Iterator<Object> iterator = useContext ? context.getInjectable().iterator() : Collections.emptyIterator();
        final List<Object> parameters = new ArrayList<Object>();
        final List<Class<?>> missingBinds = new ArrayList<Class<?>>();
        final List<Exception> missingBindsExceptions = new ArrayList<Exception>();
        for (final Parameter parameter : executable.getParameters()) {
            final Class<?> parameterType = parameter.getType();
            if (useContext && this.isInjectAnnotation(parameter)) {
                if (!iterator.hasNext()) {
                    if (executable instanceof Method) {
                        return (Result<Option<R>, InjectException>)Result.error(new MissingBindException(Collections.singletonList(parameterType), "Missing " + ReflectFormat.singleClass(parameterType) + " argument for method: " + ReflectFormat.docsExecutable(executable) + " Have you added argument()?"));
                    }
                    return (Result<Option<R>, InjectException>)Result.error(new MissingBindException(Collections.singletonList(parameterType), "Argument in constructor? Missing bind's"));
                }
                else {
                    parameters.add(iterator.next());
                }
            }
            else {
                final Option<?> option = useContext ? this.processor.extract(parameter, context.getInvocation()) : this.processor.extract(parameter);
                if (option.isPresent()) {
                    parameters.add(option.get());
                }
                else {
                    final Result<? extends Option<?>, InjectException> result = this.createInstance0(parameterType, context, true);
                    if (result.isOk()) {
                        final Option<?> optionReturnValue = (Option<?>)result.get();
                        if (optionReturnValue.isEmpty()) {
                            missingBinds.add(parameterType);
                        }
                        else {
                            final Object createdInstance = optionReturnValue.get();
                            parameters.add(createdInstance);
                            this.processor.settings().typeUnsafeBind(parameterType, parm -> createdInstance);
                        }
                    }
                    else {
                        missingBinds.add(parameterType);
                        missingBindsExceptions.add(result.getError());
                    }
                }
            }
        }
        if (!missingBinds.isEmpty()) {
            final MissingBindException exception = new MissingBindException(missingBinds, "Have you added type bind or contextual bind? " + ReflectFormat.docsExecutable(executable));
            for (final Exception missingBindsException : missingBindsExceptions) {
                exception.addSuppressed(missingBindsException);
            }
            return (Result<Option<R>, InjectException>)Result.error(exception);
        }
        try {
            executable.setAccessible(true);
            final R result2 = invoker.apply(executable, parameters.toArray(new Object[0]));
            return Result.ok(Option.of(result2));
        }
        catch (final Exception exception2) {
            String formattedParams = parameters.stream().map(obj -> obj.getClass().getName()).collect((Collector<? super Object, ?, String>)Collectors.joining(", "));
            if (formattedParams.isEmpty()) {
                formattedParams = "[]";
            }
            final Throwable cause = (exception2 instanceof InvocationTargetException) ? exception2.getCause() : exception2;
            return (Result<Option<R>, InjectException>)Result.error(new InjectCausedException("Injected parameters: " + formattedParams, cause));
        }
    }
    
    private boolean isInjectAnnotation(final Parameter parameter) {
        for (final Annotation annotation : parameter.getAnnotations()) {
            if (annotation.annotationType().isAnnotationPresent(Injectable.class)) {
                return true;
            }
        }
        return false;
    }
    
    private interface Invoker<T extends Executable, R> extends ThrowingBiFunction<T, Object[], R, ReflectiveOperationException>
    {
    }
}
