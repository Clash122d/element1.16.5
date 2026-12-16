// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.audience;

import net.kyori.adventure.inventory.Book;
import net.kyori.adventure.identity.Identity;
import net.kyori.adventure.identity.Identified;
import net.kyori.adventure.text.ComponentLike;

final class EmptyAudience implements Audience
{
    static final EmptyAudience INSTANCE;
    
    @Override
    public void sendMessage(final ComponentLike message) {
    }
    
    @Override
    public void sendMessage(final Identified source, final ComponentLike message) {
    }
    
    @Override
    public void sendMessage(final Identity source, final ComponentLike message) {
    }
    
    @Override
    public void sendMessage(final ComponentLike message, final MessageType type) {
    }
    
    @Override
    public void sendMessage(final Identified source, final ComponentLike message, final MessageType type) {
    }
    
    @Override
    public void sendMessage(final Identity source, final ComponentLike message, final MessageType type) {
    }
    
    @Override
    public void sendActionBar(final ComponentLike message) {
    }
    
    @Override
    public void sendPlayerListHeader(final ComponentLike header) {
    }
    
    @Override
    public void sendPlayerListFooter(final ComponentLike footer) {
    }
    
    @Override
    public void sendPlayerListHeaderAndFooter(final ComponentLike header, final ComponentLike footer) {
    }
    
    @Override
    public void openBook(final Book.Builder book) {
    }
    
    @Override
    public boolean equals(final Object that) {
        return this == that;
    }
    
    @Override
    public int hashCode() {
        return 0;
    }
    
    @Override
    public String toString() {
        return "EmptyAudience";
    }
    
    static {
        INSTANCE = new EmptyAudience();
    }
}
