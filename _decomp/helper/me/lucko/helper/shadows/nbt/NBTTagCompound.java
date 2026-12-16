// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.shadows.nbt;

import me.lucko.shadow.bukkit.PackageVersion;
import me.lucko.shadow.bukkit.Mapping;
import me.lucko.shadow.bukkit.ObfuscatedTarget;
import java.util.Set;
import me.lucko.shadow.ShadowFactory;
import me.lucko.shadow.bukkit.NmsClassTarget;
import me.lucko.shadow.Shadow;

@NmsClassTarget("NBTTagCompound")
public interface NBTTagCompound extends Shadow, NBTBase
{
    default NBTTagCompound create() {
        return ShadowFactory.global().constructShadow(NBTTagCompound.class, new Object[0]);
    }
    
    @ObfuscatedTarget({ @Mapping(value = "c", version = PackageVersion.v1_12_R1), @Mapping(value = "c", version = PackageVersion.v1_8_R3) })
    Set<String> keySet();
    
    @ObfuscatedTarget({ @Mapping(value = "d", version = PackageVersion.v1_12_R1) })
    int size();
    
    @ObfuscatedTarget({ @Mapping(value = "set", version = PackageVersion.v1_12_R1), @Mapping(value = "set", version = PackageVersion.v1_8_R3) })
    void setTag(final String p0, final NBTBase p1);
    
    @ObfuscatedTarget({ @Mapping(value = "remove", version = PackageVersion.v1_12_R1), @Mapping(value = "remove", version = PackageVersion.v1_8_R3) })
    void removeTag(final String p0);
    
    @ObfuscatedTarget({ @Mapping(value = "setByte", version = PackageVersion.v1_12_R1), @Mapping(value = "setByte", version = PackageVersion.v1_8_R3) })
    void setByte(final String p0, final byte p1);
    
    @ObfuscatedTarget({ @Mapping(value = "setShort", version = PackageVersion.v1_12_R1), @Mapping(value = "setShort", version = PackageVersion.v1_8_R3) })
    void setShort(final String p0, final short p1);
    
    @ObfuscatedTarget({ @Mapping(value = "setInt", version = PackageVersion.v1_12_R1), @Mapping(value = "setInt", version = PackageVersion.v1_8_R3) })
    void setInteger(final String p0, final int p1);
    
    @ObfuscatedTarget({ @Mapping(value = "setLong", version = PackageVersion.v1_12_R1), @Mapping(value = "setLong", version = PackageVersion.v1_8_R3) })
    void setLong(final String p0, final long p1);
    
    @ObfuscatedTarget({ @Mapping(value = "setFloat", version = PackageVersion.v1_12_R1), @Mapping(value = "setFloat", version = PackageVersion.v1_8_R3) })
    void setFloat(final String p0, final float p1);
    
    @ObfuscatedTarget({ @Mapping(value = "setDouble", version = PackageVersion.v1_12_R1), @Mapping(value = "setDouble", version = PackageVersion.v1_8_R3) })
    void setDouble(final String p0, final double p1);
    
    @ObfuscatedTarget({ @Mapping(value = "setString", version = PackageVersion.v1_12_R1), @Mapping(value = "setString", version = PackageVersion.v1_8_R3) })
    void setString(final String p0, final String p1);
    
    @ObfuscatedTarget({ @Mapping(value = "setByteArray", version = PackageVersion.v1_12_R1), @Mapping(value = "setByteArray", version = PackageVersion.v1_8_R3) })
    void setByteArray(final String p0, final byte[] p1);
    
    @ObfuscatedTarget({ @Mapping(value = "setIntArray", version = PackageVersion.v1_12_R1), @Mapping(value = "setIntArray", version = PackageVersion.v1_8_R3) })
    void setIntArray(final String p0, final int[] p1);
    
    @ObfuscatedTarget({ @Mapping(value = "setBoolean", version = PackageVersion.v1_12_R1), @Mapping(value = "setBoolean", version = PackageVersion.v1_8_R3) })
    void setBoolean(final String p0, final boolean p1);
    
