// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api;

import ia.m.eL;
import java.util.ArrayList;
import ia.m.G;
import java.util.List;
import ia.m.iV;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.Nullable;
import ia.m.eJ;
import ia.m.fh;
import org.bukkit.block.data.BlockData;

public class ItemsAdder$Advanced
{
    @Nullable
    public static BlockData getBlockDataByInternalId(final int n) {
        switch (ItemsAdder$1.$SwitchMap$dev$lone$itemsadder$Core$item$types$data$PlacedModelType[fh.v(n).ordinal()]) {
            case 1:
            case 2: {
                return (BlockData)fh.a(n, null, fh.u(n));
            }
            case 3: {
                return fh.x(n);
            }
            case 4: {
                return fh.w(n);
            }
            default: {
                return null;
            }
        }
    }
    
    public static void injectItemModifier(final Plugin plugin, final String key, final ItemsAdder$Advanced$ModifierHandler itemsAdder$Advanced$ModifierHandler) {
        if (!iV.h(plugin)) {
            throw new RuntimeException("This method can be called only from onEnable or onLoad methods!");
        }
        G.k().aN.computeIfAbsent(key, p0 -> new ArrayList()).add(new ItemsAdder$Advanced$InjectedItemModifier(plugin.getName(), null, itemsAdder$Advanced$ModifierHandler));
    }
    
    public static void injectItemModifier(final Plugin plugin, final ItemsAdder$Advanced$ModifierHandler itemsAdder$Advanced$ModifierHandler) {
        if (!iV.h(plugin)) {
            throw new RuntimeException("This method can be called only from onEnable or onLoad methods!");
        }
        G.k().aO.add(new ItemsAdder$Advanced$InjectedItemModifier(plugin.getName(), null, itemsAdder$Advanced$ModifierHandler));
    }
    
    @Nullable
    public static String getItemModelResourceLocation(final String s) {
        final eL a = G.k().a(s, false);
        if (a == null) {
            return null;
        }
        return a.b(true, true);
    }
}
