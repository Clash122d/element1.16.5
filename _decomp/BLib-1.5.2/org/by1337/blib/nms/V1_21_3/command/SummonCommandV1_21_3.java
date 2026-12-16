// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nms.V1_21_3.command;

import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import org.bukkit.Location;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.entity.Mob;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.EntityType;
import org.bukkit.event.entity.CreatureSpawnEvent;
import net.minecraft.world.entity.EntitySpawnReason;
import org.bukkit.craftbukkit.CraftWorld;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.nbt.TagParser;
import net.minecraft.nbt.CompoundTag;
import org.jetbrains.annotations.Nullable;
import org.by1337.blib.world.BLocation;
import org.jetbrains.annotations.NotNull;
import org.by1337.blib.command.SummonCommand;

public class SummonCommandV1_21_3 implements SummonCommand
{
    @Override
    public void spawn(@NotNull final String entityType, @NotNull final BLocation location, @Nullable final String nbt) {
        try {
            CompoundTag entityData = new CompoundTag();
            if (nbt != null) {
                entityData = TagParser.parseTag(nbt);
            }
            final ResourceLocation entityKey = ResourceLocation.parse(entityType);
            entityData.putString("id", entityKey.toString());
            final Location location2 = location.getLocation();
            final ServerLevel world = ((CraftWorld)location2.getWorld()).getHandle();
            final Entity entity = EntityType.loadEntityRecursive(entityData, (Level)world, EntitySpawnReason.COMMAND, entity1 -> {
                entity1.moveTo(location1.getX(), location1.getY(), location1.getZ(), location1.getYaw(), location1.getPitch());
                entity1.spawnReason = CreatureSpawnEvent.SpawnReason.COMMAND;
                return entity1;
            });
            if (entity == null) {
                throw new SimpleCommandExceptionType((Message)Component.translatable("commands.summon.failed")).create();
            }
            if (entity instanceof final Mob mob) {
                mob.finalizeSpawn((ServerLevelAccessor)world, world.getCurrentDifficultyAt(entity.blockPosition()), EntitySpawnReason.COMMAND, (SpawnGroupData)null);
            }
            if (!world.tryAddFreshEntityWithPassengers(entity, CreatureSpawnEvent.SpawnReason.COMMAND)) {
                throw new SimpleCommandExceptionType((Message)Component.translatable("commands.summon.failed.uuid")).create();
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
}
