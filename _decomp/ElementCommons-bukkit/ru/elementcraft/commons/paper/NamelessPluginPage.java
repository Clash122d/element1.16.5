// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper;

import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import kotlin.Metadata;
import ru.boomearo.menuinv.api.PluginPage;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u001a
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010
                                                   \u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\b\u0010	¨\u0006\f""" }, d2 = { "Lru/elementcraft/commons/paper/NamelessPluginPage;", "Lru/boomearo/menuinv/api/PluginPage;", "plugin", "Lorg/bukkit/plugin/Plugin;", "<init>", "(Lorg/bukkit/plugin/Plugin;)V", "name", "", "getName", "()Ljava/lang/String;", "getPlugin", "getPage", "paper" })
public final class NamelessPluginPage implements PluginPage
{
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final String name;
    
    public NamelessPluginPage(@NotNull final Plugin plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        this.plugin = plugin;
        this.name = this.plugin.getName() + "___" + UUID.randomUUID();
    }
    
    @NotNull
    public final String getName() {
        return this.name;
    }
    
    @NotNull
    public Plugin getPlugin() {
        return this.plugin;
    }
    
    @NotNull
    public String getPage() {
        return this.name;
    }
}
