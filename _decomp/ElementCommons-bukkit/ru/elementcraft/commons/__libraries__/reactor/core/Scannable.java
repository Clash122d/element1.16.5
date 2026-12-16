// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core;

import java.util.stream.StreamSupport;
import java.util.Spliterators;
import java.util.Iterator;
import java.util.function.Supplier;
import java.util.function.Function;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.LinkedList;
import ru.elementcraft.commons.__libraries__.reactor.util.function.Tuple2;
import java.util.List;
import java.util.Collections;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Collection;
import java.util.ArrayList;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.regex.Pattern;

@FunctionalInterface
public interface Scannable
{
    public static final Pattern OPERATOR_NAME_UNRELATED_WORDS_PATTERN = Pattern.compile("Parallel|Flux|Mono|Publisher|Subscriber|Fuseable|Operator|Conditional");
    
    default Scannable from(@Nullable final Object o) {
        if (o == null) {
            return Attr.NULL_SCAN;
        }
        if (o instanceof Scannable) {
            return (Scannable)o;
        }
        return Attr.UNAVAILABLE_SCAN;
    }
    
    default Stream<? extends Scannable> actuals() {
        return Attr.recurse(this, Attr.ACTUAL);
    }
    
    default Stream<? extends Scannable> inners() {
        return Stream.empty();
    }
    
    default boolean isScanAvailable() {
        return true;
    }
    
    default String name() {
        final String thisName = this.scan(Attr.NAME);
        if (thisName != null) {
            return thisName;
        }
        return this.parents().map(s -> s.scan(Attr.NAME)).filter(Objects::nonNull).findFirst().orElse(this.stepName());
    }
    
    default String stepName() {
        String name = this.getClass().getName();
        final int innerClassIndex = name.indexOf(36);
        if (innerClassIndex != -1) {
            name = name.substring(0, innerClassIndex);
        }
        final int stripPackageIndex = name.lastIndexOf(46);
        if (stripPackageIndex != -1) {
            name = name.substring(stripPackageIndex + 1);
        }
        final String stripped = Scannable.OPERATOR_NAME_UNRELATED_WORDS_PATTERN.matcher(name).replaceAll("");
        if (!stripped.isEmpty()) {
            return stripped.substring(0, 1).toLowerCase() + stripped.substring(1);
        }
        return stripped;
    }
    
    default Stream<String> steps() {
        final List<Scannable> chain = new ArrayList<Scannable>();
        chain.addAll(this.parents().collect((Collector<? super Scannable, ?, Collection<? extends Scannable>>)Collectors.toList()));
        Collections.reverse(chain);
        chain.add(this);
        chain.addAll(this.actuals().collect((Collector<? super Scannable, ?, Collection<? extends Scannable>>)Collectors.toList()));
        final List<String> chainNames = new ArrayList<String>(chain.size());
        for (int i = 0; i < chain.size(); ++i) {
            final Scannable step = chain.get(i);
            Scannable stepAfter = null;
            if (i < chain.size() - 1) {
                stepAfter = chain.get(i + 1);
            }
            if (stepAfter != null && stepAfter.scan(Attr.ACTUAL_METADATA)) {
                chainNames.add(stepAfter.stepName());
                ++i;
            }
            else {
                chainNames.add(step.stepName());
            }
        }
        return chainNames.stream();
    }
    
    default Stream<? extends Scannable> parents() {
        return Attr.recurse(this, Attr.PARENT);
    }
    
    @Nullable
    Object scanUnsafe(final Attr p0);
    
    @Nullable
    default <T> T scan(final Attr<T> key) {
        final T value = key.tryConvert(this.scanUnsafe(key));
        if (value == null) {
            return key.defaultValue();
        }
        return value;
    }
    
    default <T> T scanOrDefault(final Attr<T> key, final T defaultValue) {
        final T v = key.tryConvert(this.scanUnsafe(key));
        if (v == null) {
            return Objects.requireNonNull(defaultValue, "defaultValue");
        }
        return v;
    }
    
    default Stream<Tuple2<String, String>> tags() {
        final List<Scannable> sources = new LinkedList<Scannable>();
        for (Scannable aSource = this; aSource != null && aSource.isScanAvailable(); aSource = aSource.scan(Attr.PARENT)) {
            sources.add(0, aSource);
        }
        return sources.stream().flatMap(source -> source.scanOrDefault(Attr.TAGS, Stream.empty()));
    }
    
    default Map<String, String> tagsDeduplicated() {
        return this.tags().collect((Collector<? super Tuple2<String, String>, ?, Map<String, String>>)Collectors.toMap((Function<? super Tuple2<String, String>, ?>)Tuple2::getT1, (Function<? super Tuple2<String, String>, ?>)Tuple2::getT2, (s1, s2) -> s2, (Supplier<R>)LinkedHashMap::new));
    }
    
