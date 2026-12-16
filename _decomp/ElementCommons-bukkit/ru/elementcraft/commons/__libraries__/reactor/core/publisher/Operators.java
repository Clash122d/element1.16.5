// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.util.Loggers;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.RejectedExecutionException;
import ru.elementcraft.commons.__libraries__.reactor.core.CorePublisher;
import java.util.Spliterator;
import java.util.Iterator;
import java.util.Collection;
import java.util.stream.Stream;
import java.util.Queue;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.function.Consumer;
import java.util.function.Predicate;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.util.Logger;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

public abstract class Operators
{
    static final Fuseable.ConditionalSubscriber<?> EMPTY_SUBSCRIBER;
    static final Logger log;
    
    public static long addCap(final long a, final long b) {
        final long res = a + b;
        if (res < 0L) {
            return Long.MAX_VALUE;
        }
        return res;
    }
    
    public static <T> long addCap(final AtomicLongFieldUpdater<T> updater, final T instance, final long toAdd) {
        long r;
        long u;
        do {
            r = updater.get(instance);
            if (r == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
            u = addCap(r, toAdd);
        } while (!updater.compareAndSet(instance, r, u));
        return r;
    }
    
    @Nullable
    public static <T> Fuseable.QueueSubscription<T> as(final Subscription s) {
        if (s instanceof Fuseable.QueueSubscription) {
            return (Fuseable.QueueSubscription)s;
        }
        return null;
    }
    
    public static Subscription cancelledSubscription() {
        return CancelledSubscription.INSTANCE;
    }
    
    public static void complete(final Subscriber<?> s) {
        s.onSubscribe(EmptySubscription.INSTANCE);
        s.onComplete();
    }
    
    public static <T> CoreSubscriber<T> drainSubscriber() {
        return DrainSubscriber.INSTANCE;
    }
    
    public static <T> CoreSubscriber<T> emptySubscriber() {
        return (CoreSubscriber<T>)Operators.EMPTY_SUBSCRIBER;
    }
    
    public static Subscription emptySubscription() {
        return EmptySubscription.INSTANCE;
    }
    
    public static boolean canAppearAfterOnSubscribe(final Subscription subscription) {
        return subscription == EmptySubscription.FROM_SUBSCRIBE_INSTANCE;
    }
    
    public static void error(final Subscriber<?> s, final Throwable e) {
        s.onSubscribe(EmptySubscription.INSTANCE);
        s.onError(e);
    }
    
    public static void reportThrowInSubscribe(final CoreSubscriber<?> subscriber, final Throwable e) {
        try {
            subscriber.onSubscribe(EmptySubscription.FROM_SUBSCRIBE_INSTANCE);
        }
        catch (final Throwable onSubscribeError) {
            Exceptions.throwIfFatal(onSubscribeError);
            e.addSuppressed(onSubscribeError);
        }
        subscriber.onError(onOperatorError(e, subscriber.currentContext()));
    }
    
    public static <I, O> Function<? super Publisher<I>, ? extends Publisher<O>> lift(final BiFunction<Scannable, ? super CoreSubscriber<? super O>, ? extends CoreSubscriber<? super I>> lifter) {
        return (Function<? super Publisher<I>, ? extends Publisher<O>>)LiftFunction.liftScannable((Predicate<Scannable>)null, (BiFunction<Scannable, ? super CoreSubscriber<? super Object>, ? extends CoreSubscriber<? super Object>>)lifter);
    }
    
    public static <O> Function<? super Publisher<O>, ? extends Publisher<O>> lift(final Predicate<Scannable> filter, final BiFunction<Scannable, ? super CoreSubscriber<? super O>, ? extends CoreSubscriber<? super O>> lifter) {
        return (Function<? super Publisher<O>, ? extends Publisher<O>>)LiftFunction.liftScannable(filter, (BiFunction<Scannable, ? super CoreSubscriber<? super Object>, ? extends CoreSubscriber<? super Object>>)lifter);
    }
    
    public static <I, O> Function<? super Publisher<I>, ? extends Publisher<O>> liftPublisher(final BiFunction<Publisher, ? super CoreSubscriber<? super O>, ? extends CoreSubscriber<? super I>> lifter) {
        return (Function<? super Publisher<I>, ? extends Publisher<O>>)LiftFunction.liftPublisher((Predicate<Publisher>)null, (BiFunction<Publisher, ? super CoreSubscriber<? super Object>, ? extends CoreSubscriber<? super Object>>)lifter);
    }
    
    public static <O> Function<? super Publisher<O>, ? extends Publisher<O>> liftPublisher(final Predicate<Publisher> filter, final BiFunction<Publisher, ? super CoreSubscriber<? super O>, ? extends CoreSubscriber<? super O>> lifter) {
        return (Function<? super Publisher<O>, ? extends Publisher<O>>)LiftFunction.liftPublisher(filter, (BiFunction<Publisher, ? super CoreSubscriber<? super Object>, ? extends CoreSubscriber<? super Object>>)lifter);
    }
    
    public static long multiplyCap(final long a, final long b) {
        final long u = a * b;
        if ((a | b) >>> 31 != 0L && u / a != b) {
            return Long.MAX_VALUE;
        }
        return u;
    }
    
    static final <R> Function<Context, Context> discardLocalAdapter(final Class<R> type, final Consumer<? super R> discardHook) {
        Objects.requireNonNull(type, "onDiscard must be based on a type");
        Objects.requireNonNull(discardHook, "onDiscard must be provided a discardHook Consumer");
        final Consumer<Object> safeConsumer = obj -> {
            if (type.isInstance(obj)) {
                discardHook.accept(type.cast(obj));
            }
            return;
        };
        return (Function<Context, Context>)(ctx -> {
            final Consumer<Object> consumer = ctx.getOrDefault("ru.elementcraft.commons.__libraries__.reactor.onDiscard.local", (Consumer<Object>)null);
            if (consumer == null) {
                return ctx.put("ru.elementcraft.commons.__libraries__.reactor.onDiscard.local", safeConsumer);
            }
            else {
                return ctx.put("ru.elementcraft.commons.__libraries__.reactor.onDiscard.local", safeConsumer.andThen(consumer));
            }
        });
    }
    
    public static final Context enableOnDiscard(@Nullable final Context target, final Consumer<?> discardConsumer) {
        Objects.requireNonNull(discardConsumer, "discardConsumer must be provided");
        if (target == null) {
            return Context.of("ru.elementcraft.commons.__libraries__.reactor.onDiscard.local", discardConsumer);
        }
        return target.put("ru.elementcraft.commons.__libraries__.reactor.onDiscard.local", discardConsumer);
    }
    
    public static <T> void onDiscard(@Nullable final T element, final Context context) {
        final Consumer<Object> hook = context.getOrDefault("ru.elementcraft.commons.__libraries__.reactor.onDiscard.local", (Consumer<Object>)null);
        if (element != null && hook != null) {
            try {
                hook.accept(element);
            }
            catch (final Throwable t) {
                Operators.log.warn("Error in discard hook", t);
            }
        }
    }
    
    public static <T> void onDiscardQueueWithClear(@Nullable final Queue<T> queue, final Context context, @Nullable final Function<T, Stream<?>> extract) {
        if (queue == null) {
            return;
        }
        final Consumer<Object> hook = context.getOrDefault("ru.elementcraft.commons.__libraries__.reactor.onDiscard.local", (Consumer<Object>)null);
        if (hook == null) {
            queue.clear();
            return;
        }
        Label_0030: {
            break Label_0030;
            try {
                while (true) {
                    final T toDiscard = queue.poll();
                    if (toDiscard == null) {
                        break;
                    }
                    if (extract != null) {
                        try {
                            extract.apply(toDiscard).forEach(elementToDiscard -> {
                                try {
                                    hook.accept(elementToDiscard);
                                }
                                catch (final Throwable t3) {
                                    Operators.log.warn("Error while discarding item extracted from a queue element, continuing with next item", t3);
                                }
                            });
                        }
                        catch (final Throwable t) {
                            Operators.log.warn("Error while extracting items to discard from queue element, continuing with next queue element", t);
                        }
                    }
                    else {
                        try {
                            hook.accept(toDiscard);
                        }
                        catch (final Throwable t) {
                            Operators.log.warn("Error while discarding a queue element, continuing with next queue element", t);
                        }
                    }
                }
            }
            catch (final Throwable t2) {
                Operators.log.warn("Cannot further apply discard hook while discarding and clearing a queue", t2);
            }
        }
    }
    
    public static void onDiscardMultiple(final Stream<?> multiple, final Context context) {
        final Consumer<Object> hook = context.getOrDefault("ru.elementcraft.commons.__libraries__.reactor.onDiscard.local", (Consumer<Object>)null);
        if (hook != null) {
            try {
                multiple.filter(Objects::nonNull).forEach(v -> {
                    try {
                        hook.accept(v);
                    }
                    catch (final Throwable t2) {
                        Operators.log.warn("Error while discarding a stream element, continuing with next element", t2);
                    }
                });
            }
            catch (final Throwable t) {
                Operators.log.warn("Error while discarding stream, stopping", t);
            }
        }
    }
    
    public static void onDiscardMultiple(@Nullable final Collection<?> multiple, final Context context) {
        if (multiple == null) {
            return;
        }
        final Consumer<Object> hook = context.getOrDefault("ru.elementcraft.commons.__libraries__.reactor.onDiscard.local", (Consumer<Object>)null);
        if (hook != null) {
            try {
                if (multiple.isEmpty()) {
                    return;
                }
                for (final Object o : multiple) {
                    if (o != null) {
                        try {
                            hook.accept(o);
                        }
                        catch (final Throwable t) {
                            Operators.log.warn("Error while discarding element from a Collection, continuing with next element", t);
                        }
                    }
                }
            }
            catch (final Throwable t2) {
                Operators.log.warn("Error while discarding collection, stopping", t2);
            }
        }
    }
    
    public static void onDiscardMultiple(@Nullable final Iterator<?> multiple, final boolean knownToBeFinite, final Context context) {
        if (multiple == null) {
            return;
        }
        if (!knownToBeFinite) {
            return;
        }
        final Consumer<Object> hook = context.getOrDefault("ru.elementcraft.commons.__libraries__.reactor.onDiscard.local", (Consumer<Object>)null);
        if (hook != null) {
            try {
                multiple.forEachRemaining(o -> {
                    if (o != null) {
                        try {
                            hook.accept(o);
                        }
                        catch (final Throwable t2) {
                            Operators.log.warn("Error while discarding element from an Iterator, continuing with next element", t2);
                        }
                    }
                });
            }
            catch (final Throwable t) {
                Operators.log.warn("Error while discarding Iterator, stopping", t);
            }
        }
    }
    
    public static void onDiscardMultiple(@Nullable final Spliterator<?> multiple, final boolean knownToBeFinite, final Context context) {
        if (multiple == null) {
            return;
        }
        if (!knownToBeFinite) {
            return;
        }
        final Consumer<Object> hook = context.getOrDefault("ru.elementcraft.commons.__libraries__.reactor.onDiscard.local", (Consumer<Object>)null);
        if (hook != null) {
            try {
                multiple.forEachRemaining(o -> {
                    if (o != null) {
                        try {
                            hook.accept(o);
                        }
                        catch (final Throwable t2) {
                            Operators.log.warn("Error while discarding element from an Spliterator, continuing with next element", t2);
                        }
                    }
                });
            }
            catch (final Throwable t) {
                Operators.log.warn("Error while discarding Spliterator, stopping", t);
            }
        }
    }
    
    public static void onErrorDropped(final Throwable e, final Context context) {
        Consumer<? super Throwable> hook = context.getOrDefault("ru.elementcraft.commons.__libraries__.reactor.onErrorDropped.local", (Consumer<? super Throwable>)null);
        if (hook == null) {
            hook = Hooks.onErrorDroppedHook;
        }
        if (hook == null) {
            Operators.log.error("Operator called default onErrorDropped", e);
            return;
        }
        hook.accept(e);
    }
    
    public static <T> void onNextDropped(final T t, final Context context) {
        Objects.requireNonNull(t, "onNext");
        Objects.requireNonNull(context, "context");
        Consumer<Object> hook = context.getOrDefault("ru.elementcraft.commons.__libraries__.reactor.onNextDropped.local", (Consumer<Object>)null);
        if (hook == null) {
            hook = Hooks.onNextDroppedHook;
        }
        if (hook != null) {
            hook.accept(t);
        }
        else if (Operators.log.isDebugEnabled()) {
            Operators.log.debug("onNextDropped: " + t);
        }
    }
    
    public static Throwable onOperatorError(final Throwable error, final Context context) {
        return onOperatorError(null, error, context);
    }
    
    public static Throwable onOperatorError(@Nullable final Subscription subscription, final Throwable error, final Context context) {
        return onOperatorError(subscription, error, null, context);
    }
    
    public static Throwable onOperatorError(@Nullable final Subscription subscription, final Throwable error, @Nullable final Object dataSignal, final Context context) {
        Exceptions.throwIfFatal(error);
        if (subscription != null) {
            subscription.cancel();
        }
        Throwable t = Exceptions.unwrap(error);
        BiFunction<? super Throwable, Object, ? extends Throwable> hook = context.getOrDefault("ru.elementcraft.commons.__libraries__.reactor.onOperatorError.local", (BiFunction<? super Throwable, Object, ? extends Throwable>)null);
        if (hook == null) {
            hook = Hooks.onOperatorErrorHook;
        }
        if (hook == null) {
            if (dataSignal != null && dataSignal != t && dataSignal instanceof Throwable) {
                t = Exceptions.addSuppressed(t, (Throwable)dataSignal);
            }
            return t;
        }
        return (Throwable)hook.apply(error, dataSignal);
    }
    
    public static RuntimeException onRejectedExecution(final Throwable original, final Context context) {
        return onRejectedExecution(original, null, null, null, context);
    }
    
    static final OnNextFailureStrategy onNextErrorStrategy(final Context context) {
        OnNextFailureStrategy strategy = null;
        final BiFunction<? super Throwable, Object, ? extends Throwable> fn = context.getOrDefault("ru.elementcraft.commons.__libraries__.reactor.onNextError.localStrategy", (BiFunction<? super Throwable, Object, ? extends Throwable>)null);
        if (fn instanceof OnNextFailureStrategy) {
            strategy = (OnNextFailureStrategy)fn;
        }
        else if (fn != null) {
            strategy = new OnNextFailureStrategy.LambdaOnNextErrorStrategy(fn);
        }
        if (strategy == null) {
            strategy = Hooks.onNextErrorHook;
        }
        if (strategy == null) {
            strategy = OnNextFailureStrategy.STOP;
        }
        return strategy;
    }
    
    public static final BiFunction<? super Throwable, Object, ? extends Throwable> onNextErrorFunction(final Context context) {
        return onNextErrorStrategy(context);
    }
    
    @Nullable
    public static <T> Throwable onNextError(@Nullable final T value, Throwable error, final Context context, final Subscription subscriptionForCancel) {
        error = unwrapOnNextError(error);
        final OnNextFailureStrategy strategy = onNextErrorStrategy(context);
        if (strategy.test(error, (Object)value)) {
            final Throwable t = strategy.process(error, value, context);
            if (t != null) {
                subscriptionForCancel.cancel();
            }
            return t;
        }
        return onOperatorError(subscriptionForCancel, error, value, context);
    }
    
    @Nullable
    public static <T> Throwable onNextError(@Nullable final T value, Throwable error, final Context context) {
        error = unwrapOnNextError(error);
        final OnNextFailureStrategy strategy = onNextErrorStrategy(context);
        if (strategy.test(error, (Object)value)) {
            return strategy.process(error, value, context);
        }
        return onOperatorError(null, error, value, context);
    }
    
    public static <T> Throwable onNextInnerError(Throwable error, final Context context, @Nullable final Subscription subscriptionForCancel) {
        error = unwrapOnNextError(error);
        final OnNextFailureStrategy strategy = onNextErrorStrategy(context);
        if (strategy.test(error, (Object)null)) {
            final Throwable t = strategy.process(error, null, context);
            if (t != null && subscriptionForCancel != null) {
                subscriptionForCancel.cancel();
            }
            return t;
        }
        return error;
    }
    
    @Nullable
    public static <T> RuntimeException onNextPollError(@Nullable final T value, Throwable error, final Context context) {
        error = unwrapOnNextError(error);
        final OnNextFailureStrategy strategy = onNextErrorStrategy(context);
        if (!strategy.test(error, (Object)value)) {
            final Throwable t = onOperatorError(null, error, value, context);
            return Exceptions.propagate(t);
        }
        final Throwable t = strategy.process(error, value, context);
        if (t != null) {
            return Exceptions.propagate(t);
        }
        return null;
    }
    
    public static <T> CorePublisher<T> onLastAssembly(final CorePublisher<T> source) {
        final Function<Publisher, Publisher> hook = Hooks.onLastOperatorHook;
        if (hook == null) {
            return source;
        }
        final Publisher<T> publisher = Objects.requireNonNull(hook.apply(source), "LastOperator hook returned null");
        if (publisher instanceof CorePublisher) {
            return (CorePublisher)publisher;
        }
        return new CorePublisherAdapter<T>(publisher);
    }
    
    public static <T> CorePublisher<T> toFluxOrMono(final Publisher<T> publisher) {
        if (publisher instanceof Mono) {
            return (CorePublisher<T>)Mono.fromDirect((Publisher<?>)publisher);
        }
        return (CorePublisher<T>)Flux.from((Publisher<?>)publisher);
    }
    
    public static <T> void toFluxOrMono(final Publisher<? extends T>[] sources) {
        for (int i = 0; i < sources.length; ++i) {
            if (sources[i] != null) {
                sources[i] = toFluxOrMono(sources[i]);
            }
        }
    }
    
    static <T> CoreSubscriber<T> restoreContextOnSubscriberIfPublisherNonInternal(final Publisher<?> publisher, final CoreSubscriber<T> subscriber) {
        if (ContextPropagationSupport.shouldWrapPublisher(publisher)) {
            return (CoreSubscriber<T>)restoreContextOnSubscriber(publisher, (CoreSubscriber<Object>)subscriber);
        }
        return subscriber;
    }
    
    static <T> CoreSubscriber<? super T> restoreContextOnSubscriberIfAutoCPEnabled(final Publisher<?> publisher, final CoreSubscriber<? super T> subscriber) {
        if (ContextPropagationSupport.shouldPropagateContextToThreadLocals()) {
            return restoreContextOnSubscriber(publisher, subscriber);
        }
        return subscriber;
    }
    
    static <T> CoreSubscriber<T> restoreContextOnSubscriber(final Publisher<?> publisher, final CoreSubscriber<T> subscriber) {
        if (publisher instanceof Fuseable) {
            return new FluxContextWriteRestoringThreadLocals.FuseableContextWriteRestoringThreadLocalsSubscriber<T>(subscriber, subscriber.currentContext());
        }
        return new FluxContextWriteRestoringThreadLocals.ContextWriteRestoringThreadLocalsSubscriber<T>(subscriber, subscriber.currentContext());
    }
    
    static <T> CoreSubscriber<? super T>[] restoreContextOnSubscribers(final Publisher<?> publisher, final CoreSubscriber<? super T>[] subscribers) {
        final CoreSubscriber<? super T>[] actualSubscribers = new CoreSubscriber[subscribers.length];
        for (int i = 0; i < subscribers.length; ++i) {
            actualSubscribers[i] = restoreContextOnSubscriber(publisher, subscribers[i]);
        }
        return actualSubscribers;
    }
    
    private static Throwable unwrapOnNextError(final Throwable error) {
        return Exceptions.isBubbling(error) ? error : Exceptions.unwrap(error);
    }
    
    public static RuntimeException onRejectedExecution(final Throwable original, @Nullable final Subscription subscription, @Nullable final Throwable suppressed, @Nullable final Object dataSignal, Context context) {
        if (context.hasKey("ru.elementcraft.commons.__libraries__.reactor.onRejectedExecution.local")) {
            context = context.put("ru.elementcraft.commons.__libraries__.reactor.onOperatorError.local", context.get("ru.elementcraft.commons.__libraries__.reactor.onRejectedExecution.local"));
        }
        final RejectedExecutionException ree = Exceptions.failWithRejected(original);
        if (suppressed != null) {
            ree.addSuppressed(suppressed);
        }
        if (dataSignal != null) {
            return Exceptions.propagate(onOperatorError(subscription, ree, dataSignal, context));
        }
        return Exceptions.propagate(onOperatorError(subscription, ree, context));
    }
    
    public static <T> long produced(final AtomicLongFieldUpdater<T> updater, final T instance, final long toSub) {
        long r;
        long u;
        do {
            r = updater.get(instance);
            if (r == 0L || r == Long.MAX_VALUE) {
                return r;
            }
            u = subOrZero(r, toSub);
        } while (!updater.compareAndSet(instance, r, u));
        return u;
    }
    
    public static <F> boolean replace(final AtomicReferenceFieldUpdater<F, Subscription> field, final F instance, final Subscription s) {
        while (true) {
            final Subscription a = field.get(instance);
            if (a == CancelledSubscription.INSTANCE) {
                s.cancel();
                return false;
            }
            if (field.compareAndSet(instance, a, s)) {
                return true;
            }
        }
    }
    
    public static void reportBadRequest(final long n) {
        if (Operators.log.isDebugEnabled()) {
            Operators.log.debug("Negative request", Exceptions.nullOrNegativeRequestException(n));
        }
    }
    
    public static void reportMoreProduced() {
        if (Operators.log.isDebugEnabled()) {
            Operators.log.debug("More data produced than requested", Exceptions.failWithOverflow());
        }
    }
    
    public static void reportSubscriptionSet() {
        if (Operators.log.isDebugEnabled()) {
            Operators.log.debug("Duplicate Subscription has been detected", Exceptions.duplicateOnSubscribeException());
        }
    }
    
    public static <T> Subscription scalarSubscription(final CoreSubscriber<? super T> subscriber, final T value) {
        return new ScalarSubscription<Object>(subscriber, value);
    }
    
    public static <T> Subscription scalarSubscription(final CoreSubscriber<? super T> subscriber, final T value, final String stepName) {
        return new ScalarSubscription<Object>(subscriber, value, stepName);
    }
    
    public static <T> CoreSubscriber<T> serialize(final CoreSubscriber<? super T> subscriber) {
        return new SerializedSubscriber<T>(subscriber);
    }
    
    public static <F> boolean set(final AtomicReferenceFieldUpdater<F, Subscription> field, final F instance, final Subscription s) {
        while (true) {
            final Subscription a = field.get(instance);
            if (a == CancelledSubscription.INSTANCE) {
                s.cancel();
                return false;
            }
            if (field.compareAndSet(instance, a, s)) {
                if (a != null) {
                    a.cancel();
                }
                return true;
            }
        }
    }
    
    public static <F> boolean setOnce(final AtomicReferenceFieldUpdater<F, Subscription> field, final F instance, final Subscription s) {
        Objects.requireNonNull(s, "subscription");
        Subscription a = field.get(instance);
        if (a == CancelledSubscription.INSTANCE) {
            s.cancel();
            return false;
        }
        if (a != null) {
            s.cancel();
            reportSubscriptionSet();
            return false;
        }
        if (field.compareAndSet(instance, null, s)) {
            return true;
        }
        a = field.get(instance);
        if (a == CancelledSubscription.INSTANCE) {
            s.cancel();
            return false;
        }
        s.cancel();
        reportSubscriptionSet();
        return false;
    }
    
    public static long subOrZero(final long a, final long b) {
        final long res = a - b;
        if (res < 0L) {
            return 0L;
        }
        return res;
    }
    
    public static <F> boolean terminate(final AtomicReferenceFieldUpdater<F, Subscription> field, final F instance) {
        Subscription a = field.get(instance);
        if (a != CancelledSubscription.INSTANCE) {
            a = field.getAndSet(instance, CancelledSubscription.INSTANCE);
            if (a != null && a != CancelledSubscription.INSTANCE) {
                a.cancel();
                return true;
            }
        }
        return false;
    }
    
    public static boolean validate(@Nullable final Subscription current, final Subscription next) {
        Objects.requireNonNull(next, "Subscription cannot be null");
        if (current != null) {
            next.cancel();
            return false;
        }
        return true;
    }
    
    public static boolean validate(final long n) {
        if (n <= 0L) {
            reportBadRequest(n);
            return false;
        }
        return true;
    }
    
    public static <T> CoreSubscriber<? super T> toCoreSubscriber(final Subscriber<? super T> actual) {
        Objects.requireNonNull(actual, "actual");
        CoreSubscriber<? super T> _actual;
        if (actual instanceof CoreSubscriber) {
            _actual = (CoreSubscriber)actual;
        }
        else {
            _actual = new StrictSubscriber<Object>(actual);
        }
        return _actual;
    }
    
    public static <T> Fuseable.ConditionalSubscriber<? super T> toConditionalSubscriber(final CoreSubscriber<? super T> actual) {
        Objects.requireNonNull(actual, "actual");
        Fuseable.ConditionalSubscriber<? super T> _actual;
        if (actual instanceof Fuseable.ConditionalSubscriber) {
            _actual = (Fuseable.ConditionalSubscriber)actual;
        }
        else {
            _actual = new ConditionalSubscriberAdapter<Object>(actual);
        }
        return _actual;
    }
    
    static Context multiSubscribersContext(final InnerProducer<?>[] multicastInners) {
        if (multicastInners.length > 0) {
            return multicastInners[0].actual().currentContext();
        }
        return Context.empty();
    }
    
    static <T> long addCapCancellable(final AtomicLongFieldUpdater<T> updater, final T instance, final long n) {
        while (true) {
            final long r = updater.get(instance);
            if (r == Long.MIN_VALUE || r == Long.MAX_VALUE) {
                return r;
            }
            final long u = addCap(r, n);
            if (updater.compareAndSet(instance, r, u)) {
                return r;
            }
        }
    }
    
    static void onErrorDroppedMulticast(final Throwable e, final InnerProducer<?>[] multicastInners) {
        onErrorDropped(e, multiSubscribersContext(multicastInners));
    }
    
    static <T> void onNextDroppedMulticast(final T t, final InnerProducer<?>[] multicastInners) {
        onNextDropped(t, multiSubscribersContext(multicastInners));
    }
    
    static <T> long producedCancellable(final AtomicLongFieldUpdater<T> updater, final T instance, final long n) {
        while (true) {
            final long current = updater.get(instance);
            if (current == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            if (current == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
            long update = current - n;
            if (update < 0L) {
                reportBadRequest(update);
                update = 0L;
            }
            if (updater.compareAndSet(instance, current, update)) {
                return update;
            }
        }
    }
    
    static long unboundedOrPrefetch(final int prefetch) {
        return (prefetch == Integer.MAX_VALUE) ? Long.MAX_VALUE : prefetch;
    }
    
    static int unboundedOrLimit(final int prefetch) {
        return (prefetch == Integer.MAX_VALUE) ? Integer.MAX_VALUE : (prefetch - (prefetch >> 2));
    }
    
    static int unboundedOrLimit(final int prefetch, final int lowTide) {
        if (lowTide <= 0) {
            return prefetch;
        }
        if (lowTide >= prefetch) {
            return unboundedOrLimit(prefetch);
        }
        return (prefetch == Integer.MAX_VALUE) ? Integer.MAX_VALUE : lowTide;
    }
    
    Operators() {
    }
    
    static {
        EMPTY_SUBSCRIBER = new Fuseable.ConditionalSubscriber<Object>() {
            @Override
            public void onSubscribe(final Subscription s) {
                final Throwable e = new IllegalStateException("onSubscribe should not be used");
                Operators.log.error("Unexpected call to Operators.emptySubscriber()", e);
            }
            
            @Override
            public void onNext(final Object o) {
                final Throwable e = new IllegalStateException("onNext should not be used, got " + o);
                Operators.log.error("Unexpected call to Operators.emptySubscriber()", e);
            }
            
            @Override
            public boolean tryOnNext(final Object o) {
                final Throwable e = new IllegalStateException("tryOnNext should not be used, got " + o);
                Operators.log.error("Unexpected call to Operators.emptySubscriber()", e);
                return false;
            }
            
            @Override
            public void onError(final Throwable t) {
                final Throwable e = new IllegalStateException("onError should not be used", t);
                Operators.log.error("Unexpected call to Operators.emptySubscriber()", e);
            }
            
            @Override
            public void onComplete() {
                final Throwable e = new IllegalStateException("onComplete should not be used");
                Operators.log.error("Unexpected call to Operators.emptySubscriber()", e);
            }
            
            @Override
            public Context currentContext() {
                return Context.empty();
            }
        };
        log = Loggers.getLogger(Operators.class);
    }
    
    static final class CorePublisherAdapter<T> implements CorePublisher<T>
    {
        final Publisher<T> publisher;
        
        CorePublisherAdapter(final Publisher<T> publisher) {
            this.publisher = publisher;
        }
        
        @Override
        public void subscribe(final CoreSubscriber<? super T> subscriber) {
            this.publisher.subscribe(subscriber);
        }
        
        @Override
        public void subscribe(final Subscriber<? super T> s) {
            this.publisher.subscribe(s);
        }
    }
    
    static final class CancelledSubscription implements Subscription, Scannable
    {
        static final CancelledSubscription INSTANCE;
        
        @Nullable
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.CANCELLED) {
                return true;
            }
            return null;
        }
        
        @Override
        public void cancel() {
        }
        
        @Override
        public void request(final long n) {
        }
        
        @Override
        public String stepName() {
            return "cancelledSubscription";
        }
        
        static {
            INSTANCE = new CancelledSubscription();
        }
    }
    
    static final class EmptySubscription implements Fuseable.QueueSubscription<Object>, Scannable
    {
        static final EmptySubscription INSTANCE;
        static final EmptySubscription FROM_SUBSCRIBE_INSTANCE;
        
        @Override
        public void cancel() {
        }
        
        @Override
        public void clear() {
        }
        
        @Override
        public boolean isEmpty() {
            return true;
        }
        
        @Nullable
        @Override
        public Object poll() {
            return null;
        }
        
        @Override
        public void request(final long n) {
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            return 0;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.TERMINATED) {
                return true;
            }
            return null;
        }
        
        @Override
        public int size() {
            return 0;
        }
        
        @Override
        public String stepName() {
            return "emptySubscription";
        }
        
        static {
            INSTANCE = new EmptySubscription();
            FROM_SUBSCRIBE_INSTANCE = new EmptySubscription();
        }
    }
    
