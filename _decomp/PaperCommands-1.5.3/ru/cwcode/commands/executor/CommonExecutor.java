// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.executor;

import java.util.Optional;
import net.kyori.adventure.audience.Audience;

public abstract class CommonExecutor extends AbstractExecutor
{
    @Override
    public void handleError(final Exception exception) {
        exception.printStackTrace();
    }
    
    @Override
    protected Audience sender() {
        return this.sender.getAudience();
    }
    
    @Override
    protected Optional<? extends Audience> argP(final int index) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
