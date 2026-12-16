// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.enderchest.economy;

import net.milkbowl.vault.economy.EconomyResponse;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import me.lucko.helper.terminable.TerminableConsumer;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import org.bukkit.Bukkit;
import org.jetbrains.annotations.Nullable;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.plugin.RegisteredServiceProvider;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.com.google.inject.Singleton;
import me.lucko.helper.terminable.module.TerminableModule;

@Singleton
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000<
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0006
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0000\b\u0007\u0018\u00002\u00020\u0001B	\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020	2\u0006\u0010
                                                   \u001a\u00020\u000bH\u0016J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\rJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013R\u0016\u0010\u0004\u001a
                                                   \u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u0014""" }, d2 = { "Lru/elementcraft/enderchest/economy/EconomyManager;", "Lme/lucko/helper/terminable/module/TerminableModule;", "<init>", "()V", "provider", "Lorg/bukkit/plugin/RegisteredServiceProvider;", "Lnet/milkbowl/vault/economy/Economy;", "economy", "setup", "", "consumer", "Lme/lucko/helper/terminable/TerminableConsumer;", "look", "", "uniqueId", "Ljava/util/UUID;", "take", "", "amount", "", "element-ender-chest" })
public final class EconomyManager implements TerminableModule
{
    @Nullable
    private final RegisteredServiceProvider<Economy> provider;
    @Nullable
    private final Economy economy;
    
    @Inject
    public EconomyManager() {
        this.provider = (RegisteredServiceProvider<Economy>)Bukkit.getServicesManager().getRegistration((Class)Economy.class);
        final RegisteredServiceProvider<Economy> provider = this.provider;
        this.economy = ((provider != null) ? ((Economy)provider.getProvider()) : null);
    }
    
    public void setup(@NotNull final TerminableConsumer consumer) {
        Intrinsics.checkNotNullParameter((Object)consumer, "consumer");
    }
    
    public final double look(@NotNull final UUID uniqueId) {
        Intrinsics.checkNotNullParameter((Object)uniqueId, "uniqueId");
        final Economy economy = this.economy;
        return (economy != null) ? economy.getBalance(Bukkit.getOfflinePlayer(uniqueId)) : 0.0;
    }
    
    public final boolean take(@NotNull final UUID uniqueId, final double amount) {
        Intrinsics.checkNotNullParameter((Object)uniqueId, "uniqueId");
        final Economy economy = this.economy;
        if (economy != null) {
            final EconomyResponse withdrawPlayer = economy.withdrawPlayer(Bukkit.getOfflinePlayer(uniqueId), amount);
            if (withdrawPlayer != null) {
                return withdrawPlayer.transactionSuccess();
            }
        }
        return false;
    }
    
    public final boolean take(@NotNull final UUID uniqueId, final int amount) {
        Intrinsics.checkNotNullParameter((Object)uniqueId, "uniqueId");
        return this.take(uniqueId, (double)amount);
    }
}
