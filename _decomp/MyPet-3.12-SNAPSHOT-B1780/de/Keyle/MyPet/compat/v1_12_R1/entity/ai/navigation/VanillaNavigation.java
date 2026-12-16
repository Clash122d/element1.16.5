// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.entity.ai.navigation;

import net.minecraft.server.v1_12_R1.GenericAttributes;
import net.minecraft.server.v1_12_R1.Entity;
import net.minecraft.server.v1_12_R1.EntityLiving;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftLivingEntity;
import org.bukkit.entity.LivingEntity;
import de.Keyle.MyPet.api.entity.ai.navigation.NavigationParameters;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import de.Keyle.MyPet.compat.v1_12_R1.entity.EntityMyPet;
import net.minecraft.server.v1_12_R1.Navigation;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.navigation.AbstractNavigation;

@Compat("v1_12_R1")
public class VanillaNavigation extends AbstractNavigation
{
    Navigation nav;
    
    public VanillaNavigation(final EntityMyPet entityMyPet) {
        super(entityMyPet);
        this.nav = (Navigation)entityMyPet.getNavigation();
    }
    
    public VanillaNavigation(final EntityMyPet entityMyPet, final NavigationParameters parameters) {
        super(entityMyPet, parameters);
        this.nav = (Navigation)entityMyPet.getNavigation();
    }
    
    @Override
    public void stop() {
        this.nav.p();
    }
    
    @Override
    public boolean navigateTo(final double x, final double y, final double z) {
        this.applyNavigationParameters();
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
        this.nav.d();
    }
    
    @Override
    public void applyNavigationParameters() {
        this.nav.a(this.parameters.avoidWater());
        ((EntityMyPet)this.entityMyPet).getAttributeInstance(GenericAttributes.MOVEMENT_SPEED).setValue(this.parameters.speed() + this.parameters.speedModifier());
    }
}
