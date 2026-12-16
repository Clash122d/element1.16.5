// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.command.exception;

import org.enginehub.piston.exception.CommandException;

public interface ExceptionConverter
{
    void convert(final Throwable t) throws CommandException;
}
