// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.glowstone;

import net.glowstone.entity.GlowPlayer;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;
import net.glowstone.io.entity.EntityStorage;
import net.glowstone.io.entity.EntityStore;
import net.glowstone.entity.GlowEntity;
import net.glowstone.util.nbt.Tag;
import java.io.OutputStream;
import net.glowstone.util.nbt.NbtOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import net.glowstone.util.nbt.NbtInputStream;
import java.io.FileInputStream;
import net.glowstone.util.nbt.CompoundTag;
import java.io.File;
import net.glowstone.io.nbt.NbtPlayerDataService;
import net.glowstone.net.protocol.PlayProtocol;
import net.glowstone.net.GlowSession;
import com.flowpowered.network.service.HandlerLookupService;
import com.flowpowered.network.MessageHandler;
import net.glowstone.net.message.play.inv.WindowClickMessage;
import net.glowstone.net.protocol.GlowProtocol;
import net.glowstone.GlowServer;
import java.lang.reflect.Field;
import net.glowstone.inventory.GlowInventorySlot;
import java.util.List;
import net.glowstone.inventory.GlowInventory;

final class GlowstoneHacks
{
    private GlowstoneHacks() {
    }
    
    static List<GlowInventorySlot> getSlots(final GlowInventory inventory) {
        try {
            final Field field = GlowInventory.class.getDeclaredField("slots");
            field.setAccessible(true);
            final Object slots = field.get(inventory);
            return (List)slots;
        }
        catch (final NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException("Failed to get GlowInventory slots reflectively.", e);
        }
    }
    
    static void setSlots(final GlowInventory inventory, final List<GlowInventorySlot> slots) {
        try {
            final Field field = GlowInventory.class.getDeclaredField("slots");
            field.setAccessible(true);
            field.set(inventory, slots);
        }
        catch (final NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException("Failed to set GlowInventory slots reflectively.", e);
        }
    }
    
    static void injectWindowClickHandler(final GlowServer server) {
        final HandlerLookupService playHandlers = getHandlers((GlowProtocol)getPlayProtocol(server));
        final MessageHandler<GlowSession, WindowClickMessage> oldHandler = (MessageHandler<GlowSession, WindowClickMessage>)playHandlers.find((Class)WindowClickMessage.class);
        if (oldHandler != null && !(oldHandler instanceof DecoratedWindowClickHandler)) {
            final DecoratedWindowClickHandler newHandler = new DecoratedWindowClickHandler(oldHandler);
            try {
                playHandlers.bind((Class)WindowClickMessage.class, (MessageHandler)newHandler);
            }
            catch (final InstantiationException | IllegalAccessException neverThrown) {
                throw new RuntimeException("Impossible", neverThrown);
            }
        }
    }
    
    private static PlayProtocol getPlayProtocol(final GlowServer server) {
        return server.getNetworkServer().getProtocolProvider().getPlay();
    }
    
    private static HandlerLookupService getHandlers(final GlowProtocol protocol) {
        try {
            final Field field = GlowProtocol.class.getDeclaredField("handlers");
            field.setAccessible(true);
            return (HandlerLookupService)field.get(protocol);
        }
        catch (final NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException("Failed to get GlowProtocol handlers reflectively.", e);
        }
    }
    
    static File getPlayerDir(final NbtPlayerDataService playerDataService) {
        try {
            final Field field = NbtPlayerDataService.class.getDeclaredField("playerDir");
            field.setAccessible(true);
            return (File)field.get(playerDataService);
        }
        catch (final NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException("Failed to get player data folder reflectively.", e);
        }
    }
    
    static CompoundTag readCompressed(final File playerFile) throws IOException {
        try (final NbtInputStream in = new NbtInputStream((InputStream)new FileInputStream(playerFile))) {
            return in.readCompound();
        }
    }
    
    static void writeCompressed(final File playerFile, final CompoundTag tag) throws IOException {
        try (final NbtOutputStream out = new NbtOutputStream((OutputStream)new FileOutputStream(playerFile))) {
            out.writeTag((Tag)tag);
        }
    }
    
    static EntityStore<? extends GlowEntity> findEntityStore(final Class<? extends GlowEntity> clazz, final String type) {
        try {
            final Method method = EntityStorage.class.getDeclaredMethod("find", Class.class, String.class);
            method.setAccessible(true);
            return (EntityStore<? extends GlowEntity>)method.invoke(null, clazz, type);
        }
        catch (final NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException("Failed to find GlowPlayer entity store reflectively.", e);
        }
    }
    
    static void setPlayer(final GlowSession session, final GlowPlayer player) {
        try {
            final Field field = GlowSession.class.getDeclaredField("player");
            field.setAccessible(true);
            field.set(session, player);
        }
        catch (final NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException("Failed to set GlowSession's player profile.", e);
        }
    }
}
