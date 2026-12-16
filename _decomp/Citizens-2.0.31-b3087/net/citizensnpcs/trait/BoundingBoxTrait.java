// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Location;
import net.citizensnpcs.util.NMS;
import net.citizensnpcs.api.persistence.Persist;
import java.util.function.Function;
import net.citizensnpcs.api.util.EntityDim;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.util.BoundingBox;
import java.util.function.Supplier;
import net.citizensnpcs.api.trait.Trait;

@TraitName("boundingbox")
public class BoundingBoxTrait extends Trait implements Supplier<BoundingBox>
{
    private EntityDim base;
    private Function<EntityDim, BoundingBox> function;
    @Persist
    private float height;
    @Persist
    private float scale;
    @Persist
    private float width;
    
    public BoundingBoxTrait() {
        super("boundingbox");
        this.height = -1.0f;
        this.scale = -1.0f;
        this.width = -1.0f;
    }
    
    @Override
    public BoundingBox get() {
        final Location location = this.npc.getEntity().getLocation();
        if (this.function != null) {
            final BoundingBox bb = this.function.apply(this.getAdjustedBoundingBox());
            NMS.setDimensions(this.npc.getEntity(), bb.toDimensions());
            return bb.add(location);
        }
        final EntityDim dim = this.getAdjustedBoundingBox();
        NMS.setDimensions(this.npc.getEntity(), dim);
        return new BoundingBox(location.getX() - dim.width / 2.0f, location.getY(), location.getZ() - dim.width / 2.0f, location.getX() + dim.width / 2.0f, location.getY() + dim.height, location.getZ() + dim.width / 2.0f);
    }
    
    public EntityDim getAdjustedBoundingBox() {
        EntityDim desired = this.base;
        if (this.scale != -1.0f) {
            desired = desired.mul(this.scale);
        }
        return new EntityDim((this.width == -1.0f) ? desired.width : this.width, (this.height == -1.0f) ? desired.height : this.height);
    }
    
    @Override
    public void onDespawn() {
        this.npc.data().remove(NPC.Metadata.BOUNDING_BOX_FUNCTION);
    }
    
    @Override
    public void onRemove() {
        this.onDespawn();
    }
    
    @Override
    public void onSpawn() {
        this.base = EntityDim.from(this.npc.getEntity());
        this.npc.data().set(NPC.Metadata.BOUNDING_BOX_FUNCTION, this);
    }
    
    public void setBoundingBoxFunction(final Function<EntityDim, BoundingBox> func) {
        this.function = func;
    }
    
    public void setHeight(final float height) {
        this.height = height;
    }
    
    public void setScale(final float scale) {
        this.scale = scale;
    }
    
    public void setWidth(final float width) {
        this.width = width;
    }
}
