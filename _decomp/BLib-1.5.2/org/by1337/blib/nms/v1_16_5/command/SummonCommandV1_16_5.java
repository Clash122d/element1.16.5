// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nms.v1_16_5.command;

import net.minecraft.server.v1_16_R3.Entity;
import net.minecraft.server.v1_16_R3.WorldServer;
import org.bukkit.Location;
import org.bukkit.event.entity.CreatureSpawnEvent;
import net.minecraft.server.v1_16_R3.GroupDataEntity;
import net.minecraft.server.v1_16_R3.WorldAccess;
import net.minecraft.server.v1_16_R3.EnumMobSpawn;
import net.minecraft.server.v1_16_R3.EntityInsentient;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.server.v1_16_R3.ChatMessage;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.EntityTypes;
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld;
import net.minecraft.server.v1_16_R3.MinecraftKey;
import net.minecraft.server.v1_16_R3.MojangsonParser;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import org.jetbrains.annotations.Nullable;
import org.by1337.blib.world.BLocation;
import org.jetbrains.annotations.NotNull;
import org.by1337.blib.command.SummonCommand;

public class SummonCommandV1_16_5 implements SummonCommand
{
    @Override
    public void spawn(@NotNull final String entityType, @NotNull final BLocation location, @Nullable final String nbt) {
        try {
            NBTTagCompound entityData = new NBTTagCompound();
            if (nbt != null) {
                entityData = MojangsonParser.parse(nbt);
            }
            final MinecraftKey entityKey = new MinecraftKey(entityType);
            entityData.setString("id", entityKey.toString());
            final Location location2 = location.getLocation();
            final WorldServer world = ((CraftWorld)location2.getWorld()).getHandle();
            final Entity entity = EntityTypes.a(entityData, (World)world, entity1 -> {
                entity1.setPositionRotation(location1.getX(), location1.getY(), location1.getZ(), location1.getYaw(), location1.getPitch());
                return entity1;
            });
            if (entity == null) {
                throw new SimpleCommandExceptionType((Message)new ChatMessage("commands.summon.failed")).create();
            }
            if (entity instanceof final EntityInsentient entityInsentient) {
                entityInsentient.prepare((WorldAccess)world, world.getDamageScaler(entity.getChunkCoordinates()), EnumMobSpawn.COMMAND, (GroupDataEntity)null, (NBTTagCompound)null);
            }
            if (!world.addAllEntitiesSafely(entity, CreatureSpawnEvent.SpawnReason.COMMAND)) {
                throw new SimpleCommandExceptionType((Message)new ChatMessage("commands.summon.failed.uuid")).create();
            }
        }
        catch (final Exception var9) {
            var9.printStackTrace();
        }
    }
}
