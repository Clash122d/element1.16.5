// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import org.bukkit.Statistic;
import com.earth2me.essentials.User;
import java.util.Iterator;
import java.math.BigDecimal;
import org.bukkit.Bukkit;
import com.earth2me.essentials.utils.EnumUtil;
import net.essentialsx.api.v2.services.BalanceTop;
import java.util.UUID;
import java.util.Map;
import com.earth2me.essentials.I18n;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.utils.NumberUtil;
import java.util.concurrent.CompletableFuture;
import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.List;
import org.bukkit.Server;
import org.bukkit.command.BlockCommandSender;
import com.earth2me.essentials.textreader.IText;
import com.earth2me.essentials.textreader.TextPager;
import java.text.DateFormat;
import java.util.Calendar;
import com.earth2me.essentials.CommandSource;
import com.earth2me.essentials.textreader.SimpleTextInput;

public class Commandbalancetop extends EssentialsCommand
{
    public static final int MINUSERS = 50;
    private static final int CACHETIME = 120000;
    private static SimpleTextInput cache;
    
    public Commandbalancetop() {
        super("balancetop");
    }
    
    private void outputCache(final CommandSource sender, final int page) {
        final Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(this.ess.getBalanceTop().getCacheAge());
        final DateFormat format = DateFormat.getDateTimeInstance(3, 3);
        final Runnable runnable = () -> {
            sender.sendTl("balanceTop", format.format(cal.getTime()));
            new TextPager(Commandbalancetop.cache).showPage(Integer.toString(page), null, "balancetop", sender);
            return;
        };
        if (sender.getSender() instanceof BlockCommandSender) {
            this.ess.scheduleSyncDelayedTask(runnable);
        }
        else {
            runnable.run();
        }
    }
    
    @Override
    protected void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        int page = 0;
        boolean force = false;
        if (args.length > 0) {
            try {
                page = Integer.parseInt(args[0]);
            }
            catch (final NumberFormatException ex) {
                if (args[0].equalsIgnoreCase("force") && (!sender.isPlayer() || this.ess.getUser(sender.getPlayer()).isAuthorized("essentials.balancetop.force"))) {
                    force = true;
                }
            }
        }
        if (!force && this.ess.getBalanceTop().getCacheAge() > System.currentTimeMillis() - 120000L) {
            this.outputCache(sender, page);
            return;
        }
        if (this.ess.getUsers().getUserCount() > 50) {
            sender.sendTl("orderBalances", this.ess.getUsers().getUserCount());
        }
        this.ess.runTaskAsynchronously(new Viewer(sender, page, force));
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            final List<String> options = Lists.newArrayList((Object[])new String[] { "1" });
            if (!sender.isPlayer() || this.ess.getUser(sender.getPlayer()).isAuthorized("essentials.balancetop.force")) {
                options.add("force");
            }
            return options;
        }
        return Collections.emptyList();
    }
    
    static {
        Commandbalancetop.cache = new SimpleTextInput();
    }
    
    private class Viewer implements Runnable
    {
        private final transient CommandSource sender;
        private final transient int page;
        private final transient boolean force;
        
        Viewer(final CommandSource sender, final int page, final boolean force) {
            this.sender = sender;
            this.page = page;
            this.force = force;
        }
        
        @Override
        public void run() {
            if (Commandbalancetop.this.ess.getSettings().isEcoDisabled()) {
                if (Commandbalancetop.this.ess.getSettings().isDebug()) {
                    Commandbalancetop.this.ess.getLogger().info("Internal economy functions disabled, aborting baltop.");
                }
                return;
            }
            final boolean fresh = this.force || Commandbalancetop.this.ess.getBalanceTop().isCacheLocked() || Commandbalancetop.this.ess.getBalanceTop().getCacheAge() <= System.currentTimeMillis() - 120000L;
            final CompletableFuture<Void> future = fresh ? Commandbalancetop.this.ess.getBalanceTop().calculateBalanceTopMapAsync() : CompletableFuture.completedFuture((Void)null);
            future.thenRun(() -> {
                if (fresh) {
                    final SimpleTextInput newCache = new SimpleTextInput();
                    newCache.getLines().add(AdventureUtil.miniToLegacy(I18n.tlLiteral("serverTotal", AdventureUtil.parsed(NumberUtil.displayCurrency(Commandbalancetop.this.ess.getBalanceTop().getBalanceTopTotal(), Commandbalancetop.this.ess)))));
                    int pos = 1;
                    Commandbalancetop.this.ess.getBalanceTop().getBalanceTopCache().entrySet().iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final Map.Entry<UUID, BalanceTop.Entry> entry = iterator.next();
                        final BigDecimal balance = entry.getValue().getBalance();
                        final User user = Commandbalancetop.this.ess.getUser(entry.getKey());
                        final Statistic PLAY_ONE_TICK = EnumUtil.getStatistic("PLAY_ONE_MINUTE", "PLAY_ONE_TICK");
                        long playtime;
                        if (user.getBase() == null || !user.getBase().isOnline()) {
                            playtime = Bukkit.getServer().getOfflinePlayer((UUID)entry.getKey()).getStatistic(PLAY_ONE_TICK);
                        }
                        else {
                            playtime = user.getBase().getStatistic(PLAY_ONE_TICK);
                        }
                        final long playTimeSecs = Math.max(playtime / 20L, 0L);
                        if ((Commandbalancetop.this.ess.getSettings().showZeroBaltop() || balance.compareTo(BigDecimal.ZERO) > 0) && balance.compareTo(Commandbalancetop.this.ess.getSettings().getBaltopMinBalance()) >= 0 && playTimeSecs >= Commandbalancetop.this.ess.getSettings().getBaltopMinPlaytime()) {
                            newCache.getLines().add(AdventureUtil.miniToLegacy(I18n.tlLiteral("balanceTopLine", pos, entry.getValue().getDisplayName(), AdventureUtil.parsed(NumberUtil.displayCurrency(balance, Commandbalancetop.this.ess)))));
                        }
                        ++pos;
                    }
                    Commandbalancetop.cache = newCache;
                }
                Commandbalancetop.this.outputCache(this.sender, this.page);
            });
        }
    }
}
