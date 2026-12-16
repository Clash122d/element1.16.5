// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.command;

import java.util.Collections;
import java.util.Collection;
import net.citizensnpcs.api.command.exception.CommandException;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.command.CommandSender;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.PARAMETER })
public @interface Arg {
    String[] completions() default {};
    
    Class<? extends CompletionsProvider> completionsProvider() default CompletionsProvider.Identity.class;
    
    String defValue() default "";
    
    Class<? extends FlagValidator<?>> validator() default FlagValidator.Identity.class;
    
    int value();
    
    public interface FlagValidator<T>
    {
        T validate(final CommandContext p0, final CommandSender p1, final NPC p2, final String p3) throws CommandException;
        
        public static class Identity implements FlagValidator<String>
        {
            @Override
            public String validate(final CommandContext args, final CommandSender sender, final NPC npc, final String input) throws CommandException {
                return input;
            }
        }
    }
    
    public interface CompletionsProvider
    {
        Collection<String> getCompletions(final CommandContext p0, final CommandSender p1);
        
        public static class Identity implements CompletionsProvider
        {
            @Override
            public Collection<String> getCompletions(final CommandContext args, final CommandSender sender) {
                return (Collection<String>)Collections.emptyList();
            }
        }
    }
}
