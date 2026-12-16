// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bmenu.menu.requirement;

import org.bukkit.entity.Player;
import org.by1337.blib.chat.Placeholderable;
import org.by1337.blib.nbt.impl.CompoundTag;
import org.by1337.blib.configuration.YamlContext;

public class StringEqualsIgnoreCaseRequirement implements Requirement
{
    private final String input;
    private final String output;
    private final boolean not;
    
    public StringEqualsIgnoreCaseRequirement(final YamlContext context) {
        this.input = context.getAsString("input");
        this.output = context.getAsString("output");
        this.not = context.getAsString("type").startsWith("!");
    }
    
    public StringEqualsIgnoreCaseRequirement(final CompoundTag nbt) {
        this.input = nbt.getAsString("input");
        this.output = nbt.getAsString("output");
        this.not = nbt.getAsString("type").startsWith("!");
    }
    
    @Override
    public boolean test(final Placeholderable placeholderable, final Player clicker) {
        final boolean b = placeholderable.replace(this.input).equalsIgnoreCase(placeholderable.replace(this.output));
        return this.not ? (!b) : b;
    }
    
    @Override
    public RequirementType getType() {
        return RequirementType.STRING_EQUALS_IGNORE_CASE;
    }
}
