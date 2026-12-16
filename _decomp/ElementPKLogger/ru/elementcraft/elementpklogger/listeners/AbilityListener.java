// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementpklogger.listeners;

import lombok.Generated;
import ru.elementcraft.elementpklogger.ElementLogEntry;
import com.projectkorra.projectkorra.event.ElementChangeDebugEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.BendingPlayer;
import ru.elementcraft.elementpklogger.SimpleLogger;
import com.projectkorra.projectkorra.ability.Ability;
import ru.elementcraft.elementpklogger.LogEntry;
import ru.elementcraft.elementpklogger.PKLogEntry;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.event.AbilityStartEvent;
import ru.elementcraft.elementpklogger.managers.LoggerManager;
import ru.elementcraft.elementpklogger.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.event.Listener;

public class AbilityListener implements Listener
{
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final LoggerManager loggerManager;
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void onAbilityStartEvent(final AbilityStartEvent e) {
        final Ability ability = e.getAbility();
        if (ability instanceof PassiveAbility && !((Configuration)this.configurationProvider.get()).isLogPassiveAbilities()) {
            return;
        }
        final String abilityName = ability.getName();
        if (((Configuration)this.configurationProvider.get()).getIgnoreLogAbilities().contains(abilityName)) {
            return;
        }
        final SimpleLogger simpleLogger = this.loggerManager.getSimplePkLogger();
        if (simpleLogger == null) {
            return;
        }
        final BendingPlayer bendingPlayer = e.getBendingPlayer();
        final Player player = bendingPlayer.getPlayer();
        final PKLogEntry logEntry = new PKLogEntry(System.currentTimeMillis(), this.loggerManager.getTps(), this.loggerManager.getCpu(false), abilityName, player.getName(), player.getLocation());
        simpleLogger.writeLog(logEntry);
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onElementChangeDebugEvent(final ElementChangeDebugEvent e) {
        if (!((Configuration)this.configurationProvider.get()).isDebugElements()) {
            return;
        }
        final SimpleLogger simpleLogger = this.loggerManager.getSimpleElementLogger();
        if (simpleLogger == null) {
            return;
        }
        final ElementLogEntry logEntry = new ElementLogEntry(System.currentTimeMillis(), e.getPlayer(), e.getElement(), e.getAction(), e.getThrowable());
        simpleLogger.writeLog(logEntry);
    }
    
    @Generated
    public AbilityListener(final ConfigurationProvider<Configuration> configurationProvider, final LoggerManager loggerManager) {
        this.configurationProvider = configurationProvider;
        this.loggerManager = loggerManager;
    }
}
