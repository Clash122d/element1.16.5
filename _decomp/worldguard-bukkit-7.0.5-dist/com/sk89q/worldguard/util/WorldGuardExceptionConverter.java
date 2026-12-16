// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util;

import com.sk89q.worldedit.util.auth.AuthorizationException;
import com.sk89q.worldguard.protection.util.UnresolvedNamesException;
import com.sk89q.worldedit.WorldEditException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.protection.managers.storage.StorageException;
import com.sk89q.worldedit.util.formatting.component.InvalidComponentException;
import com.sk89q.worldedit.internal.command.exception.ExceptionMatch;
import java.util.regex.Matcher;
import com.sk89q.minecraft.util.commands.CommandException;
import java.util.regex.Pattern;
import com.sk89q.worldedit.internal.command.exception.ExceptionConverterHelper;

public class WorldGuardExceptionConverter extends ExceptionConverterHelper
{
    private static final Pattern numberFormat;
    
    private CommandException newCommandException(final String message, final Throwable cause) {
        return new CommandException(message, cause);
    }
    
    @ExceptionMatch
    public void convert(final NumberFormatException e) throws CommandException {
        final Matcher matcher = WorldGuardExceptionConverter.numberFormat.matcher(e.getMessage());
        if (matcher.matches()) {
            throw this.newCommandException("Number expected; string \"" + matcher.group(1) + "\" given.", e);
        }
        throw this.newCommandException("Number expected; string given.", e);
    }
    
    @ExceptionMatch
    public void convert(final InvalidComponentException e) throws CommandException {
        throw this.newCommandException(e.getMessage(), (Throwable)e);
    }
    
    @ExceptionMatch
    public void convert(final StorageException e) throws CommandException {
        WorldGuard.logger.log(Level.WARNING, "Error loading/saving regions", e);
        throw this.newCommandException("Region data could not be loaded/saved: " + e.getMessage(), e);
    }
    
    @ExceptionMatch
    public void convert(final RejectedExecutionException e) throws CommandException {
        throw this.newCommandException("There are currently too many tasks queued to add yours. Use /wg running to list queued and running tasks.", e);
    }
    
    @ExceptionMatch
    public void convert(final CancellationException e) throws CommandException {
        throw this.newCommandException("Task was cancelled.", e);
    }
    
    @ExceptionMatch
    public void convert(final InterruptedException e) throws CommandException {
        throw this.newCommandException("Task was interrupted.", e);
    }
    
    @ExceptionMatch
    public void convert(final WorldEditException e) throws CommandException {
        throw this.newCommandException(e.getMessage(), (Throwable)e);
    }
    
    @ExceptionMatch
    public void convert(final UnresolvedNamesException e) throws CommandException {
        throw this.newCommandException(e.getMessage(), e);
    }
    
    @ExceptionMatch
    public void convert(final AuthorizationException e) throws CommandException {
        throw this.newCommandException("\u0423 \u0432\u0430\u0441 \u043d\u0435\u0442 \u043d\u0430 \u044d\u0442\u043e \u0440\u0430\u0437\u0440\u0435\u0448\u0435\u043d\u0438\u044f.", (Throwable)e);
    }
    
    static {
        numberFormat = Pattern.compile("^For input string: \"(.*)\"$");
    }
}
