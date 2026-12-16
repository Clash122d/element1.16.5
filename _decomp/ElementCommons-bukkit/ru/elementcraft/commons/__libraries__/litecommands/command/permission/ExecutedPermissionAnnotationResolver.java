// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.command.permission;

import ru.elementcraft.commons.__libraries__.litecommands.meta.CommandMeta;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import ru.elementcraft.commons.__libraries__.litecommands.factory.CommandState;
import ru.elementcraft.commons.__libraries__.litecommands.factory.FactoryAnnotationResolver;

class ExecutedPermissionAnnotationResolver implements FactoryAnnotationResolver<ExecutedPermission>
{
    @Override
    public Option<CommandState> resolve(final ExecutedPermission permissions, final CommandState commandState) {
        return Option.of(commandState.meta(meta -> meta.addExcludedPermission(permissions.value())));
    }
    
    @Override
    public Class<ExecutedPermission> getAnnotationClass() {
        return ExecutedPermission.class;
    }
}
