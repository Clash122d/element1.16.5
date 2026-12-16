// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.GUI;

import org.bukkit.inventory.InventoryView;
import net.Zrips.CMILib.Version.Version;
import org.bukkit.inventory.Inventory;
import net.Zrips.CMILib.NBT.CMINBT;
import net.Zrips.CMILib.Items.CMIMaterial;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.event.Event;
import org.bukkit.Material;
import net.Zrips.CMILib.commands.CMICommand;
import net.Zrips.CMILib.Version.Schedulers.CMIScheduler;
import org.bukkit.command.CommandSender;
import net.Zrips.CMILib.Permissions.CMILPerm;
import org.bukkit.inventory.ItemStack;
import java.util.List;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.entity.Player;
import java.util.Iterator;
import org.bukkit.Bukkit;
import java.util.Map;
import java.util.LinkedHashMap;
import net.Zrips.CMILib.CMILib;
import java.util.UUID;
import java.util.HashMap;

public class GUIManager
{
    private HashMap<UUID, CMIGui> map;
    private CMILib plugin;
    private static int MAX_ENTRIES;
    public static LinkedHashMap<UUID, Long> limit;
    public static final String CMIGUIIcon = "CMIGUIIcon";
    public static final String LIProtection = "LIProtection";
    public static boolean usePackets;
    
    public GUIManager(final CMILib plugin) {
        this.map = new HashMap<UUID, CMIGui>();
        this.plugin = plugin;
    }
    
    public void closeAll() {
        for (final Map.Entry<UUID, CMIGui> one : this.map.entrySet()) {
            final Player player = Bukkit.getPlayer((UUID)one.getKey());
            if (player == null) {
                continue;
            }
            player.closeInventory();
        }
    }
    
    public GUIClickType getClickType(final boolean left, final boolean shift, final InventoryAction action, final ClickType clickType) {
        if ((action != null && action.equals((Object)InventoryAction.CLONE_STACK)) || (clickType != null && clickType.equals((Object)ClickType.MIDDLE))) {
            return GUIClickType.MiddleMouse;
        }
        if (action != null) {
            if (action.equals((Object)InventoryAction.DROP_ONE_SLOT)) {
                return GUIClickType.Q;
            }
            if (action.equals((Object)InventoryAction.DROP_ALL_SLOT)) {
                return GUIClickType.QControl;
            }
        }
        if (clickType != null) {
            if (clickType.equals((Object)ClickType.LEFT)) {
                return GUIClickType.Left;
            }
            if (clickType.equals((Object)ClickType.SHIFT_LEFT)) {
                return GUIClickType.LeftShift;
            }
            if (clickType.equals((Object)ClickType.RIGHT)) {
                return GUIClickType.Right;
            }
            if (clickType.equals((Object)ClickType.SHIFT_RIGHT)) {
                return GUIClickType.RightShift;
            }
        }
        if (left && !shift) {
            return GUIClickType.Left;
        }
        if (left && shift) {
            return GUIClickType.LeftShift;
        }
        if (!left && !shift) {
            return GUIClickType.Right;
        }
        return GUIClickType.RightShift;
    }
    
    public boolean processClick(final Player player, final List<Integer> buttons, final GUIClickType clickType) {
        return this.processClick(player, null, buttons, clickType);
    }
    
