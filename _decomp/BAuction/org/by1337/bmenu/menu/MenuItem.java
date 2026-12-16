// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bmenu.menu;

import java.util.Arrays;
import java.util.function.UnaryOperator;
import java.util.Objects;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.jetbrains.annotations.Nullable;
import org.by1337.bmenu.menu.requirement.Requirements;
import org.by1337.blib.chat.Placeholderable;
import org.by1337.bmenu.menu.click.IClick;
import org.by1337.bmenu.menu.click.ClickType;
import java.util.Map;
import org.bukkit.inventory.ItemStack;

public class MenuItem
{
    private int[] slots;
    private ItemStack itemStack;
    private Map<ClickType, IClick> clicks;
    private final Placeholderable placeholderable;
    @Nullable
    private final Requirements anyClickRequirement;
    @Nullable
    private Object data;
    
    public MenuItem(final int[] slots, final ItemStack itemStack, final Map<ClickType, IClick> clicks, final Placeholderable placeholderable, @Nullable final Requirements anyClickRequirement) {
        this.slots = slots;
        this.itemStack = itemStack;
        this.clicks = clicks;
        this.placeholderable = placeholderable;
        this.anyClickRequirement = anyClickRequirement;
    }
    
    public List<String> getCommands(final InventoryClickEvent e, final Player clicker) {
        final List<String> list = new ArrayList<String>();
        if (this.anyClickRequirement != null && this.anyClickRequirement.check(this.placeholderable, clicker)) {
            list.addAll((Collection<? extends String>)this.anyClickRequirement.getDenyCommands());
            final List<String> list2 = list;
            final Placeholderable placeholderable = this.placeholderable;
            Objects.requireNonNull(placeholderable);
            list2.replaceAll((UnaryOperator<String>)placeholderable::replace);
            return list;
        }
        final ClickType clickType1 = ClickType.adapter(e);
        if (clickType1 == null) {
            return list;
        }
        final IClick click = this.clicks.get(clickType1);
        if (click != null) {
            list.addAll(click.run(this.placeholderable, clicker));
        }
        final IClick click2 = this.clicks.get(ClickType.ANY_CLICK);
        if (click2 != null) {
            list.addAll(click2.run(this.placeholderable, clicker));
        }
        final List<String> list3 = list;
        final Placeholderable placeholderable2 = this.placeholderable;
        Objects.requireNonNull(placeholderable2);
        list3.replaceAll((UnaryOperator<String>)placeholderable2::replace);
        return list;
    }
    
    @Nullable
    public Object getData() {
        return this.data;
    }
    
    public void setData(@Nullable final Object data) {
        this.data = data;
    }
    
    public int[] getSlots() {
        return this.slots;
    }
    
    public ItemStack getItemStack() {
        return this.itemStack;
    }
    
    public void setSlots(final int[] slots) {
        this.slots = slots;
    }
    
    public void setItemStack(final ItemStack itemStack) {
        this.itemStack = itemStack;
    }
    
    public Map<ClickType, IClick> getClicks() {
        return this.clicks;
    }
    
    public void setClicks(final Map<ClickType, IClick> clicks) {
        this.clicks = clicks;
    }
    
    @Override
    public String toString() {
        return "MenuItem{slots=" + Arrays.toString(this.slots) + ", itemStack=" + String.valueOf(this.itemStack) + ", clicks=" + String.valueOf(this.clicks) + ", placeholderable=" + String.valueOf(this.placeholderable) + ", anyClickRequirement=" + String.valueOf(this.anyClickRequirement) + ", data=" + String.valueOf(this.data);
    }
}
