// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api.FontImages;

import lonelibs.net.kyori.adventure.text.format.Style$Builder;
import ia.m.iU;
import ia.m.lW;
import org.bukkit.entity.Player;
import org.bukkit.ChatColor;
import ia.m.aW;
import dev.lone.LoneLibs.chat.Comp;
import lonelibs.net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.jetbrains.annotations.NotNull;
import org.bukkit.event.inventory.InventoryType;
import org.jetbrains.annotations.Nullable;
import org.bukkit.inventory.InventoryHolder;
import lonelibs.net.kyori.adventure.text.Component;
import org.bukkit.inventory.Inventory;

public class TexturedInventoryWrapper
{
    private final Inventory internal;
    Component component;
    
    public TexturedInventoryWrapper(@Nullable final InventoryHolder inventoryHolder, final int n, final String s, final int n2, final int n3, final FontImageWrapper... array) {
        this(inventoryHolder, null, n, s, n2, n3, array);
    }
    
    public TexturedInventoryWrapper(@Nullable final InventoryHolder inventoryHolder, @NotNull final InventoryType inventoryType, final String s, final int n, final int n2, final FontImageWrapper... array) {
        this(inventoryHolder, inventoryType, 0, s, n, n2, array);
    }
    
    public TexturedInventoryWrapper(@Nullable final InventoryHolder inventoryHolder, final int n, final int n2, final FontImageWrapper... array) {
        this(inventoryHolder, n, null, 0, n2, array);
    }
    
    public TexturedInventoryWrapper(@Nullable final InventoryHolder inventoryHolder, @NotNull final InventoryType inventoryType, final int n, final FontImageWrapper... array) {
        this(inventoryHolder, inventoryType, 0, null, 0, n, array);
    }
    
    private TexturedInventoryWrapper(@Nullable final InventoryHolder inventoryHolder, final InventoryType inventoryType, final int n, final String s, final int n2, final int n3, final FontImageWrapper... array) {
        if (inventoryType != null) {
            this.internal = Bukkit.createInventory(inventoryHolder, inventoryType, "IA_CUST_GUI");
        }
        else if (n > 0) {
            this.internal = Bukkit.createInventory(inventoryHolder, n, "IA_CUST_GUI");
        }
        else {
            this.internal = Bukkit.createInventory(inventoryHolder, 54, "IA_CUST_GUI");
        }
        this.component = (Component)Component.text("");
        this.component = this.component.style(style$Builder -> {
            style$Builder.decoration(TextDecoration.ITALIC, false);
            style$Builder.color(Comp.WHITE);
            return;
        });
        int n4 = 0;
        for (final FontImageWrapper fontImageWrapper : array) {
            n4 += fontImageWrapper.getInternal().getWidth();
            this.component = this.component.append((Component)Component.text(fontImageWrapper.getInternal().dg()));
        }
        this.component = aW.a(this.component, n3);
        if (s != null && !s.isEmpty()) {
            this.component = this.component.append(aW.a(Comp.text(s), -n4 + n3 + n2));
        }
    }
    
    public TexturedInventoryWrapper(@Nullable final InventoryHolder inventoryHolder, @NotNull final InventoryType inventoryType, final String s, final FontImageWrapper fontImageWrapper, final int n, final int n2) {
        this.internal = Bukkit.createInventory(inventoryHolder, inventoryType, "IA_CUST_GUI");
        this.component = Comp.text(ChatColor.WHITE + aW.c(fontImageWrapper.getInternal().dg(), n2));
        if (s != null && !s.isEmpty()) {
            this.component = this.component.append(aW.a(Comp.text(s), -fontImageWrapper.getInternal().getWidth() + n2 + n));
        }
    }
    
    public TexturedInventoryWrapper(@Nullable final InventoryHolder inventoryHolder, final int n, final String s, final FontImageWrapper fontImageWrapper, final int n2, final int n3) {
        this.internal = Bukkit.createInventory(inventoryHolder, n, "IA_CUST_GUI");
        this.component = Comp.text(ChatColor.WHITE + aW.c(fontImageWrapper.getInternal().dg(), n3));
        if (s != null && !s.isEmpty()) {
            this.component = this.component.append(aW.a(Comp.text(s), -fontImageWrapper.getInternal().getWidth() + n3 + n2));
        }
    }
    
    public TexturedInventoryWrapper(@Nullable final InventoryHolder inventoryHolder, final int n, final FontImageWrapper fontImageWrapper, final int n2) {
        this(inventoryHolder, n, null, fontImageWrapper, 0, n2);
    }
    
    @Deprecated
    public TexturedInventoryWrapper(@Nullable final InventoryHolder inventoryHolder, @NotNull final InventoryType inventoryType, final String s, final FontImageWrapper fontImageWrapper) {
        this(inventoryHolder, inventoryType, s, fontImageWrapper, 16, -16);
    }
    
    @Deprecated
    public TexturedInventoryWrapper(@Nullable final InventoryHolder inventoryHolder, @NotNull final InventoryType inventoryType, final String s, final FontImageWrapper fontImageWrapper, final int n) {
        this(inventoryHolder, inventoryType, s, fontImageWrapper, n, -16);
    }
    
    @Deprecated
    public TexturedInventoryWrapper(@Nullable final InventoryHolder inventoryHolder, final int n, final String s, final FontImageWrapper fontImageWrapper) {
        this(inventoryHolder, n, s, fontImageWrapper, 16, -16);
    }
    
    @Deprecated
    public TexturedInventoryWrapper(@Nullable final InventoryHolder inventoryHolder, final int n, final String s, final FontImageWrapper fontImageWrapper, final int n2) {
        this(inventoryHolder, n, s, fontImageWrapper, n2, -16);
    }
    
    public static void setPlayerInventoryTexture(final Player player, final FontImageWrapper fontImageWrapper, final String s) {
        setPlayerInventoryTexture(player, fontImageWrapper, s, 16, -16);
    }
    
    public static void setPlayerInventoryTexture(final Player player, final FontImageWrapper fontImageWrapper) {
        setPlayerInventoryTexture(player, fontImageWrapper, null, 16, -16);
    }
    
    public static void setPlayerInventoryTexture(final Player player, final FontImageWrapper fontImageWrapper, final int n) {
        setPlayerInventoryTexture(player, fontImageWrapper, null, n, -16);
    }
    
    public static void setPlayerInventoryTexture(final Player player, final FontImageWrapper fontImageWrapper, String title, final int n, final int n2) {
        if (title == null) {
            title = player.getOpenInventory().getTitle();
        }
        lW.kE().b(player, ((Component)Component.text(ChatColor.WHITE + aW.c(fontImageWrapper.getInternal().dg(), n2))).append(aW.a(Comp.text(title), -fontImageWrapper.getInternal().getWidth() + n2 + n)));
    }
    
    @Deprecated
    public Inventory getInternal() {
        return this.internal;
    }
    
    public void showInventory(final Player player) {
        iU.a(player, this.component);
        player.openInventory(this.internal);
    }
}
