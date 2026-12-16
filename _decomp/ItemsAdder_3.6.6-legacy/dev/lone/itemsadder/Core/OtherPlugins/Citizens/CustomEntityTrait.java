// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.Citizens;

import org.bukkit.entity.LivingEntity;
import net.citizensnpcs.trait.HologramTrait;
import net.citizensnpcs.api.npc.NPC$Metadata;
import org.bukkit.entity.EntityType;
import ia.m.kL;
import net.citizensnpcs.trait.SkinTrait;
import ia.m.ag;
import ia.m.ad;
import ia.m.R;
import net.citizensnpcs.api.util.DataKey;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.Trait;

public class CustomEntityTrait extends Trait
{
    @Persist("namespacedId")
    String namespacedId;
    @Persist("customPlayerSkin")
    String customPlayerSkin;
    
    public CustomEntityTrait() {
        super("customentity");
    }
    
    public static CustomEntityTrait inject(final NPC npc) {
        fixEntityType(npc);
        return (CustomEntityTrait)npc.getOrAddTrait((Class)CustomEntityTrait.class);
    }
    
    public void load(final DataKey dataKey) {
        if (!R.di) {
            return;
        }
    }
    
    public void onSpawn() {
        if (!R.di) {
            return;
        }
        if (this.namespacedId != null) {
            if (!ad.Y().fy.containsKey(this.namespacedId)) {
                return;
            }
            this.initRenderer(false);
        }
    }
    
    public void onDespawn() {
        final ag renderer = this.getRenderer();
        if (renderer != null) {
            ad.Y().a(renderer, false, false);
        }
    }
    
    public void save(final DataKey dataKey) {
    }
    
    public void run() {
    }
    
    public void onAttach() {
    }
    
    public void onRemove() {
        final ag renderer = this.getRenderer();
        if (renderer != null) {
            ad.Y().a(renderer, false, true);
        }
    }
    
    public void applyModel(final String namespacedId, final boolean b) {
        this.namespacedId = namespacedId;
        this.initRenderer(b);
    }
    
    public void initPlayerModel(final String s) {
        this.namespacedId = "_iainternal:player";
        this.customPlayerSkin = this.resolvePlayerSkin(s);
        this.initRenderer(true);
    }
    
    private String resolvePlayerSkin(String s) {
        if (s != null && (s.equals("CITIZENS_SKIN") || s.equals("KEEP_CURRENT_SKIN"))) {
            final SkinTrait skinTrait = (SkinTrait)this.npc.getTraitNullable((Class)SkinTrait.class);
            if (skinTrait != null) {
                if (skinTrait.getTexture() != null) {
                    s = skinTrait.getTexture();
                }
                else if (skinTrait.getSkinName() != null) {
                    s = skinTrait.getSkinName();
                }
                else if (skinTrait.getName() != null) {
                    s = skinTrait.getName();
                }
            }
        }
        return s;
    }
    
    public void changePlayerSkin(String resolvePlayerSkin) {
        ag ag = ad.Y().c(this.npc.getEntity().getUniqueId());
        if (ag != null) {
            if (!ag.fR.gU.iw) {
                this.namespacedId = "_iainternal:player";
                ag = this.initRenderer(false);
            }
            resolvePlayerSkin = this.resolvePlayerSkin(resolvePlayerSkin);
            ag.changePlayerSkin(resolvePlayerSkin);
            this.customPlayerSkin = ag.aH();
        }
    }
    
    public static void fixEntityType(final NPC npc) {
        if (!kL.ks().T(npc.getEntity())) {
            npc.setBukkitEntityType(EntityType.ZOMBIE);
        }
    }
    
    ag initRenderer(final boolean b) {
        if (b) {
            this.npc.setAlwaysUseNameHologram(true);
            this.npc.data().setPersistent(NPC$Metadata.SILENT, (Object)true);
            this.npc.data().setPersistent(NPC$Metadata.AMBIENT_SOUND, (Object)"");
            this.npc.data().setPersistent(NPC$Metadata.DEATH_SOUND, (Object)"");
            this.npc.data().setPersistent(NPC$Metadata.HURT_SOUND, (Object)"");
            final HologramTrait hologramTrait = (HologramTrait)this.npc.getTraitNullable((Class)HologramTrait.class);
            if (hologramTrait != null && hologramTrait.getLineHeight() == -1.0) {
                hologramTrait.setLineHeight(0.0);
            }
        }
        return this.attachNewPlayerRenderer();
    }
    
    private ag attachNewPlayerRenderer() {
        final ag a = ad.Y().a(this.namespacedId, (LivingEntity)this.npc.getEntity(), true);
        if (this.customPlayerSkin != null) {
            a.changePlayerSkin(this.customPlayerSkin);
        }
        a.at();
        a.av();
        return a;
    }
    
    public void playAnim(final String s, final int n) {
        final ag c = ad.Y().c(this.npc.getEntity().getUniqueId());
        if (c != null) {
            if (!ad.h(c) && !ad.Y().am().contains(this.namespacedId)) {
                c.playAnim(s, n);
                return;
            }
            this.namespacedId = ad.a(c, s).fQ;
        }
    }
    
    public void pauseAnim() {
        final ag c = ad.Y().c(this.npc.getEntity().getUniqueId());
        if (c != null) {
            c.aA().ce();
        }
    }
    
    public ag getRenderer() {
        return ad.Y().e(this.npc.getEntity());
    }
}