    public static class DeferredSubscription implements Subscription, Scannable
    {
        static final int STATE_CANCELLED = -2;
        static final int STATE_SUBSCRIBED = -1;
        Subscription s;
        volatile long requested;
        static final AtomicLongFieldUpdater<DeferredSubscription> REQUESTED;
        
        protected boolean isCancelled() {
            return this.requested == -2L;
        }
        
        @Override
        public void cancel() {
            final long state = DeferredSubscription.REQUESTED.getAndSet(this, -2L);
            if (state == -2L) {
                return;
            }
            if (state == -1L) {
                this.s.cancel();
            }
        }
        
        protected void terminate() {
            DeferredSubscription.REQUESTED.getAndSet(this, -2L);
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Attr key) {
            final long requested = this.requested;
            if (key == Attr.PARENT) {
                return this.s;
            }
            if (key == Attr.REQUESTED_FROM_DOWNSTREAM) {
                return (requested < 0L) ? 0L : requested;
            }
            if (key == Attr.CANCELLED) {
                return this.isCancelled();
            }
            return null;
        }
        
        @Override
        public void request(final long n) {
            long r = this.requested;
            Label_0057: {
                if (r > -1L) {
                    while (r != Long.MAX_VALUE) {
                        final long u = Operators.addCap(r, n);
                        if (DeferredSubscription.REQUESTED.compareAndSet(this, r, u)) {
                            return;
                        }
                        r = this.requested;
                        if (r < 0L) {
                            break Label_0057;
                        }
                    }
                    return;
                }
            }
            if (r == -2L) {
                return;
            }
            this.s.request(n);
        }
        
