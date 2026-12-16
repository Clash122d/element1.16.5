// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.entity.ai.movement;

import net.minecraft.server.v1_16_R3.BlockStatePredicate;
import net.minecraft.server.v1_16_R3.Block;
import org.bukkit.craftbukkit.v1_16_R3.event.CraftEventFactory;
import org.bukkit.GameRule;
import net.minecraft.server.v1_16_R3.Entity;
import net.minecraft.server.v1_16_R3.Blocks;
import net.minecraft.server.v1_16_R3.BlockPosition;
import net.minecraft.server.v1_16_R3.MathHelper;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_16_R3.IBlockData;
import java.util.function.Predicate;
import net.minecraft.server.v1_16_R3.World;
import de.Keyle.MyPet.compat.v1_16_R3.entity.types.EntityMySheep;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_16_R3")
public class EatGrass implements AIGoal
{
    private final EntityMySheep entityMySheep;
    private final World world;
    int eatTicks;
    private static final Predicate<IBlockData> GRASS;
    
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
        final int blockLocX = MathHelper.floor(this.entityMySheep.locX());
        final int blockLocY = MathHelper.floor(this.entityMySheep.locY());
        final int blockLocZ = MathHelper.floor(this.entityMySheep.locZ());
        final BlockPosition blockposition = new BlockPosition(blockLocX, blockLocY, blockLocZ);
        return EatGrass.GRASS.test(this.world.getType(blockposition)) || this.world.getType(blockposition.down()).getBlock() == Blocks.GRASS;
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
            final int blockLocX = MathHelper.floor(this.entityMySheep.locX());
            final int blockLocY = MathHelper.floor(this.entityMySheep.locY());
            final int blockLocZ = MathHelper.floor(this.entityMySheep.locZ());
            final BlockPosition blockAt = new BlockPosition(blockLocX, blockLocY, blockLocZ);
            if (EatGrass.GRASS.test(this.world.getType(blockAt))) {
                if (!CraftEventFactory.callEntityChangeBlockEvent((Entity)this.entityMySheep, blockAt, Blocks.AIR.getBlockData(), !(boolean)this.world.getWorld().getGameRuleValue(GameRule.MOB_GRIEFING)).isCancelled()) {
                    this.world.b(blockAt, false);
                }
                this.entityMySheep.getMyPet().setSheared(false);
            }
            else {
                final BlockPosition blockUnder = blockAt.down();
                if (this.world.getType(blockUnder).getBlock() == Blocks.GRASS) {
                    if (!CraftEventFactory.callEntityChangeBlockEvent((Entity)this.entityMySheep, blockAt, Blocks.AIR.getBlockData(), !(boolean)this.world.getWorld().getGameRuleValue(GameRule.MOB_GRIEFING)).isCancelled()) {
                        this.world.triggerEffect(2001, blockUnder, Block.getCombinedId(Blocks.GRASS_BLOCK.getBlockData()));
                        this.world.setTypeAndData(blockUnder, Blocks.DIRT.getBlockData(), 2);
                    }
                    this.entityMySheep.getMyPet().setSheared(false);
                }
            }
        }
    }
    
    static {
        GRASS = (Predicate)BlockStatePredicate.a(Blocks.GRASS);
    }
}
