// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bmenu.menu.requirement;

import org.bukkit.entity.Player;
import org.by1337.blib.chat.Placeholderable;
import org.by1337.blib.nbt.impl.CompoundTag;
import org.by1337.blib.configuration.YamlContext;

public class HasPermisionRequirement implements Requirement
{
    private final String permission;
    private final boolean not;
    
    public HasPermisionRequirement(final YamlContext context) {
        this.permission = context.getAsString("permission");
        this.not = context.getAsString("type").startsWith("!");
    }
    
    public HasPermisionRequirement(final CompoundTag compoundTag) {
        this.permission = compoundTag.getAsString("permission");
        this.not = compoundTag.getAsString("type").startsWith("!");
    }
    
    @Override
    public boolean test(final Placeholderable placeholderable, final Player clicker) {
        return this.not ? (!clicker.hasPermission(placeholderable.replace(this.permission))) : clicker.hasPermission(placeholderable.replace(this.permission));
    }
    
    @Override
    public RequirementType getType() {
        return RequirementType.MATH;
    }
}
