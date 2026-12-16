// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.pointer;

import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import net.kyori.adventure.key.Key;
import net.william278.husksync.libraries.annotations.NotNull;
import net.kyori.examination.Examinable;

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
