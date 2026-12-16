// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bmenu.menu.requirement;

import org.by1337.blib.math.MathParser;
import org.bukkit.entity.Player;
import org.by1337.blib.chat.Placeholderable;
import org.by1337.blib.nbt.impl.CompoundTag;
import org.by1337.blib.configuration.YamlContext;

public class MathRequirement implements Requirement
{
    private final String expression;
    private final boolean not;
    
    public MathRequirement(final YamlContext context) {
        this.expression = context.getAsString("expression");
        this.not = context.getAsString("type").startsWith("!");
    }
    
    public MathRequirement(final CompoundTag compoundTag) {
        this.expression = compoundTag.getAsString("expression");
        this.not = compoundTag.getAsString("type").startsWith("!");
    }
    
    @Override
    public boolean test(final Placeholderable placeholderable, final Player clicker) {
        final boolean b = MathParser.mathSave("math[" + placeholderable.replace(this.expression)).equals("1");
        return this.not ? (!b) : b;
    }
    
    @Override
    public RequirementType getType() {
        return RequirementType.MATH;
    }
}
