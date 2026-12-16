// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api;

import java.util.Collection;
import ia.m.fD;
import ia.m.fv;
import java.util.ArrayList;
import org.bukkit.inventory.ItemStack;
import ia.m.aB;
import java.util.HashSet;
import ia.m.aA;
import java.util.Map;
import ia.m.ai;
import ia.m.al;
import java.util.Iterator;
import ia.m.ah;
import org.bukkit.entity.EntityType;
import java.util.UUID;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.util.Consumer;
import org.bukkit.entity.Player;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import org.bukkit.Location;
import ia.m.ad;
import java.util.Set;
import ia.m.ag;

public class CustomEntity
{
    static final String EXCEPTION = "Entities API not available. Check if it's disabled in config.yml of ItemsAdder";
    ag renderer;
    
    CustomEntity(final ag renderer) {
        this.renderer = renderer;
        this.renderer.gb = this;
    }
    
    public static Set<String> getNamespacedIdsInRegistry() {
        return ad.Y().fy.keySet();
    }
    
    public static boolean isInRegistry(final String s) {
        return ad.Y().fy.containsKey(s);
    }
    
    @Nullable
    public static CustomEntity spawn(final String s, final Location location) {
        return spawn(s, location, true);
    }
    
    @Nullable
    public static CustomEntity spawn(final String s, final Location location, final boolean b) {
        return spawn(s, location, b, false, false);
    }
    
    @Nullable
    public static CustomEntity spawn(final String s, final Location location, final List<Player> list, final boolean b, @Nullable final Consumer<LivingEntity> consumer) {
        return spawn(s, location, list, b, false, false, consumer);
    }
    
    @Nullable
    public static CustomEntity spawn(final String s, final Location location, final boolean b, final boolean b2, final boolean b3) {
        if (!ad.X()) {
            throw new RuntimeException("Entities API not available. Check if it's disabled in config.yml of ItemsAdder");
        }
        if (!ad.Y().fy.containsKey(s)) {
            return null;
        }
        final ag a = ad.Y().a(s, location, b, b2, b3);
        if (a == null) {
            return null;
        }
        return new CustomEntity(a);
    }
    
    @Nullable
    public static CustomEntity spawn(final String s, final Location location, final List<Player> list, final boolean b, final boolean b2, final boolean b3, @Nullable final Consumer<LivingEntity> consumer) {
        if (!ad.X()) {
            throw new RuntimeException("Entities API not available. Check if it's disabled in config.yml of ItemsAdder");
        }
        if (!ad.Y().fy.containsKey(s)) {
            return null;
        }
        final ag a = ad.Y().a(s, location, null, list, b, b2, b3, consumer);
        if (a == null) {
            return null;
        }
        return new CustomEntity(a);
    }
    
    @Nullable
    public static CustomEntity convert(final String s, final LivingEntity livingEntity) {
        return convert(s, livingEntity, true);
    }
    
    @Nullable
    public static CustomEntity convert(final String s, final LivingEntity livingEntity, final boolean b) {
        return convert(s, livingEntity, b, false, true, true);
    }
    
    @Nullable
    public static CustomEntity convert(final String s, final LivingEntity livingEntity, final boolean b, final boolean b2, final boolean b3, final boolean b4) {
        if (!ad.X()) {
            throw new RuntimeException("Entities API not available. Check if it's disabled in config.yml of ItemsAdder");
        }
        if (!ad.Y().fy.containsKey(s)) {
            return null;
        }
        final ag a = ad.Y().a(s, null, livingEntity, b, b4, b2, b3);
        if (a == null) {
            return null;
        }
        return new CustomEntity(a);
    }
    
    @Nullable
    public static CustomEntity convert(final String s, final LivingEntity livingEntity, final List<Player> list, final boolean b) {
        if (!ad.X()) {
            throw new RuntimeException("Entities API not available. Check if it's disabled in config.yml of ItemsAdder");
        }
        if (!ad.Y().fy.containsKey(s)) {
            return null;
        }
        final ag a = ad.Y().a(s, null, livingEntity, list, b, true);
        if (a == null) {
            return null;
        }
        return new CustomEntity(a);
    }
    
    @Nullable
    public static CustomEntity byAlreadySpawned(final Entity entity) {
        if (!ad.X()) {
            throw new RuntimeException("Entities API not available. Check if it's disabled in config.yml of ItemsAdder");
        }
        final ag e = ad.Y().e(entity);
        if (e == null) {
            return null;
        }
        return new CustomEntity(e);
    }
    
