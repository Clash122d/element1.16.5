// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.util.function.Tuple2;
import java.util.List;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class MonoNameFuseable<T> extends InternalMonoOperator<T, T> implements Fuseable
{
    final String name;
    final List<Tuple2<String, String>> tagsWithDuplicates;
    
    MonoNameFuseable(final Mono<? extends T> source, @Nullable final String name, @Nullable final List<Tuple2<String, String>> tags) {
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
