// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import org.bukkit.Chunk;
import com.earth2me.essentials.commands.WarpNotFoundException;
import net.ess3.api.events.UserWarpEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import java.math.BigDecimal;
import net.ess3.api.events.teleport.TeleportWarmupEvent;
import com.earth2me.essentials.utils.LocationUtil;
import org.bukkit.event.Event;
import net.ess3.api.events.teleport.PreTeleportEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.Objects;
import org.bukkit.entity.Entity;
import com.earth2me.essentials.paperlib.PaperLib;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.Location;
import java.util.Calendar;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.utils.DateUtil;
import java.util.GregorianCalendar;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.CompletableFuture;
import net.ess3.api.IEssentials;
import net.ess3.api.IUser;
import com.earth2me.essentials.api.IAsyncTeleport;

public class AsyncTeleport implements IAsyncTeleport
{
    private final IUser teleportOwner;
    private final IEssentials ess;
    private AsyncTimedTeleport timedTeleport;
    private TeleportType tpType;
    
    public AsyncTeleport(final IUser user, final IEssentials ess) {
        this.teleportOwner = user;
        this.ess = ess;
        this.tpType = TeleportType.NORMAL;
    }
    
    public void cooldown(final boolean check) throws Throwable {
        final CompletableFuture<Boolean> exceptionFuture = new CompletableFuture<Boolean>();
        if (this.cooldown(check, exceptionFuture)) {
            try {
                exceptionFuture.get();
            }
            catch (final ExecutionException e) {
                throw e.getCause();
            }
        }
    }
    
    public boolean cooldown(final boolean check, final CompletableFuture<Boolean> future) {
        final Calendar time = new GregorianCalendar();
        if (this.teleportOwner.getLastTeleportTimestamp() > 0L) {
            final double cooldown = this.ess.getSettings().getTeleportCooldown();
            final Calendar earliestTime = new GregorianCalendar();
            earliestTime.add(13, -(int)cooldown);
            earliestTime.add(14, -(int)(cooldown * 1000.0 % 1000.0));
            final long earliestLong = earliestTime.getTimeInMillis();
            final long lastTime = this.teleportOwner.getLastTeleportTimestamp();
            if (lastTime > time.getTimeInMillis()) {
                this.teleportOwner.setLastTeleportTimestamp(time.getTimeInMillis());
                return false;
            }
            if (lastTime > earliestLong && this.cooldownApplies()) {
                time.setTimeInMillis(lastTime);
                time.add(13, (int)cooldown);
                time.add(14, (int)(cooldown * 1000.0 % 1000.0));
                future.completeExceptionally(new TranslatableException("timeBeforeTeleport", new Object[] { DateUtil.formatDateDiff(time.getTimeInMillis()) }));
                return true;
            }
        }
        if (!check) {
            this.teleportOwner.setLastTeleportTimestamp(time.getTimeInMillis());
        }
        return false;
    }
    
    private boolean cooldownApplies() {
        boolean applies = true;
        final String globalBypassPerm = "essentials.teleport.cooldown.bypass";
        switch (this.tpType.ordinal()) {
            case 2: {
                applies = !this.teleportOwner.isAuthorized("essentials.teleport.cooldown.bypass");
                break;
            }
            case 1: {
                applies = (!this.teleportOwner.isAuthorized("essentials.teleport.cooldown.bypass") || !this.teleportOwner.isAuthorized("essentials.teleport.cooldown.bypass.back"));
                break;
            }
            case 0: {
                applies = (!this.teleportOwner.isAuthorized("essentials.teleport.cooldown.bypass") || !this.teleportOwner.isAuthorized("essentials.teleport.cooldown.bypass.tpa"));
                break;
            }
        }
        return applies;
    }
    
    private void warnUser(final IUser user, final double delay) {
        final Calendar c = new GregorianCalendar();
        c.add(13, (int)delay);
        c.add(14, (int)(delay * 1000.0 % 1000.0));
        user.sendTl("dontMoveMessage", DateUtil.formatDateDiff(c.getTimeInMillis()));
    }
    
