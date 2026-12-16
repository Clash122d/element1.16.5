// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.command.argument;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.Optional;
import me.lucko.helper.utils.annotation.NonnullByDefault;

@NonnullByDefault
public class SimpleArgument implements Argument
{
    protected final int index;
    protected final Optional<String> value;
    
    public SimpleArgument(final int index, @Nullable final String value) {
        this.index = index;
        this.value = Optional.ofNullable(value);
    }
    
    @Override
    public int index() {
        return this.index;
    }
    
    @Nonnull
    @Override
    public Optional<String> value() {
        return this.value;
    }
    
    @Override
    public boolean isPresent() {
        return this.value.isPresent();
    }
}
