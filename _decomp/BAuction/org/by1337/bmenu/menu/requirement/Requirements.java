// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bmenu.menu.requirement;

import java.util.Iterator;
import org.by1337.bmenu.BMenuApi;
import org.bukkit.entity.Player;
import org.by1337.blib.chat.Placeholderable;
import java.util.List;
import org.by1337.blib.util.collection.ImmutableArrayList;

public class Requirements
{
    private final ImmutableArrayList<Requirement> requirements;
    private final ImmutableArrayList<String> denyCommands;
    
    public Requirements(final List<Requirement> requirements, final List<String> denyCommands) {
        this.requirements = (ImmutableArrayList<Requirement>)new ImmutableArrayList((List)requirements);
        this.denyCommands = (ImmutableArrayList<String>)new ImmutableArrayList((List)denyCommands);
    }
    
    public boolean check(final Placeholderable placeholderable, final Player clicker) {
        for (final Requirement requirement : this.requirements) {
            try {
                if (!requirement.test(placeholderable, clicker)) {
                    return false;
                }
                continue;
            }
            catch (final Exception e) {
                BMenuApi.getMessage().error((Throwable)e);
            }
        }
        return true;
    }
    
    public ImmutableArrayList<Requirement> getRequirements() {
        return this.requirements;
    }
    
    public ImmutableArrayList<String> getDenyCommands() {
        return this.denyCommands;
    }
}
