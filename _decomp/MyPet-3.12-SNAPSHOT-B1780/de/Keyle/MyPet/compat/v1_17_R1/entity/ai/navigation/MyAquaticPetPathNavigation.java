// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.entity.ai.navigation;

import net.minecraft.world.level.pathfinder.PathfinderAbstract;
import net.minecraft.core.BlockPosition;
import net.minecraft.world.level.pathfinder.AmphibiousNodeEvaluator;
import net.minecraft.world.level.pathfinder.Pathfinder;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.ai.navigation.NavigationGuardian;

public class MyAquaticPetPathNavigation extends NavigationGuardian
{
    public MyAquaticPetPathNavigation(final EntityInsentient mob, final World level) {
        super(mob, level);
    }
    
    protected boolean a() {
        return true;
    }
    
    protected Pathfinder a(final int i) {
        this.o = (PathfinderAbstract)new AmphibiousNodeEvaluator(false);
        return new Pathfinder(this.o, i);
    }
    
    public boolean a(final BlockPosition blockposition) {
        return !this.b.getType(blockposition.down()).isAir();
    }
}
