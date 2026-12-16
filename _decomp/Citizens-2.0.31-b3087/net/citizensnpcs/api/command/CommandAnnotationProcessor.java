// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.command;

import net.citizensnpcs.api.command.exception.CommandException;
import org.bukkit.command.CommandSender;
import java.lang.annotation.Annotation;

public interface CommandAnnotationProcessor
{
    Class<? extends Annotation> getAnnotationClass();
    
    void process(final CommandSender p0, final CommandContext p1, final Annotation p2, final Object[] p3) throws CommandException;
}
