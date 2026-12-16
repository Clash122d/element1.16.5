// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time;

import java.time.format.DateTimeParseException;
import java.util.stream.Stream;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.litecommands.suggestion.Suggestion;
import ru.elementcraft.commons.__libraries__.litecommands.command.InvalidUsage;
import ru.elementcraft.commons.__libraries__.panda_std.Result;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import java.util.Locale;
import java.util.List;
import java.util.function.Supplier;
import java.time.temporal.TemporalQuery;
import java.time.format.DateTimeFormatter;
import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.MultilevelArgument;
import java.time.temporal.TemporalAccessor;

public abstract class TemporalAccessorArgument<T extends TemporalAccessor> implements MultilevelArgument<T>
{
    private static final String MULTI_LEVEL_ARGUMENT_SEPARATOR = " ";
    private final DateTimeFormatter formatter;
    private final TemporalQuery<T> query;
    private final Supplier<List<T>> suggestedTemporal;
    private final int argumentCount;
    
    protected TemporalAccessorArgument(final DateTimeFormatter formatter, final TemporalQuery<T> query, final Supplier<List<T>> suggestedTemporal) {
        this.formatter = formatter;
        this.argumentCount = formatter.toString().split(" ").length;
        this.query = query;
        this.suggestedTemporal = suggestedTemporal;
    }
    
    protected TemporalAccessorArgument(final String formatterPattern, final TemporalQuery<T> query, final Supplier<List<T>> suggestedTemporal) {
        this(DateTimeFormatter.ofPattern(formatterPattern, Locale.ROOT), query, suggestedTemporal);
    }
    
    @Override
    public Result<T, InvalidUsage> parseMultilevel(final LiteInvocation invocation, final String... arguments) {
        return this.parseTemporal(String.join(" ", (CharSequence[])arguments)).mapErr(error -> InvalidUsage.INSTANCE);
    }
    
    @Override
    public int countMultilevel() {
        return this.argumentCount;
    }
    
    @Override
    public List<Suggestion> suggest(final LiteInvocation invocation) {
        final Stream stream = this.suggestedTemporal.get().stream();
        final DateTimeFormatter formatter = this.formatter;
        Objects.requireNonNull(formatter);
        return (List<Suggestion>)stream.map(formatter::format).map(suggestion -> suggestion.split(" ")).map(Suggestion::multilevel).collect(Collectors.toList());
    }
    
    @Override
    public boolean validate(final LiteInvocation invocation, final Suggestion suggestion) {
        return this.parseTemporal(suggestion.multilevel()).isOk();
    }
    
    private Result<T, DateTimeParseException> parseTemporal(final String arguments) {
        return Result.supplyThrowing(DateTimeParseException.class, () -> this.formatter.parse(arguments, this.query));
    }
}
