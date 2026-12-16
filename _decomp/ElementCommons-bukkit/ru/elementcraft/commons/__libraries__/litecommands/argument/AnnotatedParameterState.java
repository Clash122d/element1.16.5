// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument;

import java.util.List;
import ru.elementcraft.commons.__libraries__.litecommands.command.MatchResult;
import java.lang.annotation.Annotation;

@Deprecated
public interface AnnotatedParameterState<SENDER, A extends Annotation> extends AnnotatedParameter<SENDER, A>
{
    @Deprecated
    MatchResult matchResult();
    
    @Deprecated
    List<Object> result();
}
