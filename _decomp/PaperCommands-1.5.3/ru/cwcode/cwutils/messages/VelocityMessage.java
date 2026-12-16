// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.messages;

import java.util.Iterator;
import com.velocitypowered.api.proxy.Player;
import java.util.Collection;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;

public class VelocityMessage extends Message
{
    private static VelocityMessage instance;
    
    private VelocityMessage() {
        this("empty");
    }
    
    public VelocityMessage(final String message) {
        super(message);
    }
    
    public VelocityMessage(final TextComponent message) {
        super(message);
    }
    
    public static VelocityMessage getInstance(final TextComponent message) {
        if (VelocityMessage.instance == null) {
            VelocityMessage.instance = new VelocityMessage(message);
        }
        VelocityMessage.instance.set(message);
        return VelocityMessage.instance;
    }
    
    public static VelocityMessage getInstance(final String message) {
        return getInstance(Message.from(message));
    }
    
    public static VelocityMessage getInstance(final Component component) {
        if (component instanceof final TextComponent textComponent) {
            return getInstance(textComponent);
        }
        return getInstance(Message.from(component));
    }
    
    @Override
    public void send(final Audience player) {
        player.sendMessage(this::get);
    }
    
    @Override
    public void send(final String name, final Collection<? extends Audience> receivers) {
        for (final Audience audience : receivers) {
            if (audience instanceof final Player player) {
                if (player.getUsername().equals(name)) {
                    this.send((Audience)player);
                    return;
                }
                continue;
            }
        }
    }
    
    @Override
    public void sendActionBar(final Audience player) {
        player.sendActionBar(this::get);
    }
    
    @Override
    public void sendActionBar(final String name, final Collection<? extends Audience> audiences) {
        for (final Audience audience : audiences) {
            if (audience instanceof Player) {
                final Player player = (Player)audiences;
                if (player.getUsername().equals(name)) {
                    this.sendActionBar((Audience)player);
                    return;
                }
                continue;
            }
        }
    }
    
    @Override
    protected Message clone() {
        return new VelocityMessage(this.get());
    }
}
