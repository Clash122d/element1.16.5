// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.ext.fawe;

import net.minecraft.world.level.block.entity.TileEntitySign;
import net.minecraft.stats.Statistic;
import java.util.UUID;
import net.minecraft.network.chat.ChatMessageType;
import net.minecraft.network.chat.IChatBaseComponent;
import net.minecraft.network.protocol.game.PacketPlayInSettings;
import java.util.OptionalInt;
import net.minecraft.world.ITileInventory;
import net.minecraft.world.entity.Entity;
import org.bukkit.event.player.PlayerTeleportEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.phys.Vec3D;
import com.mojang.authlib.GameProfile;
import net.minecraft.server.level.EntityPlayer;

class PaperweightFakePlayer extends EntityPlayer
{
    private static final GameProfile FAKE_WORLDEDIT_PROFILE;
    private static final Vec3D ORIGIN;
    
    PaperweightFakePlayer(final WorldServer world) {
        super(world.getMinecraftServer(), world, PaperweightFakePlayer.FAKE_WORLDEDIT_PROFILE);
    }
    
    public Vec3D getPositionVector() {
        return PaperweightFakePlayer.ORIGIN;
    }
    
    public void tick() {
    }
    
    public void die(final DamageSource damagesource) {
    }
    
    public Entity b(final WorldServer worldserver, final PlayerTeleportEvent.TeleportCause cause) {
        return (Entity)this;
    }
    
    public OptionalInt openContainer(final ITileInventory factory) {
        return OptionalInt.empty();
    }
    
    public void a(final PacketPlayInSettings packet) {
    }
    
    public void a(final IChatBaseComponent message, final boolean actionBar) {
    }
    
    public void a(final IChatBaseComponent message, final ChatMessageType type, final UUID sender) {
    }
    
    public void a(final Statistic<?> stat, final int amount) {
    }
    
    public void b(final Statistic<?> stat) {
    }
    
    public boolean isInvulnerable(final DamageSource damageSource) {
        return true;
    }
    
    public void openSign(final TileEntitySign sign) {
    }
    
    static {
        FAKE_WORLDEDIT_PROFILE = new GameProfile(UUID.nameUUIDFromBytes("worldedit".getBytes()), "[WorldEdit]");
        ORIGIN = new Vec3D(0.0, 0.0, 0.0);
    }
}
