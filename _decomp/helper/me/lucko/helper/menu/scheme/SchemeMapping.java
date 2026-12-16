// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.menu.scheme;

import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import me.lucko.helper.menu.Item;
import java.util.Optional;

public interface SchemeMapping
{
    @Nonnull
    default Optional<Item> get(final int key) {
        return Optional.ofNullable(this.getNullable(key));
    }
    
    @Nullable
    Item getNullable(final int p0);
    
    boolean hasMappingFor(final int p0);
    
    @Nonnull
    SchemeMapping copy();
}
