// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import net.minecraft.util.MathHelper;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3D;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftMob;
import org.bukkit.entity.LivingEntity;
import net.minecraft.world.entity.EntityInsentient;
import java.lang.reflect.Field;
import lonelibs.dev.lone.fastnbt.nms.Version;
import net.minecraft.world.entity.ai.control.ControllerLook;

@iS(type = ControllerLook.class, version = Version.v1_17_R1)
public class lN extends ControllerLook implements lJ
{
    private double iz;
    private float iA;
    private float iB;
    Field Ll;
    Field HI;
    
    public lN(final double iz, final float ia, final float ib) {
        super((EntityInsentient)null);
        this.Ll = iV.b(EntityInsentient.class, ControllerLook.class);
        this.HI = iV.b(ControllerLook.class, EntityInsentient.class);
        this.iz = iz;
        this.iA = ia;
        this.iB = ib;
    }
    
    public lN(final EntityInsentient entityInsentient) {
        super(entityInsentient);
        this.Ll = iV.b(EntityInsentient.class, ControllerLook.class);
        this.HI = iV.b(ControllerLook.class, EntityInsentient.class);
    }
    
    public boolean h(final LivingEntity livingEntity) {
        if (!(livingEntity instanceof CraftMob)) {
            return false;
        }
        iQ.a(livingEntity, this.HI, this.Ll, this, ((CraftMob)livingEntity).getHandle());
        return true;
    }
    
    public boolean i(final LivingEntity livingEntity) {
        return false;
    }
    
    public void a(final Vec3D vec3D) {
        this.a(vec3D.b, vec3D.c, vec3D.d);
    }
    
    public void a(final Entity entity) {
        this.a(entity.locX(), this.b(entity), entity.locZ());
    }
    
    public void a(final Entity entity, final float n, final float n2) {
        this.a(entity.locX(), this.b(entity), entity.locZ(), n, n2);
    }
    
    public void a(final double n, final double n2, final double n3) {
        this.a(n, n2, n3, (float)this.a.fb(), (float)this.a.eZ());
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
        final float f = this.f(this.a.getXRot(), this.kA(), this.c);
        if (f >= -this.c && f <= this.c) {
            this.a.setXRot(f);
        }
        final Float kb = this.kB();
        if (kb != null) {
            this.a.aZ = this.f(this.a.aZ, kb, this.b);
        }
    }
    
    protected void kC() {
        if (!this.a.getNavigation().m()) {
            this.a.aZ = MathHelper.c(this.a.aZ, this.a.aX, this.b);
        }
    }
    
    protected float f(final float n, final float n2, final float n3) {
        return n + MathHelper.a(MathHelper.c(n, n2), -n3, n3);
    }
    
    protected float kA() {
        final double n = this.e - this.a.locX();
        final double a = this.f - this.b((Entity)this.a);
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
        return entity.getPositionVector().c + this.iz;
    }
}
