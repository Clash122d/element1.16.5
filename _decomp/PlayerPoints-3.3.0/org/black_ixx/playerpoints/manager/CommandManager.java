// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.manager;

import java.util.Collections;
import org.black_ixx.playerpoints.commands.BaseCommand;
import org.black_ixx.playerpoints.PlayerPoints;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.BaseRoseCommand;
import java.util.function.Function;
import java.util.List;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;
import org.black_ixx.playerpoints.libs.rosegarden.manager.AbstractCommandManager;

public class CommandManager extends AbstractCommandManager
{
    public CommandManager(final RosePlugin rosePlugin) {
        super(rosePlugin);
    }
    
    @Override
    public List<Function<RosePlugin, BaseRoseCommand>> getRootCommands() {
        return Collections.singletonList(plugin -> new BaseCommand(PlayerPoints.getInstance()));
    }
}