        public final boolean set(final Subscription s) {
            Objects.requireNonNull(s, "s");
            final long state = this.requested;
            final Subscription a = this.s;
            if (state == -2L) {
                s.cancel();
                return false;
            }
            if (a != null) {
                s.cancel();
                Operators.reportSubscriptionSet();
                return false;
            }
            long accumulated = 0L;
            while (true) {
                final long r = this.requested;
                if (r == -2L || r == -1L) {
                    s.cancel();
                    return false;
                }
                this.s = s;
                final long toRequest = r - accumulated;
                if (toRequest > 0L) {
                    s.request(toRequest);
                }
                accumulated += toRequest;
                if (DeferredSubscription.REQUESTED.compareAndSet(this, r, -1L)) {
                    return true;
                }
            }
        }
        
        static {
            REQUESTED = AtomicLongFieldUpdater.newUpdater(DeferredSubscription.class, "requested");
        }
    }
    
    public static class MonoSubscriber<I, O> implements InnerOperator<I, O>, Fuseable, QueueSubscription<O>
    {
        protected final CoreSubscriber<? super O> actual;
        @Nullable
        protected O value;
        volatile int state;
        static final int NO_REQUEST_NO_VALUE = 0;
        static final int NO_REQUEST_HAS_VALUE = 1;
        static final int HAS_REQUEST_NO_VALUE = 2;
        static final int HAS_REQUEST_HAS_VALUE = 3;
        static final int CANCELLED = 4;
        static final AtomicIntegerFieldUpdater<MonoSubscriber> STATE;
        