    public boolean processClick(final Player player, final ItemStack currentItem, final List<Integer> buttons, final GUIClickType clickType) {
        final Long time = GUIManager.limit.get(player.getUniqueId());
        if (time != null && time > System.currentTimeMillis()) {
            return false;
        }
        final CMIGui gui = this.map.get(player.getUniqueId());
        if (gui == null) {
            return false;
        }
        if (!gui.isAllowMoveAll()) {
            GUIManager.limit.put(player.getUniqueId(), System.currentTimeMillis() + 150L);
        }
        int clicks = 0;
        try {
            if (!gui.getInv().equals(player.getOpenInventory().getTopInventory()) || gui.getInv().getHolder() != null) {
                player.closeInventory();
                this.map.remove(player.getUniqueId());
                return false;
            }
        }
        catch (final Throwable t) {}
        for (final Integer one : buttons) {
            final CMIGuiButton button = gui.getButtons().get(one);
            if (!gui.click(one, clickType, currentItem)) {
                return false;
            }
            if (button == null) {
                continue;
            }
            ++clicks;
            boolean canClick = true;
            for (final String oneC : button.getPermissions()) {
                if (!CMILPerm.hasPermission((CommandSender)player, oneC, true, false)) {
                    canClick = false;
                }
            }
            if (canClick) {
                CMIScheduler.get().runTaskLater(() -> {
                    button.getCommands(clickType).iterator();
                    final Iterator iterator3;
                    while (iterator3.hasNext()) {
                        final GUIButtonCommand oneC2 = iterator3.next();
                        CMICommand.performCommand(player, oneC2.getCommand(), oneC2.getVis());
                    }
                    return;
                }, 1L);
            }
            button.click();
            button.click(clickType);
            if (button.isCloseInv()) {
                player.closeInventory();
            }
            if (!button.getCommands(clickType).isEmpty()) {
                break;
            }
        }
        if (clicks == 0) {
            gui.outsideClick(clickType);
        }
        return true;
    }
    
    public boolean isLockedPart(final Player player, final List<Integer> buttons) {
        return this.isLockedPart(player, buttons, null);
    }
    
    public boolean isLockedPart(final Player player, final List<Integer> buttons, final ItemStack item) {
        final CMIGui gui = this.map.get(player.getUniqueId());
        if (gui == null) {
            return false;
        }
        final int size = gui.getInv().getSize();
        final int mainInvMax = size + 36 - 9;
        final int quickbar = size + 36;
        final boolean itemInHand = item != null && !item.getType().equals((Object)Material.AIR);
        for (final Integer one : buttons) {
            if (one <= quickbar) {
                if (quickbar < 0) {
                    continue;
                }
                if (one < size && gui.isLocked(InvType.Gui) && gui.isPermLocked(InvType.Gui)) {
                    return true;
                }
                if (one < size && gui.isNoItemPlacement(InvType.Gui) && itemInHand) {
                    return true;
                }
                if (one >= size && one < mainInvMax && gui.isLocked(InvType.Main) && gui.isPermLocked(InvType.Main)) {
                    return true;
                }
                if (one >= mainInvMax && one < quickbar && ((gui.isLocked(InvType.Quickbar) && gui.isPermLocked(InvType.Quickbar)) || (gui.isLocked(InvType.Main) && gui.isPermLocked(InvType.Main)))) {
                    return true;
                }
                continue;
            }
        }
        return false;
    }
    
    public boolean canClick(final Player player, final List<Integer> buttons) {
        return this.canClick(player, buttons, null);
    }
    
    public boolean canClick(final Player player, final List<Integer> buttons, final ItemStack item) {
        try {
            final CMIGui gui = this.map.get(player.getUniqueId());
            if (gui == null) {
                return true;
            }
            final boolean itemInHand = item != null && !item.getType().equals((Object)Material.AIR);
            for (final Integer one : buttons) {
                final CMIGuiButton button = gui.getButtons().get(one);
                if (button == null) {
                    continue;
                }
                if (button.getFieldType() == GUIFieldType.Locked) {
                    return false;
                }
                if (itemInHand && button.getFieldType() == GUIFieldType.noPlacing) {
                    return false;
                }
            }
        }
        catch (final Exception e) {
            return false;
        }
        return true;
    }
    
    public CMIGui getGui(final Player player) {
        return this.map.get(player.getUniqueId());
    }
    
    public boolean isOpenedGui(final Player player) {
        final CMIGui gui = this.map.get(player.getUniqueId());
        return gui != null && player.getOpenInventory() != null;
    }
    
