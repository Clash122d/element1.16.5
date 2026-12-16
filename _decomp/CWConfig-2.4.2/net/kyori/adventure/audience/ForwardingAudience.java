// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.audience;

import java.util.Collections;
import net.kyori.adventure.inventory.Book;
import net.kyori.adventure.sound.SoundStop;
import net.kyori.adventure.sound.Sound;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.title.Title;
import net.kyori.adventure.identity.Identity;
import java.util.Iterator;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.identity.Identified;
import org.jetbrains.annotations.ApiStatus;

@FunctionalInterface
public interface ForwardingAudience extends Audience
{
    @ApiStatus.OverrideOnly
    Iterable<? extends Audience> audiences();
    
    default void sendMessage(final Identified source, final Component message, final MessageType type) {
        for (final Audience audience : this.audiences()) {
            audience.sendMessage(source, message, type);
        }
    }
    
    default void sendMessage(final Identity source, final Component message, final MessageType type) {
        for (final Audience audience : this.audiences()) {
            audience.sendMessage(source, message, type);
        }
    }
    
    default void sendActionBar(final Component message) {
        for (final Audience audience : this.audiences()) {
            audience.sendActionBar(message);
        }
    }
    
    default void sendPlayerListHeader(final Component header) {
        for (final Audience audience : this.audiences()) {
            audience.sendPlayerListHeader(header);
        }
    }
    
    default void sendPlayerListFooter(final Component footer) {
        for (final Audience audience : this.audiences()) {
            audience.sendPlayerListFooter(footer);
        }
    }
    
    default void sendPlayerListHeaderAndFooter(final Component header, final Component footer) {
        for (final Audience audience : this.audiences()) {
            audience.sendPlayerListHeaderAndFooter(header, footer);
        }
    }
    
    default void showTitle(final Title title) {
        for (final Audience audience : this.audiences()) {
            audience.showTitle(title);
        }
    }
    
    default void clearTitle() {
        for (final Audience audience : this.audiences()) {
            audience.clearTitle();
        }
    }
    
    default void resetTitle() {
        for (final Audience audience : this.audiences()) {
            audience.resetTitle();
        }
    }
    
    default void showBossBar(final BossBar bar) {
        for (final Audience audience : this.audiences()) {
            audience.showBossBar(bar);
        }
    }
    
    default void hideBossBar(final BossBar bar) {
        for (final Audience audience : this.audiences()) {
            audience.hideBossBar(bar);
        }
    }
    
    default void playSound(final Sound sound) {
        for (final Audience audience : this.audiences()) {
            audience.playSound(sound);
        }
    }
    
    default void playSound(final Sound sound, final double x, final double y, final double z) {
        for (final Audience audience : this.audiences()) {
            audience.playSound(sound, x, y, z);
        }
    }
    
    default void stopSound(final SoundStop stop) {
        for (final Audience audience : this.audiences()) {
            audience.stopSound(stop);
        }
    }
    
    default void openBook(final Book book) {
        for (final Audience audience : this.audiences()) {
            audience.openBook(book);
        }
    }
    
    public interface Single extends ForwardingAudience
    {
        @ApiStatus.OverrideOnly
        Audience audience();
        
        @Deprecated
        default Iterable<? extends Audience> audiences() {
            return Collections.singleton(this.audience());
        }
        
        default void sendMessage(final Identified source, final Component message, final MessageType type) {
            this.audience().sendMessage(source, message, type);
        }
        
        default void sendMessage(final Identity source, final Component message, final MessageType type) {
            this.audience().sendMessage(source, message, type);
        }
        
        default void sendActionBar(final Component message) {
            this.audience().sendActionBar(message);
        }
        
        default void sendPlayerListHeader(final Component header) {
            this.audience().sendPlayerListHeader(header);
        }
        
        default void sendPlayerListFooter(final Component footer) {
            this.audience().sendPlayerListFooter(footer);
        }
        
        default void sendPlayerListHeaderAndFooter(final Component header, final Component footer) {
            this.audience().sendPlayerListHeaderAndFooter(header, footer);
        }
        
        default void showTitle(final Title title) {
            this.audience().showTitle(title);
        }
        
        default void clearTitle() {
            this.audience().clearTitle();
        }
        
        default void resetTitle() {
            this.audience().resetTitle();
        }
        
        default void showBossBar(final BossBar bar) {
            this.audience().showBossBar(bar);
        }
        
        default void hideBossBar(final BossBar bar) {
            this.audience().hideBossBar(bar);
        }
        
        default void playSound(final Sound sound) {
            this.audience().playSound(sound);
        }
        
        default void playSound(final Sound sound, final double x, final double y, final double z) {
            this.audience().playSound(sound, x, y, z);
        }
        
        default void stopSound(final SoundStop stop) {
            this.audience().stopSound(stop);
        }
        
        default void openBook(final Book book) {
            this.audience().openBook(book);
        }
    }
}
