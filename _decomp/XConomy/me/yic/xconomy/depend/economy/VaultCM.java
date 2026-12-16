// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.depend.economy;

import me.yic.xconomy.data.DataFormat;
import java.math.BigDecimal;
import org.bukkit.OfflinePlayer;

public class VaultCM
{
    public static BigDecimal getBalance(final OfflinePlayer o) {
        if (VaultHook.econ.hasAccount(o)) {
            return DataFormat.formatdouble(VaultHook.econ.getBalance(o));
        }
        return BigDecimal.ZERO;
    }
}
