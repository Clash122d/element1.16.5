// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.util.inventory;

import de.Keyle.MyPet.api.util.ReflectionUtil;
import java.util.Set;
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.server.v1_12_R1.NBTTagList;
import de.Keyle.MyPet.util.nbt.TagList;
import net.minecraft.server.v1_12_R1.NBTTagLong;
import de.Keyle.MyPet.util.nbt.TagLong;
import net.minecraft.server.v1_12_R1.NBTTagIntArray;
import de.Keyle.MyPet.util.nbt.TagIntArray;
import net.minecraft.server.v1_12_R1.NBTTagFloat;
import de.Keyle.MyPet.util.nbt.TagFloat;
import net.minecraft.server.v1_12_R1.NBTTagDouble;
import de.Keyle.MyPet.util.nbt.TagDouble;
import net.minecraft.server.v1_12_R1.NBTTagByteArray;
import de.Keyle.MyPet.util.nbt.TagByteArray;
import net.minecraft.server.v1_12_R1.NBTTagByte;
import net.minecraft.server.v1_12_R1.NBTTagString;
import de.Keyle.MyPet.util.nbt.TagString;
import net.minecraft.server.v1_12_R1.NBTTagShort;
import net.minecraft.server.v1_12_R1.NBTTagInt;
import de.Keyle.MyPet.util.nbt.TagInt;
import de.Keyle.MyPet.util.nbt.TagType;
import de.Keyle.MyPet.util.nbt.TagBase;
import net.minecraft.server.v1_12_R1.NBTTagCompound;
import net.minecraft.server.v1_12_R1.NBTBase;
import de.Keyle.MyPet.util.nbt.TagByte;
import de.Keyle.MyPet.util.nbt.TagShort;
import net.minecraft.server.v1_12_R1.Item;
import org.bukkit.craftbukkit.v1_12_R1.inventory.CraftItemStack;
import de.Keyle.MyPet.util.nbt.TagCompound;
import org.bukkit.inventory.ItemStack;
import java.lang.reflect.Field;
import de.Keyle.MyPet.api.util.Compat;

@Compat("v1_12_R1")
public class ItemStackNBTConverter
{
    private static Field TAG_LIST_LIST;
    
    public static TagCompound itemStackToCompound(final ItemStack itemStack) {
        return itemStackToCompound(CraftItemStack.asNMSCopy(itemStack));
    }
    
    public static TagCompound itemStackToCompound(final net.minecraft.server.v1_12_R1.ItemStack itemStack) {
        final TagCompound compound = new TagCompound();
        compound.getCompoundData().put("id", new TagShort((short)Item.getId(itemStack.getItem())));
        compound.getCompoundData().put("Count", new TagByte((byte)itemStack.getCount()));
        compound.getCompoundData().put("Damage", new TagShort((short)itemStack.getData()));
        if (itemStack.getTag() != null) {
            compound.getCompoundData().put("tag", vanillaCompoundToCompound((NBTBase)itemStack.getTag()));
        }
        return compound;
    }
    
    public static net.minecraft.server.v1_12_R1.ItemStack compoundToItemStack(final TagCompound compound) {
        final int id = compound.getAs("id", TagShort.class).getShortData();
        final int count = compound.getAs("Count", TagByte.class).getByteData();
        final int damage = compound.getAs("Damage", TagShort.class).getShortData();
        final net.minecraft.server.v1_12_R1.ItemStack itemstack = new net.minecraft.server.v1_12_R1.ItemStack(Item.getById(id), count, damage);
        if (compound.containsKeyAs("tag", TagCompound.class)) {
            final TagCompound compoundToConvert = compound.get("tag");
            itemstack.setTag((NBTTagCompound)compoundToVanillaCompound(compoundToConvert));
        }
        return itemstack;
    }
    
