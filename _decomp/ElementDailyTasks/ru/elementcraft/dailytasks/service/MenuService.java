// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.dailytasks.service;

import org.bukkit.event.inventory.ClickType;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import ru.boomearo.menuinv.api.InventoryPage;
import java.util.Map;
import java.util.Set;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import org.bukkit.Material;
import ru.elementcraft.commons.paper.ExtensionsKt;
import kotlin.TuplesKt;
import kotlin.Pair;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import net.kyori.adventure.text.minimessage.tag.resolver.Formatter;
import org.bukkit.command.CommandSender;
import ru.elementcraft.dailytasks.model.exception.RewardAlreadyClaimedException;
import me.lucko.helper.Schedulers;
import net.kyori.adventure.text.TextComponent;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import java.util.UUID;
import net.kyori.adventure.text.Component;
import kotlin.collections.CollectionsKt;
import ru.elementcraft.dailytasks.model.task.Task;
import java.util.Collection;
import org.bukkit.inventory.ItemStack;
import ru.boomearo.menuinv.api.Menu;
import org.bukkit.entity.Player;
import java.util.Iterator;
import ru.boomearo.menuinv.api.TemplatePage;
import ru.boomearo.menuinv.api.icon.IconBuilder;
import ru.boomearo.menuinv.api.icon.ElementBuilder;
import kotlin.text.CharsKt;
import kotlin.collections.IntIterator;
import kotlin.ranges.IntRange;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import ru.boomearo.menuinv.api.PluginPage;
import me.lucko.helper.terminable.TerminableConsumer;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.paper.NamelessPluginPage;
import ru.elementcraft.dailytasks.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Singleton;
import me.lucko.helper.terminable.module.TerminableModule;

@Singleton
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000^
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0006
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010	
                                                   \u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b	\u0010
                                                   J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J0\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020"2\u0006\u0010#\u001a\u00020"2\u0006\u0010$\u001a\u00020"H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u000b\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006%""" }, d2 = { "Lru/elementcraft/dailytasks/service/MenuService;", "Lme/lucko/helper/terminable/module/TerminableModule;", "plugin", "Lorg/bukkit/plugin/Plugin;", "dailyTasksService", "Lru/elementcraft/dailytasks/service/DailyTasksService;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/dailytasks/configuration/Configuration;", "<init>", "(Lorg/bukkit/plugin/Plugin;Lru/elementcraft/dailytasks/service/DailyTasksService;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "config", "getConfig", "()Lru/elementcraft/dailytasks/configuration/Configuration;", "root", "Lru/elementcraft/commons/paper/NamelessPluginPage;", "setup", "", "consumer", "Lme/lucko/helper/terminable/TerminableConsumer;", "open", "player", "Lorg/bukkit/entity/Player;", "renderTaskIcon", "Lorg/bukkit/inventory/ItemStack;", "taskIndex", "", "handleTaskIconClick", "replaceTaskPlaceholders", "template", "Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "description", "Lnet/kyori/adventure/text/Component;", "reward", "", "progress", "goal", "element-daily-tasks" })
@SourceDebugExtension({ """
                        SMAP
                        MenuService.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 MenuService.kt
                        ru/elementcraft/dailytasks/service/MenuService
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,141:1
                        1863#2,2:142
                        1782#2,4:144
                        1755#2,3:148
                        *S KotlinDebug
                        *F
                        + 1 MenuService.kt
                        ru/elementcraft/dailytasks/service/MenuService
                        *L
                        39#1:142,2
                        62#1:144,4
                        99#1:148,3
                        *E
                        """ })
public final class MenuService implements TerminableModule
{
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final DailyTasksService dailyTasksService;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final NamelessPluginPage root;
    
