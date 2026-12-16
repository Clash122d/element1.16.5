// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.Queue;
import java.util.AbstractQueue;
import ru.elementcraft.commons.__libraries__.reactor.util.context.ContextView;
import ru.elementcraft.commons.__libraries__.reactor.core.observability.SignalListener;
import java.util.function.Supplier;
import java.util.function.BiConsumer;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Iterator;
import java.util.Map;
import io.micrometer.context.ContextAccessor;
import io.micrometer.context.ThreadLocalAccessor;
import io.micrometer.context.ContextRegistry;
import io.micrometer.context.ContextSnapshot;
import io.micrometer.context.ContextSnapshotFactory;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.function.Function;

final class ContextPropagation
{
    static final Function<Context, Context> NO_OP;
    static final Function<Context, Context> WITH_GLOBAL_REGISTRY_NO_PREDICATE;
    static ContextSnapshotFactory globalContextSnapshotFactory;
    
    static <T> Flux<T> fluxRestoreThreadLocals(final Flux<? extends T> flux) {
        return (Flux<T>)new FluxContextWriteRestoringThreadLocals(flux, Function.identity());
    }
    
    static <T> Mono<T> monoRestoreThreadLocals(final Mono<? extends T> mono) {
        return (Mono<T>)new MonoContextWriteRestoringThreadLocals(mono, Function.identity());
    }
    
    static void configureContextSnapshotFactory(final boolean clearMissing) {
        if (ContextPropagationSupport.isContextPropagation103OnClasspath) {
            ContextPropagation.globalContextSnapshotFactory = ContextSnapshotFactory.builder().clearMissing(clearMissing).build();
        }
    }
    
    static <C> ContextSnapshot.Scope setThreadLocals(final Object context) {
        if (ContextPropagationSupport.isContextPropagation103OnClasspath) {
            return ContextPropagation.globalContextSnapshotFactory.setThreadLocalsFrom(context, new String[0]);
        }
        final ContextRegistry registry = ContextRegistry.getInstance();
        final ContextAccessor<?, ?> contextAccessor = (ContextAccessor<?, ?>)registry.getContextAccessorForRead(context);
        Map<Object, Object> previousValues = null;
        for (final ThreadLocalAccessor<?> threadLocalAccessor : registry.getThreadLocalAccessors()) {
            final Object key = threadLocalAccessor.key();
            final Object value = contextAccessor.readValue(context, key);
            previousValues = setThreadLocal(key, value, threadLocalAccessor, previousValues);
        }
        if (ContextPropagationSupport.isContextPropagation101Available()) {
            return ReactorScopeImpl.from(previousValues, registry);
        }
        return ReactorScopeImpl100.from(previousValues, registry);
    }
    
    private static <V> Map<Object, Object> setThreadLocal(final Object key, @Nullable final V value, final ThreadLocalAccessor<?> accessor, @Nullable Map<Object, Object> previousValues) {
        previousValues = ((previousValues != null) ? previousValues : new HashMap<Object, Object>());
        previousValues.put(key, accessor.getValue());
        if (value != null) {
            accessor.setValue((Object)value);
        }
        else {
            accessor.reset();
        }
        return previousValues;
    }
    
    static ContextSnapshot captureThreadLocals() {
        if (ContextPropagationSupport.isContextPropagation103OnClasspath) {
            return ContextPropagation.globalContextSnapshotFactory.captureAll(new Object[0]);
        }
        return ContextSnapshot.captureAll(new Object[0]);
    }
    
    public static Function<Runnable, Runnable> scopePassingOnScheduleHook() {
        return (Function<Runnable, Runnable>)(delegate -> {
            final ContextSnapshot contextSnapshot = captureThreadLocals();
            return contextSnapshot.wrap(delegate);
        });
    }
    
    static Function<Context, Context> contextCapture() {
        return ContextPropagation.WITH_GLOBAL_REGISTRY_NO_PREDICATE;
    }
    
    static Context contextCaptureToEmpty() {
        return contextCapture().apply(Context.empty());
    }
    
