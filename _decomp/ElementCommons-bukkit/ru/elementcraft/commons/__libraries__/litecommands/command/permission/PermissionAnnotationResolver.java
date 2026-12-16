// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.command.permission;

import ru.elementcraft.commons.__libraries__.litecommands.meta.CommandMeta;
import java.lang.annotation.Annotation;
import java.util.stream.Stream;
import java.util.function.Function;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import ru.elementcraft.commons.__libraries__.litecommands.factory.CommandState;
import ru.elementcraft.commons.__libraries__.litecommands.factory.FactoryAnnotationResolver;

class PermissionAnnotationResolver implements FactoryAnnotationResolver<Permissions>
{
    @Override
    public Option<CommandState> resolve(final Permissions permissions, final CommandState commandState) {
        final String[] perms = Arrays.stream(permissions.value()).map((Function<? super Permission, ?>)Permission::value).flatMap((Function<? super Object, ? extends Stream<?>>)Arrays::stream).toArray(String[]::new);
        return Option.of(commandState.meta(meta -> meta.addPermission(perms)));
    }
    
    @Override
    public Class<Permissions> getAnnotationClass() {
        return Permissions.class;
    }
}
