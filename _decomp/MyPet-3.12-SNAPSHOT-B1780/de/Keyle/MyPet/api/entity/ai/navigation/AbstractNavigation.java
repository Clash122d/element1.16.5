// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.ai.navigation;

import org.bukkit.entity.LivingEntity;
import org.bukkit.Location;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;

public abstract class AbstractNavigation
{
    protected MyPetMinecraftEntity entityMyPet;
    protected NavigationParameters parameters;
    
    public abstract void stop();
    
    public abstract boolean navigateTo(final double p0, final double p1, final double p2);
    
    public abstract void applyNavigationParameters();
    
    public AbstractNavigation(final MyPetMinecraftEntity entityMyPet) {
        this.entityMyPet = entityMyPet;
        this.parameters = new NavigationParameters(entityMyPet.getWalkSpeed());
    }
    
    public AbstractNavigation(final MyPetMinecraftEntity entityMyPet, final NavigationParameters parameters) {
        this.entityMyPet = entityMyPet;
        this.parameters = parameters;
    }
    
    public boolean navigateTo(final Location loc) {
        return this.navigateTo(loc.getX(), loc.getY(), loc.getZ());
    }
    
    public boolean navigateTo(final LivingEntity entity) {
        return this.navigateTo(entity.getLocation());
    }
    
    public NavigationParameters getParameters() {
        return this.parameters;
    }
    
    public abstract void tick();
}
