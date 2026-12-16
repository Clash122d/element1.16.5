// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import org.bukkit.event.EventHandler;
import com.destroystokyo.paper.event.player.PlayerRecipeBookClickEvent;
import org.bukkit.event.Event;
import java.util.function.Consumer;
import net.ess3.provider.ProviderListener;

public class PaperRecipeBookListener extends ProviderListener
{
    public PaperRecipeBookListener(final Consumer<Event> function) {
        super(function);
    }
    
    @EventHandler
    public void onPlayerRecipeBookClick(final PlayerRecipeBookClickEvent event) {
        this.function.accept((Event)event);
    }
}
