// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_18_R2.util;

import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.monster.EntitySlime;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.ai.control.ControllerJump;

public class EntityJumpControl extends ControllerJump
{
    private boolean a;
    private final EntityLiving b;
    
    public EntityJumpControl(final EntityLiving entityinsentient) {
        super((EntityInsentient)new EntitySlime(EntityTypes.aD, entityinsentient.s));
        this.b = entityinsentient;
    }
    
    public void a() {
        this.a = true;
    }
    
    public void b() {
        this.b.q(this.a);
        this.a = false;
    }
}
