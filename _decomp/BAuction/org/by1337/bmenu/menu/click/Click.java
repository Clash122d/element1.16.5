// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bmenu.menu.click;

import org.bukkit.entity.Player;
import org.by1337.blib.chat.Placeholderable;
import org.jetbrains.annotations.Nullable;
import org.by1337.bmenu.menu.requirement.Requirements;
import java.util.List;

public class Click implements IClick
{
    private final List<String> commands;
    private final Requirements requirements;
    private final ClickType clickType;
    
    public Click(final List<String> commands, @Nullable final Requirements requirements, final ClickType clickType) {
        this.clickType = clickType;
        this.commands = commands;
        this.requirements = requirements;
    }
    
    @Override
    public ClickType getClickType() {
        return this.clickType;
    }
    
    @Override
    public List<String> run(final Placeholderable placeholderable, final Player clicker) {
        if (this.requirements == null || this.requirements.check(placeholderable, clicker)) {
            return this.commands;
        }
        return (List<String>)this.requirements.getDenyCommands();
    }
}
