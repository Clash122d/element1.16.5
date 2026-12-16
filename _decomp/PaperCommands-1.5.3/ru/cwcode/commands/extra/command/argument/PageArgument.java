// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.extra.command.argument;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.Collection;
import ru.cwcode.cwutils.numbers.NumbersUtils;
import java.util.List;
import ru.cwcode.commands.extra.RepositoryAccessor;
import ru.cwcode.commands.Argument;
import ru.cwcode.commands.api.Sender;

public class PageArgument<E, K, S extends Sender> extends Argument
{
    RepositoryAccessor<E, K, S> builder;
    
    public PageArgument(final RepositoryAccessor<E, K, S> builder) {
        this.builder = builder;
    }
    
    @Override
    public boolean valid(final String raw) {
        return false;
    }
    
    @Override
    public boolean valid(final Sender sender, final String raw, final List<String> arguments) {
        try {
            if (!NumbersUtils.isInteger(raw)) {
                return false;
            }
            final int parsed = Integer.parseInt(raw);
            return parsed > 0 && parsed <= this.builder.keys((S)sender).size();
        }
        catch (final NumberFormatException e) {
            return false;
        }
    }
    
    @Override
    public Collection<String> completions(final Sender sender) {
        return IntStream.range(1, this.builder.keys((S)sender).size() + 1).mapToObj(operand -> "" + operand).collect((Collector<? super Object, ?, Collection<String>>)Collectors.toList());
    }
    
    @Override
    public String argumentName() {
        return "\u0441\u0442\u0440\u0430\u043d\u0438\u0446\u0430";
    }
}
