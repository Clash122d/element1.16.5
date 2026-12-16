// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementquests.commands;

import lombok.Generated;
import ru.elementcraft.elementquests.QuestProgress;
import ru.elementcraft.elementquests.config.quests.QuestConfig;
import ru.elementcraft.elementquests.CachedPlayerQuests;
import ru.boomearo.menuinv.api.session.InventorySession;
import ru.boomearo.menuinv.api.PluginPage;
import ru.boomearo.menuinv.api.Menu;
import ru.elementcraft.elementquests.menu.QuestsInventorySession;
import ru.elementcraft.elementquests.menu.QuestNamedMenuPage;
import ru.elementcraft.elementquests.config.QuestConfiguration;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import org.bukkit.entity.Player;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.command.CommandSender;
import ru.elementcraft.elementquests.managers.MenuManager;
import ru.elementcraft.elementquests.managers.QuestsManager;
import ru.elementcraft.elementquests.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;

@Permission({ "elementquests.command" })
@Route(name = "elementquests")
public class ElementQuestsCommand
{
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final QuestsManager questsManager;
    private final MenuManager menuManager;
    
    @Route(name = "reload")
    public final void reload(final CommandSender sender) {
        this.configurationProvider.reload();
        this.menuManager.load();
        sender.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getConfigurationReloaded());
    }
    
    @Route(name = "open")
    public final void open(final CommandSender sender, @Arg final Player target, @Arg final String npc) {
        final QuestConfiguration questConfiguration = ((Configuration)this.configurationProvider.get()).getQuests().getNpcs().get(npc);
        if (questConfiguration == null) {
            sender.sendMessage("Specified npc is not found!");
            return;
        }
        final QuestNamedMenuPage questNamedMenuPage = new QuestNamedMenuPage(npc);
        final CachedPlayerQuests cachedPlayerQuests = this.questsManager.getCachedPlayerQuests(target.getUniqueId());
        final QuestsInventorySession questsInventorySession = new QuestsInventorySession(npc, questConfiguration, cachedPlayerQuests);
        final QuestConfig questConfig = cachedPlayerQuests.getQuestConfig(npc, questConfiguration);
        if (questConfig != null) {
            target.sendMessage((ComponentLike)questConfig.getMessage());
        }
        Menu.open((PluginPage)questNamedMenuPage, target, (InventorySession)questsInventorySession);
    }
    
    @Route(name = "resetcooldown")
    public final void resetcooldown(final CommandSender sender, @Arg final Player target, @Arg final String npc) {
        final QuestConfiguration questConfiguration = ((Configuration)this.configurationProvider.get()).getQuests().getNpcs().get(npc);
        if (questConfiguration == null) {
            sender.sendMessage("Specified npc is not found!");
            return;
        }
        final CachedPlayerQuests cachedPlayerQuests = this.questsManager.getCachedPlayerQuests(target.getUniqueId());
        final QuestProgress questProgress = cachedPlayerQuests.getOrCreateQuestProgress(npc);
        questProgress.setInfinityQuestCooldown(0L);
        sender.sendMessage("Quest cooldown of " + npc + " successfully reset for " + target.getName());
    }
    
    @Route(name = "toggleinfinity")
    public final void toggleinfinity(final CommandSender sender, @Arg final Player target, @Arg final String npc) {
        final QuestConfiguration questConfiguration = ((Configuration)this.configurationProvider.get()).getQuests().getNpcs().get(npc);
        if (questConfiguration == null) {
            sender.sendMessage("Specified npc is not found!");
            return;
        }
        final CachedPlayerQuests cachedPlayerQuests = this.questsManager.getCachedPlayerQuests(target.getUniqueId());
        final QuestProgress questProgress = cachedPlayerQuests.getOrCreateQuestProgress(npc);
        questProgress.setReachedInfinityQuests(!questProgress.isReachedInfinityQuests());
        sender.sendMessage("Infinity quest of " + npc + " successfully toggled to " + questProgress.getInfinityQuestCooldown() + " for " + target.getName());
    }
    
    @Generated
    public ElementQuestsCommand(final ConfigurationProvider<Configuration> configurationProvider, final QuestsManager questsManager, final MenuManager menuManager) {
        this.configurationProvider = configurationProvider;
        this.questsManager = questsManager;
        this.menuManager = menuManager;
    }
}
