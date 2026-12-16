// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.secondhotbar.hud;

import org.bukkit.event.player.PlayerResourcePackStatusEvent;
import org.bukkit.metadata.FixedMetadataValue;
import dev.lone.itemsadder.api.FontImages.PlayerCustomHudWrapper;
import org.bukkit.metadata.MetadataValue;
import dev.lone.itemsadder.api.FontImages.PlayerHudsHolderWrapper;
import com.projectkorra.projectkorra.config.GeneralConfig;
import com.projectkorra.projectkorra.secondhotbar.HotbarState;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import java.util.HashSet;
import org.bukkit.entity.Player;
import java.util.Set;
import dev.lone.itemsadder.api.FontImages.FontImageWrapper;
import com.projectkorra.projectkorra.ProjectKorra;
import lombok.Generated;
import java.util.logging.Logger;

public class SecondHotbarHudService
{
    @Generated
    private static final Logger log;
    private final ProjectKorra projectKorra;
    private final String HOLDER_KEY = "hud_holder";
    private final String HUD_WRAPPER_KEY = "hud_wrapper";
    private FontImageWrapper firstIcon;
    private FontImageWrapper secondIcon;
    private final Set<Player> playersAwaitingResourcePack;
    
    public SecondHotbarHudService(final ProjectKorra projectKorra) {
        this.playersAwaitingResourcePack = new HashSet<Player>();
        this.projectKorra = projectKorra;
        Bukkit.getPluginManager().registerEvents((Listener)new SecondHotbarHudListener(this), (Plugin)projectKorra);
    }
    
    public void updateHud(final Player player, final HotbarState state) {
        final boolean isEnabled = GeneralConfig.getInstance().isSecondHotbarSystemIsEnabled();
        if (!isEnabled) {
            return;
        }
        if (!player.hasMetadata("hud_wrapper")) {
            return;
        }
        final PlayerHudsHolderWrapper holder = (PlayerHudsHolderWrapper)player.getMetadata("hud_holder").get(0).value();
        final PlayerCustomHudWrapper hud = (PlayerCustomHudWrapper)player.getMetadata("hud_wrapper").get(0).value();
        if (holder == null || hud == null) {
            return;
        }
        if (this.firstIcon == null || this.secondIcon == null) {
            SecondHotbarHudService.log.warning("\u0418\u043a\u043e\u043d\u043a\u0438 \u0445\u043e\u0442\u0431\u0430\u0440\u0430 \u043d\u0435 \u0437\u0430\u0433\u0440\u0443\u0436\u0435\u043d\u044b!");
            return;
        }
        hud.clearFontImagesAndRefresh();
        hud.addFontImage(state.isFirst() ? this.firstIcon : this.secondIcon);
        holder.sendUpdate();
    }
    
    public void updateHud(final Player player) {
        final HotbarState state = ProjectKorra.getSecondHotbarService().getHotbarState(player);
        this.updateHud(player, state);
    }
    
    public void onJoin(final Player player) {
        final PlayerHudsHolderWrapper hudHolder = new PlayerHudsHolderWrapper(player);
        player.setMetadata("hud_holder", (MetadataValue)new FixedMetadataValue((Plugin)ProjectKorra.getPlugin(), (Object)hudHolder));
        final PlayerCustomHudWrapper hud = new PlayerCustomHudWrapper(hudHolder, "korra_abilities:hotbar_symbol");
        if (!hud.exists()) {
            SecondHotbarHudService.log.severe("\u041d\u0435 \u0441\u0443\u0449\u0435\u0441\u0442\u0432\u0443\u0435\u0442 hud'a hotbar_symbol!");
            return;
        }
        hud.setVisible(true);
        hudHolder.recalculateOffsets();
        hudHolder.sendUpdate();
        player.setMetadata("hud_wrapper", (MetadataValue)new FixedMetadataValue((Plugin)ProjectKorra.getPlugin(), (Object)hud));
        this.playersAwaitingResourcePack.add(player);
        Bukkit.getScheduler().runTaskLater((Plugin)ProjectKorra.getPlugin(), () -> {
            if (this.playersAwaitingResourcePack.contains(player)) {
                this.playersAwaitingResourcePack.remove(player);
                this.updateHud(player);
            }
        }, 200L);
    }
    
    public void onQuit(final Player player) {
        this.playersAwaitingResourcePack.remove(player);
        if (player.hasMetadata("hud_holder")) {
            player.removeMetadata("hud_holder", (Plugin)ProjectKorra.getPlugin());
        }
        if (player.hasMetadata("hud_wrapper")) {
            player.removeMetadata("hud_wrapper", (Plugin)ProjectKorra.getPlugin());
        }
    }
    
    public void onResourcePackStatus(final Player player, final PlayerResourcePackStatusEvent.Status status) {
        if (!this.playersAwaitingResourcePack.contains(player)) {
            return;
        }
        switch (status) {
            case SUCCESSFULLY_LOADED: {
                this.playersAwaitingResourcePack.remove(player);
                Bukkit.getScheduler().runTaskLater((Plugin)ProjectKorra.getPlugin(), () -> this.updateHud(player), 10L);
                break;
            }
            case DECLINED:
            case FAILED_DOWNLOAD: {
                this.playersAwaitingResourcePack.remove(player);
                this.updateHud(player);
                break;
            }
            case ACCEPTED: {
                SecondHotbarHudService.log.info("\u0418\u0433\u0440\u043e\u043a " + player.getName() + " \u043f\u0440\u0438\u043d\u044f\u043b \u0440\u0435\u0441\u0443\u0440\u0441\u043f\u0430\u043a");
                break;
            }
        }
    }
    
    public void onItemsAdderLoaded() {
        try {
            this.firstIcon = new FontImageWrapper("korra_abilities:hotbar_first");
            this.secondIcon = new FontImageWrapper("korra_abilities:hotbar_second");
            if (this.firstIcon.exists() && this.secondIcon.exists()) {
                SecondHotbarHudService.log.info("\u0418\u043a\u043e\u043d\u043a\u0438 \u0445\u043e\u0442\u0431\u0430\u0440\u0430 \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u0437\u0430\u0433\u0440\u0443\u0436\u0435\u043d\u044b!");
            }
            else {
                SecondHotbarHudService.log.severe("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u043d\u0430\u0439\u0442\u0438 \u0438\u043a\u043e\u043d\u043a\u0438 \u0445\u043e\u0442\u0431\u0430\u0440\u0430 \u0432 ItemsAdder!");
            }
        }
        catch (final Exception e) {
            SecondHotbarHudService.log.severe("\u041e\u0448\u0438\u0431\u043a\u0430 \u043f\u0440\u0438 \u0437\u0430\u0433\u0440\u0443\u0437\u043a\u0435 \u0438\u043a\u043e\u043d\u043e\u043a \u0445\u043e\u0442\u0431\u0430\u0440\u0430: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    static {
        log = Logger.getLogger(SecondHotbarHudService.class.getName());
    }
}
