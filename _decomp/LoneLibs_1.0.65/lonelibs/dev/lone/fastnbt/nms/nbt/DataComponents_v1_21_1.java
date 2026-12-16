// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.dev.lone.fastnbt.nms.nbt;

import net.minecraft.world.item.component.CustomData;
import net.minecraft.nbt.NBTTagCompound;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.Iterator;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.world.item.component.ItemLore;
import java.util.List;
import org.bukkit.craftbukkit.v1_21_R1.util.CraftChatMessage;
import net.minecraft.network.chat.IChatBaseComponent;
import org.bukkit.craftbukkit.v1_21_R1.inventory.CraftItemStack;
import net.minecraft.core.component.DataComponents;
import org.bukkit.inventory.ItemStack;
import lonelibs.dev.lone.fastnbt.nms.Version;
import lonelibs.dev.lone.fastnbt.nms.Implementation;

@Implementation.CyclicDependency(type = IDataComponents.class, version = Version.v1_21_1)
public class DataComponents_v1_21_1 implements IDataComponents
{
    @Override
    public Object getCustomName(final ItemStack bukkitItemStack) {
        final CraftItemStack craftItemStack = CraftItemStack_v1_21_1.castToCraftItemStack(bukkitItemStack);
        return CraftItemStack_v1_21_1.getHandle(craftItemStack).a(DataComponents.g);
    }
    
    @Override
    public String getCustomNameJson(final ItemStack bukkitItemStack) {
        final CraftItemStack craftItemStack = CraftItemStack_v1_21_1.castToCraftItemStack(bukkitItemStack);
        final IChatBaseComponent component = (IChatBaseComponent)CraftItemStack_v1_21_1.getHandle(craftItemStack).a(DataComponents.g);
        if (component == null) {
            return null;
        }
        return CraftChatMessage.toJSON(component);
    }
    
    @Override
    public Object getItemName(final ItemStack bukkitItemStack) {
        final CraftItemStack craftItemStack = CraftItemStack_v1_21_1.castToCraftItemStack(bukkitItemStack);
        return CraftItemStack_v1_21_1.getHandle(craftItemStack).a(DataComponents.h);
    }
    
    @Override
    public List<Object> getLore(final ItemStack bukkitItemStack) {
        final CraftItemStack craftItemStack = CraftItemStack_v1_21_1.castToCraftItemStack(bukkitItemStack);
        final ItemLore lore = (ItemLore)CraftItemStack_v1_21_1.getHandle(craftItemStack).a(DataComponents.i);
        if (lore == null) {
            return null;
        }
        return new ArrayList<Object>(lore.a());
    }
    
    @Override
    public void setLore(final ItemStack bukkitItemStack, final List<?> lore) {
        final CraftItemStack craftItemStack = CraftItemStack_v1_21_1.castToCraftItemStack(bukkitItemStack);
        if (lore == null) {
            CraftItemStack_v1_21_1.getHandle(craftItemStack).c(DataComponents.i);
        }
        else {
            CraftItemStack_v1_21_1.getHandle(craftItemStack).b(DataComponents.i, (Object)new ItemLore((List)lore));
        }
    }
    
    @Override
    public boolean copyAttributeModifiers(final ItemStack bukkitItemStackSource, final ItemStack bukkitItemStackDestination) {
        final CraftItemStack a = CraftItemStack_v1_21_1.castToCraftItemStack(bukkitItemStackSource);
        final ItemAttributeModifiers modifiersA = (ItemAttributeModifiers)CraftItemStack_v1_21_1.getHandle(a).a(DataComponents.n);
        if (modifiersA == null) {
            return false;
        }
        final CraftItemStack b = CraftItemStack_v1_21_1.castToCraftItemStack(bukkitItemStackSource);
        final ItemAttributeModifiers modifiersB = (ItemAttributeModifiers)CraftItemStack_v1_21_1.getHandle(b).a(DataComponents.n);
        if (modifiersB != null) {
            for (final ItemAttributeModifiers.b modifier : modifiersA.b()) {
                modifiersB.b().add(modifier);
            }
        }
        else {
            CraftItemStack_v1_21_1.getHandle(b).b(DataComponents.n, (Object)modifiersA);
        }
        return true;
    }
    
    @Override
    public boolean copyLore(final ItemStack bukkitItemStackSource, final ItemStack bukkitItemStackDestination) {
        final CraftItemStack a = CraftItemStack_v1_21_1.castToCraftItemStack(bukkitItemStackSource);
        final CraftItemStack b = CraftItemStack_v1_21_1.castToCraftItemStack(bukkitItemStackSource);
        CraftItemStack_v1_21_1.getHandle(b).b(DataComponents.i, (Object)CraftItemStack_v1_21_1.getHandle(a).a(DataComponents.i));
        return true;
    }
    
    @Override
    public void appendLoreJson(final ItemStack bukkitItem, final List<String> endLinesJson) {
        final CraftItemStack craftItemStack = CraftItemStack_v1_21_1.castToCraftItemStack(bukkitItem);
        final net.minecraft.world.item.ItemStack itemStack = CraftItemStack_v1_21_1.getHandle(craftItemStack);
        final List<IChatBaseComponent> endLines = new ArrayList<IChatBaseComponent>();
        for (final String lineJson : endLinesJson) {
            endLines.add(CraftChatMessage.fromJSON(lineJson));
        }
        final ItemLore lore = (ItemLore)itemStack.a(DataComponents.i);
        if (lore == null) {
            itemStack.b(DataComponents.i, (Object)new ItemLore((List)endLines));
        }
        else {
            itemStack.b(DataComponents.i, (Object)new ItemLore((List)Stream.concat((Stream<?>)lore.a().parallelStream(), endLines.parallelStream()).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList())));
        }
    }
    
    @Override
    public void setCustomName(final ItemStack bukkitItem, final String json) {
        final CraftItemStack craftItemStack = CraftItemStack_v1_21_1.castToCraftItemStack(bukkitItem);
        final net.minecraft.world.item.ItemStack itemStack = CraftItemStack_v1_21_1.getHandle(craftItemStack);
        itemStack.b(DataComponents.g, (Object)CraftChatMessage.fromJSON(json));
    }
    
    @Override
    public void setItemName(final ItemStack bukkitItem, final String json) {
        final CraftItemStack craftItemStack = CraftItemStack_v1_21_1.castToCraftItemStack(bukkitItem);
        final net.minecraft.world.item.ItemStack itemStack = CraftItemStack_v1_21_1.getHandle(craftItemStack);
        itemStack.b(DataComponents.h, (Object)CraftChatMessage.fromJSON(json));
    }
    
    @Override
    public Object getOrAddCustomDataComponent(final ItemStack bukkitItem) {
        final CraftItemStack craftItemStack = CraftItemStack_v1_21_1.castToCraftItemStack(bukkitItem);
        final net.minecraft.world.item.ItemStack itemStack = CraftItemStack_v1_21_1.getHandle(craftItemStack);
        if (!itemStack.b(DataComponents.b)) {
            itemStack.b(DataComponents.b, (Object)CustomData.a(new NBTTagCompound()));
        }
        return itemStack.a(DataComponents.b);
    }
}
