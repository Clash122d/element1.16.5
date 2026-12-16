// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import io.papermc.paper.advancement.AdvancementDisplay;
import org.bukkit.event.Event;
import net.ess3.provider.AbstractAchievementEvent;
import org.bukkit.Bukkit;
import org.bukkit.event.player.PlayerAdvancementDoneEvent;
import io.papermc.paper.text.PaperComponents;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.ComponentSerializer;
import org.bukkit.event.Listener;

public class PaperAdvancementListenerProvider implements Listener
{
    private final ComponentSerializer<Component, TextComponent, String> serializer;
    
    public PaperAdvancementListenerProvider() {
        ComponentSerializer<Component, TextComponent, String> yeOldSerializer;
        try {
            yeOldSerializer = (ComponentSerializer<Component, TextComponent, String>)PaperComponents.plainTextSerializer();
        }
        catch (final NoSuchMethodError e) {
            yeOldSerializer = (ComponentSerializer<Component, TextComponent, String>)PaperComponents.plainSerializer();
        }
        this.serializer = yeOldSerializer;
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onAdvancement(final PlayerAdvancementDoneEvent event) {
        final AdvancementDisplay display = event.getAdvancement().getDisplay();
        if (display != null && display.doesAnnounceToChat()) {
            Bukkit.getPluginManager().callEvent((Event)new AbstractAchievementEvent(event.getPlayer(), (String)this.serializer.serialize(display.title())));
        }
    }
}
