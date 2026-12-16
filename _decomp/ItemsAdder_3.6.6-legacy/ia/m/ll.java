// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import net.minecraft.server.v1_15_R1.MathHelper;
import net.minecraft.server.v1_15_R1.Entity;
import net.minecraft.server.v1_15_R1.Vec3D;
import org.bukkit.craftbukkit.v1_15_R1.entity.CraftMob;
import org.bukkit.entity.LivingEntity;
import net.minecraft.server.v1_15_R1.EntityInsentient;
import java.lang.reflect.Field;
import lonelibs.dev.lone.fastnbt.nms.Version;
import net.minecraft.server.v1_15_R1.ControllerLook;

@iS(type = ControllerLook.class, version = Version.v1_15_R1)
public class lL extends ControllerLook implements lJ
{
    private double iz;
    private float iA;
    private float iB;
    Field Lk;
    Field HI;
    
    public lL(final double iz, final float ia, final float ib) {
        super((EntityInsentient)null);
        this.Lk = iV.b(EntityInsentient.class, ControllerLook.class);
        this.HI = iV.b(ControllerLook.class, EntityInsentient.class);
        this.iz = iz;
        this.iA = ia;
        this.iB = ib;
    }
    
    public lL(final EntityInsentient entityInsentient) {
        super(entityInsentient);
        this.Lk = iV.b(EntityInsentient.class, ControllerLook.class);
        this.HI = iV.b(ControllerLook.class, EntityInsentient.class);
    }
    
    public boolean h(final LivingEntity livingEntity) {
        if (!(livingEntity instanceof CraftMob)) {
            return false;
        }
        iQ.a(livingEntity, this.HI, this.Lk, this, ((CraftMob)livingEntity).getHandle());
        return true;
    }
    
    public boolean i(final LivingEntity livingEntity) {
        return false;
    }
    
    public void a(final Vec3D vec3D) {
        this.a(vec3D.x, vec3D.y, vec3D.z);
    }
    
    public void a(final Entity entity) {
        this.a(entity.locX(), this.b(entity), entity.locZ());
    }
    
    public void a(final Entity entity, final float n, final float n2) {
        this.a(entity.locX(), this.b(entity), entity.locZ(), n, n2);
    }
    
    public void a(final double n, final double n2, final double n3) {
        this.a(n, n2, n3, (float)this.a.dW(), (float)this.a.dU());
    }
    
    public void a(final double e, final double f, final double g, final float n, final float n2) {
        this.e = e;
        this.f = f;
        this.g = g;
        this.b = 15.0f;
        this.c = this.iA;
        this.d = true;
    }
    
    public void a() {
        final float e = this.e(this.a.pitch, this.kA(), this.c);
        if (e >= -this.c && e <= this.c) {
            this.a.pitch = e;
        }
        final Float kb = this.kB();
        if (kb != null) {
            this.a.aK = this.e(this.a.aK, kb, this.b);
        }
    }
    
    protected void kz() {
        if (!this.a.getNavigation().m()) {
            this.a.aK = MathHelper.b(this.a.aK, this.a.aI, this.b);
        }
    }
    
    protected float e(final float n, final float n2, final float n3) {
        return n + MathHelper.a(MathHelper.c(n, n2), -n3, n3);
    }
    
    protected float kA() {
        final double n = this.e - this.a.locX();
        final double a = this.f - this.a.getHeadY();
        final double n2 = this.g - this.a.locZ();
        final double sqrt = Math.sqrt(n * n + n2 * n2);
        if (Math.abs(a) <= 9.999999747378752E-6 && Math.abs(sqrt) <= 9.999999747378752E-6) {
            return 0.0f;
        }
        return (float)(-(MathHelper.d(a, sqrt) * 57.2957763671875));
    }
    
    protected Float kB() {
        final double a = this.e - this.a.locX();
        final double a2 = this.g - this.a.locZ();
        if (Math.abs(a2) <= 9.999999747378752E-6 && Math.abs(a) <= 9.999999747378752E-6) {
            return null;
        }
        return (float)(MathHelper.d(a2, a) * 57.2957763671875) - 90.0f;
    }
    
    private double b(final Entity entity) {
        if (this.iz == -999.0) {
            return entity.getHeadY();
        }
        return entity.getPositionVector().y + this.iz;
    }
}
