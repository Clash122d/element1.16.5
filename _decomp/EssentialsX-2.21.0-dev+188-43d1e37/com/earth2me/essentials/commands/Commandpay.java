// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.List;
import com.earth2me.essentials.CommandSource;
import java.math.BigDecimal;
import com.earth2me.essentials.utils.StringUtil;
import net.ess3.api.MaxMoneyException;
import com.earth2me.essentials.Trade;
import net.ess3.api.events.UserBalanceUpdateEvent;
import com.earth2me.essentials.IUser;
import java.util.concurrent.atomic.AtomicBoolean;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.utils.NumberUtil;
import net.ess3.provider.PlayerLocaleProvider;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandpay extends EssentialsLoopCommand
{
    public Commandpay() {
        super("pay");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 2) {
            throw new NotEnoughArgumentsException();
        }
        final String ogStr = args[1];
        if (ogStr.contains("-")) {
            throw new TranslatableException("payMustBePositive", new Object[0]);
        }
        final String sanitizedString = ogStr.replaceAll("[^0-9.]", "");
        if (sanitizedString.isEmpty()) {
            throw new NotEnoughArgumentsException();
        }
        BigDecimal amount;
        if (this.ess.getSettings().isPerPlayerLocale()) {
            final String playerLocale = this.ess.provider(PlayerLocaleProvider.class).getLocale(user.getBase());
            amount = NumberUtil.parseStringToBDecimal(ogStr, user.getPlayerLocale(playerLocale));
        }
        else {
            amount = NumberUtil.parseStringToBDecimal(ogStr);
        }
        if (amount.compareTo(this.ess.getSettings().getMinimumPayAmount()) < 0) {
            throw new TranslatableException("minimumPayAmount", new Object[] { AdventureUtil.parsed(NumberUtil.displayCurrencyExactly(this.ess.getSettings().getMinimumPayAmount(), this.ess)) });
        }
        final AtomicBoolean informToConfirm = new AtomicBoolean(false);
        final boolean canPayOffline = user.isAuthorized("essentials.pay.offline");
        if (!canPayOffline && args[0].equals("**")) {
            user.sendTl("payOffline", new Object[0]);
            return;
        }
        this.loopOfflinePlayersConsumer(server, user.getSource(), false, user.isAuthorized("essentials.pay.multiple"), args[0], player -> {
            try {
                if (player.getBase() != null && (!player.getBase().isOnline() || player.isHidden(user.getBase())) && !canPayOffline) {
                    user.sendTl("payOffline", new Object[0]);
                }
                else if (!player.isAcceptingPay() || (this.ess.getSettings().isPayExcludesIgnoreList() && player.isIgnoredPlayer(user))) {
                    user.sendTl("notAcceptingPay", player.getDisplayName());
                }
                else if (user.isPromptingPayConfirm() && !amount.equals(user.getConfirmingPayments().get(player))) {
                    if (!informToConfirm.get()) {
                        user.getConfirmingPayments().clear();
                        informToConfirm.set(true);
                    }
                    user.getConfirmingPayments().put(player, amount);
                }
                else {
                    user.payUser(player, amount, UserBalanceUpdateEvent.Cause.COMMAND_PAY);
                    user.getConfirmingPayments().remove(player);
                    Trade.log("Command", "Pay", "Player", user.getName(), new Trade(amount, this.ess), player.getName(), new Trade(amount, this.ess), user.getLocation(), user.getMoney(), this.ess);
                }
            }
            catch (final MaxMoneyException ex) {
                user.sendTl("maxMoney", new Object[0]);
                try {
                    user.setMoney(user.getMoney().add(amount));
                }
                catch (final MaxMoneyException ex2) {}
            }
            catch (final TranslatableException e) {
                throw e;
            }
            catch (final Exception e2) {
                new TranslatableException("errorWithMessage", new Object[] { e2.getMessage() });
                throw;
            }
            return;
        });
        if (informToConfirm.get()) {
            final String cmd = "/" + commandLabel + " " + StringUtil.joinList(" ", (Object[])args);
            user.sendTl("confirmPayment", AdventureUtil.parsed(NumberUtil.displayCurrency(amount, this.ess)), cmd);
        }
    }
    
    @Override
    protected void updatePlayer(final Server server, final CommandSource sender, final User player, final String[] args) {
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return this.getPlayers(server, sender);
        }
        if (args.length == 2) {
            return Lists.newArrayList((Object[])new String[] { this.ess.getSettings().getMinimumPayAmount().toString() });
        }
        return Collections.emptyList();
    }
}
