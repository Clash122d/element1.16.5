// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.Vault;

import org.bukkit.Bukkit;
import java.util.function.Consumer;

@Deprecated
public class GenericVaultManager
{
    public static VaultHook vaultHook;
    public static PEXHook pexHook;
    static Consumer<String> errorConsumer;
    
    public static void init(final Consumer<String> errorConsumer) {
        GenericVaultManager.errorConsumer = errorConsumer;
        if (isPluginActive("PermissionsEx")) {
            GenericVaultManager.pexHook = new PEXHook();
        }
        tryInitVault();
    }
    
    public static boolean hasHooked() {
        return GenericVaultManager.vaultHook != null && GenericVaultManager.pexHook != null;
    }
    
    private static boolean isPluginActive(final String s) {
        return Bukkit.getPluginManager().isPluginEnabled(s);
    }
    
    public static void tryInitVault() {
        if (isPluginActive("Vault")) {
            if (GenericVaultManager.vaultHook == null) {
                GenericVaultManager.vaultHook = VaultHook.inst();
            }
            if (GenericVaultManager.vaultHook.chat == null) {
                GenericVaultManager.vaultHook.tryHookChat();
            }
        }
    }
}
