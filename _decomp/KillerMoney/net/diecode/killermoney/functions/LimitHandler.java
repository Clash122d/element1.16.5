// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.functions;

import java.util.Iterator;
import net.diecode.killermoney.objects.PlayerWorldProperties;
import net.diecode.killermoney.objects.CCommand;
import net.diecode.killermoney.objects.CItem;
import net.diecode.killermoney.objects.WorldProperties;
import net.diecode.killermoney.objects.EntityProperties;
import org.bukkit.entity.EntityType;
import java.util.Map;
import net.diecode.killermoney.managers.EntityManager;
import org.bukkit.event.EventHandler;
import net.diecode.killermoney.managers.LanguageManager;
import net.diecode.killermoney.Utils;
import net.diecode.killermoney.enums.LanguageString;
import net.diecode.killermoney.events.KMLimitReachedEvent;
import org.bukkit.plugin.Plugin;
import net.diecode.killermoney.configs.DefaultConfig;
import net.diecode.killermoney.BukkitMain;
import org.bukkit.Bukkit;
import org.bukkit.event.Listener;

public class LimitHandler implements Listener
{
    private static int minuteLeftToReset;
    
    public LimitHandler() {
        Bukkit.getScheduler().runTaskTimer((Plugin)BukkitMain.getInstance(), (Runnable)new Runnable() {
            @Override
            public void run() {
                if (LimitHandler.minuteLeftToReset < 1) {
                    LimitHandler.reset();
                    LimitHandler.minuteLeftToReset = DefaultConfig.getLimitResetTime() * 60;
                }
                else {
                    --LimitHandler.minuteLeftToReset;
                }
            }
        }, 1200L, 1200L);
    }
    
    @EventHandler
    public void onLimitReached(final KMLimitReachedEvent e) {
        MessageHandler.process(e.getKiller(), LanguageManager.cGet(LanguageString.GENERAL_LIMIT_REACHED, Utils.getRemainingTimeHumanFormat(getMinuteLeftToReset())));
    }
    
    public static void reset() {
        for (final Map.Entry<EntityType, EntityProperties> properties : EntityManager.getEntityProperties().entrySet()) {
            final EntityProperties ep = properties.getValue();
            for (final WorldProperties wp : ep.getWorldProperties()) {
                if (wp.getMoneyProperties() != null) {
                    wp.getMoneyProperties().getLimitCounter().clear();
                }
                if (wp.getCItemProperties() != null) {
                    for (final CItem cItem : wp.getCItemProperties().getCItems()) {
                        cItem.getLimitCounter().clear();
                    }
                }
                if (wp.getCCommandProperties() != null) {
                    for (final CCommand cCommand : wp.getCCommandProperties().getCCommands()) {
                        cCommand.getLimitCounter().clear();
                    }
                }
                if (wp instanceof final PlayerWorldProperties pwp) {
                    if (pwp.getCashTransferProperties() == null) {
                        continue;
                    }
                    pwp.getCashTransferProperties().getLimitCounter().clear();
                }
            }
        }
    }
    
    public static int getMinuteLeftToReset() {
        return LimitHandler.minuteLeftToReset;
    }
    
    static {
        LimitHandler.minuteLeftToReset = DefaultConfig.getLimitResetTime() * 60;
    }
}
