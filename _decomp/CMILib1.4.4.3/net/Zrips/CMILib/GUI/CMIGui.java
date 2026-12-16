// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.GUI;

import java.util.Collection;
import java.util.Arrays;
import org.bukkit.event.inventory.DragType;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.ClickType;
import net.Zrips.CMILib.Locale.LC;
import net.Zrips.CMILib.Items.CMIItemStack;
import net.Zrips.CMILib.Container.PageInfo;
import org.bukkit.inventory.meta.ItemMeta;
import net.Zrips.CMILib.Version.Version;
import net.Zrips.CMILib.Colors.CMIChatColor;
import java.util.Iterator;
import java.util.Map;
import org.bukkit.inventory.ItemStack;
import net.Zrips.CMILib.CMILib;
import java.util.HashSet;
import net.Zrips.CMILib.Items.CMIMaterial;
import net.Zrips.CMILib.Sounds.CMISound;
import java.util.Set;
import java.util.EnumMap;
import java.util.LinkedHashSet;
import java.util.HashMap;
import org.bukkit.inventory.Inventory;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryType;

public class CMIGui
{
    private InventoryType invType;
    private GUIManager.GUIRows gUIRows;
    private Player player;
    private Inventory inv;
    private String title;
    private HashMap<Integer, CMIGuiButton> buttons;
    private LinkedHashSet<CMIGuiButton> noSlotButtons;
    private EnumMap<GUIManager.InvType, GUIManager.GUIFieldType> lock;
    private EnumMap<GUIManager.InvType, String> permLock;
    private Set<Integer> prevButtons;
    private Set<Integer> nextButtons;
    private Set<Integer> middleButtons;
    private GUIManager.CmiInventoryType type;
    private Object whatShows;
    private Object tempData;
    private boolean allowShift;
    private boolean allowPickUpAll;
    private boolean allowItemPickup;
    private boolean allowMoveAll;
    private CMISound openSound;
    private CMISound closeSound;
    private CMIMaterial filler;
    private boolean logging;
    private LinkedHashSet<GUIClickActionLog> clickLog;
    
    public CMIGui(final Player player) {
        this.buttons = new HashMap<Integer, CMIGuiButton>();
        this.noSlotButtons = new LinkedHashSet<CMIGuiButton>();
        this.lock = new EnumMap<GUIManager.InvType, GUIManager.GUIFieldType>(GUIManager.InvType.class);
        this.permLock = new EnumMap<GUIManager.InvType, String>(GUIManager.InvType.class);
        this.prevButtons = new HashSet<Integer>();
        this.nextButtons = new HashSet<Integer>();
        this.middleButtons = new HashSet<Integer>();
        this.type = GUIManager.CmiInventoryType.regular;
        this.allowShift = false;
        this.allowPickUpAll = false;
        this.allowItemPickup = true;
        this.allowMoveAll = false;
        this.openSound = null;
        this.closeSound = null;
        this.filler = null;
        this.logging = false;
        this.clickLog = new LinkedHashSet<GUIClickActionLog>();
        this.player = player;
    }
    
    public CMIGui clone() {
        final CMIGui g = new CMIGui(this.player);
        g.setInvSize(this.gUIRows);
        g.setButtons(this.buttons);
        g.setInv(this.inv);
        g.setInvType(this.invType);
        g.setTitle(this.title);
        g.setCmiInventoryType(this.type);
        g.setWhatShows(this.whatShows);
        return g;
    }
    
    public void playOpenSound() {
        if (this.openSound != null) {
            this.openSound.play(this.player);
        }
    }
    
    public void playCloseSound() {
        if (this.closeSound != null) {
            this.closeSound.play(this.player);
        }
    }
    
    public boolean isOpened() {
        return CMILib.getInstance().getGUIManager().isOpenedGui(this.getPlayer());
    }
    
    public boolean isSimilar(final CMIGui gui) {
        return this.getInvSize() == gui.getInvSize() && this.getInvType() == gui.getInvType();
    }
    
    public CMIGui open() {
        CMILib.getInstance().getGUIManager().openGui(this);
        return this;
    }
    
    public CMIGui update() {
        CMILib.getInstance().getGUIManager().softUpdateContent(this);
        return this;
    }
    
    public void outsideClick(final GUIManager.GUIClickType type) {
    }
    
    public boolean click(final int slot) {
        return this.click(slot, null, null);
    }
    
    public boolean click(final int slot, final GUIManager.GUIClickType type, final ItemStack currentItem) {
        return true;
    }
    
    public InventoryType getInvType() {
        if (this.invType == null) {
            this.invType = InventoryType.CHEST;
        }
        return this.invType;
    }
    