        public MonoSubscriber(final CoreSubscriber<? super O> actual) {
            this.actual = actual;
        }
        
        @Override
        public void cancel() {
            final O v = this.value;
            this.value = null;
            MonoSubscriber.STATE.set(this, 4);
            this.discard(v);
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.CANCELLED) {
                return this.isCancelled();
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.state == 3 || this.state == 1;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public final void clear() {
            this.value = null;
        }
        
        public final void complete(@Nullable final O v) {
            while (true) {
                final int state = this.state;
                if ((state & 0xFFFFFFFD) != 0x0) {
                    this.value = null;
                    this.discard(v);
                    return;
                }
                if (state == 2 && MonoSubscriber.STATE.compareAndSet(this, 2, 3)) {
                    this.value = null;
                    final Subscriber<? super O> a = this.actual;
                    a.onNext(v);
                    a.onComplete();
                    return;
                }
                this.setValue(v);
                if (state == 0 && MonoSubscriber.STATE.compareAndSet(this, 0, 1)) {
                    return;
                }
            }
        }
        
        protected void discard(@Nullable final O v) {
            Operators.onDiscard(v, this.actual.currentContext());
        }
        
        @Override
        public final CoreSubscriber<? super O> actual() {
            return this.actual;
        }
        
        public final boolean isCancelled() {
            return this.state == 4;
        }
        
        @Override
        public final boolean isEmpty() {
            return true;
        }
        
        @Override
        public void onComplete() {
            this.actual.onComplete();
        }
        
        @Override
        public void onError(final Throwable t) {
            this.actual.onError(t);
        }
        
        @Override
        public void onNext(final I t) {
            this.setValue(t);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
        }
        
        @Nullable
        @Override
        public final O poll() {
            return null;
        }
        
        @Override
        public void request(final long n) {
            if (!Operators.validate(n)) {
                return;
            }
            while (true) {
                final int s = this.state;
                if (s == 4) {
                    return;
                }
                if ((s & 0xFFFFFFFE) != 0x0) {
                    return;
                }
                if (s == 1 && MonoSubscriber.STATE.compareAndSet(this, 1, 3)) {
                    final O v = this.value;
                    if (v != null) {
                        this.value = null;
                        final Subscriber<? super O> a = this.actual;
                        a.onNext(v);
                        a.onComplete();
                    }
                    return;
                }
                if (MonoSubscriber.STATE.compareAndSet(this, 0, 2)) {
                    return;
                }
            }
        }
        
        @Override
        public int requestFusion(final int mode) {
            return 0;
        }
        
        public void setValue(@Nullable final O value) {
            if (MonoSubscriber.STATE.get(this) == 4) {
                this.discard(value);
                return;
            }
            this.value = value;
        }
        
        @Override
        public int size() {
            return this.isEmpty() ? 0 : 1;
        }
        
        static {
            STATE = AtomicIntegerFieldUpdater.newUpdater(MonoSubscriber.class, "state");
        }
    }
    
