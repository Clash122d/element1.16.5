// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.command.permission;

import ru.elementcraft.commons.__libraries__.litecommands.meta.CommandMeta;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import ru.elementcraft.commons.__libraries__.litecommands.factory.CommandState;
import ru.elementcraft.commons.__libraries__.litecommands.factory.FactoryAnnotationResolver;

class PermissionsAnnotationResolver implements FactoryAnnotationResolver<Permission>
{
    @Override
    public Option<CommandState> resolve(final Permission permissions, final CommandState commandState) {
        return Option.of(commandState.meta(meta -> meta.addPermission(permissions.value())));
    }
    
    @Override
    public Class<Permission> getAnnotationClass() {
        return Permission.class;
    }
}
