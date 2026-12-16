// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import net.citizensnpcs.api.npc.NPC;
import org.bukkit.entity.ArmorStand;
import net.citizensnpcs.api.persistence.Persist;
import org.bukkit.util.EulerAngle;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("armorstandtrait")
public class ArmorStandTrait extends Trait
{
    @Persist
    private EulerAngle body;
    @Persist
    private boolean gravity;
    @Persist
    private boolean hasarms;
    @Persist
    private boolean hasbaseplate;
    @Persist
    private EulerAngle head;
    @Persist
    private EulerAngle leftArm;
    @Persist
    private EulerAngle leftLeg;
    @Persist
    private boolean marker;
    @Persist
    private EulerAngle rightArm;
    @Persist
    private EulerAngle rightLeg;
    @Persist
    private boolean small;
    @Persist
    private boolean visible;
    
    public ArmorStandTrait() {
        super("armorstandtrait");
        this.gravity = true;
        this.hasarms = true;
        this.hasbaseplate = true;
        this.visible = true;
    }
    
    public boolean getGravity() {
        return this.gravity;
    }
    
    public boolean getHasArms() {
        return this.hasarms;
    }
    
    public boolean getHasBaseplate() {
        return this.hasbaseplate;
    }
    
    public boolean isMarker() {
        return this.marker;
    }
    
    public boolean isSmall() {
        return this.small;
    }
    
    public boolean isVisible() {
        return this.visible;
    }
    
    @Override
    public void onPreSpawn() {
        this.onSpawn();
    }
    
    @Override
    public void onSpawn() {
        if (!(this.npc.getEntity() instanceof ArmorStand)) {
            return;
        }
        final ArmorStand entity = (ArmorStand)this.npc.getEntity();
        if (this.leftArm != null) {
            entity.setLeftArmPose(this.leftArm);
        }
        if (this.leftLeg != null) {
            entity.setLeftLegPose(this.leftLeg);
        }
        if (this.rightArm != null) {
            entity.setRightArmPose(this.rightArm);
        }
        if (this.rightLeg != null) {
            entity.setRightLegPose(this.rightLeg);
        }
        if (this.body != null) {
            entity.setBodyPose(this.body);
        }
        if (this.head != null) {
            entity.setHeadPose(this.head);
        }
        entity.setVisible(this.visible);
        entity.setGravity(this.gravity);
        entity.setArms(this.hasarms);
        entity.setBasePlate(this.hasbaseplate);
        entity.setSmall(this.small);
        entity.setMarker(this.marker);
    }
    
    @Override
    public void run() {
        if (!(this.npc.getEntity() instanceof ArmorStand)) {
            return;
        }
        final ArmorStand entity = (ArmorStand)this.npc.getEntity();
        this.body = entity.getBodyPose();
        this.leftArm = entity.getLeftArmPose();
        this.leftLeg = entity.getLeftLegPose();
        this.rightArm = entity.getRightArmPose();
        this.rightLeg = entity.getRightLegPose();
        this.head = entity.getHeadPose();
        entity.setVisible(this.visible);
        entity.setGravity(this.gravity);
        entity.setArms(this.hasarms);
        entity.setBasePlate(this.hasbaseplate);
        entity.setSmall(this.small);
        entity.setMarker(this.marker);
    }
    
    public void setAsHelperEntity(final NPC parent) {
        this.npc.addTrait(new ClickRedirectTrait(parent));
        this.setAsPointEntity();
    }
    
    public void setAsHelperEntityWithName(final NPC parent) {
        this.npc.addTrait(new ClickRedirectTrait(parent));
        this.setAsPointEntityWithName();
    }
    
    public void setAsPointEntity() {
        this.setGravity(false);
        this.setHasArms(false);
        this.setHasBaseplate(false);
        this.setSmall(true);
        this.setMarker(true);
        this.setVisible(false);
        this.npc.setProtected(true);
        this.npc.data().set(NPC.Metadata.NAMEPLATE_VISIBLE, false);
    }
    
    public void setAsPointEntityWithName() {
        this.setAsPointEntity();
        this.npc.data().set(NPC.Metadata.NAMEPLATE_VISIBLE, true);
    }
    
    public void setGravity(final boolean gravity) {
        this.gravity = gravity;
    }
    
    public void setHasArms(final boolean arms) {
        this.hasarms = arms;
    }
    
    public void setHasBaseplate(final boolean baseplate) {
        this.hasbaseplate = baseplate;
    }
    
    public void setMarker(final boolean marker) {
        this.marker = marker;
    }
    
    public void setSmall(final boolean small) {
        this.small = small;
    }
    
    public void setVisible(final boolean visible) {
        this.visible = visible;
    }
}
