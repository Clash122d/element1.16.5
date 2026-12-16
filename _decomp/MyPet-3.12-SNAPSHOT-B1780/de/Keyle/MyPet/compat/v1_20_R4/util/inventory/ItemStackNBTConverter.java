// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R4.util.inventory;

import org.bukkit.craftbukkit.v1_20_R4.CraftRegistry;
import de.Keyle.MyPet.api.util.ReflectionUtil;
import java.util.Set;
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagList;
import de.Keyle.MyPet.util.nbt.TagList;
import net.minecraft.nbt.NBTTagLong;
import de.Keyle.MyPet.util.nbt.TagLong;
import net.minecraft.nbt.NBTTagIntArray;
import de.Keyle.MyPet.util.nbt.TagIntArray;
import net.minecraft.nbt.NBTTagFloat;
import de.Keyle.MyPet.util.nbt.TagFloat;
import net.minecraft.nbt.NBTTagDouble;
import de.Keyle.MyPet.util.nbt.TagDouble;
import net.minecraft.nbt.NBTTagByteArray;
import de.Keyle.MyPet.util.nbt.TagByteArray;
import net.minecraft.nbt.NBTTagByte;
import de.Keyle.MyPet.util.nbt.TagByte;
import net.minecraft.nbt.NBTTagString;
import de.Keyle.MyPet.util.nbt.TagString;
import net.minecraft.nbt.NBTTagShort;
import de.Keyle.MyPet.util.nbt.TagShort;
import net.minecraft.nbt.NBTTagInt;
import de.Keyle.MyPet.util.nbt.TagInt;
import de.Keyle.MyPet.util.nbt.TagType;
import net.minecraft.SharedConstants;
import net.minecraft.util.datafix.fixes.DataConverterTypes;
import net.minecraft.util.datafix.DataConverterRegistry;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Dynamic;
import net.minecraft.nbt.DynamicOpsNBT;
import de.Keyle.MyPet.util.nbt.TagBase;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import org.bukkit.craftbukkit.v1_20_R4.inventory.CraftItemStack;
import de.Keyle.MyPet.util.nbt.TagCompound;
import org.bukkit.inventory.ItemStack;
import net.minecraft.core.IRegistryCustom;
import java.lang.reflect.Field;
import de.Keyle.MyPet.api.util.Compat;

@Compat("v1_20_R4")
public class ItemStackNBTConverter
{
    private static final Field TAG_LIST_LIST;
    public static IRegistryCustom registryAccess;
    
    public static TagCompound itemStackToCompound(final ItemStack itemStack) {
        return itemStackToCompound(CraftItemStack.asNMSCopy(itemStack));
    }
    
    public static TagCompound itemStackToCompound(final net.minecraft.world.item.ItemStack itemStack) {
        return (TagCompound)vanillaCompoundToCompound((NBTBase)itemStackToVanillaCompound(itemStack));
    }
    
    public static NBTTagCompound itemStackToVanillaCompound(final net.minecraft.world.item.ItemStack itemStack) {
        return (NBTTagCompound)itemStack.a((HolderLookup.a)ItemStackNBTConverter.registryAccess);
    }
    
    public static net.minecraft.world.item.ItemStack compoundToItemStack(final TagCompound compound) {
        final NBTTagCompound tagCompound = (NBTTagCompound)compoundToVanillaCompound(compound);
        return vanillaCompoundToItemStack(tagCompound);
    }
    
    public static net.minecraft.world.item.ItemStack vanillaCompoundToItemStack(final NBTTagCompound compoundTag) {
        if (compoundTag.e("tag")) {
            return net.minecraft.world.item.ItemStack.a((HolderLookup.a)ItemStackNBTConverter.registryAccess, convertOldVanillaCompound(compoundTag));
        }
        return net.minecraft.world.item.ItemStack.a((HolderLookup.a)ItemStackNBTConverter.registryAccess, compoundTag);
    }
    
    public static NBTTagCompound convertOldVanillaCompound(final NBTTagCompound oldTag) {
        final Dynamic<NBTBase> dyn = (Dynamic<NBTBase>)new Dynamic((DynamicOps)DynamicOpsNBT.a, (Object)oldTag);
        final Dynamic<NBTBase> updatedDyn = (Dynamic<NBTBase>)DataConverterRegistry.a().update(DataConverterTypes.t, (Dynamic)dyn, 1519, SharedConstants.b().d().c());
        return (NBTTagCompound)updatedDyn.getValue();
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
                    tagCompound.a(name, compoundToVanillaCompound(TagCompound.getCompoundData().get(name)));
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
        switch (vanillaTag.b()) {
            case 1: {
                return new TagByte(((NBTTagByte)vanillaTag).i());
            }
            case 2: {
                return new TagShort(((NBTTagShort)vanillaTag).h());
            }
            case 3: {
                return new TagInt(((NBTTagInt)vanillaTag).g());
            }
            case 4: {
                return new TagLong(((NBTTagLong)vanillaTag).f());
            }
            case 5: {
                return new TagFloat(((NBTTagFloat)vanillaTag).k());
            }
            case 6: {
                return new TagDouble(((NBTTagDouble)vanillaTag).j());
            }
            case 7: {
                return new TagByteArray(((NBTTagByteArray)vanillaTag).e());
            }
            case 8: {
                return new TagString(vanillaTag.s_());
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
                final Set<String> keys = tagCompound.e();
                for (final String tagName : keys) {
                    compound.getCompoundData().put(tagName, vanillaCompoundToCompound(tagCompound.c(tagName)));
                }
                return compound;
            }
            case 11: {
                return new TagIntArray(((NBTTagIntArray)vanillaTag).g());
            }
            default: {
                return null;
            }
        }
    }
    
    static {
        TAG_LIST_LIST = ReflectionUtil.getField(NBTTagList.class, "c");
        ItemStackNBTConverter.registryAccess = CraftRegistry.getMinecraftRegistry();
    }
}
