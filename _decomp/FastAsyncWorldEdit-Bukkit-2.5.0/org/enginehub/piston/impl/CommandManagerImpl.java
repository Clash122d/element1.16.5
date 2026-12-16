// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.impl;

import org.enginehub.piston.part.CommandPart;
import org.enginehub.piston.CommandMetadata;
import org.enginehub.piston.converter.ArgumentConverterAccess;
import org.enginehub.piston.inject.MemoizingValueAccess;
import org.enginehub.piston.exception.NoSuchCommandException;
import java.util.function.Predicate;
import java.util.function.Function;
import org.enginehub.piston.converter.SuggestionHelper;
import org.enginehub.piston.CommandParseResult;
import java.util.Iterator;
import com.google.common.base.Preconditions;
import org.enginehub.piston.exception.UsageException;
import org.enginehub.piston.suggestion.Suggestion;
import java.util.List;
import org.enginehub.piston.inject.InjectedValueAccess;
import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import java.util.Optional;
import org.enginehub.piston.part.SubCommandPart;
import java.util.Set;
import java.util.HashSet;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.reflect.TypeToken;
import com.google.common.collect.ImmutableList;
import org.enginehub.piston.converter.ArgumentConverters;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.enginehub.piston.converter.ArgumentConverter;
import org.enginehub.piston.inject.Key;
import org.enginehub.piston.Command;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import org.enginehub.piston.CommandManager;

public class CommandManagerImpl implements CommandManager
{
    private final ReadWriteLock lock;
    private final Map<String, Command> commands;
    private final Map<Key<?>, ArgumentConverter<?>> converters;
    private final CommandInfoCache commandInfoCache;
    
    public CommandManagerImpl() {
        this.lock = new ReentrantReadWriteLock();
        this.commands = new HashMap<String, Command>();
        this.converters = new HashMap<Key<?>, ArgumentConverter<?>>();
        this.commandInfoCache = new CommandInfoCache();
        this.registerConverter((Key<String>)Key.of((Class<T>)String.class), ArgumentConverters.forString());
        for (final Class<Object> fake : ImmutableList.of((Object)Byte.class, (Object)Short.class, (Object)Integer.class, (Object)Long.class, (Object)Float.class, (Object)Double.class, (Object)Character.class, (Object)Boolean.class)) {
            final Class<?> wrapperType = fake;
            this.registerConverter((Key<Object>)Key.of((Class<T>)fake), (ArgumentConverter<Object>)ArgumentConverters.get((com.google.common.reflect.TypeToken<T>)TypeToken.of((Class)fake)));
        }
    }
    
    @Override
    public Command.Builder newCommand(final String name) {
        return CommandImpl.builder(name);
    }
    
    @Override
    public void register(final Command command) {
        this.validateAndCache(command, new HashSet<Command>());
        this.lock.writeLock().lock();
        try {
            this.registerIfAvailable(command.getName(), command);
            for (final String alias : command.getAliases()) {
                this.registerIfAvailable(alias, command);
            }
        }
        finally {
            this.lock.writeLock().unlock();
        }
    }
    
    private void validateAndCache(final Command command, final Set<Command> seen) {
        if (!seen.add(command)) {
            throw new IllegalStateException("Self-referential command");
        }
        this.commandInfoCache.getInfo(command);
        command.getParts().stream().filter(p -> p instanceof SubCommandPart).flatMap(p -> ((SubCommandPart)p).getCommands().stream()).forEach(c -> this.validateAndCache(c, seen));
    }
    
    private void registerIfAvailable(final String name, final Command command) {
        final Command existing = this.commands.put(name, command);
        if (existing != null) {
            this.commands.put(name, existing);
            throw new IllegalArgumentException("A command is already registered under " + name + "; existing=" + existing + ",rejected=" + command);
        }
    }
    