    static <T, R> BiConsumer<T, SynchronousSink<R>> contextRestoreForHandle(final BiConsumer<T, SynchronousSink<R>> handler, final Supplier<Context> contextSupplier) {
        if (!ContextPropagationSupport.shouldRestoreThreadLocalsInSomeOperators()) {
            return handler;
        }
        final Context ctx = contextSupplier.get();
        if (ctx.isEmpty()) {
            return handler;
        }
        if (ContextPropagationSupport.isContextPropagation103OnClasspath) {
            return (v, sink) -> {
                final ContextSnapshot.Scope ignored = ContextPropagation.globalContextSnapshotFactory.setThreadLocalsFrom((Object)ctx, new String[0]);
                try {
                    handler.accept(v, sink);
                }
                catch (final Throwable t2) {
                    throw t2;
                }
                finally {
                    if (ignored != null) {
                        final Throwable t3;
                        if (t3 != null) {
                            try {
                                ignored.close();
                            }
                            catch (final Throwable exception) {
                                t3.addSuppressed(exception);
                            }
                        }
                        else {
                            ignored.close();
                        }
                    }
                }
                return;
            };
        }
        return (v, sink) -> {
            final ContextSnapshot.Scope ignored2 = ContextSnapshot.setAllThreadLocalsFrom((Object)ctx);
            try {
                handler.accept(v, sink);
            }
            catch (final Throwable t5) {
                throw t5;
            }
            finally {
                if (ignored2 != null) {
                    final Throwable t6;
                    if (t6 != null) {
                        try {
                            ignored2.close();
                        }
                        catch (final Throwable exception2) {
                            t6.addSuppressed(exception2);
                        }
                    }
                    else {
                        ignored2.close();
                    }
                }
            }
        };
    }
    
    static <T> SignalListener<T> contextRestoreForTap(final SignalListener<T> original, final Supplier<Context> contextSupplier) {
        if (!ContextPropagationSupport.isContextPropagationAvailable()) {
            return original;
        }
        final Context ctx = contextSupplier.get();
        if (ctx.isEmpty()) {
            return original;
        }
        if (ContextPropagationSupport.isContextPropagation103OnClasspath) {
            return new ContextRestore103SignalListener<T>(original, ctx, ContextPropagation.globalContextSnapshotFactory);
        }
        return new ContextRestoreSignalListener<T>(original, ctx);
    }
    
    static {
        NO_OP = (c -> c);
        ContextPropagation.globalContextSnapshotFactory = null;
        WITH_GLOBAL_REGISTRY_NO_PREDICATE = (ContextPropagationSupport.isContextPropagationAvailable() ? new ContextCaptureNoPredicate() : ContextPropagation.NO_OP);
        if (ContextPropagationSupport.isContextPropagation103Available()) {
            ContextPropagation.globalContextSnapshotFactory = ContextSnapshotFactory.builder().clearMissing(false).build();
        }
    }
    
    static class ContextRestoreSignalListener<T> implements SignalListener<T>
    {
        final SignalListener<T> original;
        final ContextView context;
        
        public ContextRestoreSignalListener(final SignalListener<T> original, final ContextView context) {
            this.original = original;
            this.context = context;
        }
        
        ContextSnapshot.Scope restoreThreadLocals() {
            return ContextSnapshot.setAllThreadLocalsFrom((Object)this.context);
        }
        
        @Override
        public final void doFirst() throws Throwable {
            try (final ContextSnapshot.Scope ignored = this.restoreThreadLocals()) {
                this.original.doFirst();
            }
        }
        
        @Override
        public final void doFinally(final SignalType terminationType) throws Throwable {
            try (final ContextSnapshot.Scope ignored = this.restoreThreadLocals()) {
                this.original.doFinally(terminationType);
            }
        }
        
        @Override
        public final void doOnSubscription() throws Throwable {
            try (final ContextSnapshot.Scope ignored = this.restoreThreadLocals()) {
                this.original.doOnSubscription();
            }
        }
        
        @Override
        public final void doOnFusion(final int negotiatedFusion) throws Throwable {
            try (final ContextSnapshot.Scope ignored = this.restoreThreadLocals()) {
                this.original.doOnFusion(negotiatedFusion);
            }
        }
        
        @Override
        public final void doOnRequest(final long requested) throws Throwable {
            try (final ContextSnapshot.Scope ignored = this.restoreThreadLocals()) {
                this.original.doOnRequest(requested);
            }
        }
        
