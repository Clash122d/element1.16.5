// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customitems;

import ru.cwcode.commands.Command;
import com.sk89q.worldguard.protection.flags.Flag;
import wgextender.features.flags.FlagRegistration;
import ru.cwcode.tkach.minedi.extension.paper.PaperPlatform;

public class CustomItems extends PaperPlatform
{
    public void onEnable() {
        super.onEnable();
        try {
            FlagRegistration.registerFlag((Flag)TrapTeleportDenyFlag.getInstance());
        }
        catch (final IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        new Command("customitems").subCommands(new Command[] { this.paperReload() }).register();
    }
}
