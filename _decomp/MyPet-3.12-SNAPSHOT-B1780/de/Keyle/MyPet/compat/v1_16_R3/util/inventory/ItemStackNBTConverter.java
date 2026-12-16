// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.util.inventory;

import de.Keyle.MyPet.api.util.ReflectionUtil;
import java.util.Set;
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.server.v1_16_R3.NBTTagList;
import de.Keyle.MyPet.util.nbt.TagList;
import net.minecraft.server.v1_16_R3.NBTTagLong;
import de.Keyle.MyPet.util.nbt.TagLong;
import net.minecraft.server.v1_16_R3.NBTTagIntArray;
import de.Keyle.MyPet.util.nbt.TagIntArray;
import net.minecraft.server.v1_16_R3.NBTTagFloat;
import de.Keyle.MyPet.util.nbt.TagFloat;
import net.minecraft.server.v1_16_R3.NBTTagDouble;
import de.Keyle.MyPet.util.nbt.TagDouble;
import net.minecraft.server.v1_16_R3.NBTTagByteArray;
import de.Keyle.MyPet.util.nbt.TagByteArray;
import net.minecraft.server.v1_16_R3.NBTTagByte;
import de.Keyle.MyPet.util.nbt.TagByte;
import net.minecraft.server.v1_16_R3.NBTTagString;
import de.Keyle.MyPet.util.nbt.TagString;
import net.minecraft.server.v1_16_R3.NBTTagShort;
import de.Keyle.MyPet.util.nbt.TagShort;
import net.minecraft.server.v1_16_R3.NBTTagInt;
import de.Keyle.MyPet.util.nbt.TagInt;
import de.Keyle.MyPet.util.nbt.TagType;
import de.Keyle.MyPet.util.nbt.TagBase;
import net.minecraft.server.v1_16_R3.NBTBase;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftItemStack;
import de.Keyle.MyPet.util.nbt.TagCompound;
import org.bukkit.inventory.ItemStack;
import java.lang.reflect.Field;
import de.Keyle.MyPet.api.util.Compat;

@Compat("v1_16_R3")
public class ItemStackNBTConverter
{
    private static final Field TAG_LIST_LIST;
    
    public static TagCompound itemStackToCompound(final ItemStack itemStack) {
        return itemStackToCompound(CraftItemStack.asNMSCopy(itemStack));
    }
    
    public static TagCompound itemStackToCompound(final net.minecraft.server.v1_16_R3.ItemStack itemStack) {
        final NBTTagCompound tagCompound = new NBTTagCompound();
        itemStack.save(tagCompound);
        return (TagCompound)vanillaCompoundToCompound((NBTBase)tagCompound);
    }
    
    public static net.minecraft.server.v1_16_R3.ItemStack compoundToItemStack(final TagCompound compound) {
        final NBTTagCompound tagCompound = (NBTTagCompound)compoundToVanillaCompound(compound);
        return net.minecraft.server.v1_16_R3.ItemStack.a(tagCompound);
    }
    
    public static NBTBase compoundToVanillaCompound(final TagBase tag) {
        switch (TagType.getTypeById(tag.getTagTypeId())) {
            case Int: {
                return (NBTBase)NBTTagInt.a(((TagInt)tag).getIntData());
            }
            case Short: {
                return (NBTBase)NBTTagShort.a(((TagShort)tag).getShortData());
            }
            case String: {
                return (NBTBase)NBTTagString.a(((TagString)tag).getStringData());
            }
            case Byte: {
                return (NBTBase)NBTTagByte.a(((TagByte)tag).getByteData());
            }
            case Byte_Array: {
                return (NBTBase)new NBTTagByteArray(((TagByteArray)tag).getByteArrayData());
            }
            case Double: {
                return (NBTBase)NBTTagDouble.a(((TagDouble)tag).getDoubleData());
            }
            case Float: {
                return (NBTBase)NBTTagFloat.a(((TagFloat)tag).getFloatData());
            }
            case Int_Array: {
                return (NBTBase)new NBTTagIntArray(((TagIntArray)tag).getIntArrayData());
            }
            case Long: {
                return (NBTBase)NBTTagLong.a(((TagLong)tag).getLongData());
            }
            case List: {
                final TagList TagList = (TagList)tag;
                final NBTTagList tagList = new NBTTagList();
                for (final TagBase tagInList : TagList.getReadOnlyList()) {
                    tagList.add((Object)compoundToVanillaCompound(tagInList));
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
                return new TagByte(((NBTTagByte)vanillaTag).asByte());
            }
            case 2: {
                return new TagShort(((NBTTagShort)vanillaTag).asShort());
            }
            case 3: {
                return new TagInt(((NBTTagInt)vanillaTag).asInt());
            }
            case 4: {
                return new TagLong(((NBTTagLong)vanillaTag).asLong());
            }
            case 5: {
                return new TagFloat(((NBTTagFloat)vanillaTag).asFloat());
            }
            case 6: {
                return new TagDouble(((NBTTagDouble)vanillaTag).asDouble());
            }
            case 7: {
                return new TagByteArray(((NBTTagByteArray)vanillaTag).getBytes());
            }
            case 8: {
                return new TagString(vanillaTag.asString());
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
                final Set<String> keys = tagCompound.getKeys();
                for (final String tagName : keys) {
                    compound.getCompoundData().put(tagName, vanillaCompoundToCompound(tagCompound.get(tagName)));
                }
                return compound;
            }
            case 11: {
                return new TagIntArray(((NBTTagIntArray)vanillaTag).getInts());
            }
            default: {
                return null;
            }
        }
    }
    
    static {
        TAG_LIST_LIST = ReflectionUtil.getField(NBTTagList.class, "list");
    }
}
