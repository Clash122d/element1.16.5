// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_20_6_R4;

import org.bukkit.craftbukkit.v1_20_R4.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_20_R4.entity.CraftHumanEntity;
import org.bukkit.craftbukkit.v1_20_R4.entity.CraftPlayer;
import java.lang.reflect.Field;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ClientInformation;
import com.mojang.authlib.GameProfile;
import net.minecraft.server.level.WorldServer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.EntityPlayer;

class FakeEntityPlayer extends EntityPlayer
{
    private FakeCraftPlayer bukkitEntity;
    
    public FakeEntityPlayer(final MinecraftServer minecraftserver, final WorldServer worldserver, final GameProfile gameprofile, final ClientInformation clientinformation) {
        super(minecraftserver, worldserver, gameprofile, clientinformation);
    }
    
    public FakeCraftPlayer getBukkitEntity() {
        if (this.bukkitEntity == null) {
            this.bukkitEntity = new FakeCraftPlayer(super.cO().server, this);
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