    abstract static class BaseFluxToMonoOperator<I, O> implements InnerOperator<I, O>, Fuseable, QueueSubscription<I>
    {
        final CoreSubscriber<? super O> actual;
        Subscription s;
        boolean hasRequest;
        volatile int state;
        static final AtomicIntegerFieldUpdater<BaseFluxToMonoOperator> STATE;
        
        BaseFluxToMonoOperator(final CoreSubscriber<? super O> actual) {
            this.actual = actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PREFETCH) {
                return 0;
            }
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public final CoreSubscriber<? super O> actual() {
            return this.actual;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void request(final long n) {
            if (!this.hasRequest) {
                this.hasRequest = true;
                final int state = this.state;
                if ((state & 0x1) == 0x1) {
                    return;
                }
                if (BaseFluxToMonoOperator.STATE.compareAndSet(this, state, state | 0x1)) {
                    if (state == 0) {
                        this.s.request(Long.MAX_VALUE);
                    }
                    else {
                        final O value = this.accumulatedValue();
                        if (value == null) {
                            return;
                        }
                        this.actual.onNext(value);
                        this.actual.onComplete();
                    }
                }
            }
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
        }
        
        final void completePossiblyEmpty() {
            if (this.hasRequest) {
                final O value = this.accumulatedValue();
                if (value == null) {
                    return;
                }
                this.actual.onNext(value);
                this.actual.onComplete();
            }
            else {
                final int state = this.state;
                if (state == 0 && BaseFluxToMonoOperator.STATE.compareAndSet(this, 0, 2)) {
                    return;
                }
                final O value2 = this.accumulatedValue();
                if (value2 == null) {
                    return;
                }
                this.actual.onNext(value2);
                this.actual.onComplete();
            }
        }
        
        @Nullable
        abstract O accumulatedValue();
        
        @Override
        public final I poll() {
            return null;
        }
        
        @Override
        public final int requestFusion(final int requestedMode) {
            return 0;
        }
        
        @Override
        public final int size() {
            return 0;
        }
        
        @Override
        public final boolean isEmpty() {
            return true;
        }
        
        @Override
        public final void clear() {
        }
        
        static {
            STATE = AtomicIntegerFieldUpdater.newUpdater(BaseFluxToMonoOperator.class, "state");
        }
    }
    
