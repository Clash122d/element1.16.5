// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.entity.ai.movement;

import net.minecraft.server.v1_12_R1.IBlockState;
import com.google.common.base.Predicates;
import net.minecraft.server.v1_12_R1.BlockLongGrass;
import net.minecraft.server.v1_12_R1.BlockStatePredicate;
import net.minecraft.server.v1_12_R1.Block;
import org.bukkit.craftbukkit.v1_12_R1.event.CraftEventFactory;
import org.bukkit.Material;
import net.minecraft.server.v1_12_R1.Entity;
import net.minecraft.server.v1_12_R1.Blocks;
import net.minecraft.server.v1_12_R1.BlockPosition;
import net.minecraft.server.v1_12_R1.MathHelper;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_12_R1.IBlockData;
import com.google.common.base.Predicate;
import net.minecraft.server.v1_12_R1.World;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMySheep;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_12_R1")
public class EatGrass implements AIGoal
{
    private EntityMySheep entityMySheep;
    private World world;
    int eatTicks;
    private static final Predicate<IBlockData> TALL_GRASS;
    
    public EatGrass(final EntityMySheep entityMySheep) {
        this.eatTicks = 0;
        this.entityMySheep = entityMySheep;
        this.world = entityMySheep.world;
    }
    
    @Override
    public boolean shouldStart() {
        if (!Configuration.MyPet.Sheep.CAN_REGROW_WOOL) {
            return false;
        }
        if (!this.entityMySheep.getMyPet().isSheared()) {
            return false;
        }
        if (this.entityMySheep.getRandom().nextInt(1000) != 0) {
            return false;
        }
        if (this.entityMySheep.getMyPetTarget() != null && !this.entityMySheep.getMyPetTarget().isDead()) {
            return false;
        }
        final int blockLocX = MathHelper.floor(this.entityMySheep.locX);
        final int blockLocY = MathHelper.floor(this.entityMySheep.locY);
        final int blockLocZ = MathHelper.floor(this.entityMySheep.locZ);
        final BlockPosition blockposition = new BlockPosition(blockLocX, blockLocY, blockLocZ);
        return EatGrass.TALL_GRASS.apply((Object)this.world.getType(blockposition)) || this.world.getType(blockposition.down()).getBlock() == Blocks.GRASS;
    }
    
    @Override
    public boolean shouldFinish() {
        return this.eatTicks <= 0;
    }
    
    @Override
    public void start() {
        this.eatTicks = 30;
        this.world.broadcastEntityEffect((Entity)this.entityMySheep, (byte)10);
        this.entityMySheep.getPetNavigation().stop();
    }
    
    @Override
    public void finish() {
        this.eatTicks = 0;
    }
    
    @Override
    public void tick() {
        final int eatTicks = this.eatTicks - 1;
        this.eatTicks = eatTicks;
        if (eatTicks == 0) {
            final int blockLocX = MathHelper.floor(this.entityMySheep.locX);
            final int blockLocY = MathHelper.floor(this.entityMySheep.locY);
            final int blockLocZ = MathHelper.floor(this.entityMySheep.locZ);
            final BlockPosition blockAt = new BlockPosition(blockLocX, blockLocY, blockLocZ);
            if (EatGrass.TALL_GRASS.apply((Object)this.world.getType(blockAt))) {
                if (!CraftEventFactory.callEntityChangeBlockEvent((Entity)this.entityMySheep, this.entityMySheep.world.getWorld().getBlockAt(blockLocX, blockLocY, blockLocZ), Material.AIR, !this.world.getGameRules().getBoolean("mobGriefing")).isCancelled()) {
                    this.world.setAir(blockAt, false);
                }
                this.entityMySheep.getMyPet().setSheared(false);
            }
            else {
                final BlockPosition blockUnder = blockAt.down();
                if (this.world.getType(blockUnder).getBlock() == Blocks.GRASS) {
                    if (!CraftEventFactory.callEntityChangeBlockEvent((Entity)this.entityMySheep, this.world.getWorld().getBlockAt(blockLocX, blockLocY - 1, blockLocZ), Material.AIR, !this.world.getGameRules().getBoolean("mobGriefing")).isCancelled()) {
                        this.world.triggerEffect(2001, blockUnder, Block.getId((Block)Blocks.GRASS));
                        this.world.setTypeAndData(blockUnder, Blocks.DIRT.getBlockData(), 2);
                    }
                    this.entityMySheep.getMyPet().setSheared(false);
                }
            }
        }
    }
    
    static {
        TALL_GRASS = (Predicate)BlockStatePredicate.a((Block)Blocks.TALLGRASS).a((IBlockState)BlockLongGrass.TYPE, Predicates.equalTo((Object)BlockLongGrass.EnumTallGrassType.GRASS));
    }
}
