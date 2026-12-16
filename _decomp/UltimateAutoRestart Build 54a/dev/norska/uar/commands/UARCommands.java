// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.commands;

import dev.norska.uar.perms.UARPerm;
import org.bukkit.command.Command;
import org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;
import dev.norska.uar.commands.admin.DebugCommand;
import dev.norska.uar.commands.admin.StopCommand;
import dev.norska.uar.commands.admin.TimeCommand;
import dev.norska.uar.commands.admin.DelayCommand;
import dev.norska.uar.commands.admin.NowCommand;
import dev.norska.uar.commands.admin.VersionCommand;
import dev.norska.uar.commands.admin.ReloadCommand;
import dev.norska.uar.commands.admin.DebugInfoCommand;
import dev.norska.uar.commands.admin.HelpCommand;
import dev.norska.uar.UltimateAutoRestart;
import org.bukkit.command.CommandExecutor;

public class UARCommands implements CommandExecutor
{
    private final UltimateAutoRestart main;
    private final HelpCommand helpCommand;
    private final DebugInfoCommand licenseCommand;
    private final ReloadCommand reloadCommand;
    private final VersionCommand versionCommand;
    private final NowCommand nowCommand;
    private final DelayCommand delayCommand;
    private final TimeCommand timeCommand;
    private final StopCommand stopCommand;
    private final DebugCommand debugCommand;
    
    public UARCommands(final UltimateAutoRestart main) {
        this.helpCommand = new HelpCommand();
        this.licenseCommand = new DebugInfoCommand();
        this.reloadCommand = new ReloadCommand();
        this.versionCommand = new VersionCommand();
        this.nowCommand = new NowCommand();
        this.delayCommand = new DelayCommand();
        this.timeCommand = new TimeCommand();
        this.stopCommand = new StopCommand();
        this.debugCommand = new DebugCommand();
        this.main = main;
    }
    
    public boolean onCommand(@NotNull final CommandSender cms, final Command cmd, @NotNull final String label, final String[] args) {
        if (cmd.getName().equalsIgnoreCase("ultimateautorestart")) {
            if (!cms.hasPermission((String)this.main.getPermHandler().getPermMap().get(UARPerm.ADMIN))) {
                this.timeCommand.execute(this.main, cms);
                return false;
            }
            if (args.length == 0) {
                this.helpCommand.execute(this.main, cms);
                return false;
            }
            if (args[0].equalsIgnoreCase("reload")) {
                this.reloadCommand.execute(this.main, cms);
                return false;
            }
            if (args[0].equalsIgnoreCase("version")) {
                this.versionCommand.execute(this.main, cms);
                return false;
            }
            if (args[0].equalsIgnoreCase("help")) {
                this.helpCommand.execute(this.main, cms);
                return false;
            }
            if (args[0].equalsIgnoreCase("debuginfo")) {
                if (UltimateAutoRestart.premium) {
                    this.licenseCommand.execute(this.main, cms);
                }
                return false;
            }
            if (args[0].equalsIgnoreCase("now")) {
                this.nowCommand.execute(this.main, cms, args);
                return false;
            }
            if (args[0].equalsIgnoreCase("delay")) {
                this.delayCommand.execute(this.main, cms, args);
                return false;
            }
            if (args[0].equalsIgnoreCase("time")) {
                this.timeCommand.execute(this.main, cms);
                return false;
            }
            if (args[0].equalsIgnoreCase("stop")) {
                this.stopCommand.execute(this.main, cms);
                return false;
            }
            if (args[0].equalsIgnoreCase("debug")) {
                this.debugCommand.execute(this.main, cms, args);
                return false;
            }
            this.helpCommand.execute(this.main, cms);
        }
        return false;
    }
}
