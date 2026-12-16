// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.commands;

import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import org.black_ixx.playerpoints.models.Tuple;
import org.black_ixx.playerpoints.libs.rosegarden.command.argument.ArgumentHandlers;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.ArgumentHandler;
import org.black_ixx.playerpoints.commands.arguments.StringSuggestingArgumentHandler;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.ArgumentsDefinition;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandInfo;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.annotation.RoseExecutable;
import org.bukkit.Bukkit;
import org.black_ixx.playerpoints.util.PointsUtils;
import org.black_ixx.playerpoints.libs.rosegarden.utils.StringPlaceholders;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandContext;
import org.black_ixx.playerpoints.PlayerPoints;
import java.util.UUID;
import com.google.common.cache.Cache;

public class PayCommand extends BasePointsCommand
{
    private static final Cache<UUID, Long> PAY_COOLDOWN;
    
    public PayCommand(final PlayerPoints playerPoints) {
        super(playerPoints);
    }
    
    @RoseExecutable
    public void execute(final CommandContext context, final String targetName, final Integer amount) {
        final Player player = (Player)context.getSender();
        if (PayCommand.PAY_COOLDOWN.getIfPresent((Object)player.getUniqueId()) != null) {
            this.localeManager.sendCommandMessage((CommandSender)player, "command-cooldown");
            return;
        }
        PayCommand.PAY_COOLDOWN.put((Object)player.getUniqueId(), (Object)System.currentTimeMillis());
        PointsUtils.getPlayerByName(targetName, target -> {
            if (target == null) {
                this.localeManager.sendCommandMessage((CommandSender)player, "unknown-player", StringPlaceholders.of("player", targetName));
            }
            else if (player.getUniqueId().equals(target.getFirst())) {
                this.localeManager.sendCommandMessage((CommandSender)player, "command-pay-self");
            }
            else if (amount <= 0) {
                this.localeManager.sendCommandMessage((CommandSender)player, "invalid-amount");
            }
            else if (this.api.pay(player.getUniqueId(), target.getFirst(), amount)) {
                this.localeManager.sendCommandMessage((CommandSender)player, "command-pay-sent", StringPlaceholders.builder("amount", PointsUtils.formatPoints(amount)).add("currency", this.localeManager.getCurrencyName(amount)).add("player", target.getSecond()).build());
                final Player onlinePlayer = Bukkit.getPlayer((UUID)target.getFirst());
                if (onlinePlayer != null) {
                    this.localeManager.sendCommandMessage((CommandSender)onlinePlayer, "command-pay-received", StringPlaceholders.builder("amount", PointsUtils.formatPoints(amount)).add("currency", this.localeManager.getCurrencyName(amount)).add("player", player.getName()).build());
                }
            }
            else {
                this.localeManager.sendCommandMessage((CommandSender)player, "command-pay-lacking-funds", StringPlaceholders.of("currency", this.localeManager.getCurrencyName(0)));
            }
        });
    }
    
    @Override
    protected CommandInfo createCommandInfo() {
        return CommandInfo.builder("pay").descriptionKey("command-pay-description").permission("playerpoints.pay").arguments(ArgumentsDefinition.builder().required("target", (ArgumentHandler<Object>)new StringSuggestingArgumentHandler(PointsUtils::getPlayerTabComplete)).required("amount", ArgumentHandlers.INTEGER).build()).playerOnly().build();
    }
    
    static {
        PAY_COOLDOWN = CacheBuilder.newBuilder().expireAfterWrite(500L, TimeUnit.MILLISECONDS).build();
    }
}
