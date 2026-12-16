// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.Loggers;
import java.util.concurrent.Callable;
import java.util.Collections;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Iterator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Schedulers;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.Logger;
import java.util.Queue;
import java.util.LinkedHashMap;
import java.util.function.Consumer;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.function.Function;

public abstract class Hooks
{
    private static final String CONTEXT_IN_THREAD_LOCALS_KEY = "CONTEXT_IN_THREAD_LOCALS";
    static Function<Publisher, Publisher> onEachOperatorHook;
    static volatile Function<Publisher, Publisher> onLastOperatorHook;
    static volatile BiFunction<? super Throwable, Object, ? extends Throwable> onOperatorErrorHook;
    static volatile Consumer<? super Throwable> onErrorDroppedHook;
    static volatile Consumer<Object> onNextDroppedHook;
    static volatile OnNextFailureStrategy onNextErrorHook;
    private static final LinkedHashMap<String, Function<? super Publisher<Object>, ? extends Publisher<Object>>> onEachOperatorHooks;
    private static final LinkedHashMap<String, Function<? super Publisher<Object>, ? extends Publisher<Object>>> onLastOperatorHooks;
    private static final LinkedHashMap<String, BiFunction<? super Throwable, Object, ? extends Throwable>> onOperatorErrorHooks;
    private static final LinkedHashMap<String, Function<Queue<?>, Queue<?>>> QUEUE_WRAPPERS;
    private static Function<Queue<?>, Queue<?>> QUEUE_WRAPPER;
    static final Logger log;
    static final String KEY_ON_ERROR_DROPPED = "ru.elementcraft.commons.__libraries__.reactor.onErrorDropped.local";
    static final String KEY_ON_NEXT_DROPPED = "ru.elementcraft.commons.__libraries__.reactor.onNextDropped.local";
    static final String KEY_ON_OPERATOR_ERROR = "ru.elementcraft.commons.__libraries__.reactor.onOperatorError.local";
    static final String KEY_ON_DISCARD = "ru.elementcraft.commons.__libraries__.reactor.onDiscard.local";
    static final String KEY_ON_REJECTED_EXECUTION = "ru.elementcraft.commons.__libraries__.reactor.onRejectedExecution.local";
    static boolean GLOBAL_TRACE;
    static boolean DETECT_CONTEXT_LOSS;
    
    public static <T> Flux<T> convertToFluxBypassingHooks(final Publisher<T> publisher) {
        return Flux.wrap((Publisher<? extends T>)publisher);
    }
    
    public static <T> Mono<T> convertToMonoBypassingHooks(final Publisher<T> publisher, final boolean enforceMonoContract) {
        return Mono.wrap(publisher, enforceMonoContract);
    }
    
    public static void onEachOperator(final Function<? super Publisher<Object>, ? extends Publisher<Object>> onEachOperator) {
        onEachOperator(onEachOperator.toString(), onEachOperator);
    }
    
