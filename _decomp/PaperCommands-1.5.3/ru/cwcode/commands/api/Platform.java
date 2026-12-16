// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.api;

import ru.cwcode.cwutils.logger.Logger;
import ru.cwcode.commands.Command;

public abstract class Platform
{
    public abstract void registerCommand(final Command p0);
    
    public abstract Logger getLogger();
    
    public abstract void handleExecutionException(final Exception p0, final Command p1, final Sender p2);
}
