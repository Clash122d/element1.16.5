// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import com.earth2me.essentials.textreader.IText;
import org.bukkit.command.CommandSender;
import java.math.BigDecimal;
import java.util.Arrays;
import com.earth2me.essentials.craftbukkit.Inventories;
import net.essentialsx.api.v2.events.KitPreExpandItemsEvent;
import org.bukkit.Material;
import com.earth2me.essentials.libs.snakeyaml.external.biz.base64Coder.Base64Coder;
import com.earth2me.essentials.utils.AdventureUtil;
import net.ess3.provider.SerializationProvider;
import com.earth2me.essentials.utils.NumberUtil;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import net.ess3.api.events.KitClaimEvent;
import com.earth2me.essentials.textreader.KeywordReplacer;
import com.earth2me.essentials.textreader.SimpleTextInput;
import java.util.Iterator;
import java.util.logging.Level;
import java.util.ArrayList;
import java.util.List;
import java.util.Calendar;
import java.util.GregorianCalendar;
import net.ess3.api.IUser;
import com.earth2me.essentials.utils.DateUtil;
import com.earth2me.essentials.commands.NoChargeException;
import net.ess3.api.TranslatableException;
import java.util.Map;
import net.ess3.api.IEssentials;

public class Kit
{
    final IEssentials ess;
    final String kitName;
    final Map<String, Object> kit;
    final Trade charge;
    
    public Kit(final String kitName, final IEssentials ess) throws Exception {
        this.kitName = kitName;
        this.ess = ess;
        this.kit = ess.getKits().getKit(kitName);
        this.charge = new Trade("kit-" + kitName, new Trade("kit-kit", ess), ess);
        if (this.kit == null) {
            throw new TranslatableException("kitNotFound", new Object[0]);
        }
    }
    
    public String getName() {
        return this.kitName;
    }
    
    public void checkPerms(final User user) throws Exception {
        if (!user.isAuthorized("essentials.kits." + this.kitName)) {
            throw new TranslatableException("noKitPermission", new Object[] { "essentials.kits." + this.kitName });
        }
    }
    
    public void checkDelay(final User user) throws Exception {
        final long nextUse = this.getNextUse(user);
        if (nextUse == 0L) {
            return;
        }
        if (nextUse < 0L) {
            user.sendTl("kitOnce", new Object[0]);
            throw new NoChargeException();
        }
        user.sendTl("kitTimed", DateUtil.formatDateDiff(nextUse));
        throw new NoChargeException();
    }
    
    public void checkAffordable(final User user) throws Exception {
        this.charge.isAffordableFor(user);
    }
    
    public void setTime(final User user) throws Exception {
        final Calendar time = new GregorianCalendar();
        user.setKitTimestamp(this.kitName, time.getTimeInMillis());
    }
    
    public void resetTime(final User user) {
        user.setKitTimestamp(this.kitName, 0L);
    }
    
    public void chargeUser(final User user) throws Exception {
        this.charge.charge(user);
    }
    
    public long getNextUse(final User user) throws Exception {
        if (user.isAuthorized("essentials.kit.exemptdelay")) {
            return 0L;
        }
        final Calendar time = new GregorianCalendar();
        double delay = 0.0;
        try {
            delay = (this.kit.containsKey("delay") ? this.kit.get("delay").doubleValue() : 0.0);
        }
        catch (final Exception e) {
            throw new TranslatableException("kitError2", new Object[0]);
        }
        final long lastTime = user.getKitTimestamp(this.kitName);
        final Calendar delayTime = new GregorianCalendar();
        delayTime.setTimeInMillis(lastTime);
        delayTime.add(13, (int)delay);
        delayTime.add(14, (int)(delay * 1000.0 % 1000.0));
        if (lastTime == 0L || lastTime > time.getTimeInMillis()) {
            return 0L;
        }
        if (delay < 0.0) {
            return -1L;
        }
        if (delayTime.before(time)) {
            return 0L;
        }
        return delayTime.getTimeInMillis();
    }
    
    @Deprecated
    public List<String> getItems(final User user) throws Exception {
        return this.getItems();
    }
    
    public List<String> getItems() throws Exception {
        if (this.kit == null) {
            throw new TranslatableException("kitNotFound", new Object[0]);
        }
        try {
            final List<String> itemList = new ArrayList<String>();
            final Object kitItems = this.kit.get("items");
            if (kitItems instanceof List) {
                for (final Object item : (List)kitItems) {
                    if (!(item instanceof String)) {
                        throw new Exception("Invalid kit item: " + item.toString());
                    }
                    itemList.add(item.toString());
                }
                return itemList;
            }
            throw new Exception("Invalid item list");
        }
        catch (final Exception e) {
            this.ess.getLogger().log(Level.WARNING, "Error parsing kit " + this.kitName + ": " + e.getMessage());
            throw new TranslatableException(e, "kitError2", new Object[0]);
        }
    }
    
