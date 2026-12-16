// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.commands.defaultsubs;

import com.viaversion.viaversion.util.DumpUtil;
import com.viaversion.viaversion.api.command.ViaCommandSender;
import com.viaversion.viaversion.api.command.ViaSubCommand;

public class DumpSubCmd implements ViaSubCommand
{
    @Override
    public String name() {
        return "dump";
    }
    
    @Override
    public String description() {
        return "Dump information about your platform implementation, this is helpful if you report bugs.";
    }
    
    @Override
    public boolean execute(final ViaCommandSender sender, final String[] args) {
        DumpUtil.postDump(sender.getUUID()).whenComplete((url, e) -> {
            if (e != null) {
                sender.sendMessage("§4" + e.getMessage());
                return;
            }
            else {
                sender.sendMessage("§2We've made a dump with useful information, report your issue and provide this url: " + url);
                return;
            }
        });
        return true;
    }
}
