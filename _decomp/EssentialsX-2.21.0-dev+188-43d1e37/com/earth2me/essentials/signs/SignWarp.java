// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.signs;

import com.earth2me.essentials.ChargeException;
import com.earth2me.essentials.Trade;
import net.ess3.api.IUser;
import org.bukkit.event.player.PlayerTeleportEvent;
import java.util.concurrent.CompletableFuture;
import net.ess3.api.TranslatableException;
import net.ess3.api.IEssentials;
import com.earth2me.essentials.User;

public class SignWarp extends EssentialsSign
{
    public SignWarp() {
        super("Warp");
    }
    
    @Override
    protected boolean onSignCreate(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException {
        this.validateTrade(sign, 3, ess);
        final String warpName = sign.getLine(1);
        if (warpName.isEmpty()) {
            sign.setLine(1, "§c<Warp name>");
            throw new SignException("invalidSignLine", new Object[] { 1 });
        }
        try {
            ess.getWarps().getWarp(warpName);
        }
        catch (final Exception ex) {
            if (ex instanceof TranslatableException) {
                final TranslatableException te = (TranslatableException)ex;
                throw new SignException(ex, te.getTlKey(), te.getArgs());
            }
            throw new SignException(ex, "errorWithMessage", new Object[] { ex.getMessage() });
        }
        final String group = sign.getLine(2);
        if ("Everyone".equalsIgnoreCase(group) || "Everybody".equalsIgnoreCase(group)) {
            sign.setLine(2, "§2Everyone");
        }
        return true;
    }
    
    @Override
    protected boolean onSignInteract(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException, ChargeException {
        final String warpName = sign.getLine(1);
        final String group = sign.getLine(2);
        if (!group.isEmpty()) {
            if (!"§2Everyone".equals(group) && !player.inGroup(group)) {
                throw new SignException("warpUsePermission", new Object[0]);
            }
        }
        else if (ess.getSettings().getPerWarpPermission() && !player.isAuthorized("essentials.warps." + warpName)) {
            throw new SignException("warpUsePermission", new Object[0]);
        }
        final Trade charge = this.getTrade(sign, 3, ess);
        final CompletableFuture<Boolean> future = new CompletableFuture<Boolean>();
        player.getAsyncTeleport().warp(player, warpName, charge, PlayerTeleportEvent.TeleportCause.PLUGIN, future);
        future.thenAccept(success -> {
            if (success) {
                Trade.log("Sign", "Warp", "Interact", username, null, username, charge, sign.getBlock().getLocation(), player.getMoney(), ess);
            }
            return;
        });
        future.exceptionally(e -> {
            ess.showError(player.getSource(), e, "\\ sign: " + this.signName);
            return false;
        });
        return true;
    }
}