    @Inject
    public MenuService(@NotNull final Plugin plugin, @NotNull final DailyTasksService dailyTasksService, @NotNull final ConfigurationProvider<Configuration> configurationProvider) {
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)dailyTasksService, "dailyTasksService");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        this.plugin = plugin;
        this.dailyTasksService = dailyTasksService;
        this.configurationProvider = configurationProvider;
        this.root = new NamelessPluginPage(this.plugin);
    }
    
    private final Configuration getConfig() {
        return (Configuration)this.configurationProvider.get();
    }
    
    public void setup(@NotNull final TerminableConsumer consumer) {
        Intrinsics.checkNotNullParameter((Object)consumer, "consumer");
        final TemplatePage $this$setup_u24lambda_u245 = this.getConfig().getGui().registerMenu(this.plugin, (PluginPage)this.root, new TagResolver[0]);
        final int n = 0;
        final Iterable $this$forEach$iv = (Iterable)new IntRange(1, 3);
        final int $i$f$forEach = 0;
        final Iterator iterator = $this$forEach$iv.iterator();
        while (iterator.hasNext()) {
            final int taskIndex;
            final int element$iv = taskIndex = ((IntIterator)iterator).nextInt();
            final int n2 = 0;
            $this$setup_u24lambda_u245.setImmutableIngredient(CharsKt.digitToChar(taskIndex), (ElementBuilder)new IconBuilder().setIconUpdate(MenuService::setup$lambda$5$lambda$2$lambda$0).setIconClick(MenuService::setup$lambda$5$lambda$2$lambda$1));
        }
        $this$setup_u24lambda_u245.setImmutableIngredient('+', (ElementBuilder)new IconBuilder().setIconUpdate(MenuService::setup$lambda$5$lambda$3).setIconClick(MenuService::setup$lambda$5$lambda$4));
    }
    
    public final void open(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Menu.open((PluginPage)this.root, player);
    }
    
    private final ItemStack renderTaskIcon(final int taskIndex, final Player player) {
        final UUID uniqueId = player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final UUID playerUuid = uniqueId;
        if (taskIndex == Integer.MIN_VALUE) {
            final Iterable $this$count$iv = this.dailyTasksService.getTasks();
            final int $i$f$count = 0;
            int n;
            if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
                n = 0;
            }
            else {
                int count$iv = 0;
                for (final Object element$iv : $this$count$iv) {
                    final Task it = (Task)element$iv;
                    final int n2 = 0;
                    if (it.isCompleted(playerUuid) && ++count$iv < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
                n = count$iv;
            }
            final int progress = n;
            final int goal = this.dailyTasksService.getTasks().size();
            final ItemConfiguration describingItemTemplate = this.getConfig().getGui().findDescribingItemTemplate(this.dailyTasksService.hasClaimedReward(playerUuid, taskIndex) ? "\u0411\u043e\u043d\u0443\u0441\u043d\u043e\u0435, \u043f\u043e\u043b\u0443\u0447\u0435\u043d\u0430 \u043d\u0430\u0433\u0440\u0430\u0434\u0430" : ((progress < goal) ? "\u0411\u043e\u043d\u0443\u0441\u043d\u043e\u0435, \u043d\u0435 \u0432\u044b\u043f\u043e\u043b\u043d\u0435\u043d\u043e" : "\u0411\u043e\u043d\u0443\u0441\u043d\u043e\u0435, \u0432\u044b\u043f\u043e\u043b\u043d\u0435\u043d\u043e"));
            final TextComponent empty = Component.empty();
            Intrinsics.checkNotNullExpressionValue((Object)empty, "empty(...)");
            return this.replaceTaskPlaceholders(describingItemTemplate, (Component)empty, this.getConfig().getBonusTaskReward(), progress, goal);
        }
        final Task task = this.dailyTasksService.getTasks().get(taskIndex);
        return this.replaceTaskPlaceholders(this.getConfig().getGui().findDescribingItemTemplate(this.dailyTasksService.hasClaimedReward(playerUuid, taskIndex) ? "\u0421\u0442\u0430\u043d\u0434\u0430\u0440\u0442\u043d\u043e\u0435, \u043f\u043e\u043b\u0443\u0447\u0435\u043d\u0430 \u043d\u0430\u0433\u0440\u0430\u0434\u0430" : (task.isCompleted(playerUuid) ? "\u0421\u0442\u0430\u043d\u0434\u0430\u0440\u0442\u043d\u043e\u0435, \u0432\u044b\u043f\u043e\u043b\u043d\u0435\u043d\u043e" : "\u0421\u0442\u0430\u043d\u0434\u0430\u0440\u0442\u043d\u043e\u0435, \u043d\u0435 \u0432\u044b\u043f\u043e\u043b\u043d\u0435\u043d\u043e")), task.getDescription(), this.getConfig().getDefaultTaskReward(), task.progressOf(playerUuid), task.getGoal());
    }
    
    private final void handleTaskIconClick(final int taskIndex, final Player player) {
        if (taskIndex == Integer.MIN_VALUE) {
            final Iterable $this$any$iv = this.dailyTasksService.getTasks();
            final int $i$f$any = 0;
            boolean b = false;
            Label_0115: {
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    b = false;
                }
                else {
                    for (final Object element$iv : $this$any$iv) {
                        final Task it = (Task)element$iv;
                        final int n = 0;
                        final Task task2 = it;
                        final UUID uniqueId = player.getUniqueId();
                        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
                        if (!task2.isCompleted(uniqueId)) {
                            b = true;
                            break Label_0115;
                        }
                    }
                    b = false;
                }
            }
            if (b) {
                return;
            }
        }
        else {
            final Task task3;
            final Task task = task3 = this.dailyTasksService.getTasks().get(taskIndex);
            final UUID uniqueId2 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId2, "getUniqueId(...)");
            if (!task3.isCompleted(uniqueId2)) {
                return;
            }
        }
        Schedulers.builder().sync().after(1L).run(MenuService::handleTaskIconClick$lambda$8);
        long reward = 0L;
        try {
            reward = this.dailyTasksService.claimReward(player, taskIndex);
        }
        catch (final RewardAlreadyClaimedException e) {
            player.sendMessage(this.getConfig().getMessages().getTaskClaimFailureAlreadyClaimed());
            return;
        }
        AdventureExtensionsKt.sendMessage((CommandSender)player, this.getConfig().getMessages().getTaskClaimSuccess(), new TagResolver[] { Formatter.number("reward", (Number)reward) });
    }
    
    private final ItemStack replaceTaskPlaceholders(final ItemConfiguration template, final Component description, final long reward, final long progress, final long goal) {
        return ItemConfiguration.copy$default(template, (Material)null, 0, (ComponentWrapper)null, ExtensionsKt.wrap((Collection)ExtensionsKt.replacePlain((Collection)ExtensionsKt.replaceComponent((Collection)template.getLore(), new Pair[] { TuplesKt.to((Object)"%description%", (Object)description) }), new Pair[] { TuplesKt.to((Object)"%progress%", (Object)String.valueOf(progress)), TuplesKt.to((Object)"%goal%", (Object)String.valueOf(goal)), TuplesKt.to((Object)"%reward%", (Object)String.valueOf(reward)) })), (Set)null, (Map)null, (String)null, (Short)null, (Map)null, 503, (Object)null).toItem();
    }
    
    private static final ItemStack setup$lambda$5$lambda$2$lambda$0(final MenuService this$0, final int $taskIndex, final InventoryPage <unused var>, final Player player) {
        final int taskIndex = $taskIndex - 1;
        Intrinsics.checkNotNull((Object)player);
        return this$0.renderTaskIcon(taskIndex, player);
    }
    
    private static final void setup$lambda$5$lambda$2$lambda$1(final MenuService this$0, final int $taskIndex, final InventoryPage <unused var>, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        final int taskIndex = $taskIndex - 1;
        Intrinsics.checkNotNull((Object)player);
        this$0.handleTaskIconClick(taskIndex, player);
    }
    
    private static final ItemStack setup$lambda$5$lambda$3(final MenuService this$0, final InventoryPage <unused var>, final Player player) {
        final int taskIndex = Integer.MIN_VALUE;
        Intrinsics.checkNotNull((Object)player);
        return this$0.renderTaskIcon(taskIndex, player);
    }
    
    private static final void setup$lambda$5$lambda$4(final MenuService this$0, final InventoryPage <unused var>, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        final int taskIndex = Integer.MIN_VALUE;
        Intrinsics.checkNotNull((Object)player);
        this$0.handleTaskIconClick(taskIndex, player);
    }
    
    private static final void handleTaskIconClick$lambda$8(final MenuService this$0, final Player $player) {
        this$0.open($player);
    }
}
