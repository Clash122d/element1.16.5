// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementquests.config.quests;

import java.util.Iterator;
import org.bukkit.command.CommandSender;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import ru.elementcraft.elementquests.events.PlayerQuestCompleteEvent;
import org.bukkit.entity.Player;
import ru.elementcraft.elementquests.QuestProgress;
import java.util.List;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public interface QuestConfig
{
    int getCount();
    
    default String getDisplayCount() {
        return "" + this.getCount();
    }
    
    ItemConfiguration getIcon();
    
    ComponentWrapper getMessage();
    
    List<String> getRewardCommands();
    
    int getRewardFreeSpace();
    
    boolean isCompleted(final QuestProgress questProgress, final Player player);
    
    double getProgress(final QuestProgress questProgress, final Player player);
    
    default String getDisplayProgress(final QuestProgress questProgress, final Player player) {
        return "" + (int)this.getProgress(questProgress, player);
    }
    
    default void onComplete(final String npcName, final QuestProgress questProgress, final Player player) {
        final PlayerQuestCompleteEvent playerQuestCompleteEvent = new PlayerQuestCompleteEvent(player, npcName, questProgress, false);
        Bukkit.getPluginManager().callEvent((Event)playerQuestCompleteEvent);
        if (playerQuestCompleteEvent.isCancelled()) {
            return;
        }
        for (final String command : this.getRewardCommands()) {
            Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), command.replace("{PLAYER}", player.getName()));
        }
    }
}
