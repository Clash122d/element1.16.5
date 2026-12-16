// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.event;

import org.bukkit.command.CommandSender;
import org.by1337.blib.command.CommandException;
import org.bukkit.Bukkit;
import org.by1337.blib.command.argument.ArgumentMap;
import org.by1337.blib.command.argument.ArgumentStrings;
import org.by1337.blib.command.argument.ArgumentFloat;
import org.by1337.blib.command.argument.Argument;
import org.by1337.blib.command.argument.ArgumentEnumValue;
import org.bukkit.Sound;
import java.util.Iterator;
import org.by1337.bauction.Main;
import java.util.List;
import java.util.Locale;
import java.util.HashMap;
import org.by1337.blib.configuration.YamlContext;
import org.by1337.blib.command.Command;
import java.util.Map;

public class EventManager
{
    private final Map<String, EventListener> listenerMap;
    private final Command<Event> command;
    
    public EventManager(final YamlContext context) {
        this.listenerMap = new HashMap<String, EventListener>();
        this.command = (Command<Event>)new Command("");
        this.initCommands();
        context.getMap("listeners", (Class)YamlContext.class).forEach((k, v) -> {
            final EventType event = EventType.valueOf(v.getAsString("event").toUpperCase(Locale.ENGLISH));
            final List commands = v.getList("commands", (Class)String.class);
            this.listenerMap.put(k, new EventListener(event, commands, this.command));
        });
    }
    
    public void onEvent(final Event event) {
        for (final String s : this.listenerMap.keySet()) {
            final EventListener listener = this.listenerMap.get(s);
            try {
                listener.onEvent(event);
            }
            catch (final Throwable t) {
                Main.getMessage().error("An error occurred while event listener %s was processing the event.", t, new Object[] { s });
            }
        }
    }
    
    private void initCommands() {
        this.command.addSubCommand(new Command("[SOUND]").argument((Argument)new ArgumentEnumValue("sound", (Class)Sound.class)).argument((Argument)new ArgumentFloat("volume")).argument((Argument)new ArgumentFloat("pitch")).executor((event, args) -> {
            final Sound s = (Sound)args.getOrThrow((Object)"sound", "Use: [SOUND] <sound> <?volume> <?pitch>");
            final float volume = (float)args.getOrDefault((Object)"volume", (Object)1.0f);
            final float pitch = (float)args.getOrDefault((Object)"pitch", (Object)1.0f);
            Main.getMessage().sendSound(event.getPlayer(), s, volume, pitch);
        })).addSubCommand(new Command("[MESSAGE]").argument((Argument)new ArgumentStrings("message")).executor((event, args) -> {
            final String msg = (String)args.getOrThrow((Object)"message", "Use: [MESSAGE] <message>");
            Main.getMessage().sendMsg((CommandSender)event.getPlayer(), event.replace(msg));
        })).addSubCommand(new Command("[CONSOLE]").argument((Argument)new ArgumentStrings("command")).executor((event, args) -> {
            final String msg = (String)args.getOrThrow((Object)"command", "Use: [CONSOLE] <command>");
            Bukkit.getScheduler().runTask(Main.getInstance(), () -> Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), Main.getMessage().messageBuilder(event.replace(msg))));
        })).addSubCommand(new Command("[PLAYER]").argument((Argument)new ArgumentStrings("command")).executor((event, args) -> {
            final String msg = (String)args.getOrThrow((Object)"command", "Use: [PLAYER] <command>");
            Bukkit.getScheduler().runTask(Main.getInstance(), () -> event.getPlayer().performCommand(Main.getMessage().messageBuilder(event.replace(msg))));
        }));
    }
}
