// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.util;

import org.enginehub.piston.annotation.CommandCondition;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@CommandCondition(CommandPermissionsConditionGenerator.class)
public @interface CommandPermissions {
    String[] value() default {};
    
    boolean queued() default true;
}
