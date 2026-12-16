// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R2.entity.ai.movement;

import net.minecraft.world.level.block.state.predicate.BlockStatePredicate;
import net.minecraft.world.level.block.Block;
import org.bukkit.craftbukkit.v1_21_R2.event.CraftEventFactory;
import org.bukkit.GameRule;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.BlockPosition;
import net.minecraft.util.MathHelper;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.world.level.block.state.IBlockData;
import java.util.function.Predicate;
import net.minecraft.world.level.World;
import de.Keyle.MyPet.compat.v1_21_R2.entity.types.EntityMySheep;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_21_R2")
public class EatGrass implements AIGoal
{
    private final EntityMySheep entityMySheep;
    private final World world;
    int eatTicks;
    private static final Predicate<IBlockData> GRASS;
    
    public EatGrass(final EntityMySheep entityMySheep) {
        this.eatTicks = 0;
        this.entityMySheep = entityMySheep;
        this.world = entityMySheep.dW();
    }
    
    @Override
    public boolean shouldStart() {
        if (!Configuration.MyPet.Sheep.CAN_REGROW_WOOL) {
            return false;
        }
        if (!this.entityMySheep.getMyPet().isSheared()) {
            return false;
        }
        if (this.entityMySheep.dZ().a(1000) != 0) {
            return false;
        }
        if (this.entityMySheep.O_() != null && !this.entityMySheep.getMyPetTarget().isDead()) {
            return false;
        }
        final int blockLocX = MathHelper.a(this.entityMySheep.dB());
        final int blockLocY = MathHelper.a(this.entityMySheep.dD());
        final int blockLocZ = MathHelper.a(this.entityMySheep.dH());
        final BlockPosition blockposition = new BlockPosition(blockLocX, blockLocY, blockLocZ);
        return EatGrass.GRASS.test(this.world.a_(blockposition)) || this.world.a_(blockposition.e()).b() == Blocks.bA;
    }
    
    @Override
    public boolean shouldFinish() {
        return this.eatTicks <= 0;
    }
    
    @Override
    public void start() {
        this.eatTicks = 30;
        this.world.a((Entity)this.entityMySheep, (byte)10);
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
            final int blockLocX = MathHelper.a(this.entityMySheep.dB());
            final int blockLocY = MathHelper.a(this.entityMySheep.dD());
            final int blockLocZ = MathHelper.a(this.entityMySheep.dH());
            final BlockPosition blockAt = new BlockPosition(blockLocX, blockLocY, blockLocZ);
            if (EatGrass.GRASS.test(this.world.a_(blockAt))) {
                if (CraftEventFactory.callEntityChangeBlockEvent((Entity)this.entityMySheep, blockAt, Blocks.a.m(), !(boolean)this.world.getWorld().getGameRuleValue(GameRule.MOB_GRIEFING))) {
                    this.world.b(blockAt, false);
                }
                this.entityMySheep.getMyPet().setSheared(false);
            }
            else {
                final BlockPosition blockUnder = blockAt.e();
                if (this.world.a_(blockUnder).b() == Blocks.bA) {
                    if (CraftEventFactory.callEntityChangeBlockEvent((Entity)this.entityMySheep, blockAt, Blocks.a.m(), !(boolean)this.world.getWorld().getGameRuleValue(GameRule.MOB_GRIEFING))) {
                        this.world.c(2001, blockUnder, Block.j(Blocks.i.m()));
                        this.world.a(blockUnder, Blocks.j.m(), 2);
                    }
                    this.entityMySheep.getMyPet().setSheared(false);
                }
            }
        }
    }
    
    static {
        GRASS = (Predicate)BlockStatePredicate.a(Blocks.bA);
    }
}
