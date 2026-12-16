// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_19_R3.util;

import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.monster.EntitySlime;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.ai.control.ControllerJump;

public class EntityJumpControl extends ControllerJump
{
    private boolean a;
    private final EntityLiving b;
    
    public EntityJumpControl(final EntityLiving entity) {
        super((EntityInsentient)new EntitySlime(EntityTypes.aL, entity.H));
        this.b = entity;
    }
    
    public void a() {
        this.a = true;
    }
    
    public void b() {
        this.b.r(this.a);
        this.a = false;
    }
}
