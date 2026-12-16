// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.option;

import java.lang.annotation.Annotation;
import java.util.Objects;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.litecommands.suggestion.Suggestion;
import java.lang.reflect.Parameter;
import ru.elementcraft.commons.__libraries__.panda_std.Result;
import java.util.List;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import ru.elementcraft.commons.__libraries__.litecommands.command.InvalidUsage;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.litecommands.command.MatchResult;
import ru.elementcraft.commons.__libraries__.litecommands.argument.ArgumentContext;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.MultilevelArgument;
import ru.elementcraft.commons.__libraries__.litecommands.argument.ParameterHandler;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Argument;

public class OptionArgument<SENDER, T> implements Argument<SENDER, Opt>, ParameterHandler
{
    private final Class<T> type;
    private final MultilevelArgument<T> multilevel;
    
    public OptionArgument(final Class<T> type, final MultilevelArgument<T> multilevel) {
        this.type = type;
        this.multilevel = multilevel;
    }
    
    @Override
    public MatchResult match(final LiteInvocation invocation, final ArgumentContext<Opt> context) {
        final int currentArgument = context.currentArgument();
        final Option<Class<?>> optionType = OptionUtils.extractOptionType(context.parameter());
        if (optionType.isEmpty() || !optionType.get().equals(this.type)) {
            throw new IllegalStateException();
        }
        final List<String> arguments = Arrays.asList(invocation.arguments());
        if (currentArgument + this.multilevel.countMultilevel() > arguments.size()) {
            return MatchResult.notMatched();
        }
        final List<String> argumentsToParse = arguments.subList(currentArgument, currentArgument + this.multilevel.countMultilevel());
        final Result<T, ?> parsed = this.multilevel.parseMultilevel(invocation, (String[])argumentsToParse.toArray(new String[0]));
        if (!parsed.isErr()) {
            return MatchResult.matched(parsed.toOption(), this.multilevel.countMultilevel());
        }
        final Object error = parsed.getError();
        if (error instanceof InvalidUsage && !context.annotation().strict()) {
            return MatchResult.notMatched();
        }
        return MatchResult.notMatched(error);
    }
    
    @Override
    public List<Suggestion> suggestion(final LiteInvocation invocation, final Parameter parameter, final Opt annotation) {
        return this.multilevel.suggest(invocation);
    }
    
    @Override
    public Class<?> getNativeClass() {
        return this.multilevel.getClass();
    }
    
    @Override
    public boolean isOptional() {
        return true;
    }
    
    @Override
    public boolean isOptionalStrict(final Opt opt) {
        return opt.strict();
    }
    
    @Override
    public List<Object> defaultValue() {
        return (List<Object>)Collections.singletonList(Option.none());
    }
    
    @Override
    public boolean canHandle(final Class<?> type, final Parameter parameter) {
        final Option<Class<?>> optionType = OptionUtils.extractOptionType(parameter);
        Objects.requireNonNull(type);
        return optionType.map(type::equals).orElseGet(false);
    }
    
    @Override
    public boolean canHandleAssignableFrom(final Class<?> type, final Parameter parameter) {
        return OptionUtils.extractOptionType(parameter).map(paramType -> paramType.isAssignableFrom(type)).orElseGet(false);
    }
}