    public void setInvType(final InventoryType invType) {
        this.invType = invType;
    }
    
    public GUIManager.GUIRows getInvSize() {
        if (this.gUIRows == null) {
            this.autoResize();
        }
        return this.gUIRows;
    }
    
    public void setInvSize(final GUIManager.GUIRows GUIRows) {
        this.gUIRows = GUIRows;
    }
    
    public void setInvSize(final int rows) {
        this.gUIRows = GUIManager.GUIRows.getByRows(rows);
    }
    
    public void autoResize() {
        this.combineButtons();
        int max = 0;
        for (final Map.Entry<Integer, CMIGuiButton> one : this.buttons.entrySet()) {
            if (one.getKey() > max) {
                max = one.getKey();
            }
        }
        if (max < 9) {
            this.gUIRows = GUIManager.GUIRows.r1;
        }
        else if (max < 18) {
            this.gUIRows = GUIManager.GUIRows.r2;
        }
        else if (max < 27) {
            this.gUIRows = GUIManager.GUIRows.r3;
        }
        else if (max < 36) {
            this.gUIRows = GUIManager.GUIRows.r4;
        }
        else if (max < 45) {
            this.gUIRows = GUIManager.GUIRows.r5;
        }
        else {
            this.gUIRows = GUIManager.GUIRows.r6;
        }
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    public void setPlayer(final Player player) {
        this.player = player;
    }
    
    public Inventory getInv() {
        if (this.inv == null) {
            CMILib.getInstance().getGUIManager().generateInventory(this);
        }
        return this.inv;
    }
    
    public void setInv(final Inventory inv) {
        this.inv = inv;
    }
    
    public String getTitle() {
        if (this.title == null) {
            this.title = "";
        }
        return CMIChatColor.translate(this.title);
    }
    
    public void updateTitle(final String title) {
        this.setTitle(title);
        CMILib.getInstance().getReflectionManager().updateInventoryTitle(this.player, this.title);
    }
    
    public void setTitle(String title) {
        if (Version.isCurrentEqualOrHigher(Version.v1_16_R1)) {
            if (CMIChatColor.stripColor(title).length() > 64) {
                title = title.substring(0, 63) + "~";
            }
        }
        else if (title.length() > 32) {
            title = title.substring(0, 31) + "~";
        }
        this.title = title;
    }
    
    public HashMap<Integer, CMIGuiButton> getButtons() {
        this.combineButtons();
        return this.buttons;
    }
    
    public CMIGuiButton getButton(final int slot) {
        final CMIGuiButton b = this.getButtons().get(slot);
        if (b != null) {
            return b;
        }
        return null;
    }
    
    public CMIGui replaceButton(final CMIGuiButton button) {
        button.updateLooks();
        if (button.getSlot() != null) {
            this.buttons.remove(button.getSlot());
        }
        if (this.getInv() != null) {
            this.getInv().setItem((int)button.getSlot(), button.getItem(this.getPlayer()));
        }
        return this.addButton(button, 54);
    }
    
    public CMIGui addButton(final CMIGuiButton button) {
        button.updateLooks();
        return this.addButton(button, 54);
    }
    
    public CMIGui addButton(final CMIGuiButton button, final int maxSlot) {
        button.setGui(this);
        if (button.getSlot() != null && this.buttons.get(button.getSlot()) != null) {
            for (int ii = button.getSlot(); ii < maxSlot; ++ii) {
                final CMIGuiButton b = this.buttons.get(ii);
                if (b == null) {
                    this.buttons.put(ii, button);
                    break;
                }
            }
            return this;
        }
        if (button.getSlot() == null) {
            this.noSlotButtons.add(button);
            return this;
        }
        this.buttons.put(button.getSlot(), button);
        return this;
    }
    
    public CMIGui removeButton(final int slot) {
        this.buttons.remove(slot);
        return this;
    }
    
    private void combineButtons() {
        for (final CMIGuiButton button : this.noSlotButtons) {
            for (int ii = 0; ii < 54; ++ii) {
                final CMIGuiButton b = this.buttons.get(ii);
                if (b == null) {
                    button.setSlot(ii);
                    this.buttons.put(ii, button);
                    break;
                }
            }
        }
        this.noSlotButtons.clear();
    }
    
    public void fillEmptyButtons() {
        this.fillEmptyButtons(null);
    }
    
    public void fillEmptyButtons(final ItemStack item) {
        this.combineButtons();
        for (int i = 0; i < this.getInvSize().getFields(); ++i) {
            if (!this.buttons.containsKey(i)) {
                this.addEmptyButton(item, i);
            }
        }
    }
    
    public void updateButton(final CMIGuiButton button) {
        if (this.inv == null || button.getSlot() == null || this.inv.getSize() <= button.getSlot()) {
            return;
        }
        if (GUIManager.usePackets) {
            CMILib.getInstance().getReflectionManager().updateItemWithPacket(this.getPlayer(), button.getItem(this.getPlayer()), button.getSlot());
        }
        else {
            this.inv.setItem((int)button.getSlot(), button.getItem(this.getPlayer()));
        }
        this.buttons.put(button.getSlot(), button);
    }
    
    public void fakeUpdate(final int slot, final ItemStack item) {
        CMILib.getInstance().getReflectionManager().updateItemWithPacket(this.getPlayer(), item, slot);
    }
    
    public void addEmptyButton(final int slot) {
        this.addEmptyButton(null, slot);
    }
    
    public void addEmptyButton(final ItemStack item, final int slot) {
        final ItemStack MiscInfo = (item == null) ? ((this.filler == null) ? CMILib.getInstance().getConfigManager().getGUIEmptyField().getItemStack().clone() : this.filler.newItemStack()) : item.clone();
        final ItemMeta MiscInfoMeta = MiscInfo.getItemMeta();
        if (MiscInfoMeta != null) {
            MiscInfoMeta.setDisplayName(" ");
            MiscInfo.setItemMeta(MiscInfoMeta);
        }
        final CMIGuiButton button = new CMIGuiButton(slot, GUIManager.GUIFieldType.Locked, MiscInfo);
        this.addButton(button);
        this.updateButton(button);
    }
    
    public void setButtons(final HashMap<Integer, CMIGuiButton> buttons) {
        this.buttons = buttons;
    }
    
    public boolean isLocked(final GUIManager.InvType type) {
        return this.lock.containsKey(type) && this.lock.get(type) == GUIManager.GUIFieldType.Locked;
    }
    
    public boolean isNoItemPlacement(final GUIManager.InvType type) {
        return this.lock.containsKey(type) && this.lock.get(type) == GUIManager.GUIFieldType.noPlacing;
    }
    
    public void addLock(final GUIManager.InvType type) {
        this.addLock(type, GUIManager.GUIFieldType.Locked);
    }
    
    public void setNoItemPlacement(final GUIManager.InvType type) {
        this.addLock(type, GUIManager.GUIFieldType.noPlacing);
    }
    
    public void addLock(final GUIManager.InvType type, final GUIManager.GUIFieldType lock) {
        this.lock.put(type, lock);
    }
    
    public boolean isPermLocked(final GUIManager.InvType type) {
        return !this.permLock.containsKey(type) || !this.player.hasPermission((String)this.permLock.get(type));
    }
    
    public void addPermLock(final GUIManager.InvType type, final String perm) {
        this.permLock.put(type, perm);
    }
    
    public GUIManager.CmiInventoryType getType() {
        return this.type;
    }
    
    public void setCmiInventoryType(final GUIManager.CmiInventoryType type) {
        this.type = type;
    }
    
    public Object getWhatShows() {
        return this.whatShows;
    }
    
    public void setWhatShows(final Object whatShows) {
        this.whatShows = whatShows;
    }
    
    public Integer getSlot(final GUIManager.GUIButtonLocation place) {
        final GUIManager.GUIRows size = this.getInvSize();
        int v = place.getCollumn() * 9;
        v = ((place.getCollumn() > 0) ? (v - 1) : v);
        Integer value = place.getRow() * size.getRows() * 9 - 8 + v;
        value = ((place.getRow() > 0) ? value : (value + 9));
        return value - 1;
    }
    
    public void onClose() {
    }
    
    public void onOpen() {
    }
    
    public void pageChange(final int page) {
    }
    
    public void addPagination(final PageInfo pi) {
        final int CurrentPage = pi.getCurrentPage();
        final int pageCount = pi.getTotalPages();
        final int totalEntries = pi.getTotalEntries();
        if (pageCount == 1) {
            return;
        }
        if (this.getInvSize().getRows() < 6) {
            this.setInvSize(GUIManager.GUIRows.r6);
        }
        int NextPage = CurrentPage + 1;
        int Prevpage = CurrentPage - 1;
        if (Prevpage == 0) {
            Prevpage = pageCount;
        }
        if (NextPage > pageCount) {
            NextPage = 1;
        }
        final int prevP = Prevpage;
        final int nextP = NextPage;
        if (pageCount != 0) {
            final Integer mid = this.getSlot(GUIManager.GUIButtonLocation.bottomRight) - 4;
            final Set<Integer> midButttons = this.getPageMiddleButtons();
            if (midButttons.isEmpty()) {
                midButttons.add(mid);
            }
            for (final Integer midSlot : midButttons) {
                final CMIGuiButton button = new CMIGuiButton(midSlot, CMILib.getInstance().getConfigManager().getGUIMiddlePage()) {
                    @Override
                    public void click(final GUIManager.GUIClickType type) {
                        if (CurrentPage != 1) {
                            CMIGui.this.pageChange(1);
                        }
                    }
                };
                button.setName(LC.info_pageCountHover.getLocale("[totalEntries]", totalEntries));
                button.addLore(LC.info_pageCount.getLocale("[current]", CurrentPage, "[total]", pageCount));
                this.removeButton(midSlot);
                this.addButton(button);
            }
            final Integer prev = this.getSlot(GUIManager.GUIButtonLocation.bottomLeft);
            final Set<Integer> prevButttons = this.getPagePrevButtons();
            if (prevButttons.isEmpty()) {
                prevButttons.add(prev);
            }
            for (final Integer prevSlot : prevButttons) {
                if (this.getButtons().get(prevSlot) == null) {
                    final CMIGuiButton button2 = new CMIGuiButton(prevSlot, CMILib.getInstance().getConfigManager().getGUIPreviousPage()) {
                        @Override
                        public void click(final GUIManager.GUIClickType type) {
                            CMIGui.this.pageChange(prevP);
                        }
                    };
                    button2.setName(LC.info_prevPageGui.getLocale(new Object[0]));
                    button2.addLore(LC.info_pageCount.getLocale("[current]", CurrentPage, "[total]", pageCount) + ((prevP == pageCount) ? (" " + LC.info_lastPageHover.getLocale(new Object[0])) : ""));
                    this.removeButton(prevSlot);
                    this.addButton(button2);
                }
            }
            final Integer next = this.getSlot(GUIManager.GUIButtonLocation.bottomRight);
            final Set<Integer> nextButttons = this.getPageNextButtons();
            if (nextButttons.isEmpty()) {
                nextButttons.add(next);
            }
            for (final Integer nextSlot : nextButttons) {
                if (this.getButtons().get(nextSlot) == null) {
                    final CMIGuiButton button3 = new CMIGuiButton(nextSlot, CMILib.getInstance().getConfigManager().getGUINextPage()) {
                        @Override
                        public void click(final GUIManager.GUIClickType type) {
                            CMIGui.this.pageChange(nextP);
                        }
                    };
                    button3.setName(LC.info_nextPageGui.getLocale(new Object[0]));
                    button3.addLore(LC.info_pageCount.getLocale("[current]", CurrentPage, "[total]", pageCount) + ((nextP == 1) ? (" " + LC.info_firstPageHover.getLocale(new Object[0])) : ""));
                    this.removeButton(nextSlot);
                    this.addButton(button3);
                }
            }
        }
    }
    
    public boolean isAllowShift() {
        return this.allowShift;
    }
    
    public void setAllowShift(final boolean allowShift) {
        this.allowShift = allowShift;
    }
    
    public CMISound getOpenSound() {
        return this.openSound;
    }
    
    public void setOpenSound(final CMISound openSound) {
        this.openSound = openSound;
    }
    
    public CMISound getCloseSound() {
        return this.closeSound;
    }
    
    public void setCloseSound(final CMISound closeSound) {
        this.closeSound = closeSound;
    }
    
    public Object getTempData() {
        return this.tempData;
    }
    
    public void setTempData(final Object tempData) {
        this.tempData = tempData;
    }
    
    public boolean isAllowPickUpAll() {
        return this.allowPickUpAll;
    }
    
    public void setAllowPickUpAll(final boolean allowPickUpAll) {
        this.allowPickUpAll = allowPickUpAll;
    }
    
    public void updateButtons() {
        if (GUIManager.usePackets) {
            for (final Map.Entry<Integer, CMIGuiButton> one : this.getButtons().entrySet()) {
                if (one.getKey() > this.getInv().getSize()) {
                    continue;
                }
                try {
                    ItemStack item = one.getValue().getItem(this.getPlayer());
                    item = ((item == null) ? null : item.clone());
                    CMILib.getInstance().getReflectionManager().updateItemWithPacket(this.getPlayer(), item, one.getKey());
                }
                catch (final ArrayIndexOutOfBoundsException ex) {}
            }
        }
    }
    
    public boolean isAllowItemPickup() {
        return this.allowItemPickup;
    }
    
    public void setAllowItemPickup(final boolean allowItemPickup) {
        this.allowItemPickup = allowItemPickup;
    }
    
    public boolean isAllowMoveAll() {
        return this.allowMoveAll;
    }
    
    public void setAllowMoveAll(final boolean allowMoveAll) {
        this.allowMoveAll = allowMoveAll;
    }
    
    public CMIMaterial getFiller() {
        return this.filler;
    }
    
    public void setFiller(final CMIMaterial filler) {
        this.filler = filler;
    }
    
    public LinkedHashSet<GUIClickActionLog> getLog() {
        return this.clickLog;
    }
    
    @Deprecated
    public void addClickLog(final boolean canceled, final ClickType clickType, final InventoryAction action, final ItemStack currentItem, final ItemStack holdingItem, final int slot) {
        this.addClickLog(null, canceled, clickType, action, currentItem, holdingItem, slot);
    }
    
    public void addClickLog(final InventoryType inv, final boolean canceled, final ClickType clickType, final InventoryAction action, final ItemStack currentItem, final ItemStack holdingItem, final int slot) {
        if (!this.isClickLogging()) {
            return;
        }
        final GUIClickActionLog log = new GUIClickActionLog(canceled);
        this.clickLog.add(log);
        log.setInv(inv);
        log.setBukkitClickType(clickType);
        log.setAction(action);
        log.setHoldingItem(holdingItem);
        log.addSlot(slot);
        log.setCurrentItem(currentItem);
    }
    
    public void addClickLog(final boolean canceled, final ItemStack holdingItem, final Map<Integer, ItemStack> map, final Set<Integer> slots, final DragType dragType) {
        this.addClickLog(null, canceled, holdingItem, map, slots, dragType);
    }
    
    public void addClickLog(final InventoryType inv, final boolean canceled, final ItemStack holdingItem, final Map<Integer, ItemStack> map, final Set<Integer> slots, final DragType dragType) {
        if (!this.isClickLogging()) {
            return;
        }
        final GUIClickActionLog log = new GUIClickActionLog(canceled);
        this.clickLog.add(log);
        log.setHoldingItem(holdingItem);
        log.setDragtype(dragType);
        log.addSlots(slots);
        log.setNewItems(map);
        log.setInv(inv);
    }
    
    public boolean isClickLogging() {
        return this.logging;
    }
    
    public void logClicks(final boolean log) {
        this.logging = log;
    }
    
    public Set<Integer> getPagePrevButtons() {
        return this.prevButtons;
    }
    
    public void setPagePrevButtons(final Set<Integer> prevButtons) {
        this.prevButtons = prevButtons;
    }
    
    public void setPagePrevButtons(final Integer... prevButtons) {
        this.prevButtons.clear();
        this.prevButtons.addAll(Arrays.asList(prevButtons));
    }
    
    public Set<Integer> getPageNextButtons() {
        return this.nextButtons;
    }
    
    public void setPageNextButtons(final Set<Integer> nextButtons) {
        this.nextButtons = nextButtons;
    }
    
    public void setPageNextButtons(final Integer... nextButtons) {
        this.nextButtons.clear();
        this.nextButtons.addAll(Arrays.asList(nextButtons));
    }
    
    public Set<Integer> getPageMiddleButtons() {
        return this.middleButtons;
    }
    
    public void setPageMiddleButtons(final Set<Integer> middleButtons) {
        this.middleButtons = middleButtons;
    }
    
    public void setPageMiddleButtons(final Integer... middleButtons) {
        this.middleButtons.clear();
        this.middleButtons.addAll(Arrays.asList(middleButtons));
    }
    
    public void fillInEdges() {
        for (int i = 1; i <= this.getInvSize().getRows(); ++i) {
            if (i == 1 || i == this.getInvSize().getRows()) {
                for (int x = 0; x < 9; ++x) {
                    final CMIGuiButton b1 = this.getButtons().get(x + (i - 1) * 9);
                    if (b1 == null) {
                        this.addButton(new CMIGuiButton(x + (i - 1) * 9, CMILib.getInstance().getConfigManager().getGUIEmptyField()));
                    }
                }
            }
            else {
                CMIGuiButton b2 = this.getButtons().get(0 + (i - 1) * 9);
                if (b2 == null) {
                    this.addButton(new CMIGuiButton(0 + (i - 1) * 9, CMILib.getInstance().getConfigManager().getGUIEmptyField()));
                }
                b2 = this.getButtons().get(8 + (i - 1) * 9);
                if (b2 == null) {
                    this.addButton(new CMIGuiButton(8 + (i - 1) * 9, CMILib.getInstance().getConfigManager().getGUIEmptyField()));
                }
            }
        }
    }
}
