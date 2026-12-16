// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.messages;

import java.util.Iterator;
import org.bukkit.entity.Player;
import java.util.Collection;
import org.bukkit.command.CommandSender;
import ru.cwcode.cwutils.server.PaperServerUtils;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;

public class PaperMessage extends Message
{
    private static PaperMessage instance;
    
    private PaperMessage() {
        this("empty");
    }
    
    public PaperMessage(final String message) {
        super(message);
    }
    
    public PaperMessage(final TextComponent message) {
        super(message);
    }
    
    public static PaperMessage getInstance(final TextComponent message) {
        if (PaperMessage.instance == null) {
            PaperMessage.instance = new PaperMessage(message);
        }
        PaperMessage.instance.set(message);
        return PaperMessage.instance;
    }
    
    public static PaperMessage getInstance(final String message) {
        return getInstance(Message.from(message));
    }
    
    public static PaperMessage getInstance(final Component component) {
        if (component instanceof final TextComponent textComponent) {
            return getInstance(textComponent);
        }
        return getInstance(Message.from(component));
    }
    
    @Override
    public void send(final Audience receiver) {
        if (PaperServerUtils.isVersionBefore1_16_5()) {
            if (receiver instanceof final CommandSender commandSender) {
                commandSender.sendMessage(this.toString());
            }
            return;
        }
        receiver.sendMessage(this::get);
    }
    
    @Override
    public void send(final String name, final Collection<? extends Audience> receivers) {
        for (final Audience audience : receivers) {
            if (audience instanceof final Player player) {
                if (player.getName().equals(name)) {
                    this.send((Audience)player);
                    return;
                }
                continue;
            }
        }
    }
    
    @Override
    public void sendActionBar(final Audience receiver) {
        if (PaperServerUtils.isVersionBefore1_16_5()) {
            if (receiver instanceof final Player player) {
                player.sendActionBar(this.toString());
            }
            return;
        }
        receiver.sendActionBar(this::get);
    }
    
    @Override
    public void sendActionBar(final String name, final Collection<? extends Audience> audiences) {
        for (final Audience audience : audiences) {
            if (audience instanceof Player) {
                final Player player = (Player)audiences;
                if (player.getName().equals(name)) {
                    this.sendActionBar((Audience)player);
                    return;
                }
                continue;
            }
        }
    }
    
    @Override
    protected Message clone() {
        return new PaperMessage(this.get());
    }
}
