// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.gui.settings;

import org.bukkit.event.inventory.InventoryClickEvent;
import java.util.Iterator;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.HumanEntity;
import java.util.Collection;
import java.util.ArrayList;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.Material;
import fr.k0bus.creativemanager_libs.k0buscore.menu.MenuItems;
import fr.k0bus.creativemanager.settings.Protections;
import java.util.List;
import fr.k0bus.creativemanager_libs.k0buscore.utils.Serializer;
import java.util.Collections;
import org.bukkit.plugin.java.JavaPlugin;
import fr.k0bus.creativemanager.CreativeManager;
import fr.k0bus.creativemanager_libs.k0buscore.menu.PagedMenu;

public class ProtectionSettingGui extends PagedMenu
{
    public ProtectionSettingGui(final CreativeManager plugin) {
        super(3, plugin.getInvTag() + "Protection", plugin);
        this.setSlots(Serializer.readIntArray(Collections.singletonList("0-17")));
        this.init();
    }
    
    @Override
    public void init() {
        this.clearContent();
        for (final Protections protection : Protections.values()) {
            final ItemStack itemStack = protection.getIconItem(CreativeManager.getSettings().getProtection(protection));
            final MenuItems items = new MenuItems(itemStack, e -> {
                final boolean value = CreativeManager.getSettings().getProtection(protection);
                CreativeManager.getSettings().setProtection(protection, !value);
                this.init();
                return;
            });
            this.add(items);
        }
        if (this.hasPreviousPage()) {
            final MenuItems pagePrevious = new MenuItems(Material.ARROW, e -> {
                this.previous();
                this.init();
                return;
            });
            pagePrevious.setDisplayname(ChatColor.GOLD + "Previous page");
            this.setItem(20, pagePrevious);
        }
        if (this.hasNextPage()) {
            final MenuItems pageNext = new MenuItems(Material.ARROW, e -> {
                this.next();
                this.init();
                return;
            });
            pageNext.setDisplayname(ChatColor.GOLD + "Next page");
            this.setItem(24, pageNext);
        }
        final MenuItems closeItem = new MenuItems(Material.BARRIER, e -> {
            new ArrayList(this.getInventory().getViewers()).iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final HumanEntity entity = iterator.next();
                entity.closeInventory();
            }
            return;
        });
        closeItem.setDisplayname(ChatColor.RED + "Close menu");
        this.setItem(this.getInventory().getSize() - 1, closeItem);
        this.drawContent();
    }
}