    @ObfuscatedTarget({ @Mapping(value = "get", version = PackageVersion.v1_12_R1), @Mapping(value = "get", version = PackageVersion.v1_8_R3) })
    NBTBase getTag(final String p0);
    
    @ObfuscatedTarget({ @Mapping(value = "d", version = PackageVersion.v1_12_R1), @Mapping(value = "b", version = PackageVersion.v1_8_R3) })
    byte getTagId(final String p0);
    
    @ObfuscatedTarget({ @Mapping(value = "hasKey", version = PackageVersion.v1_12_R1), @Mapping(value = "hasKey", version = PackageVersion.v1_8_R3) })
    boolean hasKey(final String p0);
    
    @ObfuscatedTarget({ @Mapping(value = "hasKeyOfType", version = PackageVersion.v1_12_R1), @Mapping(value = "hasKeyOfType", version = PackageVersion.v1_8_R3) })
    boolean hasKey(final String p0, final int p1);
    
    @ObfuscatedTarget({ @Mapping(value = "getByte", version = PackageVersion.v1_12_R1), @Mapping(value = "getByte", version = PackageVersion.v1_8_R3) })
    byte getByte(final String p0);
    
    @ObfuscatedTarget({ @Mapping(value = "getShort", version = PackageVersion.v1_12_R1), @Mapping(value = "getShort", version = PackageVersion.v1_8_R3) })
    short getShort(final String p0);
    
    @ObfuscatedTarget({ @Mapping(value = "getInt", version = PackageVersion.v1_12_R1), @Mapping(value = "getInt", version = PackageVersion.v1_8_R3) })
    int getInteger(final String p0);
    
    @ObfuscatedTarget({ @Mapping(value = "getLong", version = PackageVersion.v1_12_R1), @Mapping(value = "getLong", version = PackageVersion.v1_8_R3) })
    long getLong(final String p0);
    
    @ObfuscatedTarget({ @Mapping(value = "getFloat", version = PackageVersion.v1_12_R1), @Mapping(value = "getFloat", version = PackageVersion.v1_8_R3) })
    float getFloat(final String p0);
    
    @ObfuscatedTarget({ @Mapping(value = "getDouble", version = PackageVersion.v1_12_R1), @Mapping(value = "getDouble", version = PackageVersion.v1_8_R3) })
    double getDouble(final String p0);
    
    @ObfuscatedTarget({ @Mapping(value = "getString", version = PackageVersion.v1_12_R1), @Mapping(value = "getString", version = PackageVersion.v1_8_R3) })
    String getString(final String p0);
    
    @ObfuscatedTarget({ @Mapping(value = "getByteArray", version = PackageVersion.v1_12_R1), @Mapping(value = "getByteArray", version = PackageVersion.v1_8_R3) })
    byte[] getByteArray(final String p0);
    
    @ObfuscatedTarget({ @Mapping(value = "getIntArray", version = PackageVersion.v1_12_R1), @Mapping(value = "getIntArray", version = PackageVersion.v1_8_R3) })
    int[] getIntArray(final String p0);
    
    @ObfuscatedTarget({ @Mapping(value = "getCompound", version = PackageVersion.v1_12_R1), @Mapping(value = "getCompound", version = PackageVersion.v1_8_R3) })
    NBTTagCompound getCompoundTag(final String p0);
    
    @ObfuscatedTarget({ @Mapping(value = "getList", version = PackageVersion.v1_12_R1), @Mapping(value = "getList", version = PackageVersion.v1_8_R3) })
    NBTTagList getTagList(final String p0, final int p1);
    
    @ObfuscatedTarget({ @Mapping(value = "getBoolean", version = PackageVersion.v1_12_R1), @Mapping(value = "getBoolean", version = PackageVersion.v1_8_R3) })
    boolean getBoolean(final String p0);
    
    @ObfuscatedTarget({ @Mapping(value = "a", version = PackageVersion.v1_12_R1), @Mapping(value = "a", version = PackageVersion.v1_8_R3) })
    void merge(final NBTTagCompound p0);
}
