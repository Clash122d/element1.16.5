// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import net.minecraft.util.MathHelper;
import org.bukkit.craftbukkit.v1_20_R2.entity.CraftMob;
import org.bukkit.entity.LivingEntity;
import net.minecraft.world.entity.EntityInsentient;
import java.lang.reflect.Field;
import lonelibs.dev.lone.fastnbt.nms.Version;
import net.minecraft.world.entity.ai.control.EntityAIBodyControl;

@iS(type = kc.class, version = Version.v1_20_R2)
public class km extends EntityAIBodyControl implements kc
{
    private float iB;
    Field HH;
    Field HI;
    private EntityInsentient HL;
    private static final int Ig = 15;
    private static final int Ih = 10;
    private static final int Ii = 10;
    private int HP;
    private float HQ;
    
    public km(final float ib) {
        super((EntityInsentient)null);
        this.HH = iV.b(EntityInsentient.class, EntityAIBodyControl.class);
        this.HI = iV.b(EntityAIBodyControl.class, EntityInsentient.class);
        this.iB = ib;
    }
    
    public km(final EntityInsentient entityInsentient) {
        super(entityInsentient);
        this.HH = iV.b(EntityInsentient.class, EntityAIBodyControl.class);
        this.HI = iV.b(EntityAIBodyControl.class, EntityInsentient.class);
    }
    
    public boolean h(final LivingEntity livingEntity) {
        if (!(livingEntity instanceof CraftMob)) {
            return false;
        }
        this.HL = ((CraftMob)livingEntity).getHandle();
        iQ.a(livingEntity, this.HI, this.HH, this, this.HL);
        return true;
    }
    
    public boolean i(final LivingEntity livingEntity) {
        if (!(livingEntity instanceof CraftMob)) {
            return false;
        }
        this.HL = ((CraftMob)livingEntity).getHandle();
        iQ.a(livingEntity, this.HI, this.HH, new EntityAIBodyControl(this.HL), this.HL);
        return true;
    }
    
    public void a() {
        if (this.aR()) {
            this.HL.aU = this.c(this.HL.aU, this.HL.dB(), 10.0f);
            this.jZ();
            this.HQ = this.HL.aW;
            this.HP = 0;
        }
        else if (Math.abs(this.HL.aW - this.HQ) > 15.0f) {
            this.HP = 0;
            this.HQ = this.HL.aW;
            this.jY();
        }
        else {
            ++this.HP;
            if (this.HP > 10) {
                this.ka();
            }
        }
    }
    
    private void jY() {
        this.HL.aU = MathHelper.c(this.HL.aU, this.HL.aW, this.iB);
    }
    
    private void jZ() {
        this.HL.aW = MathHelper.c(this.HL.aW, this.HL.aU, this.iB);
    }
    
    private void ka() {
        this.HL.aU = MathHelper.c(this.HL.aU, this.HL.aW, this.HL.Z() * (1.0f - MathHelper.a((this.HP - 10) / 10.0f, 0.0f, 1.0f)));
    }
    
    private boolean aR() {
        final double n = this.HL.dq() - this.HL.K;
        final double n2 = this.HL.dw() - this.HL.M;
        return n * n + n2 * n2 > 2.500000277905201E-7;
    }
}
