// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nms.v1_17_1.command;

import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.WorldServer;
import org.bukkit.Location;
import org.bukkit.event.entity.CreatureSpawnEvent;
import net.minecraft.world.entity.GroupDataEntity;
import net.minecraft.world.level.WorldAccess;
import net.minecraft.world.entity.EnumMobSpawn;
import net.minecraft.world.entity.EntityInsentient;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.network.chat.ChatMessage;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.EntityTypes;
import org.bukkit.craftbukkit.v1_17_R1.CraftWorld;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.nbt.MojangsonParser;
import net.minecraft.nbt.NBTTagCompound;
import org.jetbrains.annotations.Nullable;
import org.by1337.blib.world.BLocation;
import org.jetbrains.annotations.NotNull;
import org.by1337.blib.command.SummonCommand;

public class SummonCommandV1_17_1 implements SummonCommand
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
                entityInsentient.prepare((WorldAccess)world, world.getDamageScaler(entity.getChunkCoordinates()), EnumMobSpawn.n, (GroupDataEntity)null, (NBTTagCompound)null);
            }
            if (!world.addAllEntitiesSafely(entity, CreatureSpawnEvent.SpawnReason.COMMAND)) {
                throw new SimpleCommandExceptionType((Message)new ChatMessage("commands.summon.failed.uuid")).create();
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
}
