// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std.stream;

import ru.elementcraft.commons.__libraries__.panda_std.Option;
import java.util.function.Consumer;
import org.jetbrains.annotations.Nullable;
import java.util.function.Predicate;
import java.util.Spliterator;

final class TakeWhileSpliterator<T> implements Spliterator<T>
{
    private final Spliterator<T> source;
    private final Predicate<T> condition;
    private boolean conditionHolds;
    @Nullable
    private T holdValue;
    
    TakeWhileSpliterator(final Spliterator<T> source, final Predicate<T> condition) {
        this.source = source;
        this.condition = condition;
        this.conditionHolds = true;
    }
    
    @Override
    public boolean tryAdvance(final Consumer<? super T> action) {
        return this.conditionHolds && this.source.tryAdvance(element -> {
            if (this.condition.test((T)element)) {
                action.accept(element);
            }
            else {
                this.conditionHolds = false;
                this.holdValue = (T)element;
            }
        });
    }
    
    @Override
    public Spliterator<T> trySplit() {
        return null;
    }
    
    @Override
    public long estimateSize() {
        return 0L;
    }
    
    @Override
    public int characteristics() {
        return 0;
    }
    
    public Option<T> getHoldValue() {
        return Option.of(this.holdValue);
    }
}
