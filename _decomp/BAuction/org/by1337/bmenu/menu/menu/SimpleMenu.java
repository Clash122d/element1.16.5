// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bmenu.menu.menu;

import org.by1337.blib.command.CommandException;
import org.by1337.bmenu.menu.MenuLoader;
import org.jetbrains.annotations.Nullable;
import org.bukkit.entity.Player;
import org.by1337.bmenu.menu.MenuSetting;
import org.by1337.bmenu.menu.Menu;

public class SimpleMenu extends Menu
{
    public SimpleMenu(final MenuSetting setting, final Player player, @Nullable final Menu previousMenu, final MenuLoader menuLoader) {
        super(setting, player, previousMenu, menuLoader);
    }
    
    public SimpleMenu(final MenuSetting setting, final Player player, @Nullable final Menu previousMenu, final boolean async, final MenuLoader menuLoader) {
        super(setting, player, previousMenu, async, menuLoader);
    }
    
    @Override
    protected void generate() {
    }
    
    @Override
    protected boolean runCommand(final String[] cmd) throws CommandException {
        return false;
    }
}
