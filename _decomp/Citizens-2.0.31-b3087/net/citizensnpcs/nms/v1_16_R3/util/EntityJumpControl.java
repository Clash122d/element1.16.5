// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_16_R3.util;

import net.minecraft.server.v1_16_R3.EntityInsentient;
import net.minecraft.server.v1_16_R3.EntitySlime;
import net.minecraft.server.v1_16_R3.EntityTypes;
import net.minecraft.server.v1_16_R3.EntityLiving;
import net.minecraft.server.v1_16_R3.ControllerJump;

public class EntityJumpControl extends ControllerJump
{
    private boolean a;
    private final EntityLiving b;
    
    public EntityJumpControl(final EntityLiving entityinsentient) {
        super((EntityInsentient)new EntitySlime(EntityTypes.SLIME, entityinsentient.world));
        this.b = entityinsentient;
    }
    
    public void b() {
        this.b.setJumping(this.a);
        this.a = false;
    }
    
    public void jump() {
        this.a = true;
    }
}
