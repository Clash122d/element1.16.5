// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.GUI;

import net.Zrips.CMILib.Enchants.CMIEnchantment;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import net.Zrips.CMILib.Container.CommandType;
import java.util.Iterator;
import net.Zrips.CMILib.Container.CMIList;
import net.Zrips.CMILib.CMILib;
import net.Zrips.CMILib.Version.Schedulers.CMIScheduler;
import net.Zrips.CMILib.Version.Version;
import org.bukkit.inventory.meta.ItemMeta;
import net.Zrips.CMILib.Colors.CMIChatColor;
import org.bukkit.Material;
import net.Zrips.CMILib.Items.CMIItemStack;
import net.Zrips.CMILib.Items.CMIMaterial;
import net.Zrips.CMILib.NBT.CMINBT;
import java.util.Map;
import java.util.HashMap;
import java.util.Collection;
import java.util.ArrayList;
import net.Zrips.CMILib.Version.Schedulers.CMITask;
import org.bukkit.inventory.ItemStack;
import java.util.List;
import java.util.EnumMap;

public class CMIGuiButton
{
    private Integer slot;
    private GUIManager.GUIFieldType fieldType;
    private boolean closeInv;
    private EnumMap<GUIManager.GUIClickType, List<GUIButtonCommand>> commandMap;
    private List<String> permissions;
    private ItemStack item;
    private CMITask sched;
    private int updateInterval;
    private int ticks;
    private CMIGui sgui;
    
    public CMIGuiButton clone() {
        final CMIGuiButton b = new CMIGuiButton(this.slot, this.fieldType, this.item);
        b.setPermissions(new ArrayList<String>(this.permissions));
        b.setCommandMap(new HashMap<GUIManager.GUIClickType, List<GUIButtonCommand>>(this.commandMap));
        return b;
    }
    
    public CMIGuiButton(final Integer slot, final GUIManager.GUIFieldType fieldType, final ItemStack item) {
        this.slot = null;
        this.fieldType = GUIManager.GUIFieldType.Locked;
        this.closeInv = false;
        this.commandMap = new EnumMap<GUIManager.GUIClickType, List<GUIButtonCommand>>(GUIManager.GUIClickType.class);
        this.permissions = new ArrayList<String>();
        this.item = null;
        this.sched = null;
        this.updateInterval = 20;
        this.ticks = 0;
        this.slot = slot;
        this.fieldType = fieldType;
        this.item = ((item == null) ? null : item.clone());
    }
    
    public CMIGuiButton(final Integer slot) {
        this.slot = null;
        this.fieldType = GUIManager.GUIFieldType.Locked;
        this.closeInv = false;
        this.commandMap = new EnumMap<GUIManager.GUIClickType, List<GUIButtonCommand>>(GUIManager.GUIClickType.class);
        this.permissions = new ArrayList<String>();
        this.item = null;
        this.sched = null;
        this.updateInterval = 20;
        this.ticks = 0;
        this.slot = slot;
    }
    
    public void hideItemFlags() {
        if (this.item != null) {
            this.item = CMINBT.HideFlag(this.item, 63);
        }
    }
    
    public CMIGuiButton(final ItemStack item) {
        this.slot = null;
        this.fieldType = GUIManager.GUIFieldType.Locked;
        this.closeInv = false;
        this.commandMap = new EnumMap<GUIManager.GUIClickType, List<GUIButtonCommand>>(GUIManager.GUIClickType.class);
        this.permissions = new ArrayList<String>();
        this.item = null;
        this.sched = null;
        this.updateInterval = 20;
        this.ticks = 0;
        this.item = ((item == null) ? null : item.clone());
    }
    
    public CMIGuiButton(final CMIMaterial mat) {
        this.slot = null;
        this.fieldType = GUIManager.GUIFieldType.Locked;
        this.closeInv = false;
        this.commandMap = new EnumMap<GUIManager.GUIClickType, List<GUIButtonCommand>>(GUIManager.GUIClickType.class);
        this.permissions = new ArrayList<String>();
        this.item = null;
        this.sched = null;
        this.updateInterval = 20;
        this.ticks = 0;
        this.item = ((mat == null) ? null : mat.newItemStack());
    }
    
