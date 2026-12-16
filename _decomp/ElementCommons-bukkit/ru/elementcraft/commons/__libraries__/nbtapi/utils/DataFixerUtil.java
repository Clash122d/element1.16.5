// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi.utils;

import ru.elementcraft.commons.__libraries__.nbtapi.NbtApiException;
import ru.elementcraft.commons.__libraries__.nbtapi.NBTContainer;
import ru.elementcraft.commons.__libraries__.nbtapi.NBTReflectionUtil;
import ru.elementcraft.commons.__libraries__.nbtapi.NBTCompound;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteNBT;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import ru.elementcraft.commons.__libraries__.nbtapi.utils.nmsmappings.MojangToMapping;
import ru.elementcraft.commons.__libraries__.nbtapi.utils.nmsmappings.ClassWrapper;
import com.mojang.datafixers.DSL;
import ru.elementcraft.commons.__libraries__.nbtapi.utils.nmsmappings.ReflectionMethod;
import com.mojang.datafixers.DataFixer;

public class DataFixerUtil
{
    public static final int VERSION1_12_2 = 1343;
    public static final int VERSION1_16_5 = 2586;
    public static final int VERSION1_17_1 = 2730;
    public static final int VERSION1_18_2 = 2975;
    public static final int VERSION1_19_2 = 3120;
    public static final int VERSION1_19_4 = 3337;
    public static final int VERSION1_20_1 = 3465;
    public static final int VERSION1_20_2 = 3578;
    public static final int VERSION1_20_4 = 3700;
    public static final int VERSION1_20_5 = 3837;
    public static final int VERSION1_21 = 3953;
    public static final int VERSION1_21_2 = 4080;
    public static final int VERSION1_21_3 = 4189;
    
    public static Object fixUpRawItemData(final Object nbt, final int fromVersion, final int toVersion) throws NoSuchFieldException, SecurityException, IllegalArgumentException, IllegalAccessException {
        final DataFixer dataFixer = (DataFixer)ReflectionMethod.GET_DATAFIXER.run(null, new Object[0]);
        final DSL.TypeReference itemStackReference = (DSL.TypeReference)ClassWrapper.NMS_REFERENCES.getClazz().getField(MojangToMapping.getMapping().get("net.minecraft.util.datafix.fixes.References#ITEM_STACK")).get(null);
        final DynamicOps<Object> nbtOps = (DynamicOps<Object>)ClassWrapper.NMS_NBTOPS.getClazz().getField(MojangToMapping.getMapping().get("net.minecraft.nbt.NbtOps#INSTANCE")).get(null);
        final Dynamic<Object> fixed = dataFixer.update(itemStackReference, new Dynamic<Object>(nbtOps, nbt), fromVersion, toVersion);
        return fixed.getValue();
    }
    
    public static ReadWriteNBT fixUpItemData(final ReadWriteNBT nbt, final int fromVersion, final int toVersion) throws NoSuchFieldException, SecurityException, IllegalArgumentException, IllegalAccessException {
        return new NBTContainer(fixUpRawItemData(NBTReflectionUtil.getToCompount(((NBTCompound)nbt).getCompound(), (NBTCompound)nbt), fromVersion, toVersion));
    }
    
    public static int getCurrentVersion() {
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_21_R3)) {
            return 4189;
        }
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_21_R2)) {
            return 4080;
        }
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_21_R1)) {
            return 3953;
        }
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_20_R4)) {
            return 3837;
        }
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_20_R3)) {
            return 3700;
        }
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_20_R1)) {
            return 3465;
        }
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_19_R3)) {
            return 3337;
        }
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_19_R1)) {
            return 3120;
        }
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_18_R1)) {
            return 2975;
        }
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_17_R1)) {
            return 2730;
        }
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_16_R1)) {
            return 2586;
        }
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_12_R1)) {
            return 1343;
        }
        throw new NbtApiException("Trying to update data *to* a version before 1.12.2? Something is probably going wrong, contact the plugin author.");
    }
}
