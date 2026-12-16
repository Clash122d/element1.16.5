// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.versioned;

import org.bukkit.entity.EntityType;
import net.citizensnpcs.api.command.Requirements;
import net.citizensnpcs.api.command.Command;
import net.citizensnpcs.api.command.exception.CommandException;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.command.CommandContext;
import org.bukkit.entity.Goat;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("goattrait")
public class GoatTrait extends Trait
{
    @Persist
    private boolean leftHorn;
    @Persist
    private boolean rightHorn;
    private static boolean SUPPORTS_HORNS;
    
    public GoatTrait() {
        super("goattrait");
        this.leftHorn = true;
        this.rightHorn = true;
    }
    
    public boolean isLeftHorn() {
        return this.leftHorn;
    }
    
    public boolean isRightHorn() {
        return this.rightHorn;
    }
    
    @Override
    public void run() {
        if (this.npc.isSpawned() && this.npc.getEntity() instanceof Goat) {
            final Goat goat = (Goat)this.npc.getEntity();
            if (GoatTrait.SUPPORTS_HORNS) {
                try {
                    goat.setRightHorn(this.rightHorn);
                    goat.setLeftHorn(this.leftHorn);
                }
                catch (final Throwable t) {
                    GoatTrait.SUPPORTS_HORNS = false;
                }
            }
        }
    }
    
    public void setLeftHorn(final boolean horn) {
        this.leftHorn = horn;
    }
    
    public void setRightHorn(final boolean horn) {
        this.rightHorn = horn;
    }
    
    @Command(aliases = { "npc" }, usage = "goat -l(eft) -r(ight) -n(either) -b(oth) horn", desc = "Sets goat modifiers", modifiers = { "goat" }, flags = "lrnb", min = 1, max = 1, permission = "citizens.npc.goat")
    @Requirements(selected = true, ownership = true, types = { EntityType.GOAT })
    public static void goat(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        final GoatTrait trait = npc.getOrAddTrait(GoatTrait.class);
        boolean left = trait.isLeftHorn();
        boolean right = trait.isRightHorn();
        if (args.hasFlag('l')) {
            left = !left;
        }
        if (args.hasFlag('r')) {
            right = !right;
        }
        if (args.hasFlag('b')) {
            right = (left = true);
        }
        if (args.hasFlag('n')) {
            right = (left = false);
        }
        trait.setLeftHorn(left);
        trait.setRightHorn(right);
        final String output = Messaging.tr("citizens.commands.npc.goat.horns-set", npc.getName(), left, right);
        if (!output.isEmpty()) {
            Messaging.send(sender, output);
        }
    }
    
    static {
        GoatTrait.SUPPORTS_HORNS = true;
    }
}