    public CMIGuiButton(final Integer slot, final CMIItemStack item) {
        this(slot, (item == null) ? null : item.getItemStack());
    }
    
    public CMIGuiButton(final Integer slot, final Material material) {
        this(slot, CMIMaterial.get(material), null);
    }
    
    public CMIGuiButton(final Integer slot, final CMIMaterial material) {
        this(slot, material, null);
    }
    
    @Deprecated
    public CMIGuiButton(final Integer slot, final Material material, final int data) {
        this(slot, material, data, null);
    }
    
    public CMIGuiButton(final Integer slot, final Material material, final String name) {
        this(slot, CMIMaterial.get(material), name);
    }
    
    public CMIGuiButton(final Integer slot, final CMIMaterial material, final String name) {
        this.slot = null;
        this.fieldType = GUIManager.GUIFieldType.Locked;
        this.closeInv = false;
        this.commandMap = new EnumMap<GUIManager.GUIClickType, List<GUIButtonCommand>>(GUIManager.GUIClickType.class);
        this.permissions = new ArrayList<String>();
        this.item = null;
        this.sched = null;
        this.updateInterval = 20;
        this.ticks = 0;
        this.slot = slot;
        this.item = ((material == null) ? null : material.newItemStack());
        if (this.item != null && name != null) {
            final ItemMeta meta = this.item.getItemMeta();
            if (meta != null) {
                meta.setDisplayName(CMIChatColor.translate(name));
                this.item.setItemMeta(meta);
            }
        }
    }
    
