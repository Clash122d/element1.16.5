// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Collections;
import java.util.Collection;
import java.util.LinkedList;
import ru.elementcraft.commons.__libraries__.reactor.util.function.Tuples;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.function.Tuple2;
import java.util.List;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class ParallelFluxName<T> extends ParallelFlux<T> implements Scannable
{
    final ParallelFlux<T> source;
    final String name;
    final List<Tuple2<String, String>> tagsWithDuplicates;
    
    static <T> ParallelFlux<T> createOrAppend(final ParallelFlux<T> source, final String name) {
        Objects.requireNonNull(name, "name");
        if (source instanceof ParallelFluxName) {
            final ParallelFluxName<T> s = (ParallelFluxName)source;
            return new ParallelFluxName<T>(s.source, name, s.tagsWithDuplicates);
        }
        return new ParallelFluxName<T>(source, name, null);
    }
    
    static <T> ParallelFlux<T> createOrAppend(final ParallelFlux<T> source, final String tagName, final String tagValue) {
        Objects.requireNonNull(tagName, "tagName");
        Objects.requireNonNull(tagValue, "tagValue");
        final Tuple2<String, String> newTag = Tuples.of(tagName, tagValue);
        if (source instanceof ParallelFluxName) {
            final ParallelFluxName<T> s = (ParallelFluxName)source;
            List<Tuple2<String, String>> tags;
            if (s.tagsWithDuplicates != null) {
                tags = new LinkedList<Tuple2<String, String>>(s.tagsWithDuplicates);
                tags.add(newTag);
            }
            else {
                tags = Collections.singletonList(newTag);
            }
            return new ParallelFluxName<T>(s.source, s.name, tags);
        }
        return new ParallelFluxName<T>(source, null, Collections.singletonList(newTag));
    }
    
    ParallelFluxName(final ParallelFlux<T> source, @Nullable final String name, @Nullable final List<Tuple2<String, String>> tags) {
        this.source = ParallelFlux.from(source);
        this.name = name;
        this.tagsWithDuplicates = tags;
    }
    
    @Override
    public int getPrefetch() {
        return this.source.getPrefetch();
    }
    
    @Override
    public int parallelism() {
        return this.source.parallelism();
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.NAME) {
            return this.name;
        }
        if (key == Attr.TAGS && this.tagsWithDuplicates != null) {
            return this.tagsWithDuplicates.stream();
        }
        if (key == Attr.PARENT) {
            return this.source;
        }
        if (key == Attr.PREFETCH) {
            return this.getPrefetch();
        }
        if (key == Attr.RUN_STYLE) {
            return Attr.RunStyle.SYNC;
        }
        if (key == InternalProducerAttr.INSTANCE) {
            return true;
        }
        return null;
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T>[] subscribers) {
        this.source.subscribe(subscribers);
    }
}
