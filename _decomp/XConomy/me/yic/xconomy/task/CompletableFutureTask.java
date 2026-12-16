// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.task;

import java.util.concurrent.ExecutionException;
import org.bukkit.Bukkit;
import me.yic.xconomy.depend.economy.VaultHook;
import java.util.concurrent.CompletableFuture;
import java.util.UUID;
import me.yic.xconomy.adapter.comp.CPlayer;

public class CompletableFutureTask
{
    public static boolean hasreceivepermission(final CPlayer target, final UUID targetUUID) {
        if (!target.isOnline()) {
            final CompletableFuture<Boolean> future = new CompletableFuture<Boolean>();
            new Thread(() -> future.complete(VaultHook.vaultPerm.playerHas((String)null, Bukkit.getOfflinePlayer(targetUUID), "xconomy.user.pay.receive"))).start();
            try {
                return future.get();
            }
            catch (final InterruptedException | ExecutionException e) {
                e.printStackTrace();
                return false;
            }
            return target.hasPermission("xconomy.user.pay.receive");
        }
        return target.hasPermission("xconomy.user.pay.receive");
    }
}
