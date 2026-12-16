// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.dupe;

import com.extendedclip.deluxemenus.nbt.NbtProvider;
import com.extendedclip.deluxemenus.utils.VersionHelper;
import org.bukkit.inventory.ItemStack;
import com.extendedclip.deluxemenus.dupe.marker.impl.UnavailableMenuItemMarker;
import com.extendedclip.deluxemenus.dupe.marker.impl.NMSMenuItemMarker;
import com.extendedclip.deluxemenus.dupe.marker.impl.PDCMenuItemMarker;
import org.jetbrains.annotations.NotNull;
import com.extendedclip.deluxemenus.DeluxeMenus;
import java.util.regex.Pattern;
import com.extendedclip.deluxemenus.dupe.marker.ItemMarker;

public class MenuItemMarker implements ItemMarker
{
    private static final String DEFAULT_MARK = "DM";
    private static final Pattern MARK_PATTERN;
    private static final boolean SUPPORTS_PDC;
    private static final boolean SUPPORTS_NMS;
    private final ItemMarker marker;
    private final String mark;
    
    public MenuItemMarker(@NotNull final DeluxeMenus plugin) {
        this(plugin, "DM");
    }
    
    public MenuItemMarker(@NotNull final DeluxeMenus plugin, @NotNull final String mark) {
        this.mark = (("DM".equals(mark) || MenuItemMarker.MARK_PATTERN.matcher(mark).matches()) ? mark : "DM");
        if (MenuItemMarker.SUPPORTS_PDC) {
            this.marker = new PDCMenuItemMarker(plugin, this.mark);
        }
        else if (MenuItemMarker.SUPPORTS_NMS) {
            this.marker = new NMSMenuItemMarker(this.mark);
        }
        else {
            this.marker = new UnavailableMenuItemMarker();
        }
    }
    
    @NotNull
    @Override
    public ItemStack mark(@NotNull final ItemStack itemStack) {
        return this.marker.mark(itemStack);
    }
    
    @NotNull
    @Override
    public ItemStack unmark(@NotNull final ItemStack itemStack) {
        return this.marker.unmark(itemStack);
    }
    
    @Override
    public boolean isMarked(@NotNull final ItemStack itemStack) {
        return this.marker.isMarked(itemStack);
    }
    
    @NotNull
    public String getMark() {
        return this.mark;
    }
    
    static {
        MARK_PATTERN = Pattern.compile("^[a-zA-Z0-9]+$");
        SUPPORTS_PDC = VersionHelper.IS_PDC_VERSION;
        SUPPORTS_NMS = NbtProvider.isAvailable();
    }
}
