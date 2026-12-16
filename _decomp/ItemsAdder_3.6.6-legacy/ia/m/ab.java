// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.List;
import com.comphenix.protocol.events.PacketContainer;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;
import org.bukkit.entity.Mob;
import org.bukkit.Location;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.LivingEntity;

public class aB
{
    public final aA jE;
    public LivingEntity jF;
    public LivingEntity hq;
    public boolean jG;
    private boolean jH;
    public ArmorStand jI;
    private boolean jJ;
    private nq jK;
    private float jL;
    private float jM;
    private Location jN;
    
    public aB(final aA je, final boolean jg) {
        this.jE = je;
        this.hq = je.jm.aF();
        this.jG = jg;
        this.jH = this.jG;
    }
    
    public boolean cx() {
        return this.jF != null;
    }
    
    public ag cy() {
        return this.jE.jm;
    }
    
    void cz() {
        this.jF.teleport(this.jE.ct());
        this.cA();
        this.cD();
    }
    
    public void d(final LivingEntity jf) {
        if (this.hq != null) {
            this.hq.setCollidable(false);
            if (this.hq instanceof Mob) {
                kL.ks().a((Mob)this.hq, false);
            }
        }
        this.jF = jf;
        this.cz();
    }
    
    public void removePassenger() {
        this.q(true);
    }
    
    public void q(final boolean b) {
        if (this.jF == null) {
            return;
        }
        final LivingEntity jf = this.jF;
        this.jF = null;
        this.cF();
        if (this.hq != null && this.jE.jm.bf() == 0) {
            this.hq.setCollidable(true);
            if (this.hq instanceof Mob) {
                kL.ks().a((Mob)this.hq, true);
            }
        }
        if (this.jI != null) {
            if (b) {
                rA.d(() -> this.e(livingEntity));
            }
            else {
                this.e(jf);
            }
        }
        this.jH = this.jG;
    }
    
    private void e(final LivingEntity livingEntity) {
        final Vector a = nu.a(this.jI.getLocation().clone().add(0.0, 1.0, 0.0), this.jI.getLocation().clone().add(0.0, -5.0, 0.0));
        this.jI.eject();
        this.jI.remove();
        ad.Y().fJ.remove((Object)this.jI.getEntityId());
        if (a != null) {
            final Location location = livingEntity.getLocation();
            a.setY((int)a.getY() + 1);
            final Location location2 = a.toLocation(livingEntity.getWorld());
            location2.setYaw(location.getYaw());
            location2.setPitch(location.getPitch());
            livingEntity.teleport(location2);
        }
    }
    
    public void cA() {
        this.jI = (ArmorStand)this.jF.getWorld().spawn(this.jE.jn.ke(), (Class)ArmorStand.class, armorStand -> {
            armorStand.setVisible(false);
            armorStand.setMarker(true);
            armorStand.setCollidable(false);
            kL.a(armorStand, false);
            armorStand.setAI(false);
            armorStand.setRemoveWhenFarAway(true);
            armorStand.setCustomName("IA_mount");
            armorStand.setCustomNameVisible(false);
        });
        ad.Y().fJ.add(this.jI.getEntityId());
        kL.ks().S((Entity)this.jI);
        this.jI.addPassenger((Entity)this.jF);
        this.cB();
    }
    
    public void cB() {
        if (this.jI == null) {
            return;
        }
        final PacketContainer j = ms.J(this.jI.getEntityId());
        final List<ah> ay = this.cy().ay();
        for (int i = 0; i < ay.size(); ++i) {
            ms.a(((ah)ay.get(i)).fb, j);
        }
    }
    
    private void cC() {
        if (this.jK == null) {
            (this.jK = new nq()).Q(this.jE.jn.IK);
        }
    }
    
    public void cD() {
        if (this.cx()) {
            this.cC();
            this.jK.a(new int[] { this.jF.getEntityId() });
            final List<ah> ay = this.jE.jm.ay();
            for (int i = 0; i < ay.size(); ++i) {
                this.jK.bk(((ah)ay.get(i)).fb);
            }
        }
    }
    
    public void cE() {
        if (this.cx()) {
            this.cC();
            this.jK.a(new int[] { this.jF.getEntityId() });
            final List<ah> ay = this.jE.jm.ay();
            for (int i = 0; i < ay.size(); ++i) {
                final ah ah = ay.get(i);
                if (ah.bx()) {
                    this.jK.bk(ah.fb);
                }
            }
        }
    }
    
    void cF() {
        this.cC();
        this.jK.a(new int[0]);
        final List<ah> ay = this.jE.jm.ay();
        for (int i = 0; i < ay.size(); ++i) {
            this.jK.bk(((ah)ay.get(i)).fb);
        }
    }
    
    public void cc() {
        if (this.jI == null) {
            return;
        }
        this.jL = this.jE.jm.aB().getYaw();
        this.jM = this.jE.jm.aB().getPitch();
        this.jN = this.jE.jn.ke();
        kL.ks().a((Entity)this.jI, this.jN.getX(), this.jN.getY(), this.jN.getZ(), this.jL, this.jM, false);
        this.jE.jn.j(this.jL);
    }
    
    public void cG() {
        if (this.jN == null) {
            return;
        }
        kL.ks().b((Entity)this.jF, this.jN.getX(), this.jN.getY() + 1.213, this.jN.getZ());
    }
    
    public void a(final Boolean b) {
        this.jJ = b;
    }
    
    public boolean isLocked() {
        return this.jJ;
    }
    
    public boolean canControl() {
        return this.jH;
    }
    
    public void setCanControl(final boolean jh) {
        this.jH = jh;
    }
}
