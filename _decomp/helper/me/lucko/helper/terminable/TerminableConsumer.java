// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.terminable;

import me.lucko.helper.terminable.module.TerminableModule;
import javax.annotation.Nonnull;

@FunctionalInterface
public interface TerminableConsumer
{
    @Nonnull
     <T extends AutoCloseable> T bind(@Nonnull final T p0);
    
    @Nonnull
    default <T extends TerminableModule> T bindModule(@Nonnull final T module) {
        module.setup(this);
        return module;
    }
}
