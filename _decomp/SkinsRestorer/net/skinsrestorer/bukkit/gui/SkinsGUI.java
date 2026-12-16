// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.gui;

import net.skinsrestorer.shadow.javax.inject.Inject;
import java.util.Iterator;
import org.bukkit.inventory.InventoryHolder;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import java.util.Map;
import net.skinsrestorer.shared.listeners.event.ClickEventInfo;
import java.util.function.Consumer;
import org.bukkit.inventory.meta.ItemMeta;
import net.skinsrestorer.shadow.xseries.SkullUtils;
import net.skinsrestorer.api.PropertyUtils;
import net.skinsrestorer.api.property.SkinProperty;
import java.util.List;
import net.skinsrestorer.shared.utils.FluentList;
import net.skinsrestorer.shared.utils.ComponentHelper;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.skinsrestorer.shared.subjects.messages.Message;
import org.bukkit.inventory.meta.SkullMeta;
import net.skinsrestorer.shadow.xseries.XMaterial;
import org.bukkit.inventory.ItemStack;
import net.skinsrestorer.shared.subjects.SRForeign;
import net.skinsrestorer.bukkit.wrapper.WrapperBukkit;
import org.bukkit.Server;
import net.skinsrestorer.shared.log.SRLogger;
import net.skinsrestorer.shared.subjects.messages.SkinsRestorerLocale;
import org.bukkit.inventory.Inventory;
import net.skinsrestorer.shared.gui.GUIManager;

public class SkinsGUI implements GUIManager<Inventory>
{
    final SkinsRestorerLocale locale;
    final SRLogger logger;
    final Server server;
    final WrapperBukkit wrapper;
    
    ItemStack createSkull(final SRForeign player, final String name, final String property) {
        final ItemStack itemStack = XMaterial.PLAYER_HEAD.parseItem();
        if (itemStack == null) {
            throw new IllegalStateException("Could not create skull for " + (Object)name + "!");
        }
        final SkullMeta skullMeta = (SkullMeta)itemStack.getItemMeta();
        if (skullMeta == null) {
            throw new IllegalStateException("Could not create skull for " + (Object)name + "!");
        }
        skullMeta.setDisplayName(name);
        skullMeta.setLore((List)FluentList.of(ComponentHelper.convertJsonToLegacy(this.locale.getMessageRequired(player, Message.SKINSMENU_SELECT_SKIN, new TagResolver[0]))));
        SkullUtils.setSkullBase64(skullMeta, property, PropertyUtils.getSkinTextureUrlStripped(SkinProperty.of(property, "")));
        itemStack.setItemMeta((ItemMeta)skullMeta);
        return itemStack;
    }
    
    ItemStack createGlass(final GlassType type, final SRForeign player) {
        final ItemStack itemStack = type.getMaterial().parseItem();
        if (itemStack == null) {
            throw new IllegalStateException("Could not create glass for " + (Object)type.name() + "!");
        }
        final String text = (type.getMessage() == null) ? " " : ComponentHelper.convertJsonToLegacy(this.locale.getMessageRequired(player, type.getMessage(), new TagResolver[0]));
        final ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta == null) {
            throw new IllegalStateException("Could not create glass for " + (Object)type.name() + "!");
        }
        itemMeta.setDisplayName(text);
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }
    
    @Override
    public Inventory createGUI(final Consumer<ClickEventInfo> callback, final SRForeign player, final int page, final Map<String, String> skinsList) {
        final SkinsGUIHolder instance = new SkinsGUIHolder(page, callback, this.wrapper);
        final Inventory inventory = this.server.createInventory((InventoryHolder)instance, 54, ComponentHelper.convertJsonToLegacy(this.locale.getMessageRequired(player, Message.SKINSMENU_TITLE_NEW, Placeholder.parsed("page_number", String.valueOf(page + 1)))));
        instance.setInventory(inventory);
        final ItemStack none = this.createGlass(GlassType.NONE, player);
        final ItemStack delete = this.createGlass(GlassType.DELETE, player);
        final ItemStack prev = this.createGlass(GlassType.PREV, player);
        final ItemStack next = this.createGlass(GlassType.NEXT, player);
        int skinCount = 0;
        for (final Map.Entry<String, String> entry : skinsList.entrySet()) {
            if (skinCount >= 36) {
                this.logger.warning("SkinsGUI: Skin count is more than 36, skipping...");
                break;
            }
            inventory.addItem(new ItemStack[] { this.createSkull(player, entry.getKey(), entry.getValue()) });
            ++skinCount;
        }
        inventory.setItem(36, none);
        inventory.setItem(37, none);
        inventory.setItem(38, none);
        inventory.setItem(39, none);
        inventory.setItem(40, none);
        inventory.setItem(41, none);
        inventory.setItem(42, none);
        inventory.setItem(43, none);
        inventory.setItem(44, none);
        if (page > 0) {
            inventory.setItem(45, prev);
            inventory.setItem(46, prev);
            inventory.setItem(47, prev);
        }
        else {
            inventory.setItem(45, none);
            inventory.setItem(46, none);
            inventory.setItem(47, none);
        }
        inventory.setItem(48, delete);
        inventory.setItem(49, delete);
        inventory.setItem(50, delete);
        if (page < 999 && inventory.firstEmpty() > 50) {
            inventory.setItem(51, next);
            inventory.setItem(52, next);
            inventory.setItem(53, next);
        }
        else {
            inventory.setItem(51, none);
            inventory.setItem(52, none);
            inventory.setItem(53, none);
        }
        return inventory;
    }
    
    @Inject
    public SkinsGUI(final SkinsRestorerLocale locale, final SRLogger logger, final Server server, final WrapperBukkit wrapper) {
        this.locale = locale;
        this.logger = logger;
        this.server = server;
        this.wrapper = wrapper;
    }
    
    private enum GlassType
    {
        NONE(XMaterial.WHITE_STAINED_GLASS_PANE, (Message)null), 
        PREV(XMaterial.YELLOW_STAINED_GLASS_PANE, Message.SKINSMENU_PREVIOUS_PAGE), 
        NEXT(XMaterial.GREEN_STAINED_GLASS_PANE, Message.SKINSMENU_NEXT_PAGE), 
        DELETE(XMaterial.RED_STAINED_GLASS_PANE, Message.SKINSMENU_CLEAR_SKIN);
        
        final XMaterial material;
        final Message message;
        
        public XMaterial getMaterial() {
            return this.material;
        }
        
        public Message getMessage() {
            return this.message;
        }
        
        GlassType(final XMaterial material, final Message message) {
            this.material = material;
            this.message = message;
        }
        
        static {
            $VALUES = new GlassType[] { GlassType.NONE, GlassType.PREV, GlassType.NEXT, GlassType.DELETE };
        }
    }
}
