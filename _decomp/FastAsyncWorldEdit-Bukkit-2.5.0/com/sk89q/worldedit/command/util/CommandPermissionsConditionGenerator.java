// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.util;

import java.util.Set;
import com.google.common.collect.ImmutableSet;
import com.google.common.base.Preconditions;
import org.enginehub.piston.Command;
import java.lang.reflect.Method;
import org.enginehub.piston.util.NonnullByDefault;
import org.enginehub.piston.gen.CommandConditionGenerator;

@NonnullByDefault
public final class CommandPermissionsConditionGenerator implements CommandConditionGenerator
{
    @Override
    public Command.Condition generateCondition(final Method commandMethod) {
        final CommandPermissions annotation = commandMethod.getAnnotation(CommandPermissions.class);
        Preconditions.checkNotNull((Object)annotation, (Object)"Annotation is missing from commandMethod");
        final Set<String> permissions = (Set<String>)ImmutableSet.copyOf((Object[])annotation.value());
        return new PermissionCondition(permissions, annotation.queued());
    }
    
    public interface Registration
    {
        Registration commandPermissionsConditionGenerator(final CommandPermissionsConditionGenerator generator);
    }
}
