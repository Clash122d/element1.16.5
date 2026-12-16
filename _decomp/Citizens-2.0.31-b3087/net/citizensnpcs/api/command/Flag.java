// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.command;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.PARAMETER })
public @interface Flag {
    String[] completions() default {};
    
    Class<? extends Arg.CompletionsProvider> completionsProvider() default Arg.CompletionsProvider.Identity.class;
    
    String defValue() default "";
    
    Class<? extends Arg.FlagValidator<?>> validator() default Arg.FlagValidator.Identity.class;
    
    String[] value();
}
