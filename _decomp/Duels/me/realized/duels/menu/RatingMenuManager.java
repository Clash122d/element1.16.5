// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.menu;

import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import ru.elementcraft.commons.java.LegacyItemConfiguration;
import java.util.List;
import java.util.ArrayList;
import me.clip.placeholderapi.PlaceholderAPI;
import java.util.Iterator;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import java.time.Duration;
import org.bukkit.event.inventory.ClickType;
import me.realized.duels.repository.entites.LeagueEntity;
import java.util.Map;
import org.bukkit.entity.Player;
import lombok.Generated;
import java.util.UUID;
import me.realized.duels.repository.WrappedCache;
import ru.boomearo.menuinv.api.InventoryPage;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.Material;
import ru.elementcraft.commons.java.JavaItemBuilder;
import org.bukkit.inventory.ItemStack;
import me.realized.duels.config.modern.rating.LeagueMenuConfiguration;
import me.realized.duels.repository.entites.DuelEntity;
import ru.boomearo.menuinv.api.TemplatePage;
import ru.boomearo.menuinv.api.icon.ElementBuilder;
import ru.boomearo.menuinv.api.icon.IconBuilder;
import ru.boomearo.menuinv.api.MenuType;
import ru.boomearo.menuinv.api.PluginPage;
import org.bukkit.plugin.Plugin;
import ru.boomearo.menuinv.api.Menu;
import me.realized.duels.repository.DuelsRepository;
import me.realized.duels.config.modern.rating.RatingConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import me.realized.duels.DuelsPlugin;

public class RatingMenuManager
{
    private final DuelsPlugin duelsPlugin;
    private final ConfigurationProvider<RatingConfiguration> configurationProvider;
    private final DuelsRepository duelsRepository;
    
    public void load() {
        this.initMainPage();
    }
    