        @Override
        public final void doOnCancel() throws Throwable {
            try (final ContextSnapshot.Scope ignored = this.restoreThreadLocals()) {
                this.original.doOnCancel();
            }
        }
        
        @Override
        public final void doOnNext(final T value) throws Throwable {
            try (final ContextSnapshot.Scope ignored = this.restoreThreadLocals()) {
                this.original.doOnNext(value);
            }
        }
        
        @Override
        public final void doOnComplete() throws Throwable {
            try (final ContextSnapshot.Scope ignored = this.restoreThreadLocals()) {
                this.original.doOnComplete();
            }
        }
        
        @Override
        public final void doOnError(final Throwable error) throws Throwable {
            try (final ContextSnapshot.Scope ignored = this.restoreThreadLocals()) {
                this.original.doOnError(error);
            }
        }
        
        @Override
        public final void doAfterComplete() throws Throwable {
            try (final ContextSnapshot.Scope ignored = this.restoreThreadLocals()) {
                this.original.doAfterComplete();
            }
        }
        
        @Override
        public final void doAfterError(final Throwable error) throws Throwable {
            try (final ContextSnapshot.Scope ignored = this.restoreThreadLocals()) {
                this.original.doAfterError(error);
            }
        }
        
        @Override
        public final void doOnMalformedOnNext(final T value) throws Throwable {
            try (final ContextSnapshot.Scope ignored = this.restoreThreadLocals()) {
                this.original.doOnMalformedOnNext(value);
            }
        }
        
        @Override
        public final void doOnMalformedOnError(final Throwable error) throws Throwable {
            try (final ContextSnapshot.Scope ignored = this.restoreThreadLocals()) {
                this.original.doOnMalformedOnError(error);
            }
        }
        
        @Override
        public final void doOnMalformedOnComplete() throws Throwable {
            try (final ContextSnapshot.Scope ignored = this.restoreThreadLocals()) {
                this.original.doOnMalformedOnComplete();
            }
        }
        
        @Override
        public final void handleListenerError(final Throwable listenerError) {
            try (final ContextSnapshot.Scope ignored = this.restoreThreadLocals()) {
                this.original.handleListenerError(listenerError);
            }
        }
        
        @Override
        public final Context addToContext(final Context originalContext) {
            try (final ContextSnapshot.Scope ignored = this.restoreThreadLocals()) {
                return this.original.addToContext(originalContext);
            }
        }
    }
    
    static final class ContextRestore103SignalListener<T> extends ContextRestoreSignalListener<T>
    {
        final ContextSnapshotFactory contextSnapshotFactory;
        
        public ContextRestore103SignalListener(final SignalListener<T> original, final ContextView context, final ContextSnapshotFactory contextSnapshotFactory) {
            super(original, context);
            this.contextSnapshotFactory = contextSnapshotFactory;
        }
        
        @Override
        ContextSnapshot.Scope restoreThreadLocals() {
            return this.contextSnapshotFactory.setThreadLocalsFrom((Object)this.context, new String[0]);
        }
    }
    
    static final class ContextCaptureNoPredicate implements Function<Context, Context>
    {
        @Override
        public Context apply(final Context context) {
            return (Context)ContextPropagation.captureThreadLocals().updateContext((Object)context);
        }
    }
    
    static final class ContextQueue<T> extends AbstractQueue<T>
    {
        static final String NOT_SUPPORTED_MESSAGE = "ContextQueue wrapper is intended for use with instances returned by Queues class. Iterator based methods are usually unsupported.";
        final Queue<Envelope<T>> envelopeQueue;
        boolean cleanOnNull;
        boolean hasPrevious;
        Thread lastReader;
        ContextSnapshot.Scope scope;
        
        ContextQueue(final Queue<?> queue) {
            this.hasPrevious = false;
            this.envelopeQueue = (Queue<Envelope<T>>)queue;
        }
        
        @Override
        public int size() {
            return this.envelopeQueue.size();
        }
        
        @Override
        public boolean offer(final T o) {
            final ContextSnapshot contextSnapshot = ContextPropagation.captureThreadLocals();
            return this.envelopeQueue.offer(new Envelope<T>(o, contextSnapshot));
        }
        
