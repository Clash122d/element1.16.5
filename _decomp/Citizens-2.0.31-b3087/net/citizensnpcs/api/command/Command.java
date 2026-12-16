// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.command;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
public @interface Command {
    String[] aliases();
    
    String desc();
    
    String flags() default "";
    
    String help() default "";
    
    int max() default -1;
    
    int min() default 0;
    
    String[] modifiers() default { "" };
    
    String permission() default "";
    
    boolean requiresFlags() default false;
    
    String usage() default "";
    
    String[] valueFlags() default {};
}
