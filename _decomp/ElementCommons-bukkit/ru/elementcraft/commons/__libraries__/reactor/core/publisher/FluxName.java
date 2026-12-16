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

final class FluxName<T> extends InternalFluxOperator<T, T>
{
    final String name;
    final List<Tuple2<String, String>> tagsWithDuplicates;
    
    static <T> Flux<T> createOrAppend(final Flux<T> source, final String name) {
        Objects.requireNonNull(name, "name");
        if (source instanceof FluxName) {
            final FluxName<T> s = (FluxName)source;
            return (Flux<T>)new FluxName(s.source, name, s.tagsWithDuplicates);
        }
        if (source instanceof FluxNameFuseable) {
            final FluxNameFuseable<T> s2 = (FluxNameFuseable)source;
            return (Flux<T>)new FluxNameFuseable(s2.source, name, s2.tagsWithDuplicates);
        }
        if (source instanceof Fuseable) {
            return (Flux<T>)new FluxNameFuseable(source, name, null);
        }
        return (Flux<T>)new FluxName(source, name, null);
    }
    
    static <T> Flux<T> createOrAppend(final Flux<T> source, final String tagName, final String tagValue) {
        Objects.requireNonNull(tagName, "tagName");
        Objects.requireNonNull(tagValue, "tagValue");
        final Tuple2<String, String> newTag = Tuples.of(tagName, tagValue);
        if (source instanceof FluxName) {
            final FluxName<T> s = (FluxName)source;
            List<Tuple2<String, String>> tags;
            if (s.tagsWithDuplicates != null) {
                tags = new LinkedList<Tuple2<String, String>>(s.tagsWithDuplicates);
                tags.add(newTag);
            }
            else {
                tags = Collections.singletonList(newTag);
            }
            return (Flux<T>)new FluxName(s.source, s.name, tags);
        }
        if (source instanceof FluxNameFuseable) {
            final FluxNameFuseable<T> s2 = (FluxNameFuseable)source;
            List<Tuple2<String, String>> tags;
            if (s2.tagsWithDuplicates != null) {
                tags = new LinkedList<Tuple2<String, String>>(s2.tagsWithDuplicates);
                tags.add(newTag);
            }
            else {
                tags = Collections.singletonList(newTag);
            }
            return (Flux<T>)new FluxNameFuseable(s2.source, s2.name, tags);
        }
        if (source instanceof Fuseable) {
            return (Flux<T>)new FluxNameFuseable(source, null, Collections.singletonList(newTag));
        }
        return (Flux<T>)new FluxName(source, null, Collections.singletonList(newTag));
    }
    
    FluxName(final Flux<? extends T> source, @Nullable final String name, @Nullable final List<Tuple2<String, String>> tags) {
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