    private void initMainPage() {
        final TemplatePage page = Menu.registerPages((Plugin)this.duelsPlugin).createTemplatePage((PluginPage)DuelsMenuPage.RATING_MAIN).setInventoryTitle(inventoryPage -> AdventureExtensionsKt.legacy((ComponentLike)((RatingConfiguration)this.configurationProvider.get()).getMenu().getTitle().asComponent())).setInventoryCloseHandler((inventoryPage, player) -> this.saveData(inventoryPage)).setMenuType(MenuType.CHEST_9X6).setStructure(new String[] { "# @ . . i . . @ #", ". . # . . . # . .", ". . . a . b . . .", ". . . . . . . . .", "# @ 1 2 3 4 5 @ #", "# # @ 6 7 8 @ # #" }).setGlobalUpdateDelay((inventoryPage, force) -> {
            if (force) {
                return Duration.ZERO;
            }
            return Duration.ofSeconds(1L);
        }).setImmutableIngredient('#', (ElementBuilder)new IconBuilder().setIconUpdate((inventoryPage, player) -> this.createEmptyItemStack(Material.LIGHT_BLUE_STAINED_GLASS_PANE, (byte)3))).setImmutableIngredient('@', (ElementBuilder)new IconBuilder().setIconUpdate((inventoryPage, player) -> this.createEmptyItemStack(Material.WHITE_STAINED_GLASS_PANE, (byte)0))).setImmutableIngredient('i', (ElementBuilder)new IconBuilder().setIconUpdate((inventoryPage, player) -> new JavaItemBuilder(((RatingConfiguration)this.configurationProvider.get()).getMenu().getInfo()).build())).setImmutableIngredient('a', (ElementBuilder)new IconBuilder().setIconUpdate((inventoryPage, player) -> {
            final LegacyItemConfiguration legacyItemConfiguration = ((RatingConfiguration)this.configurationProvider.get()).getMenu().getFirst();
            final JavaItemBuilder javaItemBuilder = new JavaItemBuilder(legacyItemConfiguration);
            javaItemBuilder.setDisplayName(PlaceholderAPI.setPlaceholders(player, legacyItemConfiguration.getDisplayName()), true);
            final List<String> replacedLore = new ArrayList<String>();
            for (final String lore : legacyItemConfiguration.getLore()) {
                replacedLore.add(PlaceholderAPI.setPlaceholders(player, lore));
            }
            javaItemBuilder.setLoreString((List)replacedLore, true);
            return javaItemBuilder.build();
        })).setImmutableIngredient('b', (ElementBuilder)new IconBuilder().setIconUpdate((inventoryPage, player) -> {
            final LegacyItemConfiguration legacyItemConfiguration = ((RatingConfiguration)this.configurationProvider.get()).getMenu().getSecond();
            final JavaItemBuilder javaItemBuilder = new JavaItemBuilder(legacyItemConfiguration);
            javaItemBuilder.setDisplayName(PlaceholderAPI.setPlaceholders(player, legacyItemConfiguration.getDisplayName()), true);
            final List<String> replacedLore = new ArrayList<String>();
            for (final String lore : legacyItemConfiguration.getLore()) {
                replacedLore.add(PlaceholderAPI.setPlaceholders(player, lore));
            }
            javaItemBuilder.setLoreString((List)replacedLore, true);
            return javaItemBuilder.build();
        }));
        for (int i = 1; i <= 8; ++i) {
            final char c = String.valueOf(i).charAt(0);
            final int finalI = i;
            page.setIngredient(c, (ElementBuilder)new IconBuilder().setIconClick((inventoryPage, itemIcon, player, clickType) -> {
                final RatingInventorySession inventorySession = (RatingInventorySession)inventoryPage.getSession();
                final DuelEntity duelEntity = inventorySession.getWrappedCache().getData();
                if (duelEntity == null) {
                    return;
                }
                final Map<Integer, LeagueMenuConfiguration> config = ((RatingConfiguration)this.configurationProvider.get()).getMenu().getLeagues();
                final LeagueMenuConfiguration leagueMenuConfiguration = config.get(finalI);
                if (leagueMenuConfiguration == null) {
                    return;
                }
                final LeagueEntity leagueEntity = duelEntity.getLeagueById(finalI);
                if (leagueEntity == null) {
                    return;
                }
                if (leagueEntity.isTaken()) {
                    return;
                }
                if (!leagueEntity.isAllowed()) {
                    return;
                }
                leagueEntity.setAllowed(false);
                leagueEntity.setTaken(true);
                inventorySession.setChanged(true);
                for (final String command : leagueMenuConfiguration.getRewards()) {
                    Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), command.replace("%player%", player.getName()));
                }
                inventoryPage.update(true);
            }).setIconClickDelay((inventoryPage, player, clickType) -> Duration.ofMillis(1L)).setIconUpdate((inventoryPage, player) -> {
                final RatingInventorySession inventorySession = (RatingInventorySession)inventoryPage.getSession();
                final DuelEntity duelEntity = inventorySession.getWrappedCache().getData();
                if (duelEntity == null) {
                    return null;
                }
                final Map<Integer, LeagueMenuConfiguration> config = ((RatingConfiguration)this.configurationProvider.get()).getMenu().getLeagues();
                final LeagueMenuConfiguration leagueMenuConfiguration = config.get(finalI);
                if (leagueMenuConfiguration == null) {
                    return null;
                }
                final long leaguePlayers = this.duelsRepository.countPlayersByRating(leagueMenuConfiguration.getMinRating(), leagueMenuConfiguration.getMaxRating());
                final LeagueEntity leagueEntity = duelEntity.getLeagueById(finalI);
                if (leagueEntity == null) {
                    return this.createLockedItemStack(duelEntity, leagueMenuConfiguration, leaguePlayers);
                }
                if (leagueEntity.isTaken()) {
                    return new JavaItemBuilder(leagueMenuConfiguration.getTaken()).replace("%rating%", "" + duelEntity.getRating()).replace("%league_players%", "" + leaguePlayers).build();
                }
                if (!leagueEntity.isAllowed()) {
                    return this.createLockedItemStack(duelEntity, leagueMenuConfiguration, leaguePlayers);
                }
                return new JavaItemBuilder(leagueMenuConfiguration.getReady()).replace("%rating%", "" + duelEntity.getRating()).replace("%league_players%", "" + leaguePlayers).build();
            }));
        }
    }
    
    private ItemStack createLockedItemStack(final DuelEntity duelEntity, final LeagueMenuConfiguration leagueMenuConfiguration, final long leaguePlayers) {
        return new JavaItemBuilder(leagueMenuConfiguration.getLocked()).replace("%rating%", "" + duelEntity.getRating()).replace("%league_players%", "" + leaguePlayers).build();
    }
    
    private ItemStack createEmptyItemStack(final Material type, final byte subId) {
        final ItemStack itemStack = new ItemStack(type, 1, (short)subId);
        final ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.setDisplayName(" ");
        itemMeta.addItemFlags(ItemFlag.values());
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }
    
    private void saveData(final InventoryPage inventoryPage) {
        final RatingInventorySession inventorySession = (RatingInventorySession)inventoryPage.getSession();
        final WrappedCache<UUID, DuelEntity> wrapper = inventorySession.getWrappedCache();
        final DuelEntity duelEntity = wrapper.getData();
        if (duelEntity != null && inventorySession.isChanged()) {
            inventorySession.setChanged(false);
            this.duelsRepository.saveAsync(duelEntity);
        }
    }
    
    @Generated
    public RatingMenuManager(final DuelsPlugin duelsPlugin, final ConfigurationProvider<RatingConfiguration> configurationProvider, final DuelsRepository duelsRepository) {
        this.duelsPlugin = duelsPlugin;
        this.configurationProvider = configurationProvider;
        this.duelsRepository = duelsRepository;
    }
}
