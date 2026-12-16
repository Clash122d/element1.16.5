// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.audience;

import net.kyori.adventure.inventory.Book;
import net.kyori.adventure.sound.SoundStop;
import net.kyori.adventure.sound.Sound;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.title.Title;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.identity.Identified;
import net.kyori.adventure.identity.Identity;
import net.kyori.adventure.text.ComponentLike;
import java.util.stream.Collector;
import java.util.Arrays;

public interface Audience
{
    default Audience empty() {
        return EmptyAudience.INSTANCE;
    }
    
    default Audience audience(final Audience... audiences) {
        final int length = audiences.length;
        if (length == 0) {
            return empty();
        }
        if (length == 1) {
            return audiences[0];
        }
        return audience(Arrays.asList(audiences));
    }
    
    default ForwardingAudience audience(final Iterable<? extends Audience> audiences) {
        return () -> audiences;
    }
    
    default Collector<? super Audience, ?, ForwardingAudience> toAudience() {
        return Audiences.COLLECTOR;
    }
    
    default void sendMessage(final ComponentLike message) {
        this.sendMessage(Identity.nil(), message);
    }
    
    default void sendMessage(final Identified source, final ComponentLike message) {
        this.sendMessage(source, message.asComponent());
    }
    
    default void sendMessage(final Identity source, final ComponentLike message) {
        this.sendMessage(source, message.asComponent());
    }
    
    default void sendMessage(final Component message) {
        this.sendMessage(Identity.nil(), message);
    }
    
    default void sendMessage(final Identified source, final Component message) {
        this.sendMessage(source, message, MessageType.SYSTEM);
    }
    
    default void sendMessage(final Identity source, final Component message) {
        this.sendMessage(source, message, MessageType.SYSTEM);
    }
    
    default void sendMessage(final ComponentLike message, final MessageType type) {
        this.sendMessage(Identity.nil(), message, type);
    }
    
    default void sendMessage(final Identified source, final ComponentLike message, final MessageType type) {
        this.sendMessage(source, message.asComponent(), type);
    }
    
    default void sendMessage(final Identity source, final ComponentLike message, final MessageType type) {
        this.sendMessage(source, message.asComponent(), type);
    }
    
    default void sendMessage(final Component message, final MessageType type) {
        this.sendMessage(Identity.nil(), message, type);
    }
    
    default void sendMessage(final Identified source, final Component message, final MessageType type) {
        this.sendMessage(source.identity(), message, type);
    }
    
    default void sendMessage(final Identity source, final Component message, final MessageType type) {
    }
    
    default void sendActionBar(final ComponentLike message) {
        this.sendActionBar(message.asComponent());
    }
    
    default void sendActionBar(final Component message) {
    }
    
    default void sendPlayerListHeader(final ComponentLike header) {
        this.sendPlayerListHeader(header.asComponent());
    }
    
    default void sendPlayerListHeader(final Component header) {
        this.sendPlayerListHeaderAndFooter(header, Component.empty());
    }
    
    default void sendPlayerListFooter(final ComponentLike footer) {
        this.sendPlayerListFooter(footer.asComponent());
    }
    
    default void sendPlayerListFooter(final Component footer) {
        this.sendPlayerListHeaderAndFooter(Component.empty(), footer);
    }
    
    default void sendPlayerListHeaderAndFooter(final ComponentLike header, final ComponentLike footer) {
        this.sendPlayerListHeaderAndFooter(header.asComponent(), footer.asComponent());
    }
    
    default void sendPlayerListHeaderAndFooter(final Component header, final Component footer) {
    }
    
    default void showTitle(final Title title) {
    }
    
    default void clearTitle() {
    }
    
    default void resetTitle() {
    }
    
    default void showBossBar(final BossBar bar) {
    }
    
    default void hideBossBar(final BossBar bar) {
    }
    
    default void playSound(final Sound sound) {
    }
    
    default void playSound(final Sound sound, final double x, final double y, final double z) {
    }
    
    default void stopSound(final SoundStop stop) {
    }
    
    default void openBook(final Book.Builder book) {
        this.openBook(book.build());
    }
    
    default void openBook(final Book book) {
    }
}