    public static boolean isCustomEntity(final Entity entity) {
        if (!ad.X()) {
            throw new RuntimeException("Entities API not available. Check if it's disabled in config.yml of ItemsAdder");
        }
        return ad.Y().c(entity);
    }
    
    public static boolean isCustomEntity(final UUID uuid) {
        if (!ad.X()) {
            throw new RuntimeException("Entities API not available. Check if it's disabled in config.yml of ItemsAdder");
        }
        return ad.Y().b(uuid);
    }
    
    public Entity getEntity() {
        return (Entity)this.renderer.aF();
    }
    
    public EntityType getType() {
        return this.renderer.aF().getType();
    }
    
    public Location getLocation() {
        return this.renderer.getLocation();
    }
    
    public void teleport(final Location location) {
        this.renderer.teleport(location);
    }
    
    public String getNamespacedID() {
        return this.renderer.aP();
    }
    
    public String getNamespace() {
        return this.renderer.aQ().getNamespace();
    }
    
    public String getId() {
        return this.renderer.aQ().getId();
    }
    
    public void respawn(final Player player) {
        this.renderer.D(player);
    }
    
    public void addViewer(final Player player) {
        this.renderer.b(player, true);
    }
    
    public void removeViewer(final Player obj) {
        for (final ah ah : this.renderer.ay()) {
            if (ah.fb.equals(obj)) {
                this.renderer.removeViewer(obj);
                this.renderer.c(ah);
                break;
            }
        }
    }
    
    public void setFrustumCulling(final boolean fw) {
        this.renderer.fW = fw;
    }
    
    public boolean getFrustumCulling() {
        return this.renderer.fW;
    }
    
    public boolean playAnimation(final String s, @Nullable final Runnable runnable) {
        final al t = this.renderer.T(s);
        if (t == null) {
            return false;
        }
        this.renderer.aA().b(t, 0, runnable);
        return true;
    }
    
    public boolean playAnimation(final String s) {
        return this.playAnimation(s, null);
    }
    
    public void stopAnimation() {
        this.renderer.aA().ce();
    }
    
    public boolean isPlayingAnimation(final String s) {
        return this.renderer.aA().ah(s);
    }
    
    public static boolean hasAnimation(final String s, final String key) {
        final ai ai = ad.Y().fy.get(s);
        if (ai == null) {
            throw new NullPointerException("Can't find custom entity '" + s + "' in config files.");
        }
        return ai.gU.iu.containsKey(key);
    }
    
    public boolean hasAnimation(final String key) {
        return this.renderer.aQ().iu.containsKey(key);
    }
    
    public static List<String> getAnimationsNames(final String s) {
        final ai ai = ad.Y().fy.get(s);
        if (ai == null) {
            throw new NullPointerException("Can't find custom entity '" + s + "' in config files.");
        }
        return ai.gU.getAnimationsNames();
    }
    
    public List<String> getAnimationsNames() {
        return this.renderer.aQ().getAnimationsNames();
    }
    
    public void destroy() {
        ad.Y().a(this.renderer, true, false);
    }
    
    public void playDamageEffect(final boolean b) {
        this.renderer.playDamageEffect(b);
    }
    
    public void setColorAllBones(final int n) {
        for (final Map.Entry<K, aA> entry : this.renderer.gn.entrySet()) {
            if (entry.getValue().jn != null) {
                entry.getValue().jn.a(n, this.renderer.ay());
            }
        }
    }
    
    public void setEnchantedAllBones(final boolean b) {
        for (final Map.Entry<K, aA> entry : this.renderer.gn.entrySet()) {
            if (entry.getValue().jn != null) {
                entry.getValue().jn.a(b, this.renderer.ay());
            }
        }
    }
    
    public boolean hasMountBones() {
        return this.renderer.bd();
    }
    
    public boolean addPassenger(final LivingEntity livingEntity) {
        return this.renderer.bd() && ad.Y().a(livingEntity, this.renderer);
    }
    
    public static void removePassenger(final LivingEntity livingEntity) {
        ad.Y().removePassenger(livingEntity);
    }
    
    public Set<LivingEntity> getPassengers() {
        final HashSet set = new HashSet();
        for (final aB ab : this.renderer.gm) {
            if (ab.cx()) {
                set.add(ab.jF);
            }
        }
        return set;
    }
    