    abstract static class MultiSubscriptionSubscriber<I, O> implements InnerOperator<I, O>
    {
        final CoreSubscriber<? super O> actual;
        protected boolean unbounded;
        Subscription subscription;
        long requested;
        volatile Subscription missedSubscription;
        volatile long missedRequested;
        volatile long missedProduced;
        volatile int wip;
        volatile boolean cancelled;
        static final AtomicReferenceFieldUpdater<MultiSubscriptionSubscriber, Subscription> MISSED_SUBSCRIPTION;
        static final AtomicLongFieldUpdater<MultiSubscriptionSubscriber> MISSED_REQUESTED;
        static final AtomicLongFieldUpdater<MultiSubscriptionSubscriber> MISSED_PRODUCED;
        static final AtomicIntegerFieldUpdater<MultiSubscriptionSubscriber> WIP;
        
        public MultiSubscriptionSubscriber(final CoreSubscriber<? super O> actual) {
            this.actual = actual;
        }
        
        @Override
        public CoreSubscriber<? super O> actual() {
            return this.actual;
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.drain();
            }
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return (this.missedSubscription != null) ? this.missedSubscription : this.subscription;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.isCancelled();
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Operators.addCap(this.requested, this.missedRequested);
            }
            return super.scanUnsafe(key);
        }
        
        public final boolean isUnbounded() {
            return this.unbounded;
        }
        
        final boolean isCancelled() {
            return this.cancelled;
        }
        
        @Override
        public void onComplete() {
            this.actual.onComplete();
        }
        
        @Override
        public void onError(final Throwable t) {
            this.actual.onError(t);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            this.set(s);
        }
        
        public final void produced(final long n) {
            if (this.unbounded) {
                return;
            }
            if (this.wip != 0 || !MultiSubscriptionSubscriber.WIP.compareAndSet(this, 0, 1)) {
                Operators.addCap(MultiSubscriptionSubscriber.MISSED_PRODUCED, this, n);
                this.drain();
                return;
            }
            final long r = this.requested;
            if (r != Long.MAX_VALUE) {
                long u = r - n;
                if (u < 0L) {
                    Operators.reportMoreProduced();
                    u = 0L;
                }
                this.requested = u;
            }
            else {
                this.unbounded = true;
            }
            if (MultiSubscriptionSubscriber.WIP.decrementAndGet(this) == 0) {
                return;
            }
            this.drainLoop();
        }
        
        final void producedOne() {
            if (this.unbounded) {
                return;
            }
            if (this.wip != 0 || !MultiSubscriptionSubscriber.WIP.compareAndSet(this, 0, 1)) {
                Operators.addCap(MultiSubscriptionSubscriber.MISSED_PRODUCED, this, 1L);
                this.drain();
                return;
            }
            long r = this.requested;
            if (r != Long.MAX_VALUE) {
                --r;
                if (r < 0L) {
                    Operators.reportMoreProduced();
                    r = 0L;
                }
                this.requested = r;
            }
            else {
                this.unbounded = true;
            }
            if (MultiSubscriptionSubscriber.WIP.decrementAndGet(this) == 0) {
                return;
            }
            this.drainLoop();
        }
        
        @Override
        public final void request(final long n) {
            if (Operators.validate(n)) {
                if (this.unbounded) {
                    return;
                }
                if (this.wip == 0 && MultiSubscriptionSubscriber.WIP.compareAndSet(this, 0, 1)) {
                    long r = this.requested;
                    if (r != Long.MAX_VALUE) {
                        r = Operators.addCap(r, n);
                        this.requested = r;
                        if (r == Long.MAX_VALUE) {
                            this.unbounded = true;
                        }
                    }
                    final Subscription a = this.subscription;
                    if (MultiSubscriptionSubscriber.WIP.decrementAndGet(this) != 0) {
                        this.drainLoop();
                    }
                    if (a != null) {
                        a.request(n);
                    }
                    return;
                }
                Operators.addCap(MultiSubscriptionSubscriber.MISSED_REQUESTED, this, n);
                this.drain();
            }
        }
        
        public final void set(final Subscription s) {
            if (this.cancelled) {
                s.cancel();
                return;
            }
            Objects.requireNonNull(s);
            if (this.wip == 0 && MultiSubscriptionSubscriber.WIP.compareAndSet(this, 0, 1)) {
                final Subscription a = this.subscription;
                if (a != null && this.shouldCancelCurrent()) {
                    a.cancel();
                }
                this.subscription = s;
                final long r = this.requested;
                if (MultiSubscriptionSubscriber.WIP.decrementAndGet(this) != 0) {
                    this.drainLoop();
                }
                if (r != 0L) {
                    s.request(r);
                }
                return;
            }
            final Subscription a = MultiSubscriptionSubscriber.MISSED_SUBSCRIPTION.getAndSet(this, s);
            if (a != null && this.shouldCancelCurrent()) {
                a.cancel();
            }
            this.drain();
        }
        