    public boolean expandItems(final User user) throws Exception {
        return this.expandItems(user, this.getItems(user));
    }
    
    public boolean expandItems(final User user, final List<String> items) throws Exception {
        try {
            final IText input = new SimpleTextInput(items);
            final IText output = new KeywordReplacer(input, user.getSource(), this.ess, true, true);
            final KitClaimEvent event = new KitClaimEvent(user, this);
            Bukkit.getPluginManager().callEvent((Event)event);
            if (event.isCancelled()) {
                return false;
            }
            boolean spew = false;
            final boolean allowUnsafe = this.ess.getSettings().allowUnsafeEnchantments();
            final boolean autoEquip = this.ess.getSettings().isKitAutoEquip();
            final List<ItemStack> itemList = new ArrayList<ItemStack>();
            final List<String> commandQueue = new ArrayList<String>();
            final List<String> moneyQueue = new ArrayList<String>();
            final String currencySymbol = this.ess.getSettings().getCurrencySymbol().isEmpty() ? "$" : this.ess.getSettings().getCurrencySymbol();
            for (final String kitItem : output.getLines()) {
                if (kitItem.startsWith("$") || kitItem.startsWith(currencySymbol)) {
                    moneyQueue.add(NumberUtil.sanitizeCurrencyString(kitItem, this.ess));
                }
                else if (kitItem.startsWith("/")) {
                    String command = kitItem.substring(1);
                    final String name = user.getName();
                    command = command.replace("{player}", name);
                    commandQueue.add(command);
                }
                else {
                    final SerializationProvider serializationProvider = this.ess.provider(SerializationProvider.class);
                    ItemStack stack;
                    if (kitItem.startsWith("@")) {
                        if (serializationProvider == null) {
                            this.ess.getLogger().log(Level.WARNING, AdventureUtil.miniToLegacy(I18n.tlLiteral("kitError3", this.kitName, user.getName())));
                            continue;
                        }
                        stack = serializationProvider.deserializeItem(Base64Coder.decodeLines(kitItem.substring(1)));
                    }
                    else {
                        final String[] parts = kitItem.split(" +");
                        final ItemStack parseStack = this.ess.getItemDb().get(parts[0], (parts.length > 1) ? Integer.parseInt(parts[1]) : 1);
                        if (parseStack.getType() == Material.AIR) {
                            continue;
                        }
                        final MetaItemStack metaStack = new MetaItemStack(parseStack);
                        if (parts.length > 2) {
                            metaStack.parseStringMeta(null, allowUnsafe, parts, 2, this.ess);
                        }
                        stack = metaStack.getItemStack();
                    }
                    itemList.add(stack);
                }
            }
            final int maxStackSize = user.isAuthorized("essentials.oversizedstacks") ? this.ess.getSettings().getOversizedStackSize() : 0;
            final boolean isDropItemsIfFull = this.ess.getSettings().isDropItemsIfFull();
            final KitPreExpandItemsEvent itemsEvent = new KitPreExpandItemsEvent(user, this.kitName, itemList);
            Bukkit.getPluginManager().callEvent((Event)itemsEvent);
            final ItemStack[] itemArray = itemList.toArray(new ItemStack[0]);
            if (!isDropItemsIfFull && !Inventories.hasSpace(user.getBase(), maxStackSize, autoEquip, itemArray)) {
                user.sendTl("kitInvFullNoDrop", new Object[0]);
                return false;
            }
            final Map<Integer, ItemStack> leftover = Inventories.addItem(user.getBase(), maxStackSize, autoEquip, itemArray);
            if (!isDropItemsIfFull && !leftover.isEmpty()) {
                throw new IllegalStateException("Something has gone terribly wrong while adding items to the user's inventory. Please report this to the EssentialsX developers. Items left over: " + leftover + ". Original items: " + Arrays.toString(itemArray));
            }
            for (final ItemStack itemStack : leftover.values()) {
                for (int spillAmount = itemStack.getAmount(); spillAmount > 0; spillAmount -= itemStack.getAmount()) {
                    if (maxStackSize != 0) {
                        itemStack.setAmount(Math.min(spillAmount, itemStack.getMaxStackSize()));
                    }
                    user.getWorld().dropItemNaturally(user.getLocation(), itemStack);
                }
                spew = true;
            }
            user.getBase().updateInventory();
            for (final String valueString : moneyQueue) {
                final BigDecimal value = new BigDecimal(valueString.trim());
                final Trade t = new Trade(value, this.ess);
                t.pay(user, Trade.OverflowType.DROP);
            }
            for (final String cmd : commandQueue) {
                Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), cmd);
            }
            if (spew) {
                user.sendTl("kitInvFull", new Object[0]);
            }
        }
        catch (final Exception e) {
            user.getBase().updateInventory();
            this.ess.getLogger().log(Level.WARNING, e.getMessage());
            throw new TranslatableException(e, "kitError2", new Object[0]);
        }
        return true;
    }
}
