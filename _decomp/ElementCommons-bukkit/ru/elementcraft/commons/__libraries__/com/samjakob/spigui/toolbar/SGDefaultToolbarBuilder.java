// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.samjakob.spigui.toolbar;

import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.Event;
import ru.elementcraft.commons.__libraries__.com.samjakob.spigui.item.ItemBuilder;
import org.bukkit.Material;
import ru.elementcraft.commons.__libraries__.com.samjakob.spigui.buttons.SGButton;
import ru.elementcraft.commons.__libraries__.com.samjakob.spigui.menu.SGMenu;

public class SGDefaultToolbarBuilder implements SGToolbarBuilder
{
    @Override
    public SGButton buildToolbarButton(final int slot, final int page, final SGToolbarButtonType type, final SGMenu menu) {
        switch (type) {
            case PREV_BUTTON: {
                if (menu.getCurrentPage() > 0) {
                    return new SGButton(new ItemBuilder(Material.ARROW).name("&a&l\u2190 Previous Page").lore("&aClick to move back to", "&apage " + menu.getCurrentPage() + ".").build()).withListener(event -> {
                        event.setResult(Event.Result.DENY);
                        menu.previousPage(event.getWhoClicked());
                        return;
                    });
                }
                return null;
            }
            case CURRENT_BUTTON: {
                return new SGButton(new ItemBuilder(Material.NAME_TAG).name("&7&lPage " + (menu.getCurrentPage() + 1) + " of " + menu.getMaxPage()).lore("&7You are currently viewing", "&7page " + (menu.getCurrentPage() + 1) + ".").build()).withListener(event -> event.setResult(Event.Result.DENY));
            }
            case NEXT_BUTTON: {
                if (menu.getCurrentPage() < menu.getMaxPage() - 1) {
                    return new SGButton(new ItemBuilder(Material.ARROW).name("&a&lNext Page \u2192").lore("&aClick to move forward to", "&apage " + (menu.getCurrentPage() + 2) + ".").build()).withListener(event -> {
                        event.setResult(Event.Result.DENY);
                        menu.nextPage(event.getWhoClicked());
                        return;
                    });
                }
                return null;
            }
            default: {
                return null;
            }
        }
    }
}