    public static NBTBase compoundToVanillaCompound(final TagBase tag) {
        switch (TagType.getTypeById(tag.getTagTypeId())) {
            case Int: {
                return (NBTBase)new NBTTagInt(((TagInt)tag).getIntData());
            }
            case Short: {
                return (NBTBase)new NBTTagShort(((TagShort)tag).getShortData());
            }
            case String: {
                return (NBTBase)new NBTTagString(((TagString)tag).getStringData());
            }
            case Byte: {
                return (NBTBase)new NBTTagByte(((TagByte)tag).getByteData());
            }
            case Byte_Array: {
                return (NBTBase)new NBTTagByteArray(((TagByteArray)tag).getByteArrayData());
            }
            case Double: {
                return (NBTBase)new NBTTagDouble(((TagDouble)tag).getDoubleData());
            }
            case Float: {
                return (NBTBase)new NBTTagFloat(((TagFloat)tag).getFloatData());
            }
            case Int_Array: {
                return (NBTBase)new NBTTagIntArray(((TagIntArray)tag).getIntArrayData());
            }
            case Long: {
                return (NBTBase)new NBTTagLong(((TagLong)tag).getLongData());
            }
            case List: {
                final TagList TagList = (TagList)tag;
                final NBTTagList tagList = new NBTTagList();
                for (final TagBase tagInList : TagList.getReadOnlyList()) {
                    tagList.add(compoundToVanillaCompound(tagInList));
                }
                return (NBTBase)tagList;
            }
            case Compound: {
                final TagCompound TagCompound = (TagCompound)tag;
                final NBTTagCompound tagCompound = new NBTTagCompound();
                for (final String name : TagCompound.getCompoundData().keySet()) {
                    tagCompound.set(name, compoundToVanillaCompound(TagCompound.getCompoundData().get(name)));
                }
                return (NBTBase)tagCompound;
            }
            case End: {
                return null;
            }
            default: {
                throw new IllegalArgumentException("Not a valid tag type");
            }
        }
    }
    
    public static TagBase vanillaCompoundToCompound(final NBTBase vanillaTag) {
        switch (vanillaTag.getTypeId()) {
            case 1: {
                return new TagByte(((NBTTagByte)vanillaTag).g());
            }
            case 2: {
                return new TagShort(((NBTTagShort)vanillaTag).f());
            }
            case 3: {
                return new TagInt(((NBTTagInt)vanillaTag).e());
            }
            case 4: {
                return new TagLong(((NBTTagLong)vanillaTag).d());
            }
            case 5: {
                return new TagFloat(((NBTTagFloat)vanillaTag).i());
            }
            case 6: {
                return new TagDouble(((NBTTagDouble)vanillaTag).asDouble());
            }
            case 7: {
                return new TagByteArray(((NBTTagByteArray)vanillaTag).c());
            }
            case 8: {
                return new TagString(((NBTTagString)vanillaTag).c_());
            }
            case 9: {
                final NBTTagList tagList = (NBTTagList)vanillaTag;
                final List compoundList = new ArrayList();
                try {
                    final ArrayList list = (ArrayList)ItemStackNBTConverter.TAG_LIST_LIST.get(tagList);
                    for (final Object aList : list) {
                        compoundList.add(vanillaCompoundToCompound((NBTBase)aList));
                    }
                }
                catch (final IllegalAccessException e) {
                    e.printStackTrace();
                }
                return new TagList(compoundList);
            }
            case 10: {
                final TagCompound compound = new TagCompound();
                final NBTTagCompound tagCompound = (NBTTagCompound)vanillaTag;
                final Set<String> keys = tagCompound.c();
                for (final String tagName : keys) {
                    compound.getCompoundData().put(tagName, vanillaCompoundToCompound(tagCompound.get(tagName)));
                }
                return compound;
            }
            case 11: {
                return new TagIntArray(((NBTTagIntArray)vanillaTag).d());
            }
            default: {
                return null;
            }
        }
    }
    
    static {
        ItemStackNBTConverter.TAG_LIST_LIST = ReflectionUtil.getField(NBTTagList.class, "list");
    }
}
