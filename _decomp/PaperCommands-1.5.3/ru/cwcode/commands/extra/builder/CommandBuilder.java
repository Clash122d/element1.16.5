// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.extra.builder;

import ru.cwcode.commands.Command;
import ru.cwcode.commands.extra.RepositoryAccessor;
import ru.cwcode.commands.api.Sender;

public abstract class CommandBuilder<E, K, S extends Sender>
{
    protected RepositoryAccessor<E, K, S> repositoryAccessor;
    
    public CommandBuilder(final RepositoryAccessor<E, K, S> repositoryAccessor) {
        this.repositoryAccessor = repositoryAccessor;
    }
    
    public abstract void register(final Command p0);
}
