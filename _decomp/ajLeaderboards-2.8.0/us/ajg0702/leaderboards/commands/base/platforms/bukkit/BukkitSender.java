// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.commands.base.platforms.bukkit;

import us.ajg0702.leaderboards.libs.kyori.adventure.inventory.Book;
import us.ajg0702.leaderboards.libs.kyori.adventure.sound.SoundStop;
import us.ajg0702.leaderboards.libs.kyori.adventure.sound.Sound;
import us.ajg0702.leaderboards.libs.kyori.adventure.bossbar.BossBar;
import us.ajg0702.leaderboards.libs.kyori.adventure.title.TitlePart;
import us.ajg0702.leaderboards.libs.kyori.adventure.title.Title;
import us.ajg0702.leaderboards.libs.kyori.adventure.audience.MessageType;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.Component;
import us.ajg0702.leaderboards.libs.kyori.adventure.identity.Identity;
import us.ajg0702.leaderboards.libs.kyori.adventure.identity.Identified;
import org.jetbrains.annotations.NotNull;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.ComponentLike;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import us.ajg0702.leaderboards.libs.kyori.adventure.platform.bukkit.BukkitAudiences;
import us.ajg0702.leaderboards.libs.kyori.adventure.audience.Audience;
import us.ajg0702.leaderboards.commands.base.CommandSender;

public class BukkitSender extends CommandSender implements Audience
{
    private static BukkitAudiences adventure;
    private final Audience audience;
    private final org.bukkit.command.CommandSender handle;
    
    public static void setAdventure(final BukkitAudiences bukkitAudiences) {
        BukkitSender.adventure = bukkitAudiences;
    }
    
    public static void setAdventure(final Plugin plugin) {
        BukkitSender.adventure = BukkitAudiences.create(plugin);
    }
    
    public BukkitSender(final org.bukkit.command.CommandSender handle) {
        this.handle = handle;
        this.audience = BukkitSender.adventure.sender(handle);
    }
    
    @Override
    public boolean hasPermission(final String permission) {
        return permission == null || this.handle.hasPermission(permission);
    }
    
    @Override
    public boolean isPlayer() {
        return this.handle instanceof Player;
    }
    
    @Override
    public org.bukkit.command.CommandSender getHandle() {
        return this.handle;
    }
    
    @Override
    public void sendMessage(@NotNull final ComponentLike message) {
        this.audience.sendMessage(message);
    }
    
    @Override
    public void sendMessage(@NotNull final Identified source, @NotNull final ComponentLike message) {
        this.audience.sendMessage(source, message);
    }
    
    @Override
    public void sendMessage(@NotNull final Identity source, @NotNull final ComponentLike message) {
        this.audience.sendMessage(source, message);
    }
    
    @Override
    public void sendMessage(@NotNull final Component message) {
        this.audience.sendMessage(message);
    }
    
    @Override
    public void sendMessage(@NotNull final Identified source, @NotNull final Component message) {
        this.audience.sendMessage(source, message);
    }
    
    @Override
    public void sendMessage(@NotNull final Identity source, @NotNull final Component message) {
        this.audience.sendMessage(source, message);
    }
    
    @Override
    public void sendMessage(@NotNull final ComponentLike message, @NotNull final MessageType type) {
        this.audience.sendMessage(message, type);
    }
    
    @Override
    public void sendMessage(@NotNull final Identified source, @NotNull final ComponentLike message, @NotNull final MessageType type) {
        this.audience.sendMessage(source, message, type);
    }
    
    @Override
    public void sendMessage(@NotNull final Identity source, @NotNull final ComponentLike message, @NotNull final MessageType type) {
        this.audience.sendMessage(source, message, type);
    }
    
    @Override
    public void sendMessage(@NotNull final Component message, @NotNull final MessageType type) {
        this.audience.sendMessage(message, type);
    }
    
    @Override
    public void sendMessage(@NotNull final Identified source, @NotNull final Component message, @NotNull final MessageType type) {
        this.audience.sendMessage(source, message, type);
    }
    
    @Override
    public void sendMessage(@NotNull final Identity source, @NotNull final Component message, @NotNull final MessageType type) {
        this.audience.sendMessage(source, message, type);
    }
    
    @Override
    public void sendActionBar(@NotNull final ComponentLike message) {
        this.audience.sendActionBar(message);
    }
    
    @Override
    public void sendActionBar(@NotNull final Component message) {
        this.audience.sendActionBar(message);
    }
    
    @Override
    public void sendPlayerListHeader(@NotNull final ComponentLike header) {
        this.audience.sendPlayerListHeader(header);
    }
    
    @Override
    public void sendPlayerListHeader(@NotNull final Component header) {
        this.audience.sendPlayerListHeader(header);
    }
    
    @Override
    public void sendPlayerListFooter(@NotNull final ComponentLike footer) {
        this.audience.sendPlayerListFooter(footer);
    }
    
    @Override
    public void sendPlayerListFooter(@NotNull final Component footer) {
        this.audience.sendPlayerListFooter(footer);
    }
    
    @Override
    public void sendPlayerListHeaderAndFooter(@NotNull final ComponentLike header, @NotNull final ComponentLike footer) {
        this.audience.sendPlayerListHeaderAndFooter(header, footer);
    }
    
    @Override
    public void sendPlayerListHeaderAndFooter(@NotNull final Component header, @NotNull final Component footer) {
        this.audience.sendPlayerListHeaderAndFooter(header, footer);
    }
    
    @Override
    public void showTitle(@NotNull final Title title) {
        this.audience.showTitle(title);
    }
    
    @Override
    public <T> void sendTitlePart(@NotNull final TitlePart<T> part, @NotNull final T value) {
        this.audience.sendTitlePart(part, value);
    }
    
    @Override
    public void clearTitle() {
        this.audience.clearTitle();
    }
    
    @Override
    public void resetTitle() {
        this.audience.resetTitle();
    }
    
    @Override
    public void showBossBar(@NotNull final BossBar bar) {
        this.audience.showBossBar(bar);
    }
    
    @Override
    public void hideBossBar(@NotNull final BossBar bar) {
        this.audience.hideBossBar(bar);
    }
    
    @Override
    public void playSound(@NotNull final Sound sound) {
        this.audience.playSound(sound);
    }
    
    @Override
    public void playSound(@NotNull final Sound sound, final double x, final double y, final double z) {
        this.audience.playSound(sound, x, y, z);
    }
    
    @Override
    public void stopSound(@NotNull final Sound sound) {
        this.audience.stopSound(sound);
    }
    
    @Override
    public void playSound(@NotNull final Sound sound, final Sound.Emitter emitter) {
        this.audience.playSound(sound, emitter);
    }
    
    @Override
    public void stopSound(@NotNull final SoundStop stop) {
        this.audience.stopSound(stop);
    }
    
    @Override
    public void openBook(final Book.Builder book) {
        this.audience.openBook(book);
    }
    
    @Override
    public void openBook(@NotNull final Book book) {
        this.audience.openBook(book);
    }
}
