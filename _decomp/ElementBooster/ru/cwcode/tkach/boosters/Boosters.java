// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.boosters;

import ru.cwcode.commands.executor.AbstractExecutor;
import ru.cwcode.commands.arguments.datetime.DurationArg;
import ru.cwcode.tkach.boosters.command.argument.BoosterTypeArg;
import ru.cwcode.commands.paperplatform.argument.OnlinePlayers;
import ru.cwcode.commands.Argument;
import ru.cwcode.commands.arguments.ExactStringArg;
import ru.cwcode.tkach.boosters.command.executor.AddBoosterCommand;
import ru.cwcode.commands.ArgumentSet;
import ru.cwcode.commands.Command;
import ru.cwcode.tkach.minedi.extension.paper.PaperPlatform;

public class Boosters extends PaperPlatform
{
    public void onEnable() {
        super.onEnable();
        new Command("Boosters").subCommands(new Command[] { this.paperReload() }).arguments(new ArgumentSet[] { new ArgumentSet((AbstractExecutor)new AddBoosterCommand(), new ExactStringArg("add"), new Argument[] { (Argument)new OnlinePlayers(), new BoosterTypeArg(), (Argument)new DurationArg() }) }).register();
    }
}
