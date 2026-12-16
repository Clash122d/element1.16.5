// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.util;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.entity.Entity;
import com.sk89q.worldedit.entity.metadata.EntityProperties;
import com.sk89q.worldedit.function.EntityFunction;
import com.sk89q.worldedit.extension.platform.Actor;

public class CreatureButcher
{
    private final Actor player;
    public int flags;
    
    public CreatureButcher(final Actor player) {
        this.flags = 0;
        this.player = player;
    }
    
    public void or(final int flag, final boolean on) {
        if (on) {
            this.flags |= flag;
        }
    }
    
    public void or(final int flag, final boolean on, final String permission) {
        this.or(flag, on);
        if ((this.flags & flag) != 0x0 && !this.player.hasPermission(permission)) {
            this.flags &= ~flag;
        }
    }
    
    public EntityFunction createFunction() {
        return entity -> {
            final boolean killPets = (this.flags & 0x1) != 0x0;
            final boolean killNPCs = (this.flags & 0x2) != 0x0;
            final boolean killAnimals = (this.flags & 0x4) != 0x0;
            final boolean killGolems = (this.flags & 0x8) != 0x0;
            final boolean killAmbient = (this.flags & 0x10) != 0x0;
            final boolean killTagged = (this.flags & 0x20) != 0x0;
            final boolean killArmorStands = (this.flags & 0x40) != 0x0;
            final boolean killWaterCreatures = (this.flags & 0x80) != 0x0;
            final EntityProperties type = entity.getFacet((Class<? extends EntityProperties>)EntityProperties.class);
            if (type == null) {
                return false;
            }
            else if (type.isPlayerDerived()) {
                return false;
            }
            else if (!type.isLiving()) {
                return false;
            }
            else if (!killAnimals && type.isAnimal()) {
                return false;
            }
            else if (!killPets && type.isTamed()) {
                return false;
            }
            else if (!killGolems && type.isGolem()) {
                return false;
            }
            else if (!killNPCs && type.isNPC()) {
                return false;
            }
            else if (!killAmbient && type.isAmbient()) {
                return false;
            }
            else if (!killTagged && type.isTagged()) {
                return false;
            }
            else if (!killArmorStands && type.isArmorStand()) {
                return false;
            }
            else if (!killWaterCreatures && type.isWaterCreature()) {
                return false;
            }
            else {
                entity.remove();
                return true;
            }
        };
    }
    
    public final class Flags
    {
        public static final int PETS = 1;
        public static final int NPCS = 2;
        public static final int ANIMALS = 4;
        public static final int GOLEMS = 8;
        public static final int AMBIENT = 16;
        public static final int TAGGED = 32;
        public static final int ARMOR_STAND = 64;
        public static final int WATER = 128;
        public static final int FRIENDLY = 191;
        
        private Flags() {
        }
    }
}
