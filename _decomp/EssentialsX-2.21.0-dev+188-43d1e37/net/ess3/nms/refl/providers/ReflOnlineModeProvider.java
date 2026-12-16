// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.nms.refl.providers;

import org.bukkit.Bukkit;
import java.lang.invoke.MethodType;
import net.ess3.nms.refl.ReflUtil;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandle;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.OnlineModeProvider;

@ProviderData(description = "Reflection Online Mode Provider")
public class ReflOnlineModeProvider implements OnlineModeProvider
{
    private final MethodHandle spigotBungeeGetter;
    private final MethodHandle paperBungeeGetter;
    private final Object paperProxiesInstance;
    private final boolean fancyPaperCheck;
    
    public ReflOnlineModeProvider() {
        MethodHandle spigotBungeeGetter = null;
        MethodHandle paperBungeeGetter = null;
        Object paperProxiesInstance = null;
        boolean fancyCheck = false;
        try {
            final MethodHandles.Lookup lookup = MethodHandles.lookup();
            spigotBungeeGetter = lookup.findStaticGetter(Class.forName("org.spigotmc.SpigotConfig"), "bungee", Boolean.TYPE);
            final Class<?> newPaperConfigClass = ReflUtil.getClassCached("io.papermc.paper.configuration.GlobalConfiguration");
            if (newPaperConfigClass != null) {
                final Class<?> proxiesClass = Class.forName("io.papermc.paper.configuration.GlobalConfiguration$Proxies");
                final Object globalConfig = lookup.findStatic(newPaperConfigClass, "get", MethodType.methodType(newPaperConfigClass)).invoke();
                paperProxiesInstance = lookup.findGetter(newPaperConfigClass, "proxies", proxiesClass).invoke(globalConfig);
                paperBungeeGetter = lookup.findVirtual(proxiesClass, "isProxyOnlineMode", MethodType.methodType(Boolean.TYPE));
                fancyCheck = true;
            }
            else {
                final Class<?> paperConfig = Class.forName("com.destroystokyo.paper.PaperConfig");
                paperBungeeGetter = lookup.findStaticGetter(paperConfig, "bungeeOnlineMode", Boolean.TYPE);
                paperBungeeGetter = lookup.findStatic(paperConfig, "isProxyOnlineMode", MethodType.methodType(Boolean.TYPE));
                fancyCheck = true;
            }
        }
        catch (final Throwable t) {}
        this.spigotBungeeGetter = spigotBungeeGetter;
        this.paperBungeeGetter = paperBungeeGetter;
        this.paperProxiesInstance = paperProxiesInstance;
        this.fancyPaperCheck = fancyCheck;
    }
    
    @Override
    public String getOnlineModeString() {
        if (this.spigotBungeeGetter == null) {
            return Bukkit.getOnlineMode() ? "Online Mode" : "Offline Mode";
        }
        try {
            if (Bukkit.getOnlineMode()) {
                return "Online Mode";
            }
            if (this.fancyPaperCheck) {
                if ((this.paperProxiesInstance != null) ? this.paperBungeeGetter.invoke(this.paperProxiesInstance) : this.paperBungeeGetter.invoke()) {
                    return "Proxy Mode";
                }
                return "Offline Mode";
            }
            else {
                if (this.spigotBungeeGetter.invoke() && (this.paperBungeeGetter == null || this.paperBungeeGetter.invoke())) {
                    return "Bungee Mode";
                }
                return "Offline Mode";
            }
        }
        catch (final Throwable ignored) {
            return "Unknown";
        }
    }
}
