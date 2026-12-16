// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.List;
import net.ess3.api.MaxMoneyException;
import com.earth2me.essentials.ChargeException;
import com.earth2me.essentials.User;
import net.ess3.api.IEssentials;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.utils.NumberUtil;
import net.ess3.api.TranslatableException;
import net.ess3.api.events.UserBalanceUpdateEvent;
import java.math.BigDecimal;
import java.util.Locale;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandeco extends EssentialsLoopCommand
{
    public Commandeco() {
        super("eco");
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 2) {
            throw new NotEnoughArgumentsException();
        }
        EcoCommands cmd;
        boolean isPercent;
        BigDecimal amount;
        try {
            cmd = EcoCommands.valueOf(args[0].toUpperCase(Locale.ENGLISH));
            isPercent = (cmd != EcoCommands.RESET && args[2].endsWith("%"));
            amount = ((cmd == EcoCommands.RESET) ? this.ess.getSettings().getStartingBalance() : new BigDecimal(args[2].replaceAll("[^0-9\\.]", "")));
        }
        catch (final Exception ex) {
            throw new NotEnoughArgumentsException(ex);
        }
        this.loopOfflinePlayersConsumer(server, sender, false, true, args[1], player -> {
            BigDecimal userAmount = amount;
            if (isPercent) {
                userAmount = player.getMoney().multiply(userAmount).scaleByPowerOfTen(-2);
            }
            switch (cmd.ordinal()) {
                case 0: {
                    player.giveMoney(userAmount, sender, UserBalanceUpdateEvent.Cause.COMMAND_ECO);
                    break;
                }
                case 1: {
                    if (player.getMoney().subtract(userAmount).compareTo(this.ess.getSettings().getMinMoney()) >= 0) {
                        player.takeMoney(userAmount, sender, UserBalanceUpdateEvent.Cause.COMMAND_ECO);
                        break;
                    }
                    else {
                        final IEssentials ess = this.ess;
                        new TranslatableException("minimumBalanceError", new Object[] { AdventureUtil.parsed(NumberUtil.displayCurrency(this.ess.getSettings().getMinMoney(), this.ess)) });
                        final TranslatableException exception;
                        ess.showError(sender, exception, commandLabel);
                        break;
                    }
                    break;
                }
                case 2:
                case 3: {
                    final BigDecimal minBal = this.ess.getSettings().getMinMoney();
                    final BigDecimal maxBal = this.ess.getSettings().getMaxMoney();
                    final boolean underMin = userAmount.compareTo(minBal) < 0;
                    final boolean aboveMax = userAmount.compareTo(maxBal) > 0;
                    player.setMoney(underMin ? minBal : (aboveMax ? maxBal : userAmount), UserBalanceUpdateEvent.Cause.COMMAND_ECO);
                    player.sendTl("setBal", AdventureUtil.parsed(NumberUtil.displayCurrency(player.getMoney(), this.ess)));
                    sender.sendTl("setBalOthers", player.getDisplayName(), AdventureUtil.parsed(NumberUtil.displayCurrency(player.getMoney(), this.ess)));
                    break;
                }
            }
        });
    }
    
    @Override
    protected void updatePlayer(final Server server, final CommandSource sender, final User user, final String[] args) throws NotEnoughArgumentsException, PlayerExemptException, ChargeException, MaxMoneyException {
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            final List<String> options = Lists.newArrayList();
            for (final EcoCommands command : EcoCommands.values()) {
                options.add(command.name().toLowerCase(Locale.ENGLISH));
            }
            return options;
        }
        if (args.length == 2) {
            return this.getPlayers(server, sender);
        }
        if (args.length != 3 || args[0].equalsIgnoreCase(EcoCommands.RESET.name())) {
            return Collections.emptyList();
        }
        if (args[0].equalsIgnoreCase(EcoCommands.SET.name())) {
            return Lists.newArrayList((Object[])new String[] { "0", this.ess.getSettings().getStartingBalance().toString() });
        }
        return Lists.newArrayList((Object[])new String[] { "1", "10", "100", "1000" });
    }
    
    private enum EcoCommands
    {
        GIVE, 
        TAKE, 
        SET, 
        RESET;
    }
}
