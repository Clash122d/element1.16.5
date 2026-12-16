// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_16_R3.entity.nonliving;

import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_16_R3.CraftServer;
import net.citizensnpcs.nms.v1_16_R3.util.ForwardingNPCHolder;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftExperienceOrb;
import org.bukkit.util.Vector;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftEntity;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.nms.v1_16_R3.util.NMSImpl;
import net.minecraft.server.v1_16_R3.FluidType;
import net.minecraft.server.v1_16_R3.Tag;
import net.citizensnpcs.nms.v1_16_R3.util.NMSBoundingBox;
import net.minecraft.server.v1_16_R3.AxisAlignedBB;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.EntityTypes;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.server.v1_16_R3.EntityExperienceOrb;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ExperienceOrb;
import net.citizensnpcs.nms.v1_16_R3.entity.MobEntityController;

public class ExperienceOrbController extends MobEntityController
{
    public ExperienceOrbController() {
        super(EntityExperienceOrbNPC.class);
    }
    
    public ExperienceOrb getBukkitEntity() {
        return (ExperienceOrb)super.getBukkitEntity();
    }
    
    public static class EntityExperienceOrbNPC extends EntityExperienceOrb implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public EntityExperienceOrbNPC(final EntityTypes<? extends EntityExperienceOrb> types, final World world) {
            this(types, world, null);
        }
        
        public EntityExperienceOrbNPC(final EntityTypes<? extends EntityExperienceOrb> types, final World world, final NPC npc) {
            super((EntityTypes)types, world);
            this.npc = (CitizensNPC)npc;
        }
        
        public void a(final AxisAlignedBB bb) {
            super.a(NMSBoundingBox.makeBB(this.npc, bb));
        }
        
        public boolean a(final Tag<FluidType> tag, final double d0) {
            return NMSImpl.fluidPush(this.npc, (net.minecraft.server.v1_16_R3.Entity)this, () -> super.a(tag, d0));
        }
        
        public void collide(final net.minecraft.server.v1_16_R3.Entity entity) {
            super.collide(entity);
            if (this.npc != null) {
                Util.callCollisionEvent(this.npc, (Entity)entity.getBukkitEntity());
            }
        }
        
        public boolean d(final NBTTagCompound save) {
            return this.npc == null && super.d(save);
        }
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(super.getBukkitEntity() instanceof NPCHolder)) {
                NMSImpl.setBukkitEntity((net.minecraft.server.v1_16_R3.Entity)this, (CraftEntity)new ExperienceOrbNPC(this));
            }
            return super.getBukkitEntity();
        }
        
        public NPC getNPC() {
            return this.npc;
        }
        
        public void i(final double x, final double y, final double z) {
            final Vector vector = Util.callPushEvent(this.npc, x, y, z);
            if (vector != null) {
                super.i(vector.getX(), vector.getY(), vector.getZ());
            }
        }
        
        public void tick() {
            if (this.npc != null) {
                this.npc.update();
            }
            else {
                super.tick();
            }
        }
    }
    
    public static class ExperienceOrbNPC extends CraftExperienceOrb implements ForwardingNPCHolder
    {
        public ExperienceOrbNPC(final EntityExperienceOrbNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityExperienceOrb)entity);
        }
    }
}
