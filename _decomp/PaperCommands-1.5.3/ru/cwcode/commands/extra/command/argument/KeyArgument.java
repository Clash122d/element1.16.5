// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.extra.command.argument;

import java.util.stream.Stream;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Objects;
import java.util.Collection;
import java.util.List;
import ru.cwcode.commands.extra.RepositoryAccessor;
import ru.cwcode.commands.Argument;
import ru.cwcode.commands.api.Sender;

public class KeyArgument<E, K, S extends Sender> extends Argument
{
    private final RepositoryAccessor<E, K, S> repositoryAccessor;
    
    public KeyArgument(final RepositoryAccessor<E, K, S> repositoryAccessor) {
        this.repositoryAccessor = repositoryAccessor;
    }
    
    @Override
    public boolean valid(final String raw) {
        return false;
    }
    
    @Override
    public boolean valid(final Sender sender, final String raw, final List<String> arguments) {
        return this.repositoryAccessor.keys((S)sender).contains(this.repositoryAccessor.stringToKey(raw));
    }
    
    @Override
    public Collection<String> completions(final Sender sender) {
        final Stream<K> stream = this.repositoryAccessor.keys((S)sender).stream();
        final RepositoryAccessor<E, K, S> repositoryAccessor = this.repositoryAccessor;
        Objects.requireNonNull(repositoryAccessor);
        return stream.map((Function<? super K, ?>)repositoryAccessor::keyToString).collect((Collector<? super Object, ?, Collection<String>>)Collectors.toList());
    }
    
    @Override
    public String argumentName() {
        return "ID";
    }
}
