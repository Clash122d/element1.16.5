// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl;

import net.minecraft.world.level.block.entity.TileEntitySign;
import net.minecraft.stats.Statistic;
import java.util.UUID;
import net.minecraft.network.chat.ChatMessageType;
import net.minecraft.network.chat.IChatBaseComponent;
import net.minecraft.network.protocol.game.PacketPlayInSettings;
import java.util.OptionalInt;
import javax.annotation.Nullable;
import net.minecraft.world.ITileInventory;
import net.minecraft.world.entity.Entity;
import org.bukkit.event.player.PlayerTeleportEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.phys.Vec3D;
import com.mojang.authlib.GameProfile;
import net.minecraft.server.level.EntityPlayer;

class FakePlayer_v1_17_R1 extends EntityPlayer
{
    private static final GameProfile FAKE_WORLDEDIT_PROFILE;
    private static final Vec3D ORIGIN;
    
    FakePlayer_v1_17_R1(final WorldServer world) {
        super(world.getMinecraftServer(), world, FakePlayer_v1_17_R1.FAKE_WORLDEDIT_PROFILE);
    }
    
    public Vec3D getPositionVector() {
        return FakePlayer_v1_17_R1.ORIGIN;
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
    
    public void openSign(final TileEntitySign tileentitysign) {
    }
    
    static {
        FAKE_WORLDEDIT_PROFILE = new GameProfile(UUID.nameUUIDFromBytes("worldedit".getBytes()), "[WorldEdit]");
        ORIGIN = new Vec3D(0.0, 0.0, 0.0);
    }
}
