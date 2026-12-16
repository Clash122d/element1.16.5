// 
// Decompiled by Procyon v0.6.0
// 

package ru.abstractcoder.abstractcooldown.command;

import java.util.Optional;
import org.bukkit.command.Command;
import java.util.stream.Stream;
import java.util.function.Consumer;
import java.util.Objects;
import java.util.function.Function;
import org.bukkit.command.CommandSender;
import ru.abstractcoder.abstractcooldown.command.subcommand.ClearAllSubCommand;
import ru.abstractcoder.abstractcooldown.command.subcommand.ClearPlayerSubCommand;
import ru.abstractcoder.abstractcooldown.command.subcommand.ReloadSubCommand;
import java.util.HashSet;
import ru.abstractcoder.abstractcooldown.cooldown.CooldownManagementFacade;
import ru.abstractcoder.abstractcooldown.yml.MainConfig;
import ru.abstractcoder.abstractcooldown.yml.LanguageConfig;
import ru.abstractcoder.abstractcooldown.command.subcommand.SubCommand;
import java.util.Set;
import org.bukkit.command.CommandExecutor;

public class AbstractCooldownCommand implements CommandExecutor
{
    private final Set<SubCommand> subCommandSet;
    private final LanguageConfig languageConfig;
    private final MainConfig mainConfig;
    private final CooldownManagementFacade cooldownManagementFacade;
    
    public AbstractCooldownCommand(final LanguageConfig languageConfig, final MainConfig mainConfig, final CooldownManagementFacade cooldownManagementFacade) {
        this.subCommandSet = new HashSet<SubCommand>();
        this.languageConfig = languageConfig;
        this.mainConfig = mainConfig;
        this.cooldownManagementFacade = cooldownManagementFacade;
        this.registerSubCommands();
    }
    
    private void registerSubCommands() {
        this.subCommandSet.add(new ReloadSubCommand(this.mainConfig, this.languageConfig));
        this.subCommandSet.add(new ClearPlayerSubCommand(this.cooldownManagementFacade.getCooldownCleaner(), this.languageConfig));
        this.subCommandSet.add(new ClearAllSubCommand(this.cooldownManagementFacade.getCooldownCleaner(), this.languageConfig));
    }
    
    private void sendHelp(final CommandSender sender) {
        final Stream<Object> map = this.subCommandSet.stream().filter(subCommand -> subCommand.checkPermission(sender)).map((Function<? super Object, ?>)SubCommand::getUsage);
        Objects.requireNonNull(sender);
        map.forEach((Consumer<? super Object>)sender::sendMessage);
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String cmdLabel, final String[] args) {
        if (args.length == 0) {
            this.sendHelp(sender);
            return true;
        }
        final SubCommand subCommand;
        final Optional<SubCommand> subCommandOptional = this.subCommandSet.stream().filter(subCommand -> subCommand.getLabel().equalsIgnoreCase(args[0])).findFirst();
        if (!subCommandOptional.isPresent()) {
            this.sendHelp(sender);
            return true;
        }
        subCommand = subCommandOptional.get();
        if (!subCommand.checkPermission(sender)) {
            sender.sendMessage(this.languageConfig.getMsg("notEnoughPermission", true, new String[0]));
            return true;
        }
        if (args.length < subCommand.getMinArgs()) {
            sender.sendMessage(subCommand.getUsage());
            return true;
        }
        subCommand.execute(sender, args);
        return true;
    }
}
