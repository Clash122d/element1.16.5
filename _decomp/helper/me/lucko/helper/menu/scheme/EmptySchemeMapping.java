// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.menu.scheme;

import javax.annotation.Nonnull;
import me.lucko.helper.menu.Item;
import java.util.Optional;

final class EmptySchemeMapping implements SchemeMapping
{
    @Nonnull
    @Override
    public Optional<Item> get(final int key) {
        return Optional.empty();
    }
    
    @Override
    public Item getNullable(final int key) {
        return null;
    }
    
    @Override
    public boolean hasMappingFor(final int key) {
        return false;
    }
    
    @Nonnull
    @Override
    public SchemeMapping copy() {
        return this;
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj == this;
    }
}
