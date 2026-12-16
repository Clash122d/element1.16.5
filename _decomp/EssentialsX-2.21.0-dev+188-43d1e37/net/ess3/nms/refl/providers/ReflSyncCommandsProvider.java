// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.nms.refl.providers;

import org.bukkit.Bukkit;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import net.ess3.nms.refl.ReflUtil;
import java.lang.invoke.MethodHandle;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.SyncCommandsProvider;

@ProviderData(description = "Reflection Sync Commands Provider")
public class ReflSyncCommandsProvider implements SyncCommandsProvider
{
    private final MethodHandle nmsSyncCommands;
    
    public ReflSyncCommandsProvider() {
        MethodHandle syncCommands = null;
        final Class<?> nmsClass = ReflUtil.getOBCClass("CraftServer");
        try {
            syncCommands = MethodHandles.lookup().findVirtual(nmsClass, "syncCommands", MethodType.methodType(Void.TYPE));
        }
        catch (final Exception ex) {}
        this.nmsSyncCommands = syncCommands;
    }
    
    @Override
    public void syncCommands() {
        if (this.nmsSyncCommands != null) {
            try {
                this.nmsSyncCommands.invoke(Bukkit.getServer());
            }
            catch (final Throwable throwable) {
                throwable.printStackTrace();
            }
        }
    }
}
