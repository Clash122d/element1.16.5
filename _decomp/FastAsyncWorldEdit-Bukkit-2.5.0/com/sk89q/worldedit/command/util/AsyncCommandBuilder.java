// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.util;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.fastasyncworldedit.core.configuration.Caption;
import com.google.common.base.Strings;
import org.enginehub.piston.Command;
import org.enginehub.piston.exception.CommandExecutionException;
import com.google.common.collect.ImmutableList;
import com.sk89q.minecraft.util.commands.CommandException;
import com.sk89q.worldedit.util.task.Task;
import com.sk89q.worldedit.util.task.FutureForwardingTask;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.sk89q.worldedit.util.formatting.component.ErrorFormat;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.internal.command.exception.ExceptionConverter;
import java.util.function.Consumer;
import com.sk89q.worldedit.util.formatting.text.Component;
import javax.annotation.Nullable;
import com.sk89q.worldedit.util.task.Supervisor;
import com.sk89q.worldedit.extension.platform.Actor;
import java.util.concurrent.Callable;
import org.apache.logging.log4j.Logger;

public final class AsyncCommandBuilder<T>
{
    private static final Logger LOGGER;
    private final Callable<T> callable;
    private final Actor sender;
    @Nullable
    private Supervisor supervisor;
    @Nullable
    private String description;
    @Nullable
    private Component delayMessage;
    @Nullable
    private Component workingMessage;
    @Nullable
    private Component successMessage;
    @Nullable
    private Consumer<T> consumer;
    @Nullable
    private Component failureMessage;
    @Nullable
    private ExceptionConverter exceptionConverter;
    
    private AsyncCommandBuilder(final Callable<T> callable, final Actor sender) {
        Preconditions.checkNotNull((Object)callable);
        Preconditions.checkNotNull((Object)sender);
        this.callable = callable;
        this.sender = sender;
    }
    
    public static <T> AsyncCommandBuilder<T> wrap(final Callable<T> callable, final Actor sender) {
        return new AsyncCommandBuilder<T>(callable, sender);
    }
    
    public AsyncCommandBuilder<T> registerWithSupervisor(final Supervisor supervisor, final String description) {
        this.supervisor = (Supervisor)Preconditions.checkNotNull((Object)supervisor);
        this.description = (String)Preconditions.checkNotNull((Object)description);
        return this;
    }
    
    @Deprecated
    public AsyncCommandBuilder<T> sendMessageAfterDelay(final String message) {
        return this.sendMessageAfterDelay(TextComponent.of((String)Preconditions.checkNotNull((Object)message)));
    }
    
    @Deprecated
    public AsyncCommandBuilder<T> sendMessageAfterDelay(final Component message) {
        return this.setDelayMessage(message);
    }
    
    public AsyncCommandBuilder<T> setDelayMessage(final Component message) {
        this.delayMessage = (Component)Preconditions.checkNotNull((Object)message);
        return this;
    }
    
    public AsyncCommandBuilder<T> setWorkingMessage(final Component message) {
        Preconditions.checkNotNull((Object)this.delayMessage, (Object)"Must have a delay message if using a working message");
        this.workingMessage = (Component)Preconditions.checkNotNull((Object)message);
        return this;
    }
    
    public AsyncCommandBuilder<T> onSuccess(@Nullable final Component message, @Nullable final Consumer<T> consumer) {
        Preconditions.checkArgument(message != null || consumer != null, (Object)"Can't have null message AND consumer");
        this.successMessage = message;
        this.consumer = consumer;
        return this;
    }
    
    public AsyncCommandBuilder<T> onSuccess(@Nullable final String message, @Nullable final Consumer<T> consumer) {
        Preconditions.checkArgument(message != null || consumer != null, (Object)"Can't have null message AND consumer");
        this.successMessage = ((message == null) ? null : TextComponent.of(message, TextColor.LIGHT_PURPLE));
        this.consumer = consumer;
        return this;
    }
    
    public AsyncCommandBuilder<T> onFailure(@Nullable final Component message, @Nullable final ExceptionConverter exceptionConverter) {
        Preconditions.checkArgument(message != null || exceptionConverter != null, (Object)"Can't have null message AND exceptionConverter");
        this.failureMessage = message;
        this.exceptionConverter = exceptionConverter;
        return this;
    }
    
    public AsyncCommandBuilder<T> onFailure(@Nullable final String message, @Nullable final ExceptionConverter exceptionConverter) {
        Preconditions.checkArgument(message != null || exceptionConverter != null, (Object)"Can't have null message AND exceptionConverter");
        this.failureMessage = ((message == null) ? null : ErrorFormat.wrap(message));
        this.exceptionConverter = exceptionConverter;
        return this;
    }
    
    public ListenableFuture<T> buildAndExec(final ListeningExecutorService executor) {
        final ListenableFuture<T> future = (ListenableFuture<T>)((ListeningExecutorService)Preconditions.checkNotNull((Object)executor)).submit((Callable)this::runTask);
        if (this.delayMessage != null) {
            FutureProgressListener.addProgressListener(future, this.sender, this.delayMessage);
        }
        if (this.supervisor != null && this.description != null) {
            this.supervisor.monitor(FutureForwardingTask.create(future, this.description, this.sender));
        }
        return future;
    }
    
    private T runTask() {
        T result = null;
        try {
            result = this.callable.call();
            if (this.consumer != null) {
                this.consumer.accept(result);
            }
            if (this.successMessage != null) {
                this.sender.print(this.successMessage);
            }
        }
        catch (final Throwable orig) {
            final Component failure = (this.failureMessage != null) ? this.failureMessage : TextComponent.of("An error occurred");
            try {
                if (this.exceptionConverter != null) {
                    try {
                        if (orig instanceof CommandException) {
                            throw new CommandExecutionException(orig, (ImmutableList<Command>)ImmutableList.of());
                        }
                        this.exceptionConverter.convert(orig);
                        throw orig;
                    }
                    catch (final org.enginehub.piston.exception.CommandException converted) {
                        Component message = this.tryExtractOldCommandException(converted);
                        if (message == null) {
                            if (Strings.isNullOrEmpty(converted.getMessage())) {
                                message = Caption.of("worldedit.error.unknown", new Object[0]);
                            }
                            else {
                                message = converted.getRichMessage();
                            }
                        }
                        this.sender.print(failure.append(TextComponent.of(": ")).append(message));
                        return result;
                    }
                    throw orig;
                }
                throw orig;
            }
            catch (final Throwable unknown) {
                this.sender.print(failure.append(Caption.of("worldedit.command.error.report", new Object[0])));
                AsyncCommandBuilder.LOGGER.error("Uncaught exception occurred in task: " + this.description, orig);
            }
        }
        return result;
    }
    
    private Component tryExtractOldCommandException(final org.enginehub.piston.exception.CommandException converted) {
        Component message = null;
        if (converted instanceof CommandExecutionException) {
            Throwable parentCause = converted;
            while ((parentCause = parentCause.getCause()) != null) {
                if (parentCause instanceof CommandException) {
                    final String msg = parentCause.getMessage();
                    if (!Strings.isNullOrEmpty(msg)) {
                        message = TextComponent.of(msg);
                        break;
                    }
                    break;
                }
            }
        }
        return message;
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