        @Override
        public T poll() {
            final Envelope<T> envelope = this.envelopeQueue.poll();
            if (envelope == null) {
                if (this.cleanOnNull && this.scope != null) {
                    this.scope.close();
                }
                this.cleanOnNull = true;
                this.lastReader = Thread.currentThread();
                this.hasPrevious = false;
                return null;
            }
            this.restoreTheContext(envelope);
            this.hasPrevious = true;
            return envelope.body;
        }
        
        private void restoreTheContext(final Envelope<T> envelope) {
            final ContextSnapshot contextSnapshot = envelope.contextSnapshot;
            final ContextSnapshot currentContextSnapshot = ContextPropagation.captureThreadLocals();
            if (!contextSnapshot.equals(currentContextSnapshot)) {
                if (!this.hasPrevious || !Thread.currentThread().equals(this.lastReader)) {
                    this.cleanOnNull = true;
                    this.lastReader = Thread.currentThread();
                }
                this.scope = contextSnapshot.setThreadLocals();
            }
            else if (!this.hasPrevious || !Thread.currentThread().equals(this.lastReader)) {
                this.cleanOnNull = false;
                this.lastReader = Thread.currentThread();
            }
        }
        
        @Nullable
        @Override
        public T peek() {
            final Envelope<T> envelope = this.envelopeQueue.peek();
            return (envelope == null) ? null : envelope.body;
        }
        
        @Override
        public Iterator<T> iterator() {
            throw new UnsupportedOperationException("ContextQueue wrapper is intended for use with instances returned by Queues class. Iterator based methods are usually unsupported.");
        }
    }
    
    static class Envelope<T>
    {
        final T body;
        final ContextSnapshot contextSnapshot;
        
        Envelope(final T body, final ContextSnapshot contextSnapshot) {
            this.body = body;
            this.contextSnapshot = contextSnapshot;
        }
    }
    
    private static class ReactorScopeImpl implements ContextSnapshot.Scope
    {
        private final Map<Object, Object> previousValues;
        private final ContextRegistry contextRegistry;
        
        private ReactorScopeImpl(final Map<Object, Object> previousValues, final ContextRegistry contextRegistry) {
            this.previousValues = previousValues;
            this.contextRegistry = contextRegistry;
        }
        
        public void close() {
            for (final ThreadLocalAccessor<?> accessor : this.contextRegistry.getThreadLocalAccessors()) {
                if (this.previousValues.containsKey(accessor.key())) {
                    final Object previousValue = this.previousValues.get(accessor.key());
                    this.resetThreadLocalValue(accessor, previousValue);
                }
            }
        }
        
        private <V> void resetThreadLocalValue(final ThreadLocalAccessor<?> accessor, @Nullable final V previousValue) {
            if (previousValue != null) {
                accessor.restore((Object)previousValue);
            }
            else {
                accessor.reset();
            }
        }
        
        public static ContextSnapshot.Scope from(@Nullable final Map<Object, Object> previousValues, final ContextRegistry registry) {
            return (ContextSnapshot.Scope)((previousValues != null) ? new ReactorScopeImpl(previousValues, registry) : (() -> {}));
        }
    }
    
    private static class ReactorScopeImpl100 implements ContextSnapshot.Scope
    {
        private final Map<Object, Object> previousValues;
        private final ContextRegistry contextRegistry;
        
        private ReactorScopeImpl100(final Map<Object, Object> previousValues, final ContextRegistry contextRegistry) {
            this.previousValues = previousValues;
            this.contextRegistry = contextRegistry;
        }
        
        public void close() {
            for (final ThreadLocalAccessor<?> accessor : this.contextRegistry.getThreadLocalAccessors()) {
                if (this.previousValues.containsKey(accessor.key())) {
                    final Object previousValue = this.previousValues.get(accessor.key());
                    this.resetThreadLocalValue(accessor, previousValue);
                }
            }
        }
        
        private <V> void resetThreadLocalValue(final ThreadLocalAccessor<?> accessor, @Nullable final V previousValue) {
            if (previousValue != null) {
                accessor.setValue((Object)previousValue);
            }
            else {
                accessor.reset();
            }
        }
        
        public static ContextSnapshot.Scope from(@Nullable final Map<Object, Object> previousValues, final ContextRegistry registry) {
            return (ContextSnapshot.Scope)((previousValues != null) ? new ReactorScopeImpl100(previousValues, registry) : (() -> {}));
        }
    }
}