    public boolean removePlayer(final Player player) {
        if (player == null) {
            return false;
        }
        final CMIGui removed = this.map.remove(player.getUniqueId());
        if (removed == null) {
            return false;
        }
        if (player.getOpenInventory() != null && player.getOpenInventory().getTopInventory().equals(removed.getInv())) {
            player.closeInventory();
        }
        removed.onClose();
        removed.playCloseSound();
        final CMIGUICloseEvent event = new CMIGUICloseEvent(player, removed);
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        return true;
    }
    
    public void generateInventory(final CMIGui gui) {
        Inventory GuiInv = null;
        if (gui.getInvSize() != null) {
            GuiInv = Bukkit.createInventory((InventoryHolder)null, (int)gui.getInvSize().getFields(), gui.getTitle());
        }
        else {
            GuiInv = Bukkit.createInventory((InventoryHolder)null, gui.getInvType(), gui.getTitle());
        }
        if (GuiInv == null) {
            return;
        }
        if (!GUIManager.usePackets) {
            for (final Map.Entry<Integer, CMIGuiButton> one : gui.getButtons().entrySet()) {
                if (one.getKey() > GuiInv.getSize()) {
                    continue;
                }
                try {
                    ItemStack item = one.getValue().getItem(gui.getPlayer());
                    item = ((item == null) ? null : item.clone());
                    if (item != null && one.getValue().isLocked() && !CMIMaterial.isAir(item.getType())) {
                        item = (ItemStack)new CMINBT(item).setString("CMIGUIIcon", "LIProtection");
                    }
                    if (one.getKey() >= GuiInv.getSize()) {
                        continue;
                    }
                    GuiInv.setItem((int)one.getKey(), item);
                }
                catch (final Throwable e) {
                    e.printStackTrace();
                    break;
                }
            }
        }
        gui.setInv(GuiInv);
    }
    
    public void openGui(final CMIGui gui) {
        final Player player = gui.getPlayer();
        if (player.isSleeping()) {
            return;
        }
        CMIGui oldGui = null;
        if (this.isOpenedGui(player)) {
            oldGui = this.plugin.getGUIManager().getGui(player);
            if (!gui.isSimilar(oldGui)) {
                oldGui = null;
            }
        }
        if (oldGui == null) {
            this.generateInventory(gui);
            player.closeInventory();
            if (gui.getInv().getHolder() != null) {
                return;
            }
            player.openInventory(gui.getInv());
            if (gui.getInv().getViewers().isEmpty()) {
                return;
            }
            gui.updateButtons();
            gui.playOpenSound();
            gui.onOpen();
            this.map.put(player.getUniqueId(), gui);
        }
        else {
            this.updateContent(gui);
        }
    }
    
    private static boolean validInventory(final CMIGui gui) {
        final Player player = gui.getPlayer();
        final InventoryView openInv = player.getOpenInventory();
        if (openInv == null) {
            return false;
        }
        final Inventory topInv = openInv.getTopInventory();
        return topInv != null && openInv.getTopInventory().getType().equals((Object)gui.getInv().getType()) && player.getOpenInventory().getTopInventory().getSize() == gui.getInv().getSize() && (!Version.isCurrentEqualOrHigher(Version.v1_9_R1) || player.getOpenInventory().getTopInventory().getLocation() == null) && player.getOpenInventory().getTopInventory().getHolder() == null;
    }
    
    public void updateContent(final CMIGui gui) {
        final Player player = gui.getPlayer();
        if (!validInventory(gui)) {
            player.closeInventory();
            this.map.remove(player.getUniqueId());
            return;
        }
        player.getOpenInventory().getTopInventory().setContents(gui.getInv().getContents());
        player.updateInventory();
        gui.setInv(player.getOpenInventory().getTopInventory());
        if (gui.getInv().getHolder() != null) {
            player.closeInventory();
            return;
        }
        gui.updateButtons();
        CMILib.getInstance().getReflectionManager().updateInventoryTitle(player, gui.getTitle());
        this.map.put(player.getUniqueId(), gui);
    }
    
