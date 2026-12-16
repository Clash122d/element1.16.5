// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.command.framework;

import org.bukkit.permissions.Permissible;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.lang.annotation.Annotation;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.annotation.RoseExecutable;
import java.util.stream.Stream;
import java.lang.reflect.Method;
import java.util.List;

public interface RoseCommand
{
    void invoke(final CommandContext p0);
    
    String getName();
    
    List<String> getAliases();
    
    String getPermission();
    
    boolean isPlayerOnly();
    
    String getDescriptionKey();
    
    ArgumentsDefinition getCommandArguments();
    
    default String getParametersString(final CommandContext context) {
        return this.getCommandArguments().getParametersString(context);
    }
    
    default List<Method> getExecuteMethods() {
        return Stream.of(this.getClass().getMethods()).filter(m -> m.isAnnotationPresent(RoseExecutable.class)).collect((Collector<? super Method, ?, List<Method>>)Collectors.toList());
    }
    
    default boolean canUse(final Permissible permissible) {
        final String permission = this.getPermission();
        return permission == null || permissible.hasPermission(permission);
    }
}
