// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.scheduler.BukkitRunnable;
import java.util.Iterator;
import java.util.List;
import org.bukkit.util.BoundingBox;
import java.util.concurrent.atomic.AtomicInteger;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.ItemFrame;
import org.bukkit.entity.ArmorStand;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.NamespacedKey;

public abstract class bx extends bS
{
    public static final NamespacedKey mo;
    public static final NamespacedKey mp;
    public final EntityType mq;
    boolean mr;
    boolean ms;
    public fc mt;
    public float mu;
    public float mv;
    public float mw;
    public float mx;
    public float my;
    public float mz;
    protected boolean mA;
    protected boolean mB;
    protected boolean mC;
    
    public bx(final eL el, final EntityType mq, final boolean mr, final boolean ms) {
        super(el);
        this.mr = true;
        this.ms = false;
        this.mu = 1.0f;
        this.mv = 1.0f;
        this.mw = 1.0f;
        this.mq = mq;
        this.mr = mr;
        this.ms = ms;
        this.mt = new fc(el);
    }
    
    public boolean ef() {
        return this.mr;
    }
    
    public boolean eg() {
        return this.ms;
    }
    
    public void a(final float mu, final float mv, final float mw) {
        this.mu = mu;
        this.mv = mv;
        this.mw = mw;
    }
    
    public void b(final float mx, final float my, final float mz) {
        this.mx = mx;
        this.my = my;
        this.mz = mz;
    }
    
    public void b(final boolean ma, final boolean mb, final boolean mc) {
        this.mA = ma;
        this.mB = mb;
        this.mC = mc;
    }
    
    public void a(final Entity entity, final eL el) {
        entity.getPersistentDataContainer().set(bx.mo, PersistentDataType.STRING, (Object)el.getNamespacedID());
    }
    
    public static boolean k(final Entity entity) {
        return (entity instanceof ArmorStand || entity instanceof ItemFrame) && entity.getPersistentDataContainer().has(bx.mo, PersistentDataType.STRING);
    }
    
    public static bx c(final Entity entity, final String s) {
        final eL n = G.k().n((String)entity.getPersistentDataContainer().get(bx.mo, PersistentDataType.STRING));
        if (n == null) {
            return null;
        }
        return (bx)n.uu.aK(s);
    }
    
    public static ItemStack l(final Entity entity) {
        ItemStack itemStack;
        if (entity instanceof ArmorStand) {
            itemStack = ((ArmorStand)entity).getHelmet();
        }
        else {
            itemStack = ((ItemFrame)entity).getItem();
        }
        return itemStack;
    }
    
    public static Entity O(final Player player) {
        final sA a = sA.a(player, 5.0, 0.02);
        if (!a.a(sC.ENTITY)) {
            return null;
        }
        if (!a.qf()) {
            return null;
        }
        final Entity qe = a.qe();
        if (!k(qe)) {
            return null;
        }
        final sA sa = new sA(player, 5.0);
        if (sa.a(sC.BLOCK) && sa.qh()) {
            final Block qg = sa.qg();
            if (qg.getType() != Material.BARRIER) {
                final Location eyeLocation = player.getEyeLocation();
                if (sa.qi().distance(eyeLocation) < a.qi().distance(eyeLocation) && !qg.getBoundingBox().contains(qe.getBoundingBox())) {
                    return null;
                }
            }
            rA.a(() -> bA.q(entity), 2L, qe.getType() != EntityType.ARMOR_STAND);
            if (qg.getType() == Material.BARRIER && !qe.getBoundingBox().contains(qg.getBoundingBox().expand(-0.5))) {
                return null;
            }
        }
        return qe;
    }
    
    public void m(final Entity entity) {
        kL.a(entity, this.mu, this.mw, this.mv);
    }
    
    public void a(final Entity entity, final Player player) {
        final BoundingBox expand = entity.getBoundingBox().expand(-0.5);
        final List<Location> b = bA.b(entity.getWorld(), expand.getMinX(), expand.getMaxX(), expand.getMinY(), expand.getMaxY(), expand.getMinZ(), expand.getMaxZ());
        if (b.size() > 15) {
            rA.b(bukkitRunnable -> {
                final Object o = new AtomicInteger();
                try {
                    atomicInteger.get();
                    int i = 0;
                    while (i < atomicInteger.get() + 5) {
                        ((Location)list.get(i)).getBlock();
                        final Block block2;
                        if (jr.aM(block2) && (player2 == null || rs.b(block2, player2))) {
                            block2.setType(Material.BARRIER, false);
                        }
                        ++i;
                    }
                    atomicInteger.set(i);
                }
                catch (final IndexOutOfBoundsException ex) {
                    bukkitRunnable.cancel();
                }
            }, 0L, 1L);
        }
        else {
            final Iterator<Location> iterator = b.iterator();
            while (iterator.hasNext()) {
                final Block block = iterator.next().getBlock();
                if (jr.aM(block) && (player == null || rs.b(block, player))) {
                    block.setType(Material.BARRIER, false);
                }
            }
        }
    }
    
    public void n(final Entity entity) {
        this.b(entity, null);
    }
    
    public void b(final Entity entity, final Player player) {
        final BoundingBox expand = entity.getBoundingBox().expand(-0.5);
        final List<Location> b = bA.b(entity.getWorld(), expand.getMinX(), expand.getMaxX(), expand.getMinY(), expand.getMaxY(), expand.getMinZ(), expand.getMaxZ());
        if (b.size() > 15) {
            rA.b(bukkitRunnable -> {
                final Object o = new AtomicInteger();
                try {
                    atomicInteger.get();
                    int i = 0;
                    while (i < atomicInteger.get() + 5) {
                        ((Location)list.get(i)).getBlock();
                        final Block block2;
                        if (block2.getType() == Material.BARRIER && (player2 == null || rs.b(block2, player2))) {
                            block2.setType(Material.AIR, false);
                        }
                        ++i;
                    }
                    atomicInteger.set(i);
                }
                catch (final IndexOutOfBoundsException ex) {
                    bukkitRunnable.cancel();
                }
            }, 0L, 1L);
        }
        else {
            final Iterator<Location> iterator = b.iterator();
            while (iterator.hasNext()) {
                final Block block = iterator.next().getBlock();
                if (block.getType() == Material.BARRIER && (player == null || rs.b(block, player))) {
                    block.setType(Material.AIR, false);
                }
            }
        }
    }
    
    static {
        mo = new NamespacedKey("itemsadder", "placeable_entity_item");
        mp = new NamespacedKey("itemsadder", "placeable_behaviour_type");
    }
}