    @Override
    public void now(final Location loc, final boolean cooldown, final PlayerTeleportEvent.TeleportCause cause, final CompletableFuture<Boolean> future) {
        if (cooldown && this.cooldown(false, future)) {
            return;
        }
        final ITarget target = new LocationTarget(loc);
        this.nowAsync(this.teleportOwner, target, cause, future);
    }
    
    @Override
    public void now(final Player entity, final boolean cooldown, final PlayerTeleportEvent.TeleportCause cause, final CompletableFuture<Boolean> future) {
        if (cooldown && this.cooldown(false, future)) {
            future.complete(false);
            return;
        }
        final ITarget target = new PlayerTarget(entity);
        this.nowAsync(this.teleportOwner, target, cause, future);
        future.thenAccept(success -> {
            if (success) {
                this.teleportOwner.sendTl("teleporting", target.getLocation().getWorld().getName(), target.getLocation().getBlockX(), target.getLocation().getBlockY(), target.getLocation().getBlockZ());
            }
        });
    }
    
    @Override
    public void nowUnsafe(final Location loc, final PlayerTeleportEvent.TeleportCause cause, final CompletableFuture<Boolean> future) {
        final CompletableFuture<Boolean> teleportAsync;
        final CompletableFuture<Boolean> paperFuture = teleportAsync = PaperLib.teleportAsync((Entity)this.teleportOwner.getBase(), loc, cause);
        Objects.requireNonNull(future);
        teleportAsync.thenAccept((Consumer<? super Boolean>)future::complete);
        final CompletableFuture<Boolean> completableFuture = paperFuture;
        Objects.requireNonNull(future);
        completableFuture.exceptionally((Function<Throwable, ? extends Boolean>)future::completeExceptionally);
    }
    
    private void runOnMain(final Runnable runnable) throws ExecutionException, InterruptedException {
        if (Bukkit.isPrimaryThread()) {
            runnable.run();
            return;
        }
        final CompletableFuture<Object> taskLock = new CompletableFuture<Object>();
        Bukkit.getScheduler().runTask((Plugin)this.ess, () -> {
            runnable.run();
            taskLock.complete(new Object());
            return;
        });
        taskLock.get();
    }
    