        protected boolean shouldCancelCurrent() {
            return false;
        }
        
        final void drain() {
            if (MultiSubscriptionSubscriber.WIP.getAndIncrement(this) != 0) {
                return;
            }
            this.drainLoop();
        }
        
        final void drainLoop() {
            int missed = 1;
            long requestAmount = 0L;
            long alreadyInRequestAmount = 0L;
            Subscription requestTarget = null;
            do {
                Subscription ms = this.missedSubscription;
                if (ms != null) {
                    ms = MultiSubscriptionSubscriber.MISSED_SUBSCRIPTION.getAndSet(this, null);
                }
                long mr = this.missedRequested;
                if (mr != 0L) {
                    mr = MultiSubscriptionSubscriber.MISSED_REQUESTED.getAndSet(this, 0L);
                }
                long mp = this.missedProduced;
                if (mp != 0L) {
                    mp = MultiSubscriptionSubscriber.MISSED_PRODUCED.getAndSet(this, 0L);
                }
                final Subscription a = this.subscription;
                if (this.cancelled) {
                    if (a != null) {
                        a.cancel();
                        this.subscription = null;
                    }
                    if (ms != null) {
                        ms.cancel();
                    }
                }
                else {
                    long r = this.requested;
                    if (r != Long.MAX_VALUE) {
                        final long u = Operators.addCap(r, mr);
                        if (u != Long.MAX_VALUE) {
                            long v = u - mp;
                            if (v < 0L) {
                                Operators.reportMoreProduced();
                                v = 0L;
                            }
                            r = v;
                        }
                        else {
                            r = u;
                        }
                        this.requested = r;
                    }
                    if (ms != null) {
                        if (a != null && this.shouldCancelCurrent()) {
                            a.cancel();
                        }
                        this.subscription = ms;
                        if (r != 0L) {
                            requestAmount = Operators.addCap(requestAmount, r - alreadyInRequestAmount);
                            requestTarget = ms;
                        }
                    }
                    else if (mr != 0L && a != null) {
                        requestAmount = Operators.addCap(requestAmount, mr);
                        alreadyInRequestAmount += mr;
                        requestTarget = a;
                    }
                }
                missed = MultiSubscriptionSubscriber.WIP.addAndGet(this, -missed);
            } while (missed != 0);
            if (requestAmount != 0L) {
                requestTarget.request(requestAmount);
            }
        }
        
        static {
            MISSED_SUBSCRIPTION = AtomicReferenceFieldUpdater.newUpdater(MultiSubscriptionSubscriber.class, Subscription.class, "missedSubscription");
            MISSED_REQUESTED = AtomicLongFieldUpdater.newUpdater(MultiSubscriptionSubscriber.class, "missedRequested");
            MISSED_PRODUCED = AtomicLongFieldUpdater.newUpdater(MultiSubscriptionSubscriber.class, "missedProduced");
            WIP = AtomicIntegerFieldUpdater.newUpdater(MultiSubscriptionSubscriber.class, "wip");
        }
    }
    
    static final class ScalarSubscription<T> implements Fuseable.SynchronousSubscription<T>, InnerProducer<T>
    {
        final CoreSubscriber<? super T> actual;
        final T value;
        @Nullable
        final String stepName;
        volatile int once;
        static final AtomicIntegerFieldUpdater<ScalarSubscription> ONCE;
        
        ScalarSubscription(final CoreSubscriber<? super T> actual, final T value) {
            this((CoreSubscriber<? super Object>)actual, value, null);
        }
        
        ScalarSubscription(final CoreSubscriber<? super T> actual, final T value, final String stepName) {
            this.value = Objects.requireNonNull(value, "value");
            this.actual = Objects.requireNonNull(actual, "actual");
            this.stepName = stepName;
        }
        
        @Override
        public void cancel() {
            if (this.once == 0) {
                Operators.onDiscard(this.value, this.actual.currentContext());
            }
            ScalarSubscription.ONCE.lazySet(this, 2);
        }
        
        @Override
        public void clear() {
            if (this.once == 0) {
                Operators.onDiscard(this.value, this.actual.currentContext());
            }
            ScalarSubscription.ONCE.lazySet(this, 1);
        }
        
        @Override
        public boolean isEmpty() {
            return this.once != 0;
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public T poll() {
            if (this.once == 0) {
                ScalarSubscription.ONCE.lazySet(this, 1);
                return this.value;
            }
            return null;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.TERMINATED) {
                return this.once == 1;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.once == 2;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n) && ScalarSubscription.ONCE.compareAndSet(this, 0, 1)) {
                final Subscriber<? super T> a = this.actual;
                a.onNext(this.value);
                if (this.once != 2) {
                    a.onComplete();
                }
            }
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            if ((requestedMode & 0x1) != 0x0) {
                return 1;
            }
            return 0;
        }
        
        @Override
        public int size() {
            return this.isEmpty() ? 0 : 1;
        }
        
        @Override
        public String stepName() {
            return (this.stepName != null) ? this.stepName : ("scalarSubscription(" + this.value + ")");
        }
        
