// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.versioned;

import org.bukkit.entity.EntityType;
import net.citizensnpcs.api.command.Requirements;
import net.citizensnpcs.api.command.Command;
import net.citizensnpcs.api.command.exception.CommandException;
import net.citizensnpcs.api.command.Flag;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.command.CommandContext;
import org.bukkit.entity.EnderDragon;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("enderdragontrait")
public class EnderDragonTrait extends Trait
{
    @Persist
    private boolean destroyWalls;
    @Persist
    private EnderDragon.Phase phase;
    
    public EnderDragonTrait() {
        super("enderdragontrait");
    }
    
    public EnderDragon.Phase getPhase() {
        return this.phase;
    }
    
    public boolean isDestroyWalls() {
        return this.destroyWalls;
    }
    
    @Override
    public void onSpawn() {
        this.updateModifiers();
    }
    
    public void setDestroyWalls(final boolean destroyWalls) {
        this.destroyWalls = destroyWalls;
    }
    
    public void setPhase(final EnderDragon.Phase phase) {
        this.phase = phase;
        this.updateModifiers();
    }
    
    private void updateModifiers() {
        if (!(this.npc.getEntity() instanceof EnderDragon)) {
            return;
        }
        final EnderDragon dragon = (EnderDragon)this.npc.getEntity();
        if (this.phase != null) {
            dragon.setPhase(this.phase);
        }
    }
    
    @Command(aliases = { "npc" }, usage = "enderdragon --phase [phase] --destroywalls [true|false]", desc = "Control enderdragon modifiers", modifiers = { "enderdragon" }, min = 1, max = 1, permission = "citizens.npc.enderdragon")
    @Requirements(ownership = true, selected = true, types = { EntityType.ENDER_DRAGON })
    public static void enderdragon(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "phase" }) final EnderDragon.Phase phase, @Flag({ "destroywalls" }) final Boolean destroyWalls) throws CommandException {
        final EnderDragonTrait trait = npc.getOrAddTrait(EnderDragonTrait.class);
        if (phase != null) {
            trait.setPhase(phase);
        }
        if (destroyWalls != null) {
            trait.setDestroyWalls(destroyWalls);
        }
    }
}