    @Override
    public <T> void registerConverter(final Key<T> key, final ArgumentConverter<T> converter) {
        this.lock.writeLock().lock();
        try {
            this.converters.put(key, converter);
        }
        finally {
            this.lock.writeLock().unlock();
        }
    }
    
    @Override
    public Set<Key<?>> keySet() {
        this.lock.readLock().lock();
        try {
            return this.converters.keySet();
        }
        finally {
            this.lock.readLock().unlock();
        }
    }
    
    @Override
    public <T> Optional<ArgumentConverter<T>> getConverter(final Key<T> key) {
        final ArgumentConverter<T> converter = (ArgumentConverter<T>)this.getArgumentConverter(key);
        return Optional.ofNullable(converter);
    }
    
    @Nullable
    private <T> ArgumentConverter<?> getArgumentConverter(final Key<T> key) {
        this.lock.readLock().lock();
        try {
            return this.converters.get(key);
        }
        finally {
            this.lock.readLock().unlock();
        }
    }
    
    @Override
    public Stream<Command> getAllCommands() {
        this.lock.readLock().lock();
        ImmutableSet<Command> allCommands;
        try {
            allCommands = (ImmutableSet<Command>)ImmutableSet.copyOf((Collection)this.commands.values());
        }
        finally {
            this.lock.readLock().unlock();
        }
        return allCommands.stream();
    }
    
    @Override
    public Optional<Command> getCommand(final String name) {
        this.lock.readLock().lock();
        try {
            return Optional.ofNullable(this.commands.get(name));
        }
        finally {
            this.lock.readLock().unlock();
        }
    }
    
    @Override
    public ImmutableSet<Suggestion> getSuggestions(final InjectedValueAccess context, final List<String> args) {
        this.lock.readLock().lock();
        Command command;
        CommandParseResult parseResult;
        try {
            final String name = args.get(0);
            command = this.commands.get(name);
            if (command == null) {
                return this.suggestCommands(context, name);
            }
            try {
                parseResult = this.parse(context, args);
            }
            catch (final UsageException e) {
                parseResult = e.getCommandParseResult();
            }
        }
        finally {
            this.lock.readLock().unlock();
        }
        final List<String> reconstructedArguments = parseResult.getOriginalArguments();
        Preconditions.checkState(reconstructedArguments.size() <= args.size(), (Object)"Reconstructed arguments list bigger than original args list");
        return (ImmutableSet<Suggestion>)ImmutableSet.copyOf((Iterator)command.getSuggester().provideSuggestions(args.subList(1, args.size()), parseResult).stream().map(s -> s.toBuilder().replacedArgument(s.getReplacedArgument() + 1).build()).iterator());
    }
    
    private ImmutableSet<Suggestion> suggestCommands(final InjectedValueAccess context, final String name) {
        final Predicate<String> nameFilter = SuggestionHelper.byPrefix(name);
        return (ImmutableSet<Suggestion>)ImmutableSet.copyOf((Iterator)this.getAllCommands().filter(c -> nameFilter.test(c.getName()) && c.getCondition().satisfied(context)).map((Function<? super Command, ?>)Command::getName).map(s -> Suggestion.builder().suggestion(s).replacedArgument(0).build()).iterator());
    }
    
    @Override
    public CommandParseResult parse(final InjectedValueAccess context, final List<String> args) {
        this.lock.readLock().lock();
        try {
            final String name = args.get(0);
            final Command command = this.commands.get(name);
            if (command == null) {
                throw new NoSuchCommandException(name);
            }
            final InjectedValueAccess cachedContext = MemoizingValueAccess.wrap(context);
            final CommandMetadata metadata = CommandMetadataImpl.builder().calledName(name).arguments((Collection<String>)ImmutableList.copyOf((Collection)args.subList(1, args.size()))).build();
            return new CommandParser(this, this.commandInfoCache, command, metadata, cachedContext).parse();
        }
        finally {
            this.lock.readLock().unlock();
        }
    }
}
