// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.enumeration;

import java.lang.annotation.Annotation;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.Collections;
import java.util.function.Function;
import java.lang.reflect.Parameter;
import ru.elementcraft.commons.__libraries__.litecommands.shared.EnumUtil;
import ru.elementcraft.commons.__libraries__.litecommands.command.MatchResult;
import ru.elementcraft.commons.__libraries__.litecommands.argument.ArgumentContext;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.litecommands.suggestion.Suggestion;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.litecommands.argument.ParameterHandler;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import ru.elementcraft.commons.__libraries__.litecommands.argument.SingleArgument;

public class EnumArgument<SENDER> implements SingleArgument<SENDER, Arg>, ParameterHandler
{
    private final Map<Class<?>, List<Suggestion>> cachedEnumSuggestions;
    
    public EnumArgument() {
        this.cachedEnumSuggestions = new HashMap<Class<?>, List<Suggestion>>();
    }
    
    @Override
    public MatchResult match(final LiteInvocation invocation, final ArgumentContext<Arg> context, final String argument) {
        return EnumUtil.parse(context.parameter().getType(), argument).fold(MatchResult::matchedSingle, exception -> MatchResult.notMatched());
    }
    
    @Override
    public List<Suggestion> suggestion(final LiteInvocation invocation, final Parameter parameter, final Arg annotation) {
        return this.cachedEnumSuggestions.computeIfAbsent(parameter.getType(), this::createSuggestions);
    }
    
    private List<Suggestion> createSuggestions(final Class<?> typeOfEnum) {
        final Object[] enumConstants = (Object[])typeOfEnum.getEnumConstants();
        if (enumConstants == null || enumConstants.length == 0) {
            return Collections.emptyList();
        }
        return Arrays.stream(enumConstants).map((Function<? super Object, ?>)Object::toString).map((Function<? super Object, ?>)Suggestion::of).collect((Collector<? super Object, ?, List<Suggestion>>)Collectors.toList());
    }
    
    @Override
    public boolean canHandleAssignableFrom(final Class<?> type, final Parameter parameter) {
        return Enum.class.isAssignableFrom(parameter.getType());
    }
}
