// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl;

import net.minecraft.server.v1_16_R3.TileEntitySign;
import net.minecraft.server.v1_16_R3.Container;
import net.minecraft.server.v1_16_R3.Statistic;
import java.util.UUID;
import net.minecraft.server.v1_16_R3.ChatMessageType;
import net.minecraft.server.v1_16_R3.IChatBaseComponent;
import net.minecraft.server.v1_16_R3.PacketPlayInSettings;
import java.util.OptionalInt;
import javax.annotation.Nullable;
import net.minecraft.server.v1_16_R3.ITileInventory;
import net.minecraft.server.v1_16_R3.Entity;
import org.bukkit.event.player.PlayerTeleportEvent;
import net.minecraft.server.v1_16_R3.DamageSource;
import net.minecraft.server.v1_16_R3.PlayerInteractManager;
import net.minecraft.server.v1_16_R3.WorldServer;
import net.minecraft.server.v1_16_R3.Vec3D;
import com.mojang.authlib.GameProfile;
import net.minecraft.server.v1_16_R3.EntityPlayer;

class FakePlayer_v1_16_R3 extends EntityPlayer
{
    private static final GameProfile FAKE_WORLDEDIT_PROFILE;
    private static final Vec3D ORIGIN;
    
    FakePlayer_v1_16_R3(final WorldServer world) {
        super(world.getMinecraftServer(), world, FakePlayer_v1_16_R3.FAKE_WORLDEDIT_PROFILE, new PlayerInteractManager(world));
    }
    
    public Vec3D getPositionVector() {
        return FakePlayer_v1_16_R3.ORIGIN;
    }
    
    public void tick() {
    }
    
    public void die(final DamageSource damagesource) {
    }
    
    public Entity b(final WorldServer worldserver, final PlayerTeleportEvent.TeleportCause cause) {
        return (Entity)this;
    }
    
    public OptionalInt openContainer(@Nullable final ITileInventory itileinventory) {
        return OptionalInt.empty();
    }
    
    public void a(final PacketPlayInSettings packetplayinsettings) {
    }
    
    public void a(final IChatBaseComponent ichatbasecomponent, final boolean flag) {
    }
    
    public void a(final IChatBaseComponent ichatbasecomponent, final ChatMessageType chatmessagetype, final UUID uuid) {
    }
    
    public void a(final Statistic<?> statistic, final int i) {
    }
    
    public void a(final Statistic<?> statistic) {
    }
    
    public boolean isInvulnerable(final DamageSource damagesource) {
        return true;
    }
    
    public boolean q(final boolean flag) {
        return true;
    }
    
    public void updateInventory(final Container container) {
    }
    
    public void openSign(final TileEntitySign tileentitysign) {
    }
    
    static {
        FAKE_WORLDEDIT_PROFILE = new GameProfile(UUID.nameUUIDFromBytes("worldedit".getBytes()), "[WorldEdit]");
        ORIGIN = new Vec3D(0.0, 0.0, 0.0);
    }
}