        static {
            ONCE = AtomicIntegerFieldUpdater.newUpdater(ScalarSubscription.class, "once");
        }
    }
    
    static final class DrainSubscriber<T> implements CoreSubscriber<T>
    {
        static final DrainSubscriber INSTANCE;
        
        @Override
        public void onSubscribe(final Subscription s) {
            s.request(Long.MAX_VALUE);
        }
        
        @Override
        public void onNext(final Object o) {
        }
        
        @Override
        public void onError(final Throwable t) {
            Operators.onErrorDropped(Exceptions.errorCallbackNotImplemented(t), Context.empty());
        }
        
        @Override
        public void onComplete() {
        }
        
        @Override
        public Context currentContext() {
            return Context.empty();
        }
        
        static {
            INSTANCE = new DrainSubscriber();
        }
    }
    
    static final class ConditionalSubscriberAdapter<T> implements Fuseable.ConditionalSubscriber<T>
    {
        final CoreSubscriber<T> delegate;
        
        ConditionalSubscriberAdapter(final CoreSubscriber<T> delegate) {
            this.delegate = delegate;
        }
        
        @Override
        public Context currentContext() {
            return this.delegate.currentContext();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            this.delegate.onSubscribe(s);
        }
        
        @Override
        public void onNext(final T t) {
            this.delegate.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.delegate.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.delegate.onComplete();
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            this.delegate.onNext(t);
            return true;
        }
    }
    
    static final class LiftFunction<I, O> implements Function<Publisher<I>, Publisher<O>>
    {
        final Predicate<Publisher> filter;
        final String name;
        final BiFunction<Publisher, ? super CoreSubscriber<? super O>, ? extends CoreSubscriber<? super I>> lifter;
        
        static final <I, O> LiftFunction<I, O> liftScannable(@Nullable final Predicate<Scannable> filter, final BiFunction<Scannable, ? super CoreSubscriber<? super O>, ? extends CoreSubscriber<? super I>> lifter) {
            Objects.requireNonNull(lifter, "lifter");
            Predicate<Publisher> effectiveFilter = null;
            if (filter != null) {
                effectiveFilter = (pub -> filter.test(Scannable.from(pub)));
            }
            final BiFunction<Publisher, ? super CoreSubscriber<? super O>, ? extends CoreSubscriber<? super I>> effectiveLifter = (BiFunction<Publisher, ? super CoreSubscriber<? super O>, ? extends CoreSubscriber<? super I>>)((pub, sub) -> lifter.apply(Scannable.from(pub), Operators.restoreContextOnSubscriberIfAutoCPEnabled(pub, sub)));
            return new LiftFunction<I, O>(effectiveFilter, effectiveLifter, lifter.toString());
        }
        
        static final <I, O> LiftFunction<I, O> liftPublisher(@Nullable final Predicate<Publisher> filter, final BiFunction<Publisher, ? super CoreSubscriber<? super O>, ? extends CoreSubscriber<? super I>> lifter) {
            Objects.requireNonNull(lifter, "lifter");
            return new LiftFunction<I, O>(filter, lifter, lifter.toString());
        }
        
        private LiftFunction(@Nullable final Predicate<Publisher> filter, final BiFunction<Publisher, ? super CoreSubscriber<? super O>, ? extends CoreSubscriber<? super I>> lifter, final String name) {
            this.filter = filter;
            this.lifter = Objects.requireNonNull(lifter, "lifter");
            this.name = Objects.requireNonNull(name, "name");
        }
        
        @Override
        public Publisher<O> apply(final Publisher<I> publisher) {
            if (this.filter != null && !this.filter.test(publisher)) {
                return (Publisher<O>)publisher;
            }
            if (publisher instanceof Fuseable) {
                if (publisher instanceof Mono) {
                    return (Publisher<O>)new MonoLiftFuseable((Publisher<Object>)publisher, (LiftFunction<Object, Object>)this);
                }
                if (publisher instanceof ParallelFlux) {
                    return (Publisher<O>)new ParallelLiftFuseable((ParallelFlux)publisher, (LiftFunction<Object, Object>)this);
                }
                if (publisher instanceof ConnectableFlux) {
                    return (Publisher<O>)new ConnectableLiftFuseable((ConnectableFlux)publisher, (LiftFunction<Object, Object>)this);
                }
                if (publisher instanceof GroupedFlux) {
                    return (Publisher<O>)new GroupedLiftFuseable((GroupedFlux)publisher, (LiftFunction<Object, Object>)this);
                }
                return (Publisher<O>)new FluxLiftFuseable((Publisher<Object>)publisher, (LiftFunction<Object, Object>)this);
            }
            else {
                if (publisher instanceof Mono) {
                    return (Publisher<O>)new MonoLift((Publisher<Object>)publisher, (LiftFunction<Object, Object>)this);
                }
                if (publisher instanceof ParallelFlux) {
                    return (Publisher<O>)new ParallelLift((ParallelFlux)publisher, (LiftFunction<Object, Object>)this);
                }
                if (publisher instanceof ConnectableFlux) {
                    return (Publisher<O>)new ConnectableLift((ConnectableFlux)publisher, (LiftFunction<Object, Object>)this);
                }
                if (publisher instanceof GroupedFlux) {
                    return (Publisher<O>)new GroupedLift((GroupedFlux)publisher, (LiftFunction<Object, Object>)this);
                }
                return (Publisher<O>)new FluxLift((Publisher<Object>)publisher, (LiftFunction<Object, Object>)this);
            }
        }
    }
    
    static class MonoInnerProducerBase<O> implements InnerProducer<O>
    {
        private final CoreSubscriber<? super O> actual;
        private O value;
        private volatile int state;
        private static final AtomicIntegerFieldUpdater<MonoInnerProducerBase> STATE;
        private static final int HAS_VALUE = 1;
        private static final int HAS_REQUEST = 2;
        private static final int HAS_COMPLETED = 4;
        private static final int CANCELLED = 128;
        
        public MonoInnerProducerBase(final CoreSubscriber<? super O> actual) {
            this.actual = actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.CANCELLED) {
                return this.isCancelled();
            }
            if (key == Scannable.Attr.TERMINATED) {
                return hasCompleted(this.state);
            }
            if (key == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            return super.scanUnsafe(key);
        }
        
        public final void complete(final O v) {
            while (true) {
                final int s = this.state;
                if (isCancelled(s)) {
                    this.discard(v);
                    return;
                }
                if (hasRequest(s) && MonoInnerProducerBase.STATE.compareAndSet(this, s, s | 0x5)) {
                    this.value = null;
                    this.doOnComplete(v);
                    this.actual.onNext(v);
                    this.actual.onComplete();
                    return;
                }
                this.value = v;
                if (MonoInnerProducerBase.STATE.compareAndSet(this, s, s | 0x5)) {
                    return;
                }
            }
        }
        
        public final void complete() {
            while (true) {
                final int s = this.state;
                if (isCancelled(s)) {
                    return;
                }
                if (!MonoInnerProducerBase.STATE.compareAndSet(this, s, s | 0x4)) {
                    continue;
                }
                if (hasValue(s) && hasRequest(s)) {
                    final O v = this.value;
                    this.value = null;
                    this.doOnComplete(v);
                    this.actual.onNext(v);
                    this.actual.onComplete();
                    return;
                }
                if (!hasValue(s)) {
                    this.actual.onComplete();
                    return;
                }
                if (!hasRequest(s)) {
                    return;
                }
            }
        }
        
        protected void doOnComplete(final O v) {
        }
        
        protected final void discard(@Nullable final O v) {
            Operators.onDiscard(v, this.actual.currentContext());
        }
        
        protected final void discardTheValue() {
            this.discard(this.value);
            this.value = null;
        }
        
        @Override
        public final CoreSubscriber<? super O> actual() {
            return this.actual;
        }
        
        public final boolean isCancelled() {
            return this.state == 128;
        }
        
        @Override
        public void request(final long n) {
            if (!Operators.validate(n)) {
                return;
            }
            while (true) {
                final int s = this.state;
                if (isCancelled(s)) {
                    return;
                }
                if (hasRequest(s)) {
                    return;
                }
                if (MonoInnerProducerBase.STATE.compareAndSet(this, s, s | 0x2)) {
                    this.doOnRequest(n);
                    if (hasValue(s) && hasCompleted(s)) {
                        final O v = this.value;
                        this.value = null;
                        this.doOnComplete(v);
                        this.actual.onNext(v);
                        this.actual.onComplete();
                    }
                }
            }
        }
        
        protected void doOnRequest(final long n) {
        }
        
        protected final void setValue(@Nullable final O value) {
            this.value = value;
            while (true) {
                final int s = this.state;
                if (isCancelled(s)) {
                    this.discardTheValue();
                    return;
                }
                if (MonoInnerProducerBase.STATE.compareAndSet(this, s, s | 0x1)) {
                    return;
                }
            }
        }
        
        @Override
        public final void cancel() {
            final int previous = MonoInnerProducerBase.STATE.getAndSet(this, 128);
            if (isCancelled(previous)) {
                return;
            }
            this.doOnCancel();
            if (hasValue(previous) && (previous & 0x6) != 0x6) {
                this.discardTheValue();
            }
        }
        
        protected void doOnCancel() {
        }
        
        private static boolean isCancelled(final int s) {
            return s == 128;
        }
        
        private static boolean hasRequest(final int s) {
            return (s & 0x2) == 0x2;
        }
        
        private static boolean hasValue(final int s) {
            return (s & 0x1) == 0x1;
        }
        
        private static boolean hasCompleted(final int s) {
            return (s & 0x4) == 0x4;
        }
        
        static {
            STATE = AtomicIntegerFieldUpdater.newUpdater(MonoInnerProducerBase.class, "state");
        }
    }
}
