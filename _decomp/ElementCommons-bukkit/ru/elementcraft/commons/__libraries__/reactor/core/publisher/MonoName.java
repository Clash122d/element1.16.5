// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Collections;
import java.util.Collection;
import java.util.LinkedList;
import ru.elementcraft.commons.__libraries__.reactor.util.function.Tuples;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.function.Tuple2;
import java.util.List;

final class MonoName<T> extends InternalMonoOperator<T, T>
{
    final String name;
    final List<Tuple2<String, String>> tagsWithDuplicates;
    
    static <T> Mono<T> createOrAppend(final Mono<T> source, final String name) {
        Objects.requireNonNull(name, "name");
        if (source instanceof MonoName) {
            final MonoName<T> s = (MonoName)source;
            return (Mono<T>)new MonoName(s.source, name, s.tagsWithDuplicates);
        }
        if (source instanceof MonoNameFuseable) {
            final MonoNameFuseable<T> s2 = (MonoNameFuseable)source;
            return (Mono<T>)new MonoNameFuseable(s2.source, name, s2.tagsWithDuplicates);
        }
        if (source instanceof Fuseable) {
            return (Mono<T>)new MonoNameFuseable(source, name, null);
        }
        return (Mono<T>)new MonoName(source, name, null);
    }
    
    static <T> Mono<T> createOrAppend(final Mono<T> source, final String tagName, final String tagValue) {
        Objects.requireNonNull(tagName, "tagName");
        Objects.requireNonNull(tagValue, "tagValue");
        final Tuple2<String, String> newTag = Tuples.of(tagName, tagValue);
        if (source instanceof MonoName) {
            final MonoName<T> s = (MonoName)source;
            List<Tuple2<String, String>> tags;
            if (s.tagsWithDuplicates != null) {
                tags = new LinkedList<Tuple2<String, String>>(s.tagsWithDuplicates);
                tags.add(newTag);
            }
            else {
                tags = Collections.singletonList(newTag);
            }
            return (Mono<T>)new MonoName(s.source, s.name, tags);
        }
        if (source instanceof MonoNameFuseable) {
            final MonoNameFuseable<T> s2 = (MonoNameFuseable)source;
            List<Tuple2<String, String>> tags;
            if (s2.tagsWithDuplicates != null) {
                tags = new LinkedList<Tuple2<String, String>>(s2.tagsWithDuplicates);
                tags.add(newTag);
            }
            else {
                tags = Collections.singletonList(newTag);
            }
            return (Mono<T>)new MonoNameFuseable(s2.source, s2.name, tags);
        }
        if (source instanceof Fuseable) {
            return (Mono<T>)new MonoNameFuseable(source, null, Collections.singletonList(newTag));
        }
        return (Mono<T>)new MonoName(source, null, Collections.singletonList(newTag));
    }
    
    MonoName(final Mono<? extends T> source, @Nullable final String name, @Nullable final List<Tuple2<String, String>> tags) {
        super(source);
        this.name = name;
        this.tagsWithDuplicates = tags;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        return actual;
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.NAME) {
            return this.name;
        }
        if (key == Scannable.Attr.TAGS && this.tagsWithDuplicates != null) {
            return this.tagsWithDuplicates.stream();
        }
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}
