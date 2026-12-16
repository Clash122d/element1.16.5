// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Collection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiConsumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.schedulers.Timed;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BooleanSupplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Notification;
import java.util.Set;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function9;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function8;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function7;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function6;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function5;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function4;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function3;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Predicate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.LongConsumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class Functions
{
    static final Function<Object, Object> IDENTITY;
    public static final Runnable EMPTY_RUNNABLE;
    public static final Action EMPTY_ACTION;
    static final Consumer<Object> EMPTY_CONSUMER;
    public static final Consumer<Throwable> ERROR_CONSUMER;
    public static final Consumer<Throwable> ON_ERROR_MISSING;
    public static final LongConsumer EMPTY_LONG_CONSUMER;
    static final Predicate<Object> ALWAYS_TRUE;
    static final Predicate<Object> ALWAYS_FALSE;
    static final Supplier<Object> NULL_SUPPLIER;
    public static final Consumer<Subscription> REQUEST_MAX;
    
    private Functions() {
        throw new IllegalStateException("No instances!");
    }
    
    @NonNull
    public static <T1, T2, R> Function<Object[], R> toFunction(@NonNull final BiFunction<? super T1, ? super T2, ? extends R> f) {
        return new Array2Func<Object, Object, R>(f);
    }
    
    @NonNull
    public static <T1, T2, T3, R> Function<Object[], R> toFunction(@NonNull final Function3<T1, T2, T3, R> f) {
        return new Array3Func<Object, Object, Object, R>(f);
    }
    
    @NonNull
    public static <T1, T2, T3, T4, R> Function<Object[], R> toFunction(@NonNull final Function4<T1, T2, T3, T4, R> f) {
        return new Array4Func<Object, Object, Object, Object, R>(f);
    }
    
    @NonNull
    public static <T1, T2, T3, T4, T5, R> Function<Object[], R> toFunction(@NonNull final Function5<T1, T2, T3, T4, T5, R> f) {
        return new Array5Func<Object, Object, Object, Object, Object, R>(f);
    }
    
    @NonNull
    public static <T1, T2, T3, T4, T5, T6, R> Function<Object[], R> toFunction(@NonNull final Function6<T1, T2, T3, T4, T5, T6, R> f) {
        return new Array6Func<Object, Object, Object, Object, Object, Object, R>(f);
    }
    
    @NonNull
    public static <T1, T2, T3, T4, T5, T6, T7, R> Function<Object[], R> toFunction(@NonNull final Function7<T1, T2, T3, T4, T5, T6, T7, R> f) {
        return new Array7Func<Object, Object, Object, Object, Object, Object, Object, R>(f);
    }
    
    @NonNull
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> Function<Object[], R> toFunction(@NonNull final Function8<T1, T2, T3, T4, T5, T6, T7, T8, R> f) {
        return new Array8Func<Object, Object, Object, Object, Object, Object, Object, Object, R>(f);
    }
    
    @NonNull
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> Function<Object[], R> toFunction(@NonNull final Function9<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> f) {
        return new Array9Func<Object, Object, Object, Object, Object, Object, Object, Object, Object, R>(f);
    }
    
    @NonNull
    public static <T> Function<T, T> identity() {
        return (Function<T, T>)Functions.IDENTITY;
    }
    
    public static <T> Consumer<T> emptyConsumer() {
        return (Consumer<T>)Functions.EMPTY_CONSUMER;
    }
    
    @NonNull
    public static <T> Predicate<T> alwaysTrue() {
        return (Predicate<T>)Functions.ALWAYS_TRUE;
    }
    
    @NonNull
    public static <T> Predicate<T> alwaysFalse() {
        return (Predicate<T>)Functions.ALWAYS_FALSE;
    }
    
    @NonNull
    public static <T> Supplier<T> nullSupplier() {
        return (Supplier<T>)Functions.NULL_SUPPLIER;
    }
    
    @NonNull
    public static Action futureAction(@NonNull final Future<?> future) {
        return new FutureAction(future);
    }
    
    @NonNull
    public static <T> Callable<T> justCallable(@NonNull final T value) {
        return new JustValue<Object, T>(value);
    }
    
    @NonNull
    public static <T> Supplier<T> justSupplier(@NonNull final T value) {
        return new JustValue<Object, T>(value);
    }
    
    @NonNull
    public static <T, U> Function<T, U> justFunction(@NonNull final U value) {
        return new JustValue<T, U>(value);
    }
    
    @NonNull
    public static <T, U> Function<T, U> castFunction(@NonNull final Class<U> target) {
        return new CastToClass<T, U>(target);
    }
    
    public static <T> Supplier<List<T>> createArrayList(final int capacity) {
        return new ArrayListCapacityCallable<T>(capacity);
    }
    
    public static <T> Predicate<T> equalsWith(final T value) {
        return new EqualsPredicate<T>(value);
    }
    
    public static <T> Supplier<Set<T>> createHashSet() {
        return (Supplier<Set<T>>)HashSetSupplier.INSTANCE;
    }
    
    public static <T> Consumer<T> notificationOnNext(final Consumer<? super Notification<T>> onNotification) {
        return new NotificationOnNext<T>(onNotification);
    }
    
    public static <T> Consumer<Throwable> notificationOnError(final Consumer<? super Notification<T>> onNotification) {
        return new NotificationOnError<Object>((Consumer<? super Notification<?>>)onNotification);
    }
    
    public static <T> Action notificationOnComplete(final Consumer<? super Notification<T>> onNotification) {
        return new NotificationOnComplete<Object>((Consumer<? super Notification<?>>)onNotification);
    }
    
    public static <T> Consumer<T> actionConsumer(final Action action) {
        return new ActionConsumer<T>(action);
    }
    
    public static <T, U> Predicate<T> isInstanceOf(final Class<U> clazz) {
        return new ClassFilter<T, Object>(clazz);
    }
    
    public static <T> Predicate<T> predicateReverseFor(final BooleanSupplier supplier) {
        return new BooleanSupplierPredicateReverse<T>(supplier);
    }
    
    public static <T> Function<T, Timed<T>> timestampWith(final TimeUnit unit, final Scheduler scheduler) {
        return new TimestampFunction<T>(unit, scheduler);
    }
    
    public static <T, K> BiConsumer<Map<K, T>, T> toMapKeySelector(final Function<? super T, ? extends K> keySelector) {
        return new ToMapKeySelector<K, T>(keySelector);
    }
    
    public static <T, K, V> BiConsumer<Map<K, V>, T> toMapKeyValueSelector(final Function<? super T, ? extends K> keySelector, final Function<? super T, ? extends V> valueSelector) {
        return new ToMapKeyValueSelector<K, V, T>(valueSelector, keySelector);
    }
    
    public static <T, K, V> BiConsumer<Map<K, Collection<V>>, T> toMultimapKeyValueSelector(final Function<? super T, ? extends K> keySelector, final Function<? super T, ? extends V> valueSelector, final Function<? super K, ? extends Collection<? super V>> collectionFactory) {
        return new ToMultimapKeyValueSelector<K, V, T>(collectionFactory, valueSelector, keySelector);
    }
    
    public static <T> Comparator<T> naturalComparator() {
        return (Comparator<T>)NaturalComparator.INSTANCE;
    }
    
    public static <T> Function<List<T>, List<T>> listSorter(final Comparator<? super T> comparator) {
        return new ListSorter<T>(comparator);
    }
    
    public static <T> Consumer<T> boundedConsumer(final int bufferSize) {
        return (Consumer<T>)new BoundedConsumer(bufferSize);
    }
    
    static {
        IDENTITY = new Identity();
        EMPTY_RUNNABLE = new EmptyRunnable();
        EMPTY_ACTION = new EmptyAction();
        EMPTY_CONSUMER = new EmptyConsumer();
        ERROR_CONSUMER = new ErrorConsumer();
        ON_ERROR_MISSING = new OnErrorMissingConsumer();
        EMPTY_LONG_CONSUMER = new EmptyLongConsumer();
        ALWAYS_TRUE = new TruePredicate();
        ALWAYS_FALSE = new FalsePredicate();
        NULL_SUPPLIER = new NullProvider();
        REQUEST_MAX = new MaxRequestSubscription();
    }
    
    static final class FutureAction implements Action
    {
        final Future<?> future;
        
        FutureAction(final Future<?> future) {
            this.future = future;
        }
        
        @Override
        public void run() throws Exception {
            this.future.get();
        }
    }
    
    static final class JustValue<T, U> implements Callable<U>, Supplier<U>, Function<T, U>
    {
        final U value;
        
        JustValue(final U value) {
            this.value = value;
        }
        
        @Override
        public U call() {
            return this.value;
        }
        
        @Override
        public U apply(final T t) {
            return this.value;
        }
        
        @Override
        public U get() {
            return this.value;
        }
    }
    
    static final class CastToClass<T, U> implements Function<T, U>
    {
        final Class<U> clazz;
        
        CastToClass(final Class<U> clazz) {
            this.clazz = clazz;
        }
        
        @Override
        public U apply(final T t) {
            return this.clazz.cast(t);
        }
    }
    
    static final class ArrayListCapacityCallable<T> implements Supplier<List<T>>
    {
        final int capacity;
        
        ArrayListCapacityCallable(final int capacity) {
            this.capacity = capacity;
        }
        
        @Override
        public List<T> get() {
            return new ArrayList<T>(this.capacity);
        }
    }
    
    static final class EqualsPredicate<T> implements Predicate<T>
    {
        final T value;
        
        EqualsPredicate(final T value) {
            this.value = value;
        }
        
        @Override
        public boolean test(final T t) {
            return Objects.equals(t, this.value);
        }
    }
    
    enum HashSetSupplier implements Supplier<Set<Object>>
    {
        INSTANCE;
        
        @Override
        public Set<Object> get() {
            return new HashSet<Object>();
        }
    }
    
    static final class NotificationOnNext<T> implements Consumer<T>
    {
        final Consumer<? super Notification<T>> onNotification;
        
        NotificationOnNext(final Consumer<? super Notification<T>> onNotification) {
            this.onNotification = onNotification;
        }
        
        @Override
        public void accept(final T v) throws Throwable {
            this.onNotification.accept(Notification.createOnNext(v));
        }
    }
    
    static final class NotificationOnError<T> implements Consumer<Throwable>
    {
        final Consumer<? super Notification<T>> onNotification;
        
        NotificationOnError(final Consumer<? super Notification<T>> onNotification) {
            this.onNotification = onNotification;
        }
        
        @Override
        public void accept(final Throwable v) throws Throwable {
            this.onNotification.accept((Object)Notification.createOnError(v));
        }
    }
    
    static final class NotificationOnComplete<T> implements Action
    {
        final Consumer<? super Notification<T>> onNotification;
        
        NotificationOnComplete(final Consumer<? super Notification<T>> onNotification) {
            this.onNotification = onNotification;
        }
        
        @Override
        public void run() throws Throwable {
            this.onNotification.accept((Object)Notification.createOnComplete());
        }
    }
    
    static final class ActionConsumer<T> implements Consumer<T>
    {
        final Action action;
        
        ActionConsumer(final Action action) {
            this.action = action;
        }
        
        @Override
        public void accept(final T t) throws Throwable {
            this.action.run();
        }
    }
    
    static final class ClassFilter<T, U> implements Predicate<T>
    {
        final Class<U> clazz;
        
        ClassFilter(final Class<U> clazz) {
            this.clazz = clazz;
        }
        
        @Override
        public boolean test(final T t) {
            return this.clazz.isInstance(t);
        }
    }
    
    static final class BooleanSupplierPredicateReverse<T> implements Predicate<T>
    {
        final BooleanSupplier supplier;
        
        BooleanSupplierPredicateReverse(final BooleanSupplier supplier) {
            this.supplier = supplier;
        }
        
        @Override
        public boolean test(final T t) throws Throwable {
            return !this.supplier.getAsBoolean();
        }
    }
    
    static final class TimestampFunction<T> implements Function<T, Timed<T>>
    {
        final TimeUnit unit;
        final Scheduler scheduler;
        
        TimestampFunction(final TimeUnit unit, final Scheduler scheduler) {
            this.unit = unit;
            this.scheduler = scheduler;
        }
        
        @Override
        public Timed<T> apply(final T t) {
            return new Timed<T>(t, this.scheduler.now(this.unit), this.unit);
        }
    }
    
    static final class ToMapKeySelector<K, T> implements BiConsumer<Map<K, T>, T>
    {
        private final Function<? super T, ? extends K> keySelector;
        
        ToMapKeySelector(final Function<? super T, ? extends K> keySelector) {
            this.keySelector = keySelector;
        }
        
        @Override
        public void accept(final Map<K, T> m, final T t) throws Throwable {
            final K key = (K)this.keySelector.apply(t);
            m.put(key, t);
        }
    }
    
    static final class ToMapKeyValueSelector<K, V, T> implements BiConsumer<Map<K, V>, T>
    {
        private final Function<? super T, ? extends V> valueSelector;
        private final Function<? super T, ? extends K> keySelector;
        
        ToMapKeyValueSelector(final Function<? super T, ? extends V> valueSelector, final Function<? super T, ? extends K> keySelector) {
            this.valueSelector = valueSelector;
            this.keySelector = keySelector;
        }
        
        @Override
        public void accept(final Map<K, V> m, final T t) throws Throwable {
            final K key = (K)this.keySelector.apply(t);
            final V value = (V)this.valueSelector.apply(t);
            m.put(key, value);
        }
    }
    
    static final class ToMultimapKeyValueSelector<K, V, T> implements BiConsumer<Map<K, Collection<V>>, T>
    {
        private final Function<? super K, ? extends Collection<? super V>> collectionFactory;
        private final Function<? super T, ? extends V> valueSelector;
        private final Function<? super T, ? extends K> keySelector;
        
        ToMultimapKeyValueSelector(final Function<? super K, ? extends Collection<? super V>> collectionFactory, final Function<? super T, ? extends V> valueSelector, final Function<? super T, ? extends K> keySelector) {
            this.collectionFactory = collectionFactory;
            this.valueSelector = valueSelector;
            this.keySelector = keySelector;
        }
        
        @Override
        public void accept(final Map<K, Collection<V>> m, final T t) throws Throwable {
            final K key = (K)this.keySelector.apply(t);
            Collection<V> coll = m.get(key);
            if (coll == null) {
                coll = (Collection)this.collectionFactory.apply(key);
                m.put(key, coll);
            }
            final V value = (V)this.valueSelector.apply(t);
            coll.add(value);
        }
    }
    
    enum NaturalComparator implements Comparator<Object>
    {
        INSTANCE;
        
        @Override
        public int compare(final Object o1, final Object o2) {
            return ((Comparable)o1).compareTo(o2);
        }
    }
    
    static final class ListSorter<T> implements Function<List<T>, List<T>>
    {
        final Comparator<? super T> comparator;
        
        ListSorter(final Comparator<? super T> comparator) {
            this.comparator = comparator;
        }
        
        @Override
        public List<T> apply(final List<T> v) {
            Collections.sort(v, this.comparator);
            return v;
        }
    }
    
    static final class Array2Func<T1, T2, R> implements Function<Object[], R>
    {
        final BiFunction<? super T1, ? super T2, ? extends R> f;
        
        Array2Func(final BiFunction<? super T1, ? super T2, ? extends R> f) {
            this.f = f;
        }
        
        @Override
        public R apply(final Object[] a) throws Throwable {
            if (a.length != 2) {
                throw new IllegalArgumentException("Array of size 2 expected but got " + a.length);
            }
            return (R)this.f.apply((Object)a[0], (Object)a[1]);
        }
    }
    
    static final class Array3Func<T1, T2, T3, R> implements Function<Object[], R>
    {
        final Function3<T1, T2, T3, R> f;
        
        Array3Func(final Function3<T1, T2, T3, R> f) {
            this.f = f;
        }
        
        @Override
        public R apply(final Object[] a) throws Throwable {
            if (a.length != 3) {
                throw new IllegalArgumentException("Array of size 3 expected but got " + a.length);
            }
            return this.f.apply((T1)a[0], (T2)a[1], (T3)a[2]);
        }
    }
    
    static final class Array4Func<T1, T2, T3, T4, R> implements Function<Object[], R>
    {
        final Function4<T1, T2, T3, T4, R> f;
        
        Array4Func(final Function4<T1, T2, T3, T4, R> f) {
            this.f = f;
        }
        
        @Override
        public R apply(final Object[] a) throws Throwable {
            if (a.length != 4) {
                throw new IllegalArgumentException("Array of size 4 expected but got " + a.length);
            }
            return this.f.apply((T1)a[0], (T2)a[1], (T3)a[2], (T4)a[3]);
        }
    }
    
    static final class Array5Func<T1, T2, T3, T4, T5, R> implements Function<Object[], R>
    {
        private final Function5<T1, T2, T3, T4, T5, R> f;
        
        Array5Func(final Function5<T1, T2, T3, T4, T5, R> f) {
            this.f = f;
        }
        
        @Override
        public R apply(final Object[] a) throws Throwable {
            if (a.length != 5) {
                throw new IllegalArgumentException("Array of size 5 expected but got " + a.length);
            }
            return this.f.apply((T1)a[0], (T2)a[1], (T3)a[2], (T4)a[3], (T5)a[4]);
        }
    }
    
    static final class Array6Func<T1, T2, T3, T4, T5, T6, R> implements Function<Object[], R>
    {
        final Function6<T1, T2, T3, T4, T5, T6, R> f;
        
        Array6Func(final Function6<T1, T2, T3, T4, T5, T6, R> f) {
            this.f = f;
        }
        
        @Override
        public R apply(final Object[] a) throws Throwable {
            if (a.length != 6) {
                throw new IllegalArgumentException("Array of size 6 expected but got " + a.length);
            }
            return this.f.apply((T1)a[0], (T2)a[1], (T3)a[2], (T4)a[3], (T5)a[4], (T6)a[5]);
        }
    }
    
    static final class Array7Func<T1, T2, T3, T4, T5, T6, T7, R> implements Function<Object[], R>
    {
        final Function7<T1, T2, T3, T4, T5, T6, T7, R> f;
        
        Array7Func(final Function7<T1, T2, T3, T4, T5, T6, T7, R> f) {
            this.f = f;
        }
        
        @Override
        public R apply(final Object[] a) throws Throwable {
            if (a.length != 7) {
                throw new IllegalArgumentException("Array of size 7 expected but got " + a.length);
            }
            return this.f.apply((T1)a[0], (T2)a[1], (T3)a[2], (T4)a[3], (T5)a[4], (T6)a[5], (T7)a[6]);
        }
    }
    
    static final class Array8Func<T1, T2, T3, T4, T5, T6, T7, T8, R> implements Function<Object[], R>
    {
        final Function8<T1, T2, T3, T4, T5, T6, T7, T8, R> f;
        
        Array8Func(final Function8<T1, T2, T3, T4, T5, T6, T7, T8, R> f) {
            this.f = f;
        }
        
        @Override
        public R apply(final Object[] a) throws Throwable {
            if (a.length != 8) {
                throw new IllegalArgumentException("Array of size 8 expected but got " + a.length);
            }
            return this.f.apply((T1)a[0], (T2)a[1], (T3)a[2], (T4)a[3], (T5)a[4], (T6)a[5], (T7)a[6], (T8)a[7]);
        }
    }
    
    static final class Array9Func<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> implements Function<Object[], R>
    {
        final Function9<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> f;
        
        Array9Func(final Function9<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> f) {
            this.f = f;
        }
        
        @Override
        public R apply(final Object[] a) throws Throwable {
            if (a.length != 9) {
                throw new IllegalArgumentException("Array of size 9 expected but got " + a.length);
            }
            return this.f.apply((T1)a[0], (T2)a[1], (T3)a[2], (T4)a[3], (T5)a[4], (T6)a[5], (T7)a[6], (T8)a[7], (T9)a[8]);
        }
    }
    
    static final class Identity implements Function<Object, Object>
    {
        @Override
        public Object apply(final Object v) {
            return v;
        }
        
        @Override
        public String toString() {
            return "IdentityFunction";
        }
    }
    
    static final class EmptyRunnable implements Runnable
    {
        @Override
        public void run() {
        }
        
        @Override
        public String toString() {
            return "EmptyRunnable";
        }
    }
    
    static final class EmptyAction implements Action
    {
        @Override
        public void run() {
        }
        
        @Override
        public String toString() {
            return "EmptyAction";
        }
    }
    
    static final class EmptyConsumer implements Consumer<Object>
    {
        @Override
        public void accept(final Object v) {
        }
        
        @Override
        public String toString() {
            return "EmptyConsumer";
        }
    }
    
    static final class ErrorConsumer implements Consumer<Throwable>
    {
        @Override
        public void accept(final Throwable error) {
            RxJavaPlugins.onError(error);
        }
    }
    
    static final class OnErrorMissingConsumer implements Consumer<Throwable>
    {
        @Override
        public void accept(final Throwable error) {
            RxJavaPlugins.onError(new OnErrorNotImplementedException(error));
        }
    }
    
    static final class EmptyLongConsumer implements LongConsumer
    {
        @Override
        public void accept(final long v) {
        }
    }
    
    static final class TruePredicate implements Predicate<Object>
    {
        @Override
        public boolean test(final Object o) {
            return true;
        }
    }
    
    static final class FalsePredicate implements Predicate<Object>
    {
        @Override
        public boolean test(final Object o) {
            return false;
        }
    }
    
    static final class NullProvider implements Supplier<Object>
    {
        @Override
        public Object get() {
            return null;
        }
    }
    
    static final class MaxRequestSubscription implements Consumer<Subscription>
    {
        @Override
        public void accept(final Subscription t) {
            t.request(Long.MAX_VALUE);
        }
    }
    
    public static class BoundedConsumer implements Consumer<Subscription>
    {
        final int bufferSize;
        
        BoundedConsumer(final int bufferSize) {
            this.bufferSize = bufferSize;
        }
        
        @Override
        public void accept(final Subscription s) {
            s.request(this.bufferSize);
        }
    }
}
