// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.signprompt;

import java.util.List;
import javax.annotation.Nonnull;
import org.bukkit.entity.Player;

public interface SignPromptFactory
{
    void openPrompt(@Nonnull final Player p0, @Nonnull final List<String> p1, @Nonnull final ResponseHandler p2);
    
    public enum Response
    {
        ACCEPTED, 
        TRY_AGAIN;
    }
    
    @FunctionalInterface
    public interface ResponseHandler
    {
        @Nonnull
        Response handleResponse(@Nonnull final List<String> p0);
    }
}
