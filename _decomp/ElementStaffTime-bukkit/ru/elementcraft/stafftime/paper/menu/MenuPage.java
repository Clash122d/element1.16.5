// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.stafftime.paper.menu;

import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.enums.EnumEntries;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.boomearo.menuinv.api.PluginPage;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000$
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0010
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010	\u001a\u00020
                                                   J\b\u0010\r\u001a\u00020
                                                   H\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010	\u001a\u00020
                                                   X\u0082.¢\u0006\u0002
                                                   \u0000j\u0002\b\u0007j\u0002\b\b¨\u0006\u000f""" }, d2 = { "Lru/elementcraft/stafftime/paper/menu/MenuPage;", "Lru/boomearo/menuinv/api/PluginPage;", "", "pageName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "MAIM", "DAY", "plugin", "Lorg/bukkit/plugin/Plugin;", "setPlugin", "", "getPlugin", "getPage", "paper" })
public enum MenuPage implements PluginPage
{
    @NotNull
    private final String pageName;
    private Plugin plugin;
    
    MAIM("main"), 
    DAY("day");
    
    private static final /* synthetic */ MenuPage[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;
    
    private MenuPage(final String pageName) {
        this.pageName = pageName;
    }
    
    public final void setPlugin(@NotNull final Plugin plugin) {
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        this.plugin = plugin;
    }
    
    @NotNull
    public Plugin getPlugin() {
        Plugin plugin;
        if ((plugin = this.plugin) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("plugin");
            plugin = null;
        }
        return plugin;
    }
    
    @NotNull
    public String getPage() {
        return this.pageName;
    }
    
    @NotNull
    public static EnumEntries<MenuPage> getEntries() {
        return (EnumEntries<MenuPage>)MenuPage.$ENTRIES;
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])MenuPage.$VALUES);
    }
}
