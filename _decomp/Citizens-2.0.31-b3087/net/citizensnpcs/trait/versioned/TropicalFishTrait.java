// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.versioned;

import org.bukkit.entity.EntityType;
import net.citizensnpcs.api.command.Requirements;
import net.citizensnpcs.api.command.Command;
import net.citizensnpcs.api.command.exception.CommandUsageException;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.api.command.exception.CommandException;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.api.command.Flag;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.command.CommandContext;
import org.bukkit.entity.TropicalFish;
import net.citizensnpcs.api.persistence.Persist;
import org.bukkit.DyeColor;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("tropicalfishtrait")
public class TropicalFishTrait extends Trait
{
    @Persist
    private DyeColor bodyColor;
    @Persist
    private TropicalFish.Pattern pattern;
    @Persist
    private DyeColor patternColor;
    
    public TropicalFishTrait() {
        super("tropicalfishtrait");
        this.bodyColor = DyeColor.BLUE;
        this.pattern = TropicalFish.Pattern.BRINELY;
        this.patternColor = DyeColor.BLUE;
    }
    
    public DyeColor getBodyColor() {
        return this.bodyColor;
    }
    
    public TropicalFish.Pattern getPattern() {
        return this.pattern;
    }
    
    public DyeColor getPatternColor() {
        return this.patternColor;
    }
    
    @Override
    public void run() {
        if (this.npc.isSpawned() && this.npc.getEntity() instanceof TropicalFish) {
            final TropicalFish fish = (TropicalFish)this.npc.getEntity();
            fish.setBodyColor(this.bodyColor);
            fish.setPatternColor(this.patternColor);
            fish.setPattern(this.pattern);
        }
    }
    
    public void setBodyColor(final DyeColor color) {
        this.bodyColor = color;
    }
    
    public void setPattern(final TropicalFish.Pattern pattern) {
        this.pattern = pattern;
    }
    
    public void setPatternColor(final DyeColor color) {
        this.patternColor = color;
    }
    
    @Command(aliases = { "npc" }, usage = "tfish (--body color) (--pattern pattern) (--patterncolor color)", desc = "Sets tropical fish modifiers", modifiers = { "tfish" }, min = 1, max = 1, permission = "citizens.npc.tropicalfish")
    @Requirements(selected = true, ownership = true, types = { EntityType.TROPICAL_FISH })
    public static void tropicalfish(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "body" }) final DyeColor body, @Flag({ "patterncolor" }) final DyeColor patterncolor, @Flag({ "pattern" }) final TropicalFish.Pattern pattern) throws CommandException {
        final TropicalFishTrait trait = npc.getOrAddTrait(TropicalFishTrait.class);
        String output = "";
        if (args.hasValueFlag("body")) {
            if (body == null) {
                throw new CommandException("citizens.commands.npc.tropicalfish.invalid-color", new Object[] { Util.listValuesPretty((Enum<?>[])DyeColor.values()) });
            }
            trait.setBodyColor(body);
            output += Messaging.tr("citizens.commands.npc.tropicalfish.body-color-set", Util.prettyEnum((Enum<?>)body));
        }
        if (args.hasValueFlag("patterncolor")) {
            if (patterncolor == null) {
                throw new CommandException("citizens.commands.npc.tropicalfish.invalid-color", new Object[] { Util.listValuesPretty((Enum<?>[])DyeColor.values()) });
            }
            trait.setPatternColor(patterncolor);
            output += Messaging.tr("citizens.commands.npc.tropicalfish.pattern-color-set", Util.prettyEnum((Enum<?>)patterncolor));
        }
        if (args.hasValueFlag("pattern")) {
            if (pattern == null) {
                throw new CommandException("citizens.commands.npc.tropicalfish.invalid-pattern", new Object[] { Util.listValuesPretty((Enum<?>[])TropicalFish.Pattern.values()) });
            }
            trait.setPattern(pattern);
            output += Messaging.tr("citizens.commands.npc.tropicalfish.pattern-set", Util.prettyEnum((Enum<?>)pattern));
        }
        if (!output.isEmpty()) {
            Messaging.send(sender, output);
            return;
        }
        throw new CommandUsageException();
    }
}
