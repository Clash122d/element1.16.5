// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text3;

import java.util.function.Consumer;
import net.kyori.minecraft.Key;

public interface StorageNbtComponent extends NbtComponent<StorageNbtComponent, Builder>, ScopedComponent<StorageNbtComponent>
{
    default Builder builder() {
        return new StorageNbtComponentImpl.BuilderImpl();
    }
    
    default StorageNbtComponent of(final String nbtPath, final Key storage) {
        return ((ComponentBuilder<StorageNbtComponent, B>)((NbtComponentBuilder<C, Builder>)builder()).nbtPath(nbtPath).storage(storage)).build();
    }
    
    default StorageNbtComponent make(final Consumer<? super Builder> consumer) {
        final Builder builder = builder();
        return AbstractComponentBuilder.configureAndBuild(builder, consumer);
    }
    
    Key storage();
    
    StorageNbtComponent storage(final Key storage);
    
    public interface Builder extends NbtComponentBuilder<StorageNbtComponent, Builder>
    {
        Builder storage(final Key storage);
    }
}