    @Deprecated
    public CMIGuiButton(final Integer slot, final Material material, final int data, final String name) {
        this.slot = null;
        this.fieldType = GUIManager.GUIFieldType.Locked;
        this.closeInv = false;
        this.commandMap = new EnumMap<GUIManager.GUIClickType, List<GUIButtonCommand>>(GUIManager.GUIClickType.class);
        this.permissions = new ArrayList<String>();
        this.item = null;
        this.sched = null;
        this.updateInterval = 20;
        this.ticks = 0;
        this.slot = slot;
        if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
            this.item = new ItemStack(material, 1);
        }
        else {
            this.item = new ItemStack(material, 1, (short)data);
        }
        if (name != null) {
            final ItemMeta meta = this.item.getItemMeta();
            meta.setDisplayName(CMIChatColor.translate(name));
            this.item.setItemMeta(meta);
        }
    }
    
    public CMIGuiButton(final Integer slot, final ItemStack item) {
        this(slot, item, false);
    }
    
    public CMIGuiButton(final Integer slot, final ItemStack item, final boolean hideFlags) {
        this.slot = null;
        this.fieldType = GUIManager.GUIFieldType.Locked;
        this.closeInv = false;
        this.commandMap = new EnumMap<GUIManager.GUIClickType, List<GUIButtonCommand>>(GUIManager.GUIClickType.class);
        this.permissions = new ArrayList<String>();
        this.item = null;
        this.sched = null;
        this.updateInterval = 20;
        this.ticks = 0;
        this.slot = slot;
        this.item = ((item == null) ? null : item.clone());
        if (this.item != null && this.item.getDurability() == 32767) {
            final CMIMaterial d = CMIMaterial.getRandom(CMIMaterial.get(this.item));
            if (d != null && d.getLegacyData() != -1) {
                this.item.setDurability(d.getLegacyData());
            }
        }
        if (hideFlags) {
            this.hideItemFlags();
        }
    }
    
    public void setGui(final CMIGui sgui) {
        this.sgui = sgui;
    }
    
    public void startAutoUpdate(final int intervalTicks) {
        this.updateInterval = intervalTicks;
        this.tasker();
    }
    
    @Deprecated
    public void startAutoUpdate(final CMIGui sgui, final int intervalTicks) {
        this.updateInterval = intervalTicks;
        this.sgui = sgui;
        this.tasker();
    }
    
    private void tasker() {
        if (this.sched != null) {
            this.sched.cancel();
            this.sched = null;
        }
        final CMIGuiButton b = this;
        this.sched = CMIScheduler.get().scheduleSyncRepeatingTask(new Runnable() {
            @Override
            public void run() {
                CMIGuiButton.this.ticks++;
                if (CMIGuiButton.this.sgui != null && CMILib.getInstance().getGUIManager().getGui(CMIGuiButton.this.sgui.getPlayer()) != CMIGuiButton.this.sgui && CMIGuiButton.this.sched != null) {
                    CMIGuiButton.this.sched.cancel();
                    CMIGuiButton.this.sched = null;
                    return;
                }
                CMIGuiButton.this.updateLooks();
                CMIGuiButton.this.update(CMIGuiButton.this.sgui);
                if (CMIGuiButton.this.sgui != null) {
                    CMIGuiButton.this.sgui.updateButton(b);
                }
            }
        }, 20L, this.updateInterval);
    }
    
    public void updateLooks() {
    }
    
    public void update() {
        if (this.sgui != null) {
            this.sgui.updateButton(this);
        }
    }
    
    public void update(final CMIGui gui) {
        if (gui != null) {
            gui.updateButton(this);
        }
    }
    
    public Integer getSlot() {
        return this.slot;
    }
    
    public CMIGuiButton setSlot(final Integer slot) {
        this.slot = slot;
        return this;
    }
    
    public GUIManager.GUIFieldType getFieldType() {
        return this.fieldType;
    }
    
    public CMIGuiButton setFieldType(final GUIManager.GUIFieldType fieldType) {
        this.fieldType = fieldType;
        return this;
    }
    
    public CMIGuiButton lockField() {
        this.fieldType = GUIManager.GUIFieldType.Locked;
        return this;
    }
    
    public CMIGuiButton unlockField() {
        this.fieldType = GUIManager.GUIFieldType.Free;
        return this;
    }
    
    public boolean isLocked() {
        return this.fieldType.equals(GUIManager.GUIFieldType.Locked);
    }
    
    public List<String> getPermissions() {
        return this.permissions;
    }
    
    public CMIGuiButton addPermission(final String perm) {
        this.permissions.add(perm);
        return this;
    }
    
    public void setPermissions(final List<String> permissions) {
        this.permissions = permissions;
    }
    
    public List<GUIButtonCommand> getCommands(final GUIManager.GUIClickType type) {
        List<GUIButtonCommand> list = this.commandMap.get(type);
        if (list == null) {
            list = new ArrayList<GUIButtonCommand>();
        }
        return list;
    }
    
    public CMIGuiButton setName(final String name) {
        if (this.item == null) {
            return this;
        }
        final ItemMeta meta = this.item.getItemMeta();
        if (meta != null) {
            if (name.contains("\n")) {
                final String[] split = name.split("\\n");
                meta.setDisplayName(CMIChatColor.translate(split[0]));
                this.item.setItemMeta(meta);
                for (int i = 1; i < split.length; ++i) {
                    this.addLore(split[i]);
                }
            }
            else {
                meta.setDisplayName(CMIChatColor.translate(name));
                this.item.setItemMeta(meta);
            }
        }
        return this;
    }
    
    public CMIGuiButton addLore(List<String> l) {
        l = CMIList.spreadList(l);
        for (final String one : l) {
            this.addLore(one);
        }
        return this;
    }
    
    public CMIGuiButton addLore(final String l) {
        if (this.item == null) {
            return this;
        }
        final ItemMeta meta = this.item.getItemMeta();
        if (meta != null) {
            List<String> lore = meta.getLore();
            if (lore == null) {
                lore = new ArrayList<String>();
            }
            if (l.contains("\\n")) {
                final String[] split2;
                final String[] split = split2 = l.split("\\\\n");
                for (final String one : split2) {
                    lore.add(CMIChatColor.translate(one));
                }
            }
            else if (l.contains("\n")) {
                final String[] split3;
                final String[] split = split3 = l.split("\\n");
                for (final String one : split3) {
                    lore.add(CMIChatColor.translate(one));
                }
            }
            else {
                lore.add(CMIChatColor.translate(l));
            }
            meta.setLore((List)lore);
            this.item.setItemMeta(meta);
        }
        return this;
    }
    
    public CMIGuiButton clearLore() {
        if (this.item == null) {
            return this;
        }
        final ItemMeta meta = this.item.getItemMeta();
        if (meta != null) {
            meta.setLore((List)new ArrayList());
            this.item.setItemMeta(meta);
        }
        return this;
    }
    
    public CMIGuiButton addItemName(final String name) {
        if (this.item == null) {
            return this;
        }
        final ItemMeta meta = this.item.getItemMeta();
        meta.setDisplayName(CMIChatColor.translate(name));
        this.item.setItemMeta(meta);
        return this;
    }
    
    public CMIGuiButton addCommand(final String command) {
        return this.addCommand(null, command);
    }
    
    public CMIGuiButton addCommand(final String command, final CommandType vis) {
        return this.addCommand(null, command, vis);
    }
    
    public CMIGuiButton addCommand(final GUIManager.GUIClickType type, final String command) {
        return this.addCommand(type, command, CommandType.gui);
    }
    
    public CMIGuiButton addCommand(final GUIManager.GUIClickType type, final String command, final CommandType vis) {
        if (type == null) {
            for (final GUIManager.GUIClickType one : GUIManager.GUIClickType.values()) {
                List<GUIButtonCommand> list = this.commandMap.get(one);
                if (list == null) {
                    list = new ArrayList<GUIButtonCommand>();
                }
                list.add(new GUIButtonCommand(command, vis));
                this.commandMap.put(one, list);
            }
        }
        else {
            List<GUIButtonCommand> list2 = this.commandMap.get(type);
            if (list2 == null) {
                list2 = new ArrayList<GUIButtonCommand>();
            }
            list2.add(new GUIButtonCommand(command, vis));
            this.commandMap.put(type, list2);
        }
        return this;
    }
    
    public void click() {
    }
    
    public void click(final GUIManager.GUIClickType type) {
    }
    
    public CMIGuiButton addCommand(final Location loc) {
        if (loc == null) {
            return this;
        }
        this.addCommand("cmi tppos " + loc.getWorld().getName() + " " + loc.getX() + " " + loc.getY() + " " + loc.getBlockZ() + " " + loc.getPitch() + " " + loc.getYaw());
        return this;
    }
    
    public ItemStack getItem() {
        return this.item;
    }
    
    public ItemStack getItem(final Player player) {
        if (this.item != null) {
            ItemStack i = this.item.clone();
            if (this.isLocked() && !CMIMaterial.isAir(i.getType())) {
                i = (ItemStack)new CMINBT(i).setString("CMIGUIIcon", "LIProtection");
            }
            ItemMeta meta = i.hasItemMeta() ? i.getItemMeta() : null;
            if (meta == null) {
                try {
                    meta = i.getItemMeta();
                }
                catch (final Throwable e) {
                    e.printStackTrace();
                }
            }
            if (meta != null && meta.hasDisplayName()) {
                meta.setDisplayName(CMILib.getInstance().getPlaceholderAPIManager().updatePlaceHolders(player, meta.getDisplayName()));
            }
            if (meta != null && meta.hasLore()) {
                meta.setLore((List)CMILib.getInstance().getPlaceholderAPIManager().updatePlaceHolders(player, meta.getLore()));
            }
            if (meta != null) {
                i.setItemMeta(meta);
            }
            return i;
        }
        return this.item;
    }
    
    public CMIGuiButton setItem(final CMIMaterial material) {
        return this.setItem((material == null) ? null : material.newItemStack().clone());
    }
    
    public CMIGuiButton setItem(final ItemStack item) {
        this.item = ((item == null) ? null : item.clone());
        return this;
    }
    
    public void setCommandMap(final HashMap<GUIManager.GUIClickType, List<GUIButtonCommand>> commandMap) {
        this.commandMap.clear();
        for (final Map.Entry<GUIManager.GUIClickType, List<GUIButtonCommand>> one : commandMap.entrySet()) {
            this.commandMap.put(one.getKey(), one.getValue());
        }
    }
    
    public boolean isCloseInv() {
        return this.closeInv;
    }
    
    public void setCloseInv(final boolean closeInv) {
        this.closeInv = closeInv;
    }
    
    public CMIGui getGui() {
        return this.sgui;
    }
    
    public int getTicks() {
        return this.ticks;
    }
    
    public void setGlowing() {
        this.item.addUnsafeEnchantment(CMIEnchantment.get("LUCK"), 1);
        this.hideItemFlags();
    }
    
    public void removeGlowing() {
        this.item.removeEnchantment(CMIEnchantment.get("LUCK"));
        this.hideItemFlags();
    }
}
