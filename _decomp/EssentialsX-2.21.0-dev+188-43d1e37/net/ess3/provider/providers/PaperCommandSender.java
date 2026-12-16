// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import net.kyori.adventure.identity.Identified;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.audience.MessageType;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import net.kyori.adventure.identity.Identity;
import org.bukkit.Bukkit;
import io.papermc.paper.text.PaperComponents;
import org.bukkit.command.CommandSender;
import java.util.function.Consumer;
import org.bukkit.command.ConsoleCommandSender;

public class PaperCommandSender extends BukkitSenderProvider
{
    private static final boolean FORWARDING_SENDER_AVAILABLE;
    
    public PaperCommandSender(final ConsoleCommandSender base, final MessageHook hook) {
        super(base, hook);
    }
    
    public static boolean forwardingSenderAvailable() {
        return PaperCommandSender.FORWARDING_SENDER_AVAILABLE;
    }
    
    public static CommandSender createCommandSender(final Consumer<String> consumer) {
        if (!forwardingSenderAvailable()) {
            return null;
        }
        return Bukkit.createCommandSender(component -> consumer.accept(PaperComponents.legacySectionSerializer().serialize(component)));
    }
    
    public void sendMessage(@NotNull final Identity identity, @NotNull final Component message, @NotNull final MessageType type) {
        this.sendDumbComponent(message);
    }
    
    public void sendMessage(final ComponentLike message) {
        this.sendDumbComponent(message.asComponent());
    }
    
    public void sendMessage(@NotNull final Identified source, final ComponentLike message) {
        this.sendDumbComponent(message.asComponent());
    }
    
    public void sendMessage(@NotNull final Identity source, final ComponentLike message) {
        this.sendDumbComponent(message.asComponent());
    }
    
    public void sendMessage(@NotNull final Component message) {
        this.sendDumbComponent(message);
    }
    
    public void sendMessage(@NotNull final Identified source, @NotNull final Component message) {
        this.sendDumbComponent(message);
    }
    
    public void sendMessage(@NotNull final Identity source, @NotNull final Component message) {
        this.sendDumbComponent(message);
    }
    
    public void sendMessage(final ComponentLike message, @NotNull final MessageType type) {
        this.sendDumbComponent(message.asComponent());
    }
    
    public void sendMessage(@NotNull final Identified source, final ComponentLike message, @NotNull final MessageType type) {
        this.sendDumbComponent(message.asComponent());
    }
    
    public void sendMessage(@NotNull final Identity source, final ComponentLike message, @NotNull final MessageType type) {
        this.sendDumbComponent(message.asComponent());
    }
    
    public void sendMessage(@NotNull final Component message, @NotNull final MessageType type) {
        this.sendDumbComponent(message);
    }
    
    public void sendMessage(@NotNull final Identified source, @NotNull final Component message, @NotNull final MessageType type) {
        this.sendDumbComponent(message);
    }
    
    public void sendDumbComponent(final Component message) {
        this.sendMessage(PaperComponents.legacySectionSerializer().serialize(message));
    }
    
    @NotNull
    public Component name() {
        return this.base.name();
    }
    
    static {
        boolean jmpHappy;
        try {
            Bukkit.createCommandSender(component -> {});
            jmpHappy = true;
        }
        catch (final NoSuchMethodError ignored) {
            jmpHappy = false;
        }
        FORWARDING_SENDER_AVAILABLE = jmpHappy;
    }
}
