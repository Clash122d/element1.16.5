// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument;

import ru.elementcraft.commons.__libraries__.panda_std.Option;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.litecommands.suggestion.Suggestion;
import java.util.List;
import java.lang.reflect.Parameter;
import ru.elementcraft.commons.__libraries__.litecommands.command.MatchResult;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import java.lang.annotation.Annotation;

public interface Argument<SENDER, A extends Annotation> extends ParameterHandler
{
    MatchResult match(final LiteInvocation p0, final ArgumentContext<A> p1);
    
    default List<Suggestion> suggestion(final LiteInvocation invocation, final Parameter parameter, final A annotation) {
        return Collections.emptyList();
    }
    
    default boolean validate(final LiteInvocation invocation, final Suggestion suggestion) {
        return false;
    }
    
    default boolean isOptional() {
        return false;
    }
    
    default boolean isOptionalStrict(final A annotation) {
        return false;
    }
    
    default List<Object> defaultValue() {
        return Collections.emptyList();
    }
    
    default Class<?> getNativeClass() {
        return this.getClass();
    }
    
    default String getName(final Parameter parameter, final A annotation) {
        final Name name = parameter.getAnnotation(Name.class);
        final ArgumentName argumentName = this.getNativeClass().getAnnotation(ArgumentName.class);
        if (name != null) {
            return name.value();
        }
        if (argumentName != null) {
            return argumentName.value();
        }
        return parameter.getName();
    }
    
    default Option<String> getSchematic(final Parameter parameter, final A annotation) {
        return Option.none();
    }
}
