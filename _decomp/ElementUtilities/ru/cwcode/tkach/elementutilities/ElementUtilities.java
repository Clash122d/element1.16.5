// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.elementutilities;

import ru.cwcode.commands.executor.AbstractExecutor;
import ru.cwcode.commands.arguments.datetime.DurationArg;
import ru.cwcode.commands.arguments.basic.IntegerArg;
import ru.cwcode.commands.paperplatform.argument.PotionEffectArg;
import ru.cwcode.commands.paperplatform.argument.OnlinePlayers;
import ru.cwcode.commands.Argument;
import ru.cwcode.commands.arguments.ExactStringArg;
import ru.cwcode.tkach.elementutilities.command.AddTempEffectExecutor;
import ru.cwcode.commands.ArgumentSet;
import ru.cwcode.commands.Command;
import org.bukkit.plugin.java.JavaPlugin;
import net.minelink.ctplus.CombatTagPlus;
import ru.cwcode.tkach.minedi.extension.paper.PaperPlatform;

public class ElementUtilities extends PaperPlatform
{
    public void onEnable() {
        this.diApplication.register((Object)JavaPlugin.getPlugin((Class)CombatTagPlus.class), (Class)CombatTagPlus.class);
        super.onEnable();
        new Command("ElementUtilities").subCommands(new Command[] { this.paperReload() }).arguments(new ArgumentSet[] { new ArgumentSet((AbstractExecutor)new AddTempEffectExecutor(), new ExactStringArg("addTempEffect"), new Argument[] { (Argument)new OnlinePlayers(), (Argument)new PotionEffectArg(), (Argument)new IntegerArg("amplifier"), (Argument)new DurationArg() }) }).register();
    }
}
