// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.commands;

import org.black_ixx.playerpoints.libs.rosegarden.command.framework.ArgumentHandler;
import org.black_ixx.playerpoints.libs.rosegarden.command.argument.ArgumentHandlers;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.ArgumentsDefinition;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandInfo;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.annotation.RoseExecutable;
import org.bukkit.command.CommandSender;
import org.black_ixx.playerpoints.libs.rosegarden.utils.StringPlaceholders;
import org.black_ixx.playerpoints.manager.ConversionManager;
import org.black_ixx.playerpoints.conversion.CurrencyPlugin;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandContext;
import org.black_ixx.playerpoints.PlayerPoints;

public class ConvertCommand extends BasePointsCommand
{
    public ConvertCommand(final PlayerPoints playerPoints) {
        super(playerPoints);
    }
    
    @RoseExecutable
    public void execute(final CommandContext context, final CurrencyPlugin currencyPlugin, final String confirm) {
        final CommandSender sender = context.getSender();
        final ConversionManager conversionManager = this.rosePlugin.getManager(ConversionManager.class);
        if (!conversionManager.getEnabledConverters().contains(currencyPlugin)) {
            this.localeManager.sendCommandMessage(sender, "command-convert-invalid", StringPlaceholders.of("plugin", currencyPlugin.name().toLowerCase()));
            return;
        }
        if (confirm == null) {
            this.localeManager.sendCommandMessage(sender, "command-convert-warning", StringPlaceholders.of("plugin", currencyPlugin.name().toLowerCase()));
            return;
        }
        this.rosePlugin.getScheduler().runTaskAsync(() -> {
            if (conversionManager.convert(currencyPlugin)) {
                this.localeManager.sendCommandMessage(sender, "command-convert-success", StringPlaceholders.of("plugin", currencyPlugin.name().toLowerCase()));
            }
            else {
                this.localeManager.sendCommandMessage(sender, "command-convert-failure");
            }
        });
    }
    
    @Override
    protected CommandInfo createCommandInfo() {
        return CommandInfo.builder("convert").descriptionKey("command-convert-description").permission("playerpoints.convert").arguments(ArgumentsDefinition.builder().required("plugin", (ArgumentHandler<Object>)ArgumentHandlers.forEnum((Class<T>)CurrencyPlugin.class)).optional("confirm", (ArgumentHandler<Object>)ArgumentHandlers.forValues((Class<T>)String.class, "confirm")).build()).build();
    }
}
