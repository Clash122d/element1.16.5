// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.service.types;

import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.util.nbt.TagCompound;
import org.bukkit.entity.LivingEntity;
import java.util.Random;
import de.Keyle.MyPet.api.util.service.ServiceName;
import de.Keyle.MyPet.api.util.service.ServiceContainer;

@ServiceName("EntityConverterService")
public abstract class EntityConverterService implements ServiceContainer
{
    protected Random random;
    
    public EntityConverterService() {
        this.random = new Random();
    }
    
    public abstract TagCompound convertEntity(final LivingEntity p0);
    
    public abstract void convertEntity(final MyPet p0, final LivingEntity p1);
}
