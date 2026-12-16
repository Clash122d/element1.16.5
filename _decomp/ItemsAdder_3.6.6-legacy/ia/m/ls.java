// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import net.minecraft.util.MathHelper;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3D;
import org.bukkit.craftbukkit.v1_20_R1.entity.CraftMob;
import org.bukkit.entity.LivingEntity;
import net.minecraft.world.entity.EntityInsentient;
import java.lang.reflect.Field;
import lonelibs.dev.lone.fastnbt.nms.Version;
import net.minecraft.world.entity.ai.control.ControllerLook;

@iS(type = ControllerLook.class, version = Version.v1_20_R1)
public class lS extends ControllerLook implements lJ
{
    private double iz;
    private float iA;
    private float iB;
    Field Ll;
    Field HI;
    
    public lS(final double iz, final float ia, final float ib) {
        super((EntityInsentient)null);
        this.Ll = iV.b(EntityInsentient.class, ControllerLook.class);
        this.HI = iV.b(ControllerLook.class, EntityInsentient.class);
        this.iz = iz;
        this.iA = ia;
        this.iB = ib;
    }
    
    public lS(final EntityInsentient entityInsentient) {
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
        this.a(vec3D.c, vec3D.d, vec3D.e);
    }
    
    public void a(final Entity entity) {
        this.a(entity.dn(), this.b(entity), entity.dt());
    }
    
    public void a(final Entity entity, final float n, final float n2) {
        this.a(entity.dn(), this.b(entity), entity.dt(), n, n2);
    }
    
    public void a(final double n, final double n2, final double n3) {
        this.a(n, n2, n3, (float)this.a.fD(), (float)this.a.X());
    }
    
    public void a(final double e, final double f, final double g, final float n, final float n2) {
        this.e = e;
        this.f = f;
        this.g = g;
        this.b = 15.0f;
        this.c = this.iA;
        this.d = 3;
    }
    
    public void a() {
        final float f = this.f(this.a.dA(), this.kA(), this.c);
        if (f >= -this.c && f <= this.c) {
            this.a.b_(f);
        }
        final Float kb = this.kB();
        if (kb != null) {
            this.a.aX = this.f(this.a.aX, kb, this.b);
        }
    }
    
    protected void kC() {
        if (!this.a.J().l()) {
            this.a.aX = MathHelper.c(this.a.aX, this.a.aV, this.b);
        }
    }
    
    protected float f(final float n, final float n2, final float n3) {
        return n + MathHelper.a(MathHelper.c(n, n2), -n3, n3);
    }
    
    protected float kA() {
        final double n = this.e - this.a.dn();
        final double a = this.f - this.b((Entity)this.a);
        final double n2 = this.g - this.a.dt();
        final double sqrt = Math.sqrt(n * n + n2 * n2);
        if (Math.abs(a) <= 9.999999747378752E-6 && Math.abs(sqrt) <= 9.999999747378752E-6) {
            return 0.0f;
        }
        return (float)(-(MathHelper.d(a, sqrt) * 57.2957763671875));
    }
    
    protected Float kB() {
        final double a = this.e - this.a.dn();
        final double a2 = this.g - this.a.dt();
        if (Math.abs(a2) <= 9.999999747378752E-6 && Math.abs(a) <= 9.999999747378752E-6) {
            return null;
        }
        return (float)(MathHelper.d(a2, a) * 57.2957763671875) - 90.0f;
    }
    
    private double b(final Entity entity) {
        if (this.iz == -999.0) {
            return entity.dr();
        }
        return entity.dg().d + this.iz;
    }
}
