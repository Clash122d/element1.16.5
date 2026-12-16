// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.command.execute;

import ru.elementcraft.commons.__libraries__.litecommands.meta.Meta;
import ru.elementcraft.commons.__libraries__.litecommands.meta.CommandMeta;
import ru.elementcraft.commons.__libraries__.litecommands.argument.AnnotatedParameter;
import java.util.List;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import ru.elementcraft.commons.__libraries__.litecommands.command.FindResult;
import ru.elementcraft.commons.__libraries__.litecommands.command.Invocation;
import ru.elementcraft.commons.__libraries__.litecommands.meta.MetaHolder;

public interface ArgumentExecutor<SENDER> extends MetaHolder
{
    ExecuteResult execute(final Invocation<SENDER> p0, final FindResult<SENDER> p1);
    
    FindResult<SENDER> find(final LiteInvocation p0, final int p1, final FindResult<SENDER> p2);
    
    List<AnnotatedParameter<SENDER, ?>> annotatedParameters();
    
    CommandMeta meta();
}
