// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandclearinventoryconfirmtoggle extends EssentialsCommand
{
    public Commandclearinventoryconfirmtoggle() {
        super("clearinventoryconfirmtoggle");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        boolean confirmingClear = !user.isPromptingClearConfirm();
        if (commandLabel.toLowerCase().endsWith("on")) {
            confirmingClear = true;
        }
        else if (commandLabel.toLowerCase().endsWith("off")) {
            confirmingClear = false;
        }
        user.setPromptingClearConfirm(confirmingClear);
        if (confirmingClear) {
            user.sendTl("clearInventoryConfirmToggleOn", new Object[0]);
        }
        else {
            user.sendTl("clearInventoryConfirmToggleOff", new Object[0]);
        }
        user.setConfirmingClearCommand(null);
    }
}