    public static class Attr<T>
    {
        public static final Attr<Scannable> ACTUAL;
        public static final Attr<Boolean> ACTUAL_METADATA;
        public static final Attr<Integer> BUFFERED;
        public static final Attr<Integer> CAPACITY;
        public static final Attr<Boolean> CANCELLED;
        public static final Attr<Boolean> DELAY_ERROR;
        public static final Attr<Throwable> ERROR;
        public static final Attr<Long> LARGE_BUFFERED;
        public static final Attr<String> NAME;
        public static final Attr<Scannable> PARENT;
        public static final Attr<Scannable> RUN_ON;
        public static final Attr<Integer> PREFETCH;
        public static final Attr<Long> REQUESTED_FROM_DOWNSTREAM;
        public static final Attr<Boolean> TERMINATED;
        public static final Attr<Stream<Tuple2<String, String>>> TAGS;
        public static final Attr<RunStyle> RUN_STYLE;
        public static final Attr<String> LIFTER;
        final T defaultValue;
        final Function<Object, ? extends T> safeConverter;
        static final Scannable UNAVAILABLE_SCAN;
        static final Scannable NULL_SCAN;
        
        @Nullable
        public T defaultValue() {
            return this.defaultValue;
        }
        
        boolean isConversionSafe() {
            return this.safeConverter != null;
        }
        
        @Nullable
        T tryConvert(@Nullable final Object o) {
            if (o == null) {
                return null;
            }
            if (this.safeConverter == null) {
                final T t = (T)o;
                return t;
            }
            return (T)this.safeConverter.apply(o);
        }
        
        protected Attr(@Nullable final T defaultValue) {
            this(defaultValue, null);
        }
        
        protected Attr(@Nullable final T defaultValue, @Nullable final Function<Object, ? extends T> safeConverter) {
            this.defaultValue = defaultValue;
            this.safeConverter = safeConverter;
        }
        
        static Stream<? extends Scannable> recurse(final Scannable _s, final Attr<Scannable> key) {
            final Scannable s = Scannable.from(_s.scan(key));
            if (!s.isScanAvailable()) {
                return Stream.empty();
            }
            return StreamSupport.stream(Spliterators.spliteratorUnknownSize((Iterator<? extends Scannable>)new Iterator<Scannable>() {
                Scannable c = s;
                
                @Override
                public boolean hasNext() {
                    return this.c != null && this.c.isScanAvailable();
                }
                
                @Override
                public Scannable next() {
                    final Scannable _c = this.c;
                    this.c = Scannable.from(this.c.scan((Attr<Object>)key));
                    return _c;
                }
            }, 0), false);
        }
        
        static {
            ACTUAL = new Attr<Scannable>(null, Scannable::from);
            ACTUAL_METADATA = new Attr<Boolean>(false);
            BUFFERED = new Attr<Integer>(0);
            CAPACITY = new Attr<Integer>(0);
            CANCELLED = new Attr<Boolean>(false);
            DELAY_ERROR = new Attr<Boolean>(false);
            ERROR = new Attr<Throwable>(null);
            LARGE_BUFFERED = new Attr<Long>(null);
            NAME = new Attr<String>(null);
            PARENT = new Attr<Scannable>(null, Scannable::from);
            RUN_ON = new Attr<Scannable>(null, Scannable::from);
            PREFETCH = new Attr<Integer>(0);
            REQUESTED_FROM_DOWNSTREAM = new Attr<Long>(0L);
            TERMINATED = new Attr<Boolean>(false);
            TAGS = new Attr<Stream<Tuple2<String, String>>>(null);
            RUN_STYLE = new Attr<RunStyle>(RunStyle.UNKNOWN);
            LIFTER = new Attr<String>(null);
            UNAVAILABLE_SCAN = new Scannable() {
                @Override
                public Object scanUnsafe(final Attr key) {
                    return null;
                }
                
                @Override
                public boolean isScanAvailable() {
                    return false;
                }
                
                @Override
                public String toString() {
                    return "UNAVAILABLE_SCAN";
                }
                
                @Override
                public String stepName() {
                    return "UNAVAILABLE_SCAN";
                }
            };
            NULL_SCAN = new Scannable() {
                @Override
                public Object scanUnsafe(final Attr key) {
                    return null;
                }
                
                @Override
                public boolean isScanAvailable() {
                    return false;
                }
                
                @Override
                public String toString() {
                    return "NULL_SCAN";
                }
                
                @Override
                public String stepName() {
                    return "NULL_SCAN";
                }
            };
        }
        
        public enum RunStyle
        {
            UNKNOWN, 
            ASYNC, 
            SYNC;
        }
    }
}