    public boolean hasPassenger(final LivingEntity livingEntity) {
        for (final aB ab : this.renderer.gm) {
            if (ab.cx() && ab.jF == livingEntity) {
                return true;
            }
        }
        return false;
    }
    
    public boolean hasPassenger() {
        final Iterator<aB> iterator = this.renderer.gm.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().cx()) {
                return true;
            }
        }
        return false;
    }
    
    public boolean setPassenger(final LivingEntity livingEntity, final int n) {
        if (!this.renderer.bd()) {
            return false;
        }
        final List<aB> gm = this.renderer.gm;
        if (n >= gm.size()) {
            throw new IllegalArgumentException("No mount bone with such index. Max mount bone index: " + (gm.size() - 1));
        }
        final aB ab = gm.get(n);
        if (ab == null) {
            return false;
        }
        if (ab.cx()) {
            ad.Y().removePassenger(ab.jF);
        }
        return ad.Y().a(livingEntity, ab);
    }
    
    public Set<CustomEntity$Bone> getBones() {
        final HashSet set = new HashSet();
        int n = 0;
        final Iterator<Map.Entry<String, aA>> iterator = this.renderer.gn.entrySet().iterator();
        while (iterator.hasNext()) {
            set.add(CustomEntity$Bone.wrap(((Map.Entry<K, aA>)iterator.next()).getValue(), n));
            ++n;
        }
        return set;
    }
    
    public Set<CustomEntity$MountBone> getMountBones() {
        final HashSet set = new HashSet();
        int n = 0;
        final Iterator<Map.Entry<String, aA>> iterator = this.renderer.gn.entrySet().iterator();
        while (iterator.hasNext()) {
            final aA aa = ((Map.Entry<K, aA>)iterator.next()).getValue();
            if (aa.cu() != null) {
                set.add(CustomEntity$Bone.wrap(aa, n));
            }
            ++n;
        }
        return set;
    }
    
    public CustomEntity$Bone getBone(final int n) {
        if (n >= this.renderer.gn.size()) {
            throw new IndexOutOfBoundsException("There is no bone with such index");
        }
        int n2 = 0;
        final Iterator<Map.Entry<String, aA>> iterator = this.renderer.gn.entrySet().iterator();
        while (iterator.hasNext()) {
            final aA aa = ((Map.Entry<K, aA>)iterator.next()).getValue();
            if (n2 == n) {
                return CustomEntity$Bone.wrap(aa, n2);
            }
            ++n2;
        }
        throw new IndexOutOfBoundsException("There is no bone with such index");
    }
    
    @Nullable
    public CustomEntity$Bone getBone(final String anObject) {
        final int n = 0;
        final Iterator<Map.Entry<String, aA>> iterator = this.renderer.gn.entrySet().iterator();
        while (iterator.hasNext()) {
            final aA aa = ((Map.Entry<K, aA>)iterator.next()).getValue();
            if (aa.jo.getId().equals(anObject)) {
                return CustomEntity$Bone.wrap(aa, n);
            }
        }
        return null;
    }
    
    @Nullable
    public CustomEntity$MountBone getMountBoneByPassenger(final LivingEntity livingEntity) {
        for (final CustomEntity$MountBone customEntity$MountBone : this.getMountBones()) {
            if (customEntity$MountBone.internal.cu() != null && customEntity$MountBone.internal.cu().jF == livingEntity) {
                return customEntity$MountBone;
            }
        }
        return null;
    }
    
    public void internal_changeWrappedCustomEntity(final ag renderer) {
        this.renderer = renderer;
        renderer.gb = this;
    }
    
    public List<ItemStack> getLoot() {
        return this.getLoot(null);
    }
    
    public List<ItemStack> getLoot(@Nullable final ItemStack itemStack) {
        return getLoot(this.renderer.aF(), itemStack);
    }
    
    public static List<ItemStack> getLoot(final LivingEntity livingEntity, @Nullable final ItemStack itemStack) {
        if (ad.Y().e((Entity)livingEntity) == null) {
            return new ArrayList<ItemStack>();
        }
        return getLoot0(livingEntity, itemStack);
    }
    
    private static List<ItemStack> getLoot0(final LivingEntity livingEntity, @Nullable final ItemStack itemStack) {
        final ArrayList list = new ArrayList();
        final List<fD> g = fv.g(livingEntity);
        if (g != null) {
            final Iterator<fD> iterator = g.iterator();
            while (iterator.hasNext()) {
                list.addAll(iterator.next().U(itemStack));
            }
        }
        return list;
    }
}
