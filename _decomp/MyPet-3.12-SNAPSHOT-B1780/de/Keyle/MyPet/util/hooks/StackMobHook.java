// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import uk.antiperson.stackmob.entity.StackEntity;
import org.bukkit.entity.LivingEntity;
import de.Keyle.MyPet.MyPetApi;
import uk.antiperson.stackmob.StackMob;
import uk.antiperson.stackmob.entity.EntityManager;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.LeashEntityHook;

@PluginHookName("StackMob")
public class StackMobHook implements LeashEntityHook
{
    protected EntityManager entityManager;
    
    @Override
    public boolean onEnable() {
        final StackMob sm = (StackMob)MyPetApi.getPluginHookManager().getPluginInstance("StackMob").get();
        this.entityManager = new EntityManager(sm);
        return true;
    }
    
    @Override
    public boolean prepare(final LivingEntity leashedEntity) {
        boolean unstacked = false;
        if (this.entityManager.isStackedEntity(leashedEntity)) {
            final StackEntity stackedEntity = this.entityManager.getStackEntity(leashedEntity);
            final int currentSize = stackedEntity.getSize();
            if (currentSize > 1) {
                stackedEntity.setSize(currentSize - 1);
                leashedEntity.setHealth(leashedEntity.getMaxHealth());
                unstacked = true;
            }
        }
        return !unstacked;
    }
}
