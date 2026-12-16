// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.command.root;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import ru.elementcraft.commons.__libraries__.litecommands.factory.CommandState;
import ru.elementcraft.commons.__libraries__.litecommands.factory.FactoryAnnotationResolver;

class RootRouteAnnotationResolver implements FactoryAnnotationResolver<RootRoute>
{
    @Override
    public Option<CommandState> resolve(final RootRoute annotation, final CommandState commandState) {
        return Option.of(commandState.name("").cancel(false));
    }
    
    @Override
    public Class<RootRoute> getAnnotationClass() {
        return RootRoute.class;
    }
}
