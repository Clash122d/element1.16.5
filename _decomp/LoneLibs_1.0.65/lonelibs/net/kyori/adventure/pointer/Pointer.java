// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.pointer;

import lonelibs.net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import lonelibs.net.kyori.adventure.key.Key;
import lonelibs.org.jetbrains.annotations.NotNull;
import lonelibs.net.kyori.examination.Examinable;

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
