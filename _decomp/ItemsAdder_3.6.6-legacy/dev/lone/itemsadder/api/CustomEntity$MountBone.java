// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api;

import ia.m.ad;
import org.jetbrains.annotations.Nullable;
import ia.m.aB;
import org.bukkit.entity.LivingEntity;
import ia.m.aA;

public class CustomEntity$MountBone extends CustomEntity$Bone
{
    CustomEntity$MountBone(final int n, final aA aa) {
        super(n, aa);
    }
    
    @Nullable
    public LivingEntity getPassenger() {
        final aB cu = this.internal.cu();
        if (cu == null) {
            return null;
        }
        return cu.jF;
    }
    
    public boolean setPassenger(final LivingEntity livingEntity) {
        final aB cu = this.internal.cu();
        if (cu == null) {
            return false;
        }
        if (cu.cx()) {
            ad.Y().removePassenger(cu.jF);
        }
        return ad.Y().a(livingEntity, cu);
    }
    
    public void removePassenger() {
        final aB cu = this.internal.cu();
        if (cu == null) {
            return;
        }
        ad.Y().removePassenger(cu.jF);
    }
    
    public void setLocked(final boolean b) {
        final aB cu = this.internal.cu();
        if (cu == null) {
            return;
        }
        cu.a(b);
    }
    
    public boolean isLocked() {
        final aB cu = this.internal.cu();
        return cu != null && cu.isLocked();
    }
    
    public void setCanControl(final boolean canControl) {
        final aB cu = this.internal.cu();
        if (cu == null) {
            return;
        }
        cu.setCanControl(canControl);
    }
    
    public boolean canControl() {
        final aB cu = this.internal.cu();
        return cu != null && cu.canControl();
    }
}
