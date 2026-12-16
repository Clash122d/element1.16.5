// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtasks.managers;

import java.time.Duration;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import ru.elementcraft.commons.java.JavaItemBuilder;
import org.bukkit.inventory.ItemStack;
import ru.elementcraft.elementtasks.repository.entity.TasksEntity;
import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.java.JavaComponentReplacer;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import java.util.concurrent.ForkJoinPool;
import ru.elementcraft.elementtasks.config.TaskConfiguration;
import ru.elementcraft.elementtasks.menu.TasksInventorySession;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.entity.Player;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import ru.boomearo.menuinv.api.InventoryPage;
import lombok.Generated;
import java.util.List;
import java.util.Random;
import ru.elementcraft.elementtasks.config.ChanceCommandConfiguration;
import java.util.Iterator;
import ru.boomearo.menuinv.api.TemplatePage;
import ru.elementcraft.elementtasks.config.MainPageConfiguration;
import ru.elementcraft.elementtasks.model.TaskType;
import java.util.Map;
import ru.boomearo.menuinv.api.icon.ElementBuilder;
import ru.boomearo.menuinv.api.icon.IconBuilder;
import ru.boomearo.menuinv.api.PluginPage;
import org.bukkit.plugin.Plugin;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import ru.elementcraft.elementtasks.menu.TasksMenuPage;
import ru.elementcraft.elementtasks.repository.TasksRepository;
import ru.elementcraft.elementtasks.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.elementtasks.ElementTasks;

public class MenuManager
{
    private final ElementTasks elementTasks;
    private final ConfigurationProvider<Configuration> configuration;
    private final TasksRepository tasksRepository;
    
    public void load() {
        this.initMainPage();
    }
    
    private void initMainPage() {
        final MainPageConfiguration mainPageConfiguration = ((Configuration)this.configuration.get()).getMainPage();
        final TemplatePage templatePage = mainPageConfiguration.getTemplate().registerMenu((Plugin)this.elementTasks, (PluginPage)TasksMenuPage.MAIN, new TagResolver[0]);
        templatePage.setGlobalUpdateDelay((inventoryPage, force) -> {
            if (force) {
                return Duration.ZERO;
            }
            return Duration.ofSeconds(1L);
        });
        templatePage.setImmutableIngredient('d', (ElementBuilder)new IconBuilder().setIconClick((page, icon, player, click) -> {
            for (final String command : ((Configuration)this.configuration.get()).getMainPageBackCommands()) {
                Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), command.replace("{PLAYER}", player.getName()));
            }
        }).setIconUpdate((page, player) -> ((Configuration)this.configuration.get()).getMainPage().getTemplate().getCustomItems().get('d').toItem()));
        for (final Map.Entry<TaskType, Character> entry : mainPageConfiguration.getTasks().entrySet()) {
            final TaskType taskType = entry.getKey();
            final Character c = entry.getValue();
            templatePage.setIngredient((char)c, (ElementBuilder)new IconBuilder().setIconUpdate((page, player) -> {
                final TasksInventorySession tasksInventorySession = (TasksInventorySession)page.getSession();
                final TaskConfiguration taskConfiguration = ((Configuration)this.configuration.get()).getTasks().getTasks().get(taskType);
                if (taskConfiguration == null) {
                    return null;
                }
                final TasksEntity tasksEntity = tasksInventorySession.getTasksEntity();
                int progress = tasksEntity.getTaskProgress(taskType);
                final int maxProgress = taskConfiguration.getMaxProgress();
                if (progress > maxProgress) {
                    progress = maxProgress;
                }
                JavaItemBuilder itemBuilder;
                if (tasksEntity.isCompleted(taskType, taskConfiguration)) {
                    itemBuilder = new JavaItemBuilder(taskConfiguration.getIconCompleted());
                }
                else {
                    itemBuilder = new JavaItemBuilder(taskConfiguration.getIcon());
                }
                itemBuilder.replace("{PROGRESS}", taskType.formatProgress(progress));
                itemBuilder.replace("{MAX}", taskType.formatProgress(maxProgress));
                return itemBuilder.build();
            }).setIconClick((page, icon, player, click) -> {
                final TasksInventorySession tasksInventorySession = (TasksInventorySession)page.getSession();
                final TaskConfiguration taskConfiguration = ((Configuration)this.configuration.get()).getTasks().getTasks().get(taskType);
                if (taskConfiguration == null) {
                    return;
                }
                final TasksEntity tasksEntity = tasksInventorySession.getTasksEntity();
                if (!tasksEntity.isCompleted(taskType, taskConfiguration)) {
                    return;
                }
                tasksEntity.setTaskProgress(taskType, 0);
                ForkJoinPool.commonPool().execute(() -> this.tasksRepository.save(tasksEntity));
                final ChanceCommandConfiguration chanceCommandConfiguration = this.getRandomCommand();
                if (chanceCommandConfiguration != null) {
                    for (final String command : chanceCommandConfiguration.getCommands()) {
                        Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), command.replace("{PLAYER}", player.getName()));
                    }
                }
                player.sendMessage(new JavaComponentReplacer(((Configuration)this.configuration.get()).getMessages().getRewardTaken()).replace("{TASK}", (ComponentLike)taskConfiguration.getDisplayName()).get());
                page.update(true);
            }));
        }
    }
    
    private ChanceCommandConfiguration getRandomCommand() {
        final List<ChanceCommandConfiguration> chances = ((Configuration)this.configuration.get()).getTasks().getCommands();
        int totalChance = 0;
        for (final ChanceCommandConfiguration chanceCommandConfiguration : chances) {
            final int chance = chanceCommandConfiguration.getChange();
            if (chance < 0) {
                return null;
            }
            totalChance += chance;
        }
        final Random random = new Random();
        final int randomValue = random.nextInt(totalChance) + 1;
        int cumulativeChance = 0;
        for (final ChanceCommandConfiguration chanceCommandConfiguration2 : chances) {
            cumulativeChance += chanceCommandConfiguration2.getChange();
            if (randomValue <= cumulativeChance) {
                return chanceCommandConfiguration2;
            }
        }
        return null;
    }
    
    @Generated
    public MenuManager(final ElementTasks elementTasks, final ConfigurationProvider<Configuration> configuration, final TasksRepository tasksRepository) {
        this.elementTasks = elementTasks;
        this.configuration = configuration;
        this.tasksRepository = tasksRepository;
    }
}
