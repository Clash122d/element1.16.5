// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston;

import org.enginehub.piston.exception.CommandExecutionException;
import org.enginehub.piston.exception.CommandException;
import org.enginehub.piston.suggestion.Suggestion;
import com.google.common.collect.ImmutableSet;
import java.util.List;
import org.enginehub.piston.inject.InjectedValueAccess;
import java.util.Optional;
import java.util.stream.Stream;
import org.enginehub.piston.converter.ArgumentConverterAccess;
import java.util.function.Consumer;
import org.enginehub.piston.converter.ArgumentConverterStore;

public interface CommandManager extends ArgumentConverterStore
{
    Command.Builder newCommand(final String p0);
    
    void register(final Command p0);
    
    default void register(final String name, final Consumer<Command.Builder> registrationProcess) {
        final Command.Builder builder = this.newCommand(name);
        registrationProcess.accept(builder);
        this.register(builder.build());
    }
    
    default void registerManager(final CommandManager manager) {
        manager.getAllCommands().forEach(this::register);
        this.registerConverters(manager);
    }
    
    Stream<Command> getAllCommands();
    
    default boolean containsCommand(final String name) {
        return this.getCommand(name).isPresent();
    }
    
    Optional<Command> getCommand(final String p0);
    
    ImmutableSet<Suggestion> getSuggestions(final InjectedValueAccess p0, final List<String> p1);
    
    CommandParseResult parse(final InjectedValueAccess p0, final List<String> p1);
    
    default int execute(final InjectedValueAccess context, final List<String> args) {
        final CommandParseResult parse = this.parse(context, args);
        try {
            return parse.getPrimaryCommand().getAction().run(parse.getParameters());
        }
        catch (final CommandException e) {
            throw e;
        }
        catch (final Exception e2) {
            throw new CommandExecutionException(e2, parse.getExecutionPath());
        }
    }
}
