// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_12_R1;

import org.bukkit.craftbukkit.v1_12_R1.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftHumanEntity;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftPlayer;
import java.lang.reflect.Field;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.minecraft.server.v1_12_R1.Entity;
import net.minecraft.server.v1_12_R1.PlayerInteractManager;
import com.mojang.authlib.GameProfile;
import net.minecraft.server.v1_12_R1.WorldServer;
import net.minecraft.server.v1_12_R1.MinecraftServer;
import net.minecraft.server.v1_12_R1.EntityPlayer;

public class FakeEntityPlayer extends EntityPlayer
{
    private FakeCraftPlayer bukkitEntity;
    
    public FakeEntityPlayer(final MinecraftServer minecraftserver, final WorldServer worldserver, final GameProfile gameprofile, final PlayerInteractManager playerInteractManager) {
        super(minecraftserver, worldserver, gameprofile, playerInteractManager);
    }
    
    public FakeCraftPlayer getBukkitEntity() {
        if (this.bukkitEntity == null) {
            this.bukkitEntity = new FakeCraftPlayer(super.world.getServer(), this);
            try {
                final Field craftbukkitField = Entity.class.getDeclaredField("bukkitEntity");
                craftbukkitField.setAccessible(true);
                craftbukkitField.set(this, this.bukkitEntity);
            }
            catch (final NoSuchFieldException | IllegalAccessException e) {
                Logger.getLogger("Minecraft").log(Level.SEVERE, "Failed to overwrite CraftBukkit's 'bukkitEntity'.", e);
            }
        }
        return this.bukkitEntity;
    }
}
