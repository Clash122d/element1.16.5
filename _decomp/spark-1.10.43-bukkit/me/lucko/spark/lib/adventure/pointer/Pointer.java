// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.adventure.pointer;

import me.lucko.spark.lib.adventure.examination.ExaminableProperty;
import java.util.stream.Stream;
import me.lucko.spark.lib.adventure.key.Key;
import org.jetbrains.annotations.NotNull;
import me.lucko.spark.lib.adventure.examination.Examinable;

public interface Pointer<V> extends Examinable
{
    @NotNull
    default <V> Pointer<V> pointer(@NotNull final Class<V> type, @NotNull final Key key) {
        return new PointerImpl<V>(type, key);
    }
    
    @NotNull
    Class<V> type();
    
    @NotNull
    Key key();
    
    @NotNull
    default Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of((ExaminableProperty[])new ExaminableProperty[] { ExaminableProperty.of("type", this.type()), ExaminableProperty.of("key", this.key()) });
    }
}
