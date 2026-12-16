// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.command.async;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.litecommands.meta.CommandMeta;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import ru.elementcraft.commons.__libraries__.litecommands.factory.CommandState;
import ru.elementcraft.commons.__libraries__.litecommands.factory.FactoryAnnotationResolver;

class AsyncAnnotationResolver implements FactoryAnnotationResolver<Async>
{
    @Override
    public Option<CommandState> resolve(final Async async, final CommandState commandState) {
        return Option.of(commandState.meta(meta -> meta.set(CommandMeta.ASYNCHRONOUS, Boolean.valueOf(true))));
    }
    
    @Override
    public Class<Async> getAnnotationClass() {
        return Async.class;
    }
}
