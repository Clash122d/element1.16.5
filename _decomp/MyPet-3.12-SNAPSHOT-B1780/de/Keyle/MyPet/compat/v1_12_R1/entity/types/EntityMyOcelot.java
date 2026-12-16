// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.entity.types;

import net.minecraft.server.v1_12_R1.DataWatcher;
import net.minecraft.server.v1_12_R1.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyOcelot;
import de.Keyle.MyPet.api.Configuration;
import org.bukkit.entity.Ocelot;
import net.minecraft.server.v1_12_R1.Item;
import net.minecraft.server.v1_12_R1.ItemStack;
import net.minecraft.server.v1_12_R1.EnumHand;
import net.minecraft.server.v1_12_R1.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_12_R1.World;
import java.util.UUID;
import com.google.common.base.Optional;
import net.minecraft.server.v1_12_R1.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_12_R1.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 0.8f)
public class EntityMyOcelot extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    protected static final DataWatcherObject<Byte> SIT_WATCHER;
    protected static final DataWatcherObject<Optional<UUID>> OWNER_WATCHER;
    private static final DataWatcherObject<Integer> TYPE_WATCHER;
    
    public EntityMyOcelot(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    public void applySitting(final boolean sitting) {
        final int i = (byte)this.datawatcher.get((DataWatcherObject)EntityMyOcelot.SIT_WATCHER);
        if (sitting) {
            this.datawatcher.set((DataWatcherObject)EntityMyOcelot.SIT_WATCHER, (Object)(byte)(i | 0x1));
        }
        else {
            this.datawatcher.set((DataWatcherObject)EntityMyOcelot.SIT_WATCHER, (Object)(byte)(i & 0xFFFFFFFE));
        }
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.cat.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.cat.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return (this.random.nextInt(4) == 0) ? "entity.cat.purr" : "entity.cat.ambient";
    }
    
    @Override
    public boolean handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack)) {
            return true;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem() && this.getOwner().getPlayer().isSneaking()) {
            if (Item.getId(itemStack.getItem()) == 351) {
                boolean colorChanged = false;
                if (itemStack.getData() == 11 && this.getMyPet().getCatType() != Ocelot.Type.WILD_OCELOT) {
                    this.getMyPet().setCatType(Ocelot.Type.WILD_OCELOT);
                    colorChanged = true;
                }
                else if (itemStack.getData() == 0 && this.getMyPet().getCatType() != Ocelot.Type.BLACK_CAT) {
                    this.getMyPet().setCatType(Ocelot.Type.BLACK_CAT);
                    colorChanged = true;
                }
                else if (itemStack.getData() == 14 && this.getMyPet().getCatType() != Ocelot.Type.RED_CAT) {
                    this.getMyPet().setCatType(Ocelot.Type.RED_CAT);
                    colorChanged = true;
                }
                else if (itemStack.getData() == 7 && this.getMyPet().getCatType() != Ocelot.Type.SIAMESE_CAT) {
                    this.getMyPet().setCatType(Ocelot.Type.SIAMESE_CAT);
                    colorChanged = true;
                }
                if (colorChanged) {
                    if (!entityhuman.abilities.canInstantlyBuild) {
                        itemStack.subtract(1);
                        if (itemStack.getCount() <= 0) {
                            entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.a);
                        }
                    }
                    return true;
                }
            }
            else if (Configuration.MyPet.Ocelot.GROW_UP_ITEM.compare(itemStack) && this.canUseItem() && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (!entityhuman.abilities.canInstantlyBuild) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.a);
                    }
                }
                this.getMyPet().setBaby(false);
                return true;
            }
        }
        return false;
    }
    
    @Override
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.datawatcher.register((DataWatcherObject)EntityMyOcelot.AGE_WATCHER, (Object)false);
        this.datawatcher.register((DataWatcherObject)EntityMyOcelot.SIT_WATCHER, (Object)0);
        this.datawatcher.register((DataWatcherObject)EntityMyOcelot.OWNER_WATCHER, (Object)Optional.absent());
        this.datawatcher.register((DataWatcherObject)EntityMyOcelot.TYPE_WATCHER, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.datawatcher.set((DataWatcherObject)EntityMyOcelot.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.datawatcher.set((DataWatcherObject)EntityMyOcelot.TYPE_WATCHER, (Object)this.getMyPet().getCatType().ordinal());
    }
    
    @Override
    public MyOcelot getMyPet() {
        return (MyOcelot)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyOcelot.class, DataWatcherRegistry.h);
        SIT_WATCHER = DataWatcher.a((Class)EntityMyOcelot.class, DataWatcherRegistry.a);
        OWNER_WATCHER = DataWatcher.a((Class)EntityMyOcelot.class, DataWatcherRegistry.m);
        TYPE_WATCHER = DataWatcher.a((Class)EntityMyOcelot.class, DataWatcherRegistry.b);
    }
}
