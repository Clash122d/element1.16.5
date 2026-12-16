// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.text;

import lonelibs.net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import lonelibs.org.jetbrains.annotations.Contract;
import lonelibs.org.jetbrains.annotations.NotNull;
import lonelibs.net.kyori.adventure.key.Key;

public interface StorageNBTComponent extends NBTComponent<StorageNBTComponent, Builder>, ScopedComponent<StorageNBTComponent>
{
    @NotNull
    Key storage();
    
    @Contract(pure = true)
    @NotNull
    StorageNBTComponent storage(@NotNull final Key storage);
    
    @NotNull
    default Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.concat((Stream<? extends ExaminableProperty>)Stream.of(ExaminableProperty.of("storage", this.storage())), super.examinableProperties());
    }
    
    public interface Builder extends NBTComponentBuilder<StorageNBTComponent, Builder>
    {
        @Contract("_ -> this")
        @NotNull
        Builder storage(@NotNull final Key storage);
    }
}
