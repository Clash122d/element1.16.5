// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementquests.managers;

import java.time.Duration;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import java.util.Collection;
import ru.elementcraft.elementquests.utils.TimeUtils;
import ru.elementcraft.commons.java.JavaItemBuilder;
import org.bukkit.inventory.ItemStack;
import ru.elementcraft.elementquests.QuestProgress;
import ru.elementcraft.elementquests.CachedPlayerQuests;
import ru.elementcraft.elementquests.config.QuestConfiguration;
import java.util.Set;
import java.util.HashSet;
import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.elementquests.utils.ItemUtils;
import ru.elementcraft.elementquests.config.quests.QuestConfig;
import ru.elementcraft.elementquests.menu.QuestsInventorySession;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.entity.Player;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import ru.boomearo.menuinv.api.InventoryPage;
import lombok.Generated;
import ru.boomearo.menuinv.api.icon.ElementBuilder;
import ru.boomearo.menuinv.api.icon.IconBuilder;
import ru.boomearo.menuinv.api.TemplatePage;
import java.util.Iterator;
import ru.boomearo.menuinv.api.PluginPage;
import org.bukkit.plugin.Plugin;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import ru.elementcraft.elementquests.menu.QuestNamedMenuPage;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import java.util.Map;
import ru.elementcraft.elementquests.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.elementquests.ElementQuests;

public class MenuManager
{
    private final ElementQuests elementQuests;
    private final ConfigurationProvider<Configuration> configurationProvider;
    
    public void load() {
        this.loadMainPage();
    }
    
    private void loadMainPage() {
        for (final Map.Entry<String, MenuTemplate> entry : ((Configuration)this.configurationProvider.get()).getMenu().getTemplates().entrySet()) {
            final String page = entry.getKey();
            final MenuTemplate template = entry.getValue();
            final TemplatePage templatePage = template.registerMenu((Plugin)this.elementQuests, (PluginPage)new QuestNamedMenuPage(page), new TagResolver[0]);
            this.loadMainPageTemplate(templatePage);
        }
    }
    
    private void loadMainPageTemplate(final TemplatePage templatePage) {
        templatePage.setGlobalUpdateDelay((data, force) -> {
            if (force) {
                return Duration.ZERO;
            }
            return Duration.ofSeconds(20L);
        });
        templatePage.setInventoryTitle(page -> {
            final QuestsInventorySession questsInventorySession = (QuestsInventorySession)page.getSession();
            return AdventureExtensionsKt.legacy((ComponentLike)questsInventorySession.getQuestConfiguration().getName().asComponent());
        });
        templatePage.setIngredient('Q', (ElementBuilder)new IconBuilder().setIconUpdate((page, player) -> {
            final QuestsInventorySession questsInventorySession = (QuestsInventorySession)page.getSession();
            final QuestConfiguration questConfiguration = questsInventorySession.getQuestConfiguration();
            final CachedPlayerQuests cachedPlayerQuests = questsInventorySession.getCachedPlayerQuests();
            final QuestProgress questProgress = cachedPlayerQuests.getOrCreateQuestProgress(questsInventorySession.getQuestName());
            QuestConfig questConfig = questConfiguration.getQuests().get(questProgress.getQuestId());
            if (questProgress.isReachedInfinityQuests()) {
                final long time = questProgress.getInfinityQuestCooldown() - System.currentTimeMillis();
                if (time > 0L) {
                    final JavaItemBuilder javaItemBuilder = new JavaItemBuilder(questConfiguration.getInfinityQuest().getCooldownIcon());
                    javaItemBuilder.replace("{COOLDOWN}", TimeUtils.formattedTime(time / 1000L));
                    return javaItemBuilder.build();
                }
                questConfig = questConfiguration.getInfinityQuest().getQuest();
            }
            if (questConfig == null) {
                return null;
            }
            final JavaItemBuilder javaItemBuilder2 = new JavaItemBuilder(questConfig.getIcon());
            if (questConfig.isCompleted(questProgress, player)) {
                javaItemBuilder2.getLore().addAll(((Configuration)this.configurationProvider.get()).getQuests().getProgressCompletedText());
            }
            else {
                javaItemBuilder2.getLore().addAll(((Configuration)this.configurationProvider.get()).getQuests().getProgressText());
            }
            javaItemBuilder2.replace("{CURRENT}", questConfig.getDisplayProgress(questProgress, player));
            javaItemBuilder2.replace("{MAX}", questConfig.getDisplayCount());
            return javaItemBuilder2.build();
        }).setIconClick((page, icon, player, click) -> {
            final QuestsInventorySession questsInventorySession = (QuestsInventorySession)page.getSession();
            final QuestConfiguration questConfiguration = questsInventorySession.getQuestConfiguration();
            final CachedPlayerQuests cachedPlayerQuests = questsInventorySession.getCachedPlayerQuests();
            final QuestProgress questProgress = cachedPlayerQuests.getOrCreateQuestProgress(questsInventorySession.getQuestName());
            QuestConfig questConfig = questConfiguration.getQuests().get(questProgress.getQuestId());
            if (questProgress.isReachedInfinityQuests()) {
                if (questProgress.getInfinityQuestCooldown() - System.currentTimeMillis() > 0L) {
                    return;
                }
                questConfig = questConfiguration.getInfinityQuest().getQuest();
            }
            if (questConfig == null) {
                return;
            }
            if (!questConfig.isCompleted(questProgress, player)) {
                return;
            }
            if (ItemUtils.findFreeSpace(player) < questConfig.getRewardFreeSpace()) {
                player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getNoFreeSpace());
                return;
            }
            questConfig.onComplete(questsInventorySession.getQuestName(), questProgress, player);
            if (!questProgress.isReachedInfinityQuests()) {
                questProgress.setQuestId(questProgress.getQuestId() + 1);
            }
            if (questProgress.getQuestId() > questConfiguration.getQuests().size()) {
                questProgress.setReachedInfinityQuests(true);
            }
            questProgress.setProgress(0);
            questProgress.setDifferentData(new HashSet<String>());
            if (questProgress.isReachedInfinityQuests()) {
                questProgress.setInfinityQuestCooldown(System.currentTimeMillis() + ((Configuration)this.configurationProvider.get()).getQuests().getInfinityQuestCooldown());
            }
            else {
                final QuestConfig newQuestConfig = cachedPlayerQuests.getQuestConfig(questsInventorySession.getQuestName(), questConfiguration);
                if (newQuestConfig != null) {
                    player.sendMessage((ComponentLike)newQuestConfig.getMessage());
                }
            }
            page.update(true);
        }));
    }
    
    @Generated
    public MenuManager(final ElementQuests elementQuests, final ConfigurationProvider<Configuration> configurationProvider) {
        this.elementQuests = elementQuests;
        this.configurationProvider = configurationProvider;
    }
}
