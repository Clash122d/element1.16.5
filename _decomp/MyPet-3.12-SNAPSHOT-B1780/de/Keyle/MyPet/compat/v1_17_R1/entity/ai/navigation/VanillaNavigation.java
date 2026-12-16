// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.entity.ai.navigation;

import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.ai.control.ControllerMove;
import de.Keyle.MyPet.compat.v1_17_R1.entity.ai.movement.MyPetAquaticMoveControl;
import de.Keyle.MyPet.compat.v1_17_R1.entity.EntityMyAquaticPet;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityLiving;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftLivingEntity;
import org.bukkit.entity.LivingEntity;
import de.Keyle.MyPet.api.entity.ai.navigation.NavigationParameters;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import de.Keyle.MyPet.compat.v1_17_R1.entity.EntityMyPet;
import net.minecraft.world.entity.ai.navigation.NavigationAbstract;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.navigation.AbstractNavigation;

@Compat("v1_17_R1")
public class VanillaNavigation extends AbstractNavigation
{
    NavigationAbstract nav;
    
    public VanillaNavigation(final EntityMyPet entityMyPet) {
        super(entityMyPet);
        this.nav = entityMyPet.getNavigation();
    }
    
    public VanillaNavigation(final EntityMyPet entityMyPet, final NavigationParameters parameters) {
        super(entityMyPet, parameters);
        this.nav = entityMyPet.getNavigation();
    }
    
    @Override
    public void stop() {
        this.nav.o();
    }
    
    @Override
    public boolean navigateTo(final double x, final double y, final double z) {
        if (this.nav.a(x, y, z, 1.0)) {
            this.applyNavigationParameters();
            return true;
        }
        return false;
    }
    
    @Override
    public boolean navigateTo(final LivingEntity entity) {
        return this.navigateTo(((CraftLivingEntity)entity).getHandle());
    }
    
    public boolean navigateTo(final EntityLiving entity) {
        if (this.nav.a((Entity)entity, 1.0)) {
            this.applyNavigationParameters();
            return true;
        }
        return false;
    }
    
    @Override
    public void tick() {
        final EntityMyPet petEntity = (EntityMyPet)this.entityMyPet;
        if (petEntity.aO() && this.entityMyPet instanceof EntityMyAquaticPet && !(petEntity.getControllerMove() instanceof MyPetAquaticMoveControl)) {
            petEntity.switchMovement(new MyPetAquaticMoveControl(petEntity));
        }
        else if (!petEntity.aO() && petEntity.getControllerMove() instanceof MyPetAquaticMoveControl) {
            petEntity.switchMovement(new ControllerMove((EntityInsentient)petEntity));
        }
        this.nav.c();
    }
    
    @Override
    public void applyNavigationParameters() {
        this.nav.d(this.parameters.avoidWater());
        ((EntityMyPet)this.entityMyPet).getAttributeInstance(GenericAttributes.d).setValue(this.parameters.speed() + this.parameters.speedModifier());
    }
}
