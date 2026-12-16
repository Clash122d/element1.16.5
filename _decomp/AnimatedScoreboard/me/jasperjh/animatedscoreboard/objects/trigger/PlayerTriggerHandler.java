// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.objects.trigger;

import org.bukkit.event.EventException;
import me.jasperjh.animatedscoreboard.objects.ScoreboardPlayer;
import org.bukkit.entity.Player;
import me.jasperjh.animatedscoreboard.enums.Messages;
import me.jasperjh.animatedscoreboard.objects.trigger.reflection.TriggerMethod;
import org.bukkit.event.Event;
import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;
import java.util.logging.Level;
import java.util.HashSet;
import java.util.HashMap;
import org.bukkit.event.HandlerList;
import java.util.Set;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;
import me.jasperjh.animatedscoreboard.core.PlayerScoreboardHandler;
import org.bukkit.plugin.RegisteredListener;
import java.util.Map;

public class PlayerTriggerHandler
{
    private Map<String, Trigger> triggers;
    private RegisteredListener registeredListener;
    private PlayerScoreboardHandler scoreboardHandler;
    private AnimatedScoreboard plugin;
    private final boolean enabled;
    private final Set<HandlerList> excludedHandlers;
    
    public PlayerTriggerHandler(final PlayerScoreboardHandler scoreboardHandler, final AnimatedScoreboard plugin, final boolean enabled) {
        this.triggers = new HashMap<String, Trigger>();
        this.scoreboardHandler = scoreboardHandler;
        this.plugin = plugin;
        this.enabled = enabled;
        this.excludedHandlers = new HashSet<HandlerList>();
        this.excludeHandler("com.destroystokyo.paper.event.player.PlayerHandshakeEvent");
    }
    
    public Map<String, Trigger> getTriggers() {
        return this.triggers;
    }
    
    private void excludeHandler(final String className) {
        if (!this.enabled) {
            return;
        }
        try {
            final Class<?> eventClass = Class.forName(className);
            final Method method = eventClass.getMethod("getHandlerList", (Class<?>[])new Class[0]);
            final Object handlerList = method.invoke(null, new Object[0]);
            if (handlerList instanceof HandlerList) {
                this.plugin.log(Level.INFO, "Excluding class {0} from triggers due to incompatibilities.", className);
                this.excludedHandlers.add((HandlerList)handlerList);
            }
        }
        catch (final ClassNotFoundException | NoSuchMethodException | SecurityException | IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            this.plugin.log(Level.FINE, "Error {0} while excluding class {1} from triggers, this will not break anything!", e.getMessage(), className);
        }
    }
    
    public void insert() {
        if (!this.enabled) {
            return;
        }
        if (this.registeredListener == null) {
            final Listener listener = (Listener)new Listener() {};
            this.registeredListener = new RegisteredListener(listener, (l, event) -> this.checkTrigger(event), EventPriority.MONITOR, (Plugin)this.plugin, false);
        }
        for (final HandlerList handler : HandlerList.getHandlerLists()) {
            if (this.excludedHandlers.contains(handler)) {
                continue;
            }
            handler.unregister(this.registeredListener);
            handler.register(this.registeredListener);
        }
    }
    
    public void addTrigger(final String eventName, final PlayerScoreboardTriggerTemplate boardToTrigger, final String condition, final long stayTime, final String targetPlayer, final boolean resetScoreboard) {
        if (!this.enabled) {
            return;
        }
        TriggerMethod playerMethod = null;
        try {
            final Class<?> clas = Class.forName(eventName);
            if (!Event.class.isAssignableFrom(clas)) {
                throw new ClassNotFoundException("");
            }
            playerMethod = new TriggerMethod(this.plugin);
            playerMethod.load(clas, targetPlayer);
            if (playerMethod.getMethod() == null) {
                return;
            }
        }
        catch (final ClassNotFoundException | SecurityException e) {
            Messages.TRIGGER_REGISTER_INVALID.log(this.plugin, Level.SEVERE, "%class_name%", eventName);
            return;
        }
        if (this.triggers.containsKey(eventName.toLowerCase())) {
            Messages.TRIGGER_REGISTER_SECOND.log(this.plugin, Level.SEVERE, "%class_name%", eventName);
            return;
        }
        final Trigger trigger = new Trigger(eventName, boardToTrigger, condition, stayTime, playerMethod, resetScoreboard);
        this.triggers.put(eventName.toLowerCase(), trigger);
        this.scoreboardHandler.addTriggerScoreboard(trigger.getBoardToTrigger());
        this.plugin.log(Level.INFO, "Successfully registered {0} to trigger the {1} scoreboard that will stay for {2} ticks and target player returned by the {3} method!", eventName, boardToTrigger.getName(), stayTime, targetPlayer);
    }
    
    void checkTrigger(final Event event) {
        if (!this.enabled) {
            return;
        }
        final String className = event.getClass().getName().toLowerCase();
        if (!this.triggers.containsKey(className)) {
            return;
        }
        final Trigger trigger = this.triggers.get(className);
        if (trigger.hasCondition()) {
            return;
        }
        final TriggerMethod playerMethod = trigger.getPlayerMethod();
        final Player player = (Player)playerMethod.get(event);
        final ScoreboardPlayer scoreboardPlayer = this.scoreboardHandler.getPlayer(player);
        scoreboardPlayer.switchTemporaryScoreboard(trigger);
    }
    
    public PlayerTriggerHandler listen() {
        if (!this.enabled) {
            return this;
        }
        this.insert();
        return this;
    }
    
    public PlayerTriggerHandler unlisten() {
        if (!this.enabled) {
            return this;
        }
        for (final HandlerList handler : HandlerList.getHandlerLists()) {
            handler.unregister(this.registeredListener);
        }
        this.registeredListener = null;
        return this;
    }
    
    public void clear() {
        this.triggers.clear();
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
}