    protected void nowAsync(final IUser teleportee, final ITarget target, final PlayerTeleportEvent.TeleportCause cause, final CompletableFuture<Boolean> future) {
        this.cancel(false);
        final PreTeleportEvent event = new PreTeleportEvent(teleportee, cause, target);
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            future.complete(false);
            return;
        }
        if (!this.ess.getSettings().isForcePassengerTeleport() && !teleportee.getBase().isEmpty()) {
            if (!this.ess.getSettings().isTeleportPassengerDismount()) {
                future.completeExceptionally(new TranslatableException("passengerTeleportFail", new Object[0]));
                return;
            }
            try {
                this.runOnMain(() -> teleportee.getBase().eject());
            }
            catch (final ExecutionException | InterruptedException e) {
                future.completeExceptionally(e);
                return;
            }
        }
        if (teleportee.isAuthorized("essentials.back.onteleport")) {
            teleportee.setLastLocation();
        }
        final Location targetLoc = target.getLocation();
        if (this.ess.getSettings().isTeleportSafetyEnabled() && !this.ess.getSettings().isForceDisableTeleportSafety() && LocationUtil.isBlockOutsideWorldBorder(targetLoc.getWorld(), targetLoc.getBlockX(), targetLoc.getBlockZ())) {
            targetLoc.setX((double)LocationUtil.getXInsideWorldBorder(targetLoc.getWorld(), targetLoc.getBlockX()));
            targetLoc.setZ((double)LocationUtil.getZInsideWorldBorder(targetLoc.getWorld(), targetLoc.getBlockZ()));
        }
        PaperLib.getChunkAtAsync(targetLoc.getWorld(), targetLoc.getBlockX() >> 4, targetLoc.getBlockZ() >> 4, true, true).thenAccept(chunk -> {
            Location loc = targetLoc;
            Label_0262_1: {
                if (LocationUtil.isBlockUnsafeForUser(this.ess, teleportee, chunk.getWorld(), loc.getBlockX(), loc.getBlockY(), loc.getBlockZ())) {
                    if (this.ess.getSettings().isTeleportSafetyEnabled()) {
                        if (this.ess.getSettings().isForceDisableTeleportSafety()) {
                            teleportee.getBase().teleport(loc, cause);
                            break Label_0262_1;
                        }
                        else {
                            try {
                                PaperLib.teleportAsync((Entity)teleportee.getBase(), LocationUtil.getSafeDestination(this.ess, teleportee, loc), cause);
                                break Label_0262_1;
                            }
                            catch (final Exception e2) {
                                future.completeExceptionally(e2);
                                return;
                            }
                        }
                    }
                    new TranslatableException("unsafeTeleportDestination", new Object[] { loc.getWorld().getName(), loc.getBlockX(), loc.getBlockY(), loc.getBlockZ() });
                    final TranslatableException ex;
                    future.completeExceptionally(ex);
                    return;
                }
                else if (this.ess.getSettings().isForceDisableTeleportSafety()) {
                    teleportee.getBase().teleport(loc, cause);
                }
                else {
                    if (this.ess.getSettings().isTeleportToCenterLocation()) {
                        loc = LocationUtil.getRoundedDestination(loc);
                    }
                    PaperLib.teleportAsync((Entity)teleportee.getBase(), loc, cause);
                }
            }
            future.complete(true);
        }).exceptionally(th -> {
            future.completeExceptionally(th);
            return null;
        });
    }
    
    @Override
    public void teleport(final Location loc, final Trade chargeFor, final PlayerTeleportEvent.TeleportCause cause, final CompletableFuture<Boolean> future) {
        this.teleport(this.teleportOwner, new LocationTarget(loc), chargeFor, cause, future);
    }
    
    @Override
    public void teleport(final Player entity, final Trade chargeFor, final PlayerTeleportEvent.TeleportCause cause, final CompletableFuture<Boolean> future) {
        this.teleportOwner.sendTl("teleportToPlayer", entity.getDisplayName());
        this.teleport(this.teleportOwner, new PlayerTarget(entity), chargeFor, cause, future);
    }
    
    @Override
    public void teleportPlayer(final IUser otherUser, final Location loc, final Trade chargeFor, final PlayerTeleportEvent.TeleportCause cause, final CompletableFuture<Boolean> future) {
        this.teleport(otherUser, new LocationTarget(loc), chargeFor, cause, future);
    }
    
    @Override
    public void teleportPlayer(final IUser otherUser, final Player entity, final Trade chargeFor, final PlayerTeleportEvent.TeleportCause cause, final CompletableFuture<Boolean> future) {
        final ITarget target = new PlayerTarget(entity);
        this.teleport(otherUser, target, chargeFor, cause, future);
        future.thenAccept(success -> {
            if (success) {
                otherUser.sendTl("teleporting", target.getLocation().getWorld().getName(), target.getLocation().getBlockX(), target.getLocation().getBlockY(), target.getLocation().getBlockZ());
                this.teleportOwner.sendTl("teleporting", target.getLocation().getWorld().getName(), target.getLocation().getBlockX(), target.getLocation().getBlockY(), target.getLocation().getBlockZ());
            }
        });
    }
    
    private void teleport(final IUser teleportee, final ITarget target, final Trade chargeFor, final PlayerTeleportEvent.TeleportCause cause, final CompletableFuture<Boolean> future) {
        double delay = this.ess.getSettings().getTeleportDelay();
        final TeleportWarmupEvent event = new TeleportWarmupEvent(teleportee, cause, target, delay);
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            future.complete(false);
            return;
        }
        delay = event.getDelay();
        Trade cashCharge;
        if ((cashCharge = chargeFor) != null) {
            chargeFor.isAffordableFor(this.teleportOwner, future);
            if (future.isCompletedExceptionally()) {
                return;
            }
            if (!chargeFor.getCommandCost(this.teleportOwner).equals(BigDecimal.ZERO)) {
                cashCharge = new Trade(chargeFor.getCommandCost(this.teleportOwner), this.ess);
            }
        }
        if (this.cooldown(true, future)) {
            future.complete(false);
            return;
        }
        if (delay > 0.0 && !this.teleportOwner.isAuthorized("essentials.teleport.timer.bypass") && !teleportee.isAuthorized("essentials.teleport.timer.bypass")) {
            this.cancel(false);
            this.warnUser(teleportee, delay);
            this.initTimer((long)(delay * 1000.0), teleportee, target, cashCharge, cause, false, future);
            return;
        }
        if (this.cooldown(false, future)) {
            future.complete(false);
            return;
        }
        this.nowAsync(teleportee, target, cause, future);
        if (cashCharge != null) {
            cashCharge.charge(this.teleportOwner, future);
            if (future.isCompletedExceptionally()) {
                return;
            }
        }
        future.complete(true);
    }
    
    private void teleportOther(final IUser teleporter, final IUser teleportee, final ITarget target, final Trade chargeFor, final PlayerTeleportEvent.TeleportCause cause, final CompletableFuture<Boolean> future) {
        double delay = this.ess.getSettings().getTeleportDelay();
        final TeleportWarmupEvent event = new TeleportWarmupEvent(teleporter, teleportee, cause, target, delay);
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            return;
        }
        delay = event.getDelay();
        Trade cashCharge = chargeFor;
        if (teleporter != null && chargeFor != null) {
            chargeFor.isAffordableFor(teleporter, future);
            if (future.isCompletedExceptionally()) {
                return;
            }
            if (!chargeFor.getCommandCost(teleporter).equals(BigDecimal.ZERO)) {
                cashCharge = new Trade(chargeFor.getCommandCost(teleporter), this.ess);
            }
        }
        if (this.cooldown(true, future)) {
            return;
        }
        if (delay > 0.0 && teleporter != null && !teleporter.isAuthorized("essentials.teleport.timer.bypass") && !this.teleportOwner.isAuthorized("essentials.teleport.timer.bypass") && !teleportee.isAuthorized("essentials.teleport.timer.bypass")) {
            this.cancel(false);
            this.warnUser(teleportee, delay);
            this.initTimer((long)(delay * 1000.0), teleportee, target, cashCharge, cause, false, future);
            return;
        }
        if (this.cooldown(false, future)) {
            return;
        }
        this.nowAsync(teleportee, target, cause, future);
        if (teleporter != null && cashCharge != null) {
            cashCharge.charge(teleporter, future);
            if (future.isCompletedExceptionally()) {
                return;
            }
        }
        future.complete(true);
    }
    
    @Override
    public void respawn(final Trade chargeFor, final PlayerTeleportEvent.TeleportCause cause, final CompletableFuture<Boolean> future) {
        double delay = this.ess.getSettings().getTeleportDelay();
        final TeleportWarmupEvent event = new TeleportWarmupEvent(this.teleportOwner, cause, null, delay);
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            return;
        }
        delay = event.getDelay();
        if (chargeFor != null) {
            chargeFor.isAffordableFor(this.teleportOwner, future);
            if (future.isCompletedExceptionally()) {
                return;
            }
        }
        if (this.cooldown(true, future)) {
            return;
        }
        if (delay > 0.0 && !this.teleportOwner.isAuthorized("essentials.teleport.timer.bypass")) {
            this.cancel(false);
            this.warnUser(this.teleportOwner, delay);
            this.initTimer((long)(delay * 1000.0), this.teleportOwner, null, chargeFor, cause, true, future);
            return;
        }
        if (this.cooldown(false, future)) {
            return;
        }
        this.respawnNow(this.teleportOwner, cause, future);
        if (chargeFor != null) {
            chargeFor.charge(this.teleportOwner, future);
        }
        future.complete(true);
    }
    
    void respawnNow(final IUser teleportee, final PlayerTeleportEvent.TeleportCause cause, final CompletableFuture<Boolean> future) {
        final Player player = teleportee.getBase();
        PaperLib.getBedSpawnLocationAsync(player, true).thenAccept(location -> {
            if (location != null) {
                this.nowAsync(teleportee, new LocationTarget(location), cause, future);
            }
            else {
                if (this.ess.getSettings().isDebug()) {
                    this.ess.getLogger().info("Could not find bed spawn, forcing respawn event.");
                }
                final PlayerRespawnEvent pre = new PlayerRespawnEvent(player, player.getWorld().getSpawnLocation(), false);
                this.ess.getServer().getPluginManager().callEvent((Event)pre);
                this.nowAsync(teleportee, new LocationTarget(pre.getRespawnLocation()), cause, future);
            }
        }).exceptionally(th -> {
            future.completeExceptionally(th);
            return null;
        });
    }
    
    @Override
    public void warp(final IUser otherUser, String warp, final Trade chargeFor, final PlayerTeleportEvent.TeleportCause cause, final CompletableFuture<Boolean> future) {
        final UserWarpEvent event = new UserWarpEvent(otherUser, warp, chargeFor);
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            return;
        }
        warp = event.getWarp();
        Location loc;
        try {
            loc = this.ess.getWarps().getWarp(warp);
        }
        catch (final WarpNotFoundException e) {
            future.completeExceptionally(e);
            return;
        }
        final String finalWarp = warp;
        future.thenAccept(success -> {
            if (success) {
                otherUser.sendTl("warpingTo", finalWarp, loc.getWorld().getName(), loc.getBlockX(), loc.getBlockY(), loc.getBlockZ());
                if (!otherUser.equals(this.teleportOwner)) {
                    this.teleportOwner.sendTl("warpingTo", finalWarp, loc.getWorld().getName(), loc.getBlockX(), loc.getBlockY(), loc.getBlockZ());
                }
            }
            return;
        });
        this.teleport(otherUser, new LocationTarget(loc), chargeFor, cause, future);
    }
    
    @Override
    public void back(final Trade chargeFor, final CompletableFuture<Boolean> future) {
        this.back(this.teleportOwner, chargeFor, future);
    }
    
    @Override
    public void back(final IUser teleporter, final Trade chargeFor, final CompletableFuture<Boolean> future) {
        this.tpType = TeleportType.BACK;
        final Location loc = this.teleportOwner.getLastLocation();
        this.teleportOwner.sendTl("backUsageMsg", loc.getWorld().getName(), loc.getBlockX(), loc.getBlockY(), loc.getBlockZ());
        this.teleportOther(teleporter, this.teleportOwner, new LocationTarget(loc), chargeFor, PlayerTeleportEvent.TeleportCause.COMMAND, future);
    }
    
    @Override
    public void back(final CompletableFuture<Boolean> future) {
        this.nowAsync(this.teleportOwner, new LocationTarget(this.teleportOwner.getLastLocation()), PlayerTeleportEvent.TeleportCause.COMMAND, future);
    }
    
    public void setTpType(final TeleportType tpType) {
        this.tpType = tpType;
    }
    
    private void cancel(final boolean notifyUser) {
        if (this.timedTeleport != null) {
            this.timedTeleport.cancelTimer(notifyUser);
            this.timedTeleport = null;
        }
    }
    
    private void initTimer(final long delay, final IUser teleportUser, final ITarget target, final Trade chargeFor, final PlayerTeleportEvent.TeleportCause cause, final boolean respawn, final CompletableFuture<Boolean> future) {
        this.timedTeleport = new AsyncTimedTeleport(this.teleportOwner, this.ess, this, delay, future, teleportUser, target, chargeFor, cause, respawn);
    }
    
    public enum TeleportType
    {
        TPA, 
        BACK, 
        NORMAL;
    }
}