    public static void onEachOperator(final String key, final Function<? super Publisher<Object>, ? extends Publisher<Object>> onEachOperator) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(onEachOperator, "onEachOperator");
        Hooks.log.debug("Hooking onEachOperator: {}", key);
        synchronized (Hooks.log) {
            Hooks.onEachOperatorHooks.put(key, onEachOperator);
            Hooks.onEachOperatorHook = createOrUpdateOpHook(Hooks.onEachOperatorHooks.values());
        }
    }
    
    public static void resetOnEachOperator(final String key) {
        Objects.requireNonNull(key, "key");
        Hooks.log.debug("Reset onEachOperator: {}", key);
        synchronized (Hooks.log) {
            Hooks.onEachOperatorHooks.remove(key);
            Hooks.onEachOperatorHook = createOrUpdateOpHook(Hooks.onEachOperatorHooks.values());
        }
    }
    
    public static void resetOnEachOperator() {
        Hooks.log.debug("Reset to factory defaults : onEachOperator");
        synchronized (Hooks.log) {
            Hooks.onEachOperatorHooks.clear();
            Hooks.onEachOperatorHook = null;
        }
    }
    
    public static void onErrorDropped(final Consumer<? super Throwable> c) {
        Objects.requireNonNull(c, "onErrorDroppedHook");
        Hooks.log.debug("Hooking new default : onErrorDropped");
        synchronized (Hooks.log) {
            if (Hooks.onErrorDroppedHook != null) {
                final Consumer<Throwable> _c = (Consumer<Throwable>)(Hooks.onErrorDroppedHook = Hooks.onErrorDroppedHook.andThen(c));
            }
            else {
                Hooks.onErrorDroppedHook = c;
            }
        }
    }
    
    public static void onLastOperator(final Function<? super Publisher<Object>, ? extends Publisher<Object>> onLastOperator) {
        onLastOperator(onLastOperator.toString(), onLastOperator);
    }
    
    public static void onLastOperator(final String key, final Function<? super Publisher<Object>, ? extends Publisher<Object>> onLastOperator) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(onLastOperator, "onLastOperator");
        Hooks.log.debug("Hooking onLastOperator: {}", key);
        synchronized (Hooks.log) {
            Hooks.onLastOperatorHooks.put(key, onLastOperator);
            Hooks.onLastOperatorHook = createOrUpdateOpHook(Hooks.onLastOperatorHooks.values());
        }
    }
    
    public static void resetOnLastOperator(final String key) {
        Objects.requireNonNull(key, "key");
        Hooks.log.debug("Reset onLastOperator: {}", key);
        synchronized (Hooks.log) {
            Hooks.onLastOperatorHooks.remove(key);
            Hooks.onLastOperatorHook = createOrUpdateOpHook(Hooks.onLastOperatorHooks.values());
        }
    }
    
    public static void resetOnLastOperator() {
        Hooks.log.debug("Reset to factory defaults : onLastOperator");
        synchronized (Hooks.log) {
            Hooks.onLastOperatorHooks.clear();
            Hooks.onLastOperatorHook = null;
        }
    }
    
    public static void onNextDropped(final Consumer<Object> c) {
        Objects.requireNonNull(c, "onNextDroppedHook");
        Hooks.log.debug("Hooking new default : onNextDropped");
        synchronized (Hooks.log) {
            if (Hooks.onNextDroppedHook != null) {
                Hooks.onNextDroppedHook = Hooks.onNextDroppedHook.andThen(c);
            }
            else {
                Hooks.onNextDroppedHook = c;
            }
        }
    }
    
    public static void onNextDroppedFail() {
        Hooks.log.debug("Enabling failure mode for onNextDropped");
        synchronized (Hooks.log) {
            Hooks.onNextDroppedHook = (n -> {
                throw Exceptions.failWithCancel();
            });
        }
    }
    
    public static void onOperatorDebug() {
        Hooks.log.debug("Enabling stacktrace debugging via onOperatorDebug");
        Hooks.GLOBAL_TRACE = true;
    }
    
    public static void resetOnOperatorDebug() {
        Hooks.GLOBAL_TRACE = false;
    }
    
    public static void onNextError(final BiFunction<? super Throwable, Object, ? extends Throwable> onNextError) {
        Objects.requireNonNull(onNextError, "onNextError");
        Hooks.log.debug("Hooking new default : onNextError");
        if (onNextError instanceof OnNextFailureStrategy) {
            synchronized (Hooks.log) {
                Hooks.onNextErrorHook = (OnNextFailureStrategy)onNextError;
            }
        }
        else {
            synchronized (Hooks.log) {
                Hooks.onNextErrorHook = new OnNextFailureStrategy.LambdaOnNextErrorStrategy(onNextError);
            }
        }
    }
    
    public static void onOperatorError(final BiFunction<? super Throwable, Object, ? extends Throwable> onOperatorError) {
        onOperatorError(onOperatorError.toString(), onOperatorError);
    }
    
    public static void onOperatorError(final String key, final BiFunction<? super Throwable, Object, ? extends Throwable> onOperatorError) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(onOperatorError, "onOperatorError");
        Hooks.log.debug("Hooking onOperatorError: {}", key);
        synchronized (Hooks.log) {
            Hooks.onOperatorErrorHooks.put(key, onOperatorError);
            Hooks.onOperatorErrorHook = createOrUpdateOpErrorHook(Hooks.onOperatorErrorHooks.values());
        }
    }
    
    public static void resetOnOperatorError(final String key) {
        Objects.requireNonNull(key, "key");
        Hooks.log.debug("Reset onOperatorError: {}", key);
        synchronized (Hooks.log) {
            Hooks.onOperatorErrorHooks.remove(key);
            Hooks.onOperatorErrorHook = createOrUpdateOpErrorHook(Hooks.onOperatorErrorHooks.values());
        }
    }
    
    public static void resetOnOperatorError() {
        Hooks.log.debug("Reset to factory defaults : onOperatorError");
        synchronized (Hooks.log) {
            Hooks.onOperatorErrorHooks.clear();
            Hooks.onOperatorErrorHook = null;
        }
    }
    
    public static void resetOnErrorDropped() {
        Hooks.log.debug("Reset to factory defaults : onErrorDropped");
        synchronized (Hooks.log) {
            Hooks.onErrorDroppedHook = null;
        }
    }
    
    public static void resetOnNextDropped() {
        Hooks.log.debug("Reset to factory defaults : onNextDropped");
        synchronized (Hooks.log) {
            Hooks.onNextDroppedHook = null;
        }
    }
    
    public static void resetOnNextError() {
        Hooks.log.debug("Reset to factory defaults : onNextError");
        synchronized (Hooks.log) {
            Hooks.onNextErrorHook = null;
        }
    }
    
    public static void enableContextLossTracking() {
        Hooks.DETECT_CONTEXT_LOSS = true;
    }
    
    public static void disableContextLossTracking() {
        Hooks.DETECT_CONTEXT_LOSS = false;
    }
    
    public static void enableAutomaticContextPropagation() {
        if (ContextPropagationSupport.isContextPropagationOnClasspath) {
            Schedulers.onScheduleHook("CONTEXT_IN_THREAD_LOCALS", ContextPropagation.scopePassingOnScheduleHook());
            ContextPropagation.configureContextSnapshotFactory(ContextPropagationSupport.propagateContextToThreadLocals = true);
        }
    }
    
    public static void disableAutomaticContextPropagation() {
        if (ContextPropagationSupport.isContextPropagationOnClasspath) {
            removeQueueWrapper("CONTEXT_IN_THREAD_LOCALS");
            Schedulers.resetOnScheduleHook("CONTEXT_IN_THREAD_LOCALS");
            ContextPropagationSupport.propagateContextToThreadLocals = false;
        }
    }
    
    @Nullable
    static Function<Publisher, Publisher> createOrUpdateOpHook(final Collection<Function<? super Publisher<Object>, ? extends Publisher<Object>>> hooks) {
        Function<Publisher, Publisher> composite = null;
        for (final Function<? super Publisher, ? extends Publisher> op : hooks) {
            final Function<? super Publisher<Object>, ? extends Publisher<Object>> function = op;
            if (composite != null) {
                composite = (Function<Publisher, Publisher>)composite.andThen(op);
            }
            else {
                composite = (Function<Publisher, Publisher>)op;
            }
        }
        return composite;
    }
    
    @Nullable
    static BiFunction<? super Throwable, Object, ? extends Throwable> createOrUpdateOpErrorHook(final Collection<BiFunction<? super Throwable, Object, ? extends Throwable>> hooks) {
        BiFunction<? super Throwable, Object, ? extends Throwable> composite = null;
        for (final BiFunction<? super Throwable, Object, ? extends Throwable> function : hooks) {
            if (composite != null) {
                final BiFunction<? super Throwable, Object, ? extends Throwable> ff = composite;
                composite = ((e, data) -> function.apply(ff.apply(e, data), data));
            }
            else {
                composite = function;
            }
        }
        return composite;
    }
    
    static final Map<String, Function<? super Publisher<Object>, ? extends Publisher<Object>>> getOnEachOperatorHooks() {
        return Collections.unmodifiableMap((Map<? extends String, ? extends Function<? super Publisher<Object>, ? extends Publisher<Object>>>)Hooks.onEachOperatorHooks);
    }
    
    static final Map<String, Function<? super Publisher<Object>, ? extends Publisher<Object>>> getOnLastOperatorHooks() {
        return Collections.unmodifiableMap((Map<? extends String, ? extends Function<? super Publisher<Object>, ? extends Publisher<Object>>>)Hooks.onLastOperatorHooks);
    }
    
    static final Map<String, BiFunction<? super Throwable, Object, ? extends Throwable>> getOnOperatorErrorHooks() {
        return Collections.unmodifiableMap((Map<? extends String, ? extends BiFunction<? super Throwable, Object, ? extends Throwable>>)Hooks.onOperatorErrorHooks);
    }
    
    static boolean initStaticGlobalTrace() {
        return Boolean.parseBoolean(System.getProperty("ru.elementcraft.commons.__libraries__.reactor.trace.operatorStacktrace", "false"));
    }
    
    Hooks() {
    }
    
    @Nullable
    @Deprecated
    public static <T, P extends Publisher<T>> Publisher<T> addReturnInfo(@Nullable final P publisher, final String method) {
        if (publisher == null) {
            return null;
        }
        return addAssemblyInfo(publisher, new FluxOnAssembly.MethodReturnSnapshot(method));
    }
    
    @Nullable
    @Deprecated
    public static <T, P extends Publisher<T>> Publisher<T> addCallSiteInfo(@Nullable final P publisher, final String callSite) {
        if (publisher == null) {
            return null;
        }
        return addAssemblyInfo(publisher, new FluxOnAssembly.AssemblySnapshot(callSite));
    }
    
    static <T, P extends Publisher<T>> Publisher<T> addAssemblyInfo(final P publisher, final FluxOnAssembly.AssemblySnapshot stacktrace) {
        if (publisher instanceof Callable) {
            if (publisher instanceof Mono) {
                return (Publisher<T>)new MonoCallableOnAssembly((Mono<?>)publisher, stacktrace);
            }
            return (Publisher<T>)new FluxCallableOnAssembly((Flux<?>)publisher, stacktrace);
        }
        else {
            if (publisher instanceof Mono) {
                return (Publisher<T>)new MonoOnAssembly((Mono<?>)publisher, stacktrace);
            }
            if (publisher instanceof ParallelFlux) {
                return new ParallelFluxOnAssembly<T>((ParallelFlux<T>)publisher, stacktrace);
            }
            if (publisher instanceof ConnectableFlux) {
                return (Publisher<T>)new ConnectableFluxOnAssembly((ConnectableFlux<Object>)publisher, stacktrace);
            }
            return (Publisher<T>)new FluxOnAssembly((Flux<?>)publisher, stacktrace);
        }
    }
    
    public static void addQueueWrapper(final String key, final Function<Queue<?>, Queue<?>> decorator) {
        synchronized (Hooks.QUEUE_WRAPPERS) {
            Hooks.QUEUE_WRAPPERS.put(key, decorator);
            Function<Queue<?>, Queue<?>> newHook = null;
            for (final Function<Queue<?>, Queue<?>> function : Hooks.QUEUE_WRAPPERS.values()) {
                if (newHook == null) {
                    newHook = function;
                }
                else {
                    newHook = newHook.andThen((Function<? super Queue<?>, ? extends Queue<?>>)function);
                }
            }
            Hooks.QUEUE_WRAPPER = newHook;
        }
    }
    
    public static void removeQueueWrapper(final String key) {
        synchronized (Hooks.QUEUE_WRAPPERS) {
            Hooks.QUEUE_WRAPPERS.remove(key);
            if (Hooks.QUEUE_WRAPPERS.isEmpty()) {
                Hooks.QUEUE_WRAPPER = Function.identity();
            }
            else {
                Function<Queue<?>, Queue<?>> newHook = null;
                for (final Function<Queue<?>, Queue<?>> function : Hooks.QUEUE_WRAPPERS.values()) {
                    if (newHook == null) {
                        newHook = function;
                    }
                    else {
                        newHook = newHook.andThen((Function<? super Queue<?>, ? extends Queue<?>>)function);
                    }
                }
                Hooks.QUEUE_WRAPPER = newHook;
            }
        }
    }
    
    public static void removeQueueWrappers() {
        synchronized (Hooks.QUEUE_WRAPPERS) {
            Hooks.QUEUE_WRAPPERS.clear();
            Hooks.QUEUE_WRAPPER = Function.identity();
        }
    }
    
    public static <T> Queue<T> wrapQueue(final Queue<T> queue) {
        return (Queue)Hooks.QUEUE_WRAPPER.apply(queue);
    }
    
    static {
        QUEUE_WRAPPERS = new LinkedHashMap<String, Function<Queue<?>, Queue<?>>>(1);
        Hooks.QUEUE_WRAPPER = Function.identity();
        log = Loggers.getLogger(Hooks.class);
        Hooks.GLOBAL_TRACE = initStaticGlobalTrace();
        Hooks.DETECT_CONTEXT_LOSS = false;
        onEachOperatorHooks = new LinkedHashMap<String, Function<? super Publisher<Object>, ? extends Publisher<Object>>>(1);
        onLastOperatorHooks = new LinkedHashMap<String, Function<? super Publisher<Object>, ? extends Publisher<Object>>>(1);
        onOperatorErrorHooks = new LinkedHashMap<String, BiFunction<? super Throwable, Object, ? extends Throwable>>(1);
    }
}
