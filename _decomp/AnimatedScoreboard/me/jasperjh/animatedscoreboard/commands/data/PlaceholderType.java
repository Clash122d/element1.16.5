// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.commands.data;

import org.bukkit.command.CommandSender;
import me.jasperjh.animatedscoreboard.enums.Messages;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import com.google.common.base.Predicate;

public abstract class PlaceholderType<T>
{
    protected abstract Predicate<String> getValidationPredicate();
    
    public boolean isValid(final String test) {
        return test != null && this.getValidationPredicate().apply((Object)test);
    }
    
    protected abstract Function<String, T> getConverter();
    
    public T convert(final String data) {
        return this.getConverter().apply(data);
    }
    
    protected abstract Function<String, List<String>> getTabCompletion();
    
    public boolean hasTabCompletion() {
        return this.getTabCompletion() != null;
    }
    
    public List<String> tabComplete(final String label) {
        return this.hasTabCompletion() ? this.getTabCompletion().apply(label) : Collections.emptyList();
    }
    
    public abstract Messages getErrorMessage();
    
    public void sendErrorMessage(final CommandSender sender, final String... format) {
        if (this.getErrorMessage() != null) {
            this.getErrorMessage().send(sender, format);
        }
    }
}
