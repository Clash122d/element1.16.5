// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.commands;

import org.black_ixx.playerpoints.libs.rosegarden.command.ReloadCommand;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.BaseRoseCommand;
import org.black_ixx.playerpoints.libs.rosegarden.command.HelpCommand;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.ArgumentsDefinition;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandInfo;
import org.bukkit.entity.Player;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.Argument;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.annotation.RoseExecutable;
import java.util.Optional;
import org.bukkit.command.CommandSender;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.RoseCommand;
import org.black_ixx.playerpoints.config.SettingKey;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandContext;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;
import org.black_ixx.playerpoints.PlayerPoints;
import org.black_ixx.playerpoints.libs.rosegarden.command.PrimaryCommand;

public class BaseCommand extends PrimaryCommand
{
    private final PlayerPoints playerPoints;
    
    public BaseCommand(final PlayerPoints playerPoints) {
        super(playerPoints);
        this.playerPoints = playerPoints;
    }
    
    @RoseExecutable
    @Override
    public void execute(final CommandContext context) {
        String baseRedirect = SettingKey.BASE_COMMAND_REDIRECT.get();
        if (baseRedirect.trim().isEmpty()) {
            baseRedirect = "me";
        }
        final CommandSender sender = context.getSender();
        final Optional<RoseCommand> subcommand = this.findCommand(sender, baseRedirect);
        if (subcommand.isPresent()) {
            subcommand.get().invoke(context);
        }
        else {
            this.findCommand(sender, "help").ifPresent(x -> x.invoke(context));
        }
    }
    
    private Optional<RoseCommand> findCommand(final CommandSender sender, final String name) {
        final Argument.SubCommandArgument argument = (Argument.SubCommandArgument)this.getCommandArguments().get(0);
        return argument.subCommands().stream().filter(x -> x.getName().equalsIgnoreCase(name) || x.getAliases().stream().anyMatch(y -> y.equalsIgnoreCase(name))).findFirst().filter(x -> !x.isPlayerOnly() || sender instanceof Player);
    }
    
    @Override
    protected CommandInfo createCommandInfo() {
        return CommandInfo.builder("points").aliases("p").permission("playerpoints.basecommand").arguments(ArgumentsDefinition.builder().optionalSub(new BroadcastCommand(this.playerPoints), new ConvertCommand(this.playerPoints), new ExportCommand(this.playerPoints), new GiveAllCommand(this.playerPoints), new GiveCommand(this.playerPoints), new HelpCommand(this.playerPoints, this), new ImportCommand(this.playerPoints), new ImportLegacyCommand(this.playerPoints), new LeadCommand(this.playerPoints), new LookCommand(this.playerPoints), new MeCommand(this.playerPoints), new PayCommand(this.playerPoints), new ReloadCommand(this.playerPoints), new ResetCommand(this.playerPoints), new SetCommand(this.playerPoints), new TakeCommand(this.playerPoints), new VersionCommand(this.playerPoints))).build();
    }
}