    public void softUpdateContent(final CMIGui gui) {
        final Player player = gui.getPlayer();
        if (!validInventory(gui)) {
            player.closeInventory();
            return;
        }
        for (int i = 0; i < player.getOpenInventory().getTopInventory().getSize(); ++i) {
            final CMIGuiButton button = gui.getButtons().get(i);
            if (button != null) {
                if (button.isLocked()) {
                    player.getOpenInventory().getTopInventory().setItem(i, button.getItem(gui.getPlayer()));
                }
            }
        }
        gui.setInv(player.getOpenInventory().getTopInventory());
        this.map.put(player.getUniqueId(), gui);
        player.updateInventory();
    }
    
    static {
        GUIManager.MAX_ENTRIES = 50;
        GUIManager.limit = new LinkedHashMap<UUID, Long>(0.75f, false) {
            @Override
            protected boolean removeEldestEntry(final Map.Entry<UUID, Long> eldest) {
                return this.size() > GUIManager.MAX_ENTRIES;
            }
        };
        GUIManager.usePackets = false;
    }
    
    public enum GUIButtonLocation
    {
        topLeft(Integer.valueOf(0), Integer.valueOf(0)), 
        topRight(Integer.valueOf(0), Integer.valueOf(1)), 
        bottomLeft(Integer.valueOf(1), Integer.valueOf(0)), 
        bottomRight(Integer.valueOf(1), Integer.valueOf(1));
        
        private Integer row;
        private Integer collumn;
        
        private GUIButtonLocation(final Integer row, final Integer collumn) {
            this.collumn = collumn;
            this.row = row;
        }
        
        public Integer getRow() {
            return this.row;
        }
        
        public Integer getCollumn() {
            return this.collumn;
        }
    }
    
    public enum GUIRows
    {
        r1(1), 
        r2(2), 
        r3(3), 
        r4(4), 
        r5(5), 
        r6(6);
        
        private int rows;
        
        private GUIRows(final int rows) {
            this.rows = rows;
        }
        
        public Integer getFields() {
            return this.rows * 9;
        }
        
        public Integer getRows() {
            return this.rows;
        }
        
        public static GUIRows getByRows(Integer rows) {
            if (rows > 9) {
                rows /= 9;
            }
            for (final GUIRows one : values()) {
                if (one.getRows().equals(rows)) {
                    return one;
                }
            }
            return GUIRows.r6;
        }
    }
    
    public enum GUIFieldType
    {
        Free, 
        Locked, 
        noPlacing;
    }
    
    public enum InvType
    {
        Gui, 
        Main, 
        Quickbar;
    }
    
    public enum CmiInventoryType
    {
        regular, 
        SavedInv, 
        EditableInv, 
        RecipeCreator, 
        ArmorStandEditor, 
        ArmorStandCopy, 
        EntityInventoryEditor, 
        Recipes, 
        SellHand;
    }
    
    public enum GUIClickType
    {
        Unknown, 
        Left, 
        LeftShift, 
        Right, 
        RightShift, 
        MiddleMouse, 
        QControl, 
        Q;
        
        public boolean isShiftClick() {
            switch (this) {
                case RightShift:
                case LeftShift: {
                    return true;
                }
                default: {
                    return false;
                }
            }
        }
        
        public boolean isLeftClick() {
            switch (this) {
                case LeftShift:
                case Left: {
                    return true;
                }
                default: {
                    return false;
                }
            }
        }
        
        public boolean isRightClick() {
            switch (this) {
                case RightShift:
                case Right: {
                    return true;
                }
                default: {
                    return false;
                }
            }
        }
        
        public boolean isMiddleClick() {
            switch (this) {
                case MiddleMouse: {
                    return true;
                }
                default: {
                    return false;
                }
            }
        }
        
        public boolean isQClick() {
            switch (this) {
                case QControl:
                case Q: {
                    return true;
                }
                default: {
                    return false;
                }
            }
        }
    }
}
