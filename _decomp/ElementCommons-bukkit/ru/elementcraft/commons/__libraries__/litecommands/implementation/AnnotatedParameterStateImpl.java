// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.implementation;

import ru.elementcraft.commons.__libraries__.litecommands.handle.LiteException;
import java.util.List;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Argument;
import java.lang.reflect.Parameter;
import ru.elementcraft.commons.__libraries__.litecommands.command.MatchResult;
import ru.elementcraft.commons.__libraries__.panda_std.Lazy;
import ru.elementcraft.commons.__libraries__.litecommands.argument.AnnotatedParameterState;
import java.lang.annotation.Annotation;

@Deprecated
final class AnnotatedParameterStateImpl<SENDER, A extends Annotation> extends AnnotatedParameterImpl<SENDER, A> implements AnnotatedParameterState<SENDER, A>
{
    private final Lazy<MatchResult> matchResult;
    
    AnnotatedParameterStateImpl(final A annotationInstance, final Parameter parameter, final Argument<SENDER, A> argument, final LiteInvocation invocation, final int route) {
        super(annotationInstance, parameter, argument);
        this.matchResult = HandleLazyUtil.handle(() -> this.match(invocation, route), ex -> MatchResult.notMatched(ex.getResult()));
    }
    
    @Deprecated
    @Override
    public MatchResult matchResult() {
        return this.matchResult.get();
    }
    
    @Deprecated
    @Override
    public List<Object> result() {
        return this.matchResult.get().getResults();
    }
}
