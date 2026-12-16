// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.util.function.Tuple2;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.Spliterator;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxIterable<T> extends Flux<T> implements Fuseable, SourceProducer<T>
{
    final Iterable<? extends T> iterable;
    @Nullable
    private final Runnable onClose;
    
    static <T> boolean checkFinite(final Spliterator<? extends T> spliterator) {
        return spliterator.hasCharacteristics(64);
    }
    
    FluxIterable(final Iterable<? extends T> iterable) {
        this.iterable = Objects.requireNonNull(iterable, "iterable");
        this.onClose = null;
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        Spliterator<? extends T> sp;
        boolean knownToBeFinite;
        try {
            sp = this.iterable.spliterator();
            knownToBeFinite = checkFinite((Spliterator<?>)sp);
        }
        catch (final Throwable e) {
            Operators.error(actual, Operators.onOperatorError(e, actual.currentContext()));
            return;
        }
        subscribe((CoreSubscriber<? super Object>)actual, (Spliterator<?>)sp, knownToBeFinite, this.onClose);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.BUFFERED) {
            if (this.iterable instanceof Collection) {
                return ((Collection)this.iterable).size();
            }
            if (this.iterable instanceof Tuple2) {
                return ((Tuple2)this.iterable).size();
            }
        }
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static <T> void subscribe(final CoreSubscriber<? super T> s, final Spliterator<? extends T> sp, final boolean knownToBeFinite) {
        subscribe((CoreSubscriber<? super Object>)s, (Spliterator<?>)sp, knownToBeFinite, (Runnable)null);
    }
    
    static <T> void subscribe(final CoreSubscriber<? super T> s, final Spliterator<? extends T> sp, final boolean knownToBeFinite, @Nullable final Runnable onClose) {
        if (sp == null) {
            Operators.error(s, new NullPointerException("The iterator is null"));
            return;
        }
        boolean isEmpty;
        try {
            isEmpty = (knownToBeFinite && sp.estimateSize() == 0L);
        }
        catch (final Throwable e) {
            Operators.error(s, Operators.onOperatorError(e, s.currentContext()));
            if (onClose != null) {
                try {
                    onClose.run();
                }
                catch (final Throwable t) {
                    Operators.onErrorDropped(t, s.currentContext());
                }
            }
            return;
        }
        if (isEmpty) {
            Operators.complete(s);
            if (onClose != null) {
                try {
                    onClose.run();
                }
                catch (final Throwable t2) {
                    Operators.onErrorDropped(t2, s.currentContext());
                }
            }
            return;
        }
        if (s instanceof ConditionalSubscriber) {
            final IterableSubscriptionConditional<? extends T> isc = (IterableSubscriptionConditional<? extends T>)new IterableSubscriptionConditional<T>((ConditionalSubscriber)s, sp, knownToBeFinite, onClose);
            boolean hasNext;
            try {
                hasNext = isc.hasNext();
            }
            catch (final Throwable ex) {
                Operators.error(s, ex);
                ((IterableSubscriptionConditional<Object>)isc).onCloseWithDropError();
                return;
            }
            if (!hasNext) {
                Operators.complete(s);
                ((IterableSubscriptionConditional<Object>)isc).onCloseWithDropError();
                return;
            }
            s.onSubscribe(isc);
        }
        else {
            final IterableSubscription<? extends T> is = (IterableSubscription<? extends T>)new IterableSubscription<T>(s, sp, knownToBeFinite, onClose);
            boolean hasNext;
            try {
                hasNext = is.hasNext();
            }
            catch (final Throwable ex) {
                Operators.error(s, ex);
                ((IterableSubscription<Object>)is).onCloseWithDropError();
                return;
            }
            if (!hasNext) {
                Operators.complete(s);
                ((IterableSubscription<Object>)is).onCloseWithDropError();
                return;
            }
            s.onSubscribe(is);
        }
    }
    
    static final class IterableSubscription<T> implements InnerProducer<T>, SynchronousSubscription<T>, Consumer<T>
    {
        final CoreSubscriber<? super T> actual;
        final Spliterator<? extends T> spliterator;
        final boolean knownToBeFinite;
        final Runnable onClose;
        volatile boolean cancelled;
        volatile long requested;
        static final AtomicLongFieldUpdater<IterableSubscription> REQUESTED;
        int state;
        static final int STATE_HAS_NEXT_NO_VALUE = 0;
        static final int STATE_HAS_NEXT_HAS_VALUE = 1;
        static final int STATE_NO_NEXT = 2;
        static final int STATE_CALL_HAS_NEXT = 3;
        T current;
        boolean valueReady;
        T nextElement;
        Throwable hasNextFailure;
        
        IterableSubscription(final CoreSubscriber<? super T> actual, final Spliterator<? extends T> spliterator, final boolean knownToBeFinite, @Nullable final Runnable onClose) {
            this.valueReady = false;
            this.actual = actual;
            this.spliterator = spliterator;
            this.knownToBeFinite = knownToBeFinite;
            this.onClose = onClose;
        }
        
        IterableSubscription(final CoreSubscriber<? super T> actual, final Spliterator<? extends T> spliterator, final boolean knownToBeFinite) {
            this(actual, spliterator, knownToBeFinite, null);
        }
        
        @Override
        public void accept(final T t) {
            this.valueReady = true;
            this.nextElement = t;
        }
        
        boolean hasNext() {
            if (!this.valueReady) {
                this.spliterator.tryAdvance(this);
            }
            return this.valueReady;
        }
        
        T next() {
            if (!this.valueReady && !this.hasNext()) {
                throw new NoSuchElementException();
            }
            this.valueReady = false;
            final T t = this.nextElement;
            this.nextElement = null;
            return t;
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n) && Operators.addCap(IterableSubscription.REQUESTED, this, n) == 0L) {
                if (n == Long.MAX_VALUE) {
                    this.fastPath();
                }
                else {
                    this.slowPath(n);
                }
            }
        }
        
        private void onCloseWithDropError() {
            if (this.onClose != null) {
                try {
                    this.onClose.run();
                }
                catch (final Throwable t) {
                    Operators.onErrorDropped(t, this.actual.currentContext());
                }
            }
        }
        
        void slowPath(long n) {
            final Subscriber<? super T> s = this.actual;
            long e = 0L;
            while (true) {
                if (e != n) {
                    T t;
                    try {
                        t = Objects.requireNonNull(this.next(), "The iterator returned a null value");
                    }
                    catch (final Throwable ex) {
                        s.onError(ex);
                        this.onCloseWithDropError();
                        return;
                    }
                    if (this.cancelled) {
                        return;
                    }
                    s.onNext(t);
                    if (this.cancelled) {
                        return;
                    }
                    boolean b;
                    try {
                        b = this.hasNext();
                    }
                    catch (final Throwable ex2) {
                        s.onError(ex2);
                        this.onCloseWithDropError();
                        return;
                    }
                    if (this.cancelled) {
                        return;
                    }
                    if (!b) {
                        s.onComplete();
                        this.onCloseWithDropError();
                        return;
                    }
                    ++e;
                }
                else {
                    n = this.requested;
                    if (n != e) {
                        continue;
                    }
                    n = IterableSubscription.REQUESTED.addAndGet(this, -e);
                    if (n == 0L) {
                        return;
                    }
                    e = 0L;
                }
            }
        }
        
        void fastPath() {
            final Subscriber<? super T> s = this.actual;
            while (!this.cancelled) {
                T t;
                try {
                    t = Objects.requireNonNull(this.next(), "The iterator returned a null value");
                }
                catch (final Exception ex) {
                    s.onError(ex);
                    this.onCloseWithDropError();
                    return;
                }
                if (this.cancelled) {
                    return;
                }
                s.onNext(t);
                if (this.cancelled) {
                    return;
                }
                boolean b;
                try {
                    b = this.hasNext();
                }
                catch (final Exception ex2) {
                    s.onError(ex2);
                    this.onCloseWithDropError();
                    return;
                }
                if (this.cancelled) {
                    return;
                }
                if (!b) {
                    s.onComplete();
                    this.onCloseWithDropError();
                }
            }
        }
        
        @Override
        public void cancel() {
            this.onCloseWithDropError();
            this.cancelled = true;
            Operators.onDiscard(this.nextElement, this.actual.currentContext());
            Operators.onDiscardMultiple(this.spliterator, this.knownToBeFinite, this.actual.currentContext());
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.state == 2;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void clear() {
            Operators.onDiscard(this.nextElement, this.actual.currentContext());
            Operators.onDiscardMultiple(this.spliterator, this.knownToBeFinite, this.actual.currentContext());
            this.state = 2;
        }
        
        @Override
        public boolean isEmpty() {
            final int s = this.state;
            if (s == 2) {
                return true;
            }
            if (this.cancelled && !this.knownToBeFinite) {
                return true;
            }
            if (s == 1 || s == 0) {
                return false;
            }
            boolean hasNext;
            try {
                hasNext = this.hasNext();
            }
            catch (final Throwable t) {
                this.state = 0;
                this.hasNextFailure = t;
                return false;
            }
            if (hasNext) {
                this.state = 0;
                return false;
            }
            this.state = 2;
            return true;
        }
        
        @Nullable
        @Override
        public T poll() {
            if (this.hasNextFailure != null) {
                this.state = 2;
                throw Exceptions.propagate(this.hasNextFailure);
            }
            if (this.isEmpty()) {
                this.onCloseWithDropError();
                return null;
            }
            T c;
            if (this.state == 0) {
                c = this.next();
            }
            else {
                c = this.current;
                this.current = null;
            }
            this.state = 3;
            if (c == null) {
                this.onCloseWithDropError();
                throw new NullPointerException("iterator returned a null value");
            }
            return c;
        }
        
        @Override
        public int size() {
            if (this.state == 2) {
                return 0;
            }
            return 1;
        }
        
        static {
            REQUESTED = AtomicLongFieldUpdater.newUpdater(IterableSubscription.class, "requested");
        }
    }
    
    static final class IterableSubscriptionConditional<T> implements InnerProducer<T>, SynchronousSubscription<T>, Consumer<T>
    {
        final ConditionalSubscriber<? super T> actual;
        final Spliterator<? extends T> spliterator;
        final boolean knownToBeFinite;
        final Runnable onClose;
        volatile boolean cancelled;
        volatile long requested;
        static final AtomicLongFieldUpdater<IterableSubscriptionConditional> REQUESTED;
        int state;
        static final int STATE_HAS_NEXT_NO_VALUE = 0;
        static final int STATE_HAS_NEXT_HAS_VALUE = 1;
        static final int STATE_NO_NEXT = 2;
        static final int STATE_CALL_HAS_NEXT = 3;
        T current;
        boolean valueReady;
        T nextElement;
        Throwable hasNextFailure;
        
        IterableSubscriptionConditional(final ConditionalSubscriber<? super T> actual, final Spliterator<? extends T> spliterator, final boolean knownToBeFinite, @Nullable final Runnable onClose) {
            this.valueReady = false;
            this.actual = actual;
            this.spliterator = spliterator;
            this.knownToBeFinite = knownToBeFinite;
            this.onClose = onClose;
        }
        
        IterableSubscriptionConditional(final ConditionalSubscriber<? super T> actual, final Spliterator<? extends T> spliterator, final boolean knownToBeFinite) {
            this(actual, spliterator, knownToBeFinite, null);
        }
        
        @Override
        public void accept(final T t) {
            this.valueReady = true;
            this.nextElement = t;
        }
        
        boolean hasNext() {
            if (!this.valueReady) {
                this.spliterator.tryAdvance(this);
            }
            return this.valueReady;
        }
        
        T next() {
            if (!this.valueReady && !this.hasNext()) {
                throw new NoSuchElementException();
            }
            this.valueReady = false;
            final T t = this.nextElement;
            this.nextElement = null;
            return t;
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n) && Operators.addCap(IterableSubscriptionConditional.REQUESTED, this, n) == 0L) {
                if (n == Long.MAX_VALUE) {
                    this.fastPath();
                }
                else {
                    this.slowPath(n);
                }
            }
        }
        
        private void onCloseWithDropError() {
            if (this.onClose != null) {
                try {
                    this.onClose.run();
                }
                catch (final Throwable t) {
                    Operators.onErrorDropped(t, this.actual.currentContext());
                }
            }
        }
        
        void slowPath(long n) {
            final ConditionalSubscriber<? super T> s = this.actual;
            long e = 0L;
            while (true) {
                if (e != n) {
                    T t;
                    try {
                        t = Objects.requireNonNull(this.next(), "The iterator returned a null value");
                    }
                    catch (final Throwable ex) {
                        s.onError(ex);
                        this.onCloseWithDropError();
                        return;
                    }
                    if (this.cancelled) {
                        return;
                    }
                    final boolean consumed = s.tryOnNext(t);
                    if (this.cancelled) {
                        return;
                    }
                    boolean b;
                    try {
                        b = this.hasNext();
                    }
                    catch (final Throwable ex2) {
                        s.onError(ex2);
                        this.onCloseWithDropError();
                        return;
                    }
                    if (this.cancelled) {
                        return;
                    }
                    if (!b) {
                        s.onComplete();
                        this.onCloseWithDropError();
                        return;
                    }
                    if (!consumed) {
                        continue;
                    }
                    ++e;
                }
                else {
                    n = this.requested;
                    if (n != e) {
                        continue;
                    }
                    n = IterableSubscriptionConditional.REQUESTED.addAndGet(this, -e);
                    if (n == 0L) {
                        return;
                    }
                    e = 0L;
                }
            }
        }
        
        void fastPath() {
            final ConditionalSubscriber<? super T> s = this.actual;
            while (!this.cancelled) {
                T t;
                try {
                    t = Objects.requireNonNull(this.next(), "The iterator returned a null value");
                }
                catch (final Exception ex) {
                    s.onError(ex);
                    this.onCloseWithDropError();
                    return;
                }
                if (this.cancelled) {
                    return;
                }
                s.tryOnNext(t);
                if (this.cancelled) {
                    return;
                }
                boolean b;
                try {
                    b = this.hasNext();
                }
                catch (final Exception ex2) {
                    s.onError(ex2);
                    this.onCloseWithDropError();
                    return;
                }
                if (this.cancelled) {
                    return;
                }
                if (!b) {
                    s.onComplete();
                    this.onCloseWithDropError();
                }
            }
        }
        
        @Override
        public void cancel() {
            this.onCloseWithDropError();
            this.cancelled = true;
            Operators.onDiscard(this.nextElement, this.actual.currentContext());
            Operators.onDiscardMultiple(this.spliterator, this.knownToBeFinite, this.actual.currentContext());
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.state == 2;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void clear() {
            Operators.onDiscard(this.nextElement, this.actual.currentContext());
            Operators.onDiscardMultiple(this.spliterator, this.knownToBeFinite, this.actual.currentContext());
            this.state = 2;
        }
        
        @Override
        public boolean isEmpty() {
            final int s = this.state;
            if (s == 2) {
                return true;
            }
            if (this.cancelled && !this.knownToBeFinite) {
                return true;
            }
            if (s == 1 || s == 0) {
                return false;
            }
            boolean hasNext;
            try {
                hasNext = this.hasNext();
            }
            catch (final Throwable t) {
                this.state = 0;
                this.hasNextFailure = t;
                return false;
            }
            if (hasNext) {
                this.state = 0;
                return false;
            }
            this.state = 2;
            return true;
        }
        
        @Nullable
        @Override
        public T poll() {
            if (this.hasNextFailure != null) {
                this.state = 2;
                throw Exceptions.propagate(this.hasNextFailure);
            }
            if (!this.isEmpty()) {
                T c;
                if (this.state == 0) {
                    c = this.next();
                }
                else {
                    c = this.current;
                    this.current = null;
                }
                this.state = 3;
                return c;
            }
            this.onCloseWithDropError();
            return null;
        }
        
        @Override
        public int size() {
            if (this.state == 2) {
                return 0;
            }
            return 1;
        }
        
        static {
            REQUESTED = AtomicLongFieldUpdater.newUpdater(IterableSubscriptionConditional.class, "requested");
        }
    }
}
