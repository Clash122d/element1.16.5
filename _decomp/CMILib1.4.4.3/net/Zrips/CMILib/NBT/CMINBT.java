// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.NBT;

import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.MojangsonParser;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import net.Zrips.CMILib.Entities.CMIEntityType;
import net.Zrips.CMILib.Items.CMIMaterial;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.meta.ItemMeta;
import net.Zrips.CMILib.CMILib;
import java.util.HashSet;
import java.util.Set;
import java.lang.reflect.InvocationTargetException;
import net.Zrips.CMILib.Version.Version;
import java.util.List;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import org.bukkit.entity.Entity;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;
import java.lang.reflect.Method;

public class CMINBT
{
    private static Class<?> NBTBase;
    private static Class<?> NBTTagString;
    private static Class<?> nbtTagCompound;
    private static Class<?> nbtTagList;
    private static Method met_getInt;
    private static Method met_getByte;
    private static Method met_getLong;
    private static Method met_getBoolean;
    private static Method met_getFloat;
    private static Method met_getDouble;
    private static Method met_getByteArray;
    private static Method met_getIntArray;
    private static Method met_getLongArray;
    private static Method met_getList;
    private static Method met_get;
    private static Method met_remove;
    private static Method met_getShort;
    private static Method met_getString;
    private static Method met_getCompound;
    private static Method met_toString;
    private static Method met_setBoolean;
    private static Method met_setDouble;
    private static Method met_setByte;
    private static Method met_setShort;
    private static Method met_setString;
    private static Method met_setInt;
    private static Method met_setLong;
    private static Method met_setIntArray;
    private static Method met_setByteArray;
    private static Method met_setLongArray;
    private static Method met_set;
    private static Method met_add;
    private static Method met_tagStringValueOf;
    private static Class<?> CraftItemStack;
    private static Class<?> IStack;
    private static Class<?> CraftEntity;
    private static Class<?> MojangsonParser;
    private static String getTagName;
    private static String setTagName;
    private static String getStringName;
    private static String getIntName;
    private static String getByteName;
    private static String getLongName;
    private static String getBooleanName;
    private static String getFloatName;
    private static String getShortName;
    private static String getDoubleName;
    private static String getListName;
    private static String getByteArrayName;
    private static String getIntArrayName;
    private static String getLongArrayName;
    private static String listGetName;
    private static String setBooleanName;
    private static String setByteName;
    private static String setShortName;
    private static String setStringName;
    private static String setIntName;
    private static String setLongName;
    private static String setDoubleName;
    private static String setIntArrayName;
    private static String setByteArrayName;
    private static String setLongArrayName;
    private static String setName;
    private static String getName;
    private static String removeName;
    private static String getCompoundName;
    private static String asStringName;
    private static String saveName;
    private static String parseName;
    private static String itemSaveName;
    private static String hasKeyName;
    private static String getKeysName;
    private static String getTypeIdName;
    private static String listAddMethod;
    Object tag;
    Object object;
    private nmbtType type;
    
    public CMINBT(final Object nbtTagCompound) {
        this.tag = nbtTagCompound;
        this.type = nmbtType.custom;
    }
    
    public CMINBT(final ItemStack item) {
        this.object = item;
        this.tag = getNbt(item);
        this.type = nmbtType.item;
    }
    
    public CMINBT(final Block block) {
        this.tag = getNbt(block);
        this.object = block;
        this.type = nmbtType.block;
    }
    
    public CMINBT(final Entity entity) {
        this.tag = getNbt(entity);
        this.object = entity;
        this.type = nmbtType.entity;
    }
    
    public Integer getInt(final String path) {
        if (!this.hasNBT(path)) {
            return null;
        }
        try {
            if (this.tag != null && path.contains(".")) {
                final List<String> keys = new ArrayList<String>();
                keys.addAll(Arrays.asList(path.split("\\.")));
                try {
                    Object nbtbase = CMINBT.met_get.invoke(this.tag, keys.get(0));
                    int i = 1;
                    while (i < keys.size()) {
                        if (i + 1 < keys.size()) {
                            nbtbase = CMINBT.met_get.invoke(nbtbase, keys.get(i));
                            ++i;
                        }
                        else {
                            if (nbtbase == null) {
                                return (Integer)CMINBT.met_getInt.invoke(this.tag, path);
                            }
                            return (Integer)CMINBT.met_getString.invoke(nbtbase, keys.get(i));
                        }
                    }
                }
                catch (final Throwable t) {}
            }
            return (Integer)CMINBT.met_getInt.invoke(this.tag, path);
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    public Byte getByte(final String path) {
        if (!this.hasNBT(path)) {
            return null;
        }
        try {
            return (Byte)CMINBT.met_getByte.invoke(this.tag, path);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public Long getLong(final String path) {
        if (!this.hasNBT(path)) {
            return null;
        }
        try {
            return (Long)CMINBT.met_getLong.invoke(this.tag, path);
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    public Boolean getBoolean(final String path) {
        if (!this.hasNBT(path)) {
            return null;
        }
        try {
            return (Boolean)CMINBT.met_getBoolean.invoke(this.tag, path);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public float getFloat(final String path) {
        if (!this.hasNBT(path)) {
            return 0.0f;
        }
        try {
            return (float)CMINBT.met_getFloat.invoke(this.tag, path);
        }
        catch (final Exception ex) {
            return 0.0f;
        }
    }
    
    public Short getShort(final String path) {
        if (this.tag == null) {
            return null;
        }
        try {
            return (Short)CMINBT.met_getShort.invoke(this.tag, path);
        }
        catch (final Exception e) {
            return null;
        }
    }
    
    public double getDouble(final String path) {
        if (!this.hasNBT(path)) {
            return 0.0;
        }
        try {
            return (double)CMINBT.met_getDouble.invoke(this.tag, path);
        }
        catch (final Exception ex) {
            return 0.0;
        }
    }
    
    public byte[] getByteArray(final String path) {
        if (!this.hasNBT(path)) {
            return new byte[0];
        }
        try {
            return (byte[])CMINBT.met_getByteArray.invoke(this.tag, path);
        }
        catch (final Exception ex) {
            return new byte[0];
        }
    }
    
    public int[] getIntArray(final String path) {
        if (!this.hasNBT(path)) {
            return new int[0];
        }
        try {
            return (int[])CMINBT.met_getIntArray.invoke(this.tag, path);
        }
        catch (final Exception ex) {
            return new int[0];
        }
    }
    
    public long[] getLongArray(final String path) {
        if (!this.hasNBT(path)) {
            return new long[0];
        }
        if (!Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
            return new long[0];
        }
        try {
            return (long[])CMINBT.met_getLongArray.invoke(this.tag, path);
        }
        catch (final Exception ex) {
            return new long[0];
        }
    }
    
    public String getString(final String path) {
        if (this.tag == null) {
            return null;
        }
        if (!this.hasNBT(path)) {
            return null;
        }
        try {
            if (this.tag != null && path.contains(".")) {
                final List<String> keys = new ArrayList<String>();
                keys.addAll(Arrays.asList(path.split("\\.")));
                try {
                    Object nbtbase = CMINBT.met_get.invoke(this.tag, keys.get(0));
                    int i = 1;
                    while (i < keys.size()) {
                        if (i + 1 < keys.size()) {
                            nbtbase = CMINBT.met_get.invoke(nbtbase, keys.get(i));
                            ++i;
                        }
                        else {
                            if (nbtbase == null) {
                                return (String)CMINBT.met_getString.invoke(this.tag, path);
                            }
                            return (String)CMINBT.met_getString.invoke(nbtbase, keys.get(i));
                        }
                    }
                }
                catch (final Throwable t) {}
            }
            return (String)CMINBT.met_getString.invoke(this.tag, path);
        }
        catch (final Exception e) {
            return null;
        }
    }
    
    public List<String> getList(final String path) {
        return this.getList(path, -1);
    }
    
    public List<String> getList(String path, final int type) {
        if (this.tag == null) {
            return null;
        }
        if (!this.hasNBT(path)) {
            return null;
        }
        final List<String> list = new ArrayList<String>();
        try {
            Object t = this.tag;
            if (t != null && path.contains(".")) {
                final List<String> keys = new ArrayList<String>();
                keys.addAll(Arrays.asList(path.split("\\.")));
                try {
                    Object nbtbase = CMINBT.met_get.invoke(t, keys.get(0));
                    for (int i = 1; i < keys.size(); ++i) {
                        if (i + 1 >= keys.size()) {
                            t = nbtbase;
                            path = keys.get(i);
                            break;
                        }
                        nbtbase = CMINBT.met_get.invoke(nbtbase, keys.get(i));
                    }
                }
                catch (final Throwable t2) {}
            }
            if (t == null) {
                return list;
            }
            Object ls = CMINBT.met_getList.invoke(t, path, (type < 0) ? 8 : type);
            int size = (int)ls.getClass().getMethod("size", (Class<?>[])new Class[0]).invoke(ls, new Object[0]);
            if (size == 0 && type < 0) {
                ls = CMINBT.met_getList.invoke(t, path, (type < 0) ? 10 : 8);
                size = (int)ls.getClass().getMethod("size", (Class<?>[])new Class[0]).invoke(ls, new Object[0]);
            }
            Method method = ls.getClass().getMethod(CMINBT.listGetName, Integer.TYPE);
            if (Version.isCurrentEqualOrLower(Version.v1_12_R1)) {
                method = ls.getClass().getMethod("getString", Integer.TYPE);
                for (int j = 0; j < size; ++j) {
                    final Object ress = method.invoke(ls, j);
                    final String line = (String)ress;
                    list.add(line);
                }
            }
            else {
                for (int j = 0; j < size; ++j) {
                    if (Version.isCurrentEqualOrHigher(Version.v1_20_R2)) {
                        list.add(method.invoke(ls, j).toString());
                    }
                    else {
                        list.add(CMINBT.met_toString.invoke(method.invoke(ls, j), new Object[0]).toString());
                    }
                }
            }
            return list;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public Object getObjectList(String path, final int type) {
        if (this.tag == null) {
            return null;
        }
        if (!this.hasNBT(path)) {
            return null;
        }
        try {
            Object t = this.tag;
            if (t != null && path.contains(".")) {
                final List<String> keys = new ArrayList<String>();
                keys.addAll(Arrays.asList(path.split("\\.")));
                try {
                    Object nbtbase = CMINBT.met_get.invoke(t, keys.get(0));
                    for (int i = 1; i < keys.size(); ++i) {
                        if (i + 1 >= keys.size()) {
                            t = nbtbase;
                            path = keys.get(i);
                            break;
                        }
                        nbtbase = CMINBT.met_get.invoke(nbtbase, keys.get(i));
                    }
                }
                catch (final Throwable t2) {}
            }
            if (t == null) {
                return null;
            }
            Object ls = CMINBT.met_getList.invoke(t, path, (type < 0) ? 8 : type);
            int size = (int)ls.getClass().getMethod("size", (Class<?>[])new Class[0]).invoke(ls, new Object[0]);
            if (size == 0 && type < 0) {
                ls = CMINBT.met_getList.invoke(t, path, 10);
                size = (int)ls.getClass().getMethod("size", (Class<?>[])new Class[0]).invoke(ls, new Object[0]);
            }
            return ls;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public Object setBoolean(final String path, final Boolean value) {
        switch (this.type) {
            case block: {}
            case item: {
                try {
                    if (value == null) {
                        CMINBT.met_remove.invoke(this.tag, path);
                    }
                    else {
                        CMINBT.met_setBoolean.invoke(this.tag, path, value);
                    }
                    return setTag((ItemStack)this.object, this.tag);
                }
                catch (final Throwable e) {
                    if (Version.isCurrentEqualOrHigher(Version.v1_7_R4)) {
                        e.printStackTrace();
                    }
                    return this.object;
                }
                break;
            }
        }
        return this.object;
    }
    
    public Object setByte(final String path, final Byte value) {
        switch (this.type) {
            case block: {}
            case item: {
                try {
                    if (value == null) {
                        CMINBT.met_remove.invoke(this.tag, path);
                    }
                    else {
                        CMINBT.met_setByte.invoke(this.tag, path, value);
                    }
                    return setTag((ItemStack)this.object, this.tag);
                }
                catch (final Throwable e) {
                    if (Version.isCurrentEqualOrHigher(Version.v1_7_R4)) {
                        e.printStackTrace();
                    }
                    return this.object;
                }
                break;
            }
        }
        return this.object;
    }
    
    public Object setShort(final String path, final Short value) {
        switch (this.type) {
            case block: {}
            case item: {
                try {
                    if (value == null) {
                        CMINBT.met_remove.invoke(this.tag, path);
                    }
                    else {
                        CMINBT.met_setShort.invoke(this.tag, path, value);
                    }
                    return setTag((ItemStack)this.object, this.tag);
                }
                catch (final Throwable e) {
                    if (Version.isCurrentEqualOrHigher(Version.v1_7_R4)) {
                        e.printStackTrace();
                    }
                    return this.object;
                }
                break;
            }
        }
        return this.object;
    }
    
    public Object setStringList(final String path, final List<String> value) {
        try {
            Object nbtbase = this.tag;
            String realPath = path;
            if (this.tag != null && path.contains(".")) {
                final List<String> keys = new ArrayList<String>();
                keys.addAll(Arrays.asList(path.split("\\.")));
                try {
                    nbtbase = CMINBT.met_get.invoke(this.tag, keys.get(0));
                    for (int i = 1; i < keys.size(); ++i) {
                        if (i + 1 >= keys.size()) {
                            realPath = keys.get(i);
                            break;
                        }
                        nbtbase = CMINBT.met_get.invoke(nbtbase, keys.get(i));
                    }
                }
                catch (final Throwable t) {}
            }
            if (value == null) {
                CMINBT.met_remove.invoke(nbtbase, realPath);
            }
            else {
                final Object tagList = CMINBT.nbtTagList.newInstance();
                for (int i = 0; i < value.size(); ++i) {
                    try {
                        addToList(tagList, i, CMINBT.met_tagStringValueOf.invoke(null, value.get(i)));
                    }
                    catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                        e.printStackTrace();
                    }
                }
                CMINBT.met_set.invoke(nbtbase, realPath, tagList);
            }
        }
        catch (final Throwable e2) {
            return this.object;
        }
        switch (this.type) {
            case custom: {
                return this.tag;
            }
            case block: {}
            case item: {
                return setTag((ItemStack)this.object, this.tag);
            }
        }
        return this.object;
    }
    
    public Object setString(final String path, final String value) {
        try {
            Object nbtbase = this.tag;
            String realPath = path;
            if (this.tag != null && path.contains(".")) {
                final List<String> keys = new ArrayList<String>();
                keys.addAll(Arrays.asList(path.split("\\.")));
                try {
                    nbtbase = CMINBT.met_get.invoke(this.tag, keys.get(0));
                    for (int i = 1; i < keys.size(); ++i) {
                        if (i + 1 >= keys.size()) {
                            realPath = keys.get(i);
                            break;
                        }
                        nbtbase = CMINBT.met_get.invoke(nbtbase, keys.get(i));
                    }
                }
                catch (final Throwable t) {}
            }
            if (value == null) {
                CMINBT.met_remove.invoke(nbtbase, realPath);
            }
            else {
                CMINBT.met_setString.invoke(nbtbase, realPath, value);
            }
        }
        catch (final Throwable e) {
            return this.object;
        }
        switch (this.type) {
            case custom: {
                return this.tag;
            }
            case block: {}
            case item: {
                return setTag((ItemStack)this.object, this.tag);
            }
        }
        return this.object;
    }
    
    public Object setInt(final String path, final Integer value) {
        try {
            if (value == null) {
                CMINBT.met_remove.invoke(this.tag, path);
            }
            else {
                CMINBT.met_setInt.invoke(this.tag, path, value);
            }
        }
        catch (final Throwable e) {
            if (Version.isCurrentEqualOrHigher(Version.v1_7_R4)) {
                e.printStackTrace();
            }
            return this.object;
        }
        switch (this.type) {
            case custom: {
                return this.tag;
            }
            case block: {}
            case item: {
                return setTag((ItemStack)this.object, this.tag);
            }
        }
        return this.object;
    }
    
    public Object setIntArray(final String path, final int[] value) {
        try {
            if (value == null) {
                CMINBT.met_remove.invoke(this.tag, path);
            }
            else {
                CMINBT.met_setIntArray.invoke(this.tag, path, value);
            }
        }
        catch (final Throwable e) {
            if (Version.isCurrentEqualOrHigher(Version.v1_7_R4)) {
                e.printStackTrace();
            }
            return this.object;
        }
        switch (this.type) {
            case custom: {
                return this.tag;
            }
            case block: {}
            case item: {
                return setTag((ItemStack)this.object, this.tag);
            }
        }
        return this.object;
    }
    
    public Object setByteArray(final String path, final byte[] value) {
        try {
            if (value == null) {
                CMINBT.met_remove.invoke(this.tag, path);
            }
            else {
                CMINBT.met_setByteArray.invoke(this.tag, path, value);
            }
        }
        catch (final Throwable e) {
            if (Version.isCurrentEqualOrHigher(Version.v1_7_R4)) {
                e.printStackTrace();
            }
            return this.object;
        }
        switch (this.type) {
            case custom: {
                return this.tag;
            }
            case block: {}
            case item: {
                return setTag((ItemStack)this.object, this.tag);
            }
        }
        return this.object;
    }
    
    public Object setLongArray(final String path, final long[] value) {
        try {
            if (value == null) {
                CMINBT.met_remove.invoke(this.tag, path);
            }
            else {
                CMINBT.met_setLongArray.invoke(this.tag, path, value);
            }
        }
        catch (final Throwable e) {
            if (Version.isCurrentEqualOrHigher(Version.v1_7_R4)) {
                e.printStackTrace();
            }
            return this.object;
        }
        switch (this.type) {
            case custom: {
                return this.tag;
            }
            case block: {}
            case item: {
                return setTag((ItemStack)this.object, this.tag);
            }
        }
        return this.object;
    }
    
    public Object setLong(final String path, final Long value) {
        switch (this.type) {
            case custom: {
                try {
                    if (value == null) {
                        CMINBT.met_remove.invoke(this.tag, path, value);
                    }
                    else {
                        CMINBT.met_setLong.invoke(this.tag, path, value);
                    }
                    return this.tag;
                }
                catch (final Throwable e) {
                    if (Version.isCurrentEqualOrHigher(Version.v1_7_R4)) {
                        e.printStackTrace();
                    }
                    return this.object;
                }
            }
            case block: {}
            case item: {
                try {
                    if (value == null) {
                        CMINBT.met_remove.invoke(this.tag, path, value);
                    }
                    else {
                        CMINBT.met_setLong.invoke(this.tag, path, value);
                    }
                    return setTag((ItemStack)this.object, this.tag);
                }
                catch (final Throwable e) {
                    if (Version.isCurrentEqualOrHigher(Version.v1_7_R4)) {
                        e.printStackTrace();
                    }
                    return this.object;
                }
                break;
            }
        }
        return this.object;
    }
    
    public Object setDouble(final String path, final Double value) {
        try {
            if (value == null) {
                CMINBT.met_remove.invoke(this.tag, path, value);
            }
            else {
                CMINBT.met_setDouble.invoke(this.tag, path, value);
            }
        }
        catch (final Throwable e) {
            if (Version.isCurrentEqualOrHigher(Version.v1_7_R4)) {
                e.printStackTrace();
            }
            return this.object;
        }
        switch (this.type) {
            case custom: {
                return this.tag;
            }
            case block: {}
            case item: {
                return setTag((ItemStack)this.object, this.tag);
            }
        }
        return this.object;
    }
    
    public Object remove(final String path) {
        try {
            CMINBT.met_remove.invoke(this.tag, path);
        }
        catch (final Throwable e) {
            if (Version.isCurrentEqualOrHigher(Version.v1_7_R4)) {
                e.printStackTrace();
            }
            return this.object;
        }
        switch (this.type) {
            case entity:
            case custom: {
                return this.tag;
            }
            case item: {
                return setTag((ItemStack)this.object, this.tag);
            }
        }
        return this.object;
    }
    
    public Object set(final String path, final Object nbtbase) {
        try {
            CMINBT.met_set.invoke(this.tag, path, nbtbase);
        }
        catch (final Throwable e) {
            if (Version.isCurrentEqualOrHigher(Version.v1_7_R4)) {
                e.printStackTrace();
            }
        }
        switch (this.type) {
            case block: {}
            case custom: {
                return this.tag;
            }
            case item: {
                return setTag((ItemStack)this.object, this.tag);
            }
        }
        return this.object;
    }
    
    public boolean hasNBT() {
        return this.tag != null;
    }
    
    public boolean hasNBT(final String key) {
        if (this.tag != null && key.contains(".")) {
            final List<String> keys = new ArrayList<String>();
            keys.addAll(Arrays.asList(key.split("\\.")));
            try {
                Object nbtbase = CMINBT.met_get.invoke(this.tag, keys.get(0));
                if (nbtbase == null) {
                    return false;
                }
                int i = 1;
                while (i < keys.size()) {
                    if (i + 1 < keys.size()) {
                        nbtbase = CMINBT.met_get.invoke(nbtbase, keys.get(i));
                        ++i;
                    }
                    else {
                        if (nbtbase == null) {
                            return (boolean)this.tag.getClass().getMethod(CMINBT.hasKeyName, String.class).invoke(this.tag, key);
                        }
                        return (boolean)nbtbase.getClass().getMethod(CMINBT.hasKeyName, String.class).invoke(nbtbase, keys.get(i));
                    }
                }
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            return false;
        }
        try {
            return this.tag != null && (boolean)this.tag.getClass().getMethod(CMINBT.hasKeyName, String.class).invoke(this.tag, key);
        }
        catch (final Throwable e2) {
            e2.printStackTrace();
            return false;
        }
    }
    
    public Object getNbt() {
        return this.tag;
    }
    
    public Set<String> getKeys() {
        Set<String> keys = new HashSet<String>();
        if (!this.hasNBT()) {
            return keys;
        }
        try {
            keys = (Set)this.getNbt().getClass().getMethod(CMINBT.getKeysName, (Class<?>[])new Class[0]).invoke(this.getNbt(), new Object[0]);
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
        return keys;
    }
    
    public Object get(final String path) {
        try {
            return CMINBT.met_get.invoke(this.getNbt(), path);
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public Object getCompound(final String path) {
        try {
            return CMINBT.met_getCompound.invoke(this.getNbt(), path);
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public byte getTypeId() {
        try {
            return (byte)this.getNbt().getClass().getMethod(CMINBT.getTypeIdName, (Class<?>[])new Class[0]).invoke(this.getNbt(), new Object[0]);
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    public static ItemStack setTag(final ItemStack item, final Object tag) {
        try {
            final Object nmsStack = asNMSCopy(item);
            if (nmsStack == null) {
                return null;
            }
            nmsStack.getClass().getMethod(CMINBT.setTagName, CMINBT.nbtTagCompound).invoke(nmsStack, tag);
            return (ItemStack)asBukkitCopy(nmsStack);
        }
        catch (final Throwable e) {
            if (Version.isCurrentEqualOrHigher(Version.v1_7_R4)) {
                e.printStackTrace();
            }
            return item;
        }
    }
    
    public static Object getNbt(final Entity entity) {
        if (entity == null) {
            return null;
        }
        try {
            Object tag = CMINBT.nbtTagCompound.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            final Object nmsStack = getEntityHandle(entity);
            final Method methTag = nmsStack.getClass().getMethod(CMINBT.saveName, CMINBT.nbtTagCompound);
            tag = methTag.invoke(nmsStack, tag);
            return tag;
        }
        catch (final Exception e) {
            return null;
        }
    }
    
    public static Object getNbt(final ItemStack item) {
        if (item == null) {
            return null;
        }
        try {
            final Object nmsStack = asNMSCopy(item);
            if (nmsStack == null) {
                return null;
            }
            final Method methTag = nmsStack.getClass().getMethod(CMINBT.getTagName, (Class<?>[])new Class[0]);
            Object tag = methTag.invoke(nmsStack, new Object[0]);
            if (tag == null) {
                tag = CMINBT.nbtTagCompound.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            }
            return tag;
        }
        catch (final Exception e) {
            return null;
        }
    }
    
    public static Object getNbt(final Block block) {
        if (block == null) {
            return false;
        }
        try {
            final Object tile = CMILib.getInstance().getReflectionManager().getTileEntityAt(block.getLocation());
            String ff = "d";
            switch (Version.getCurrent()) {
                case v1_7_R4:
                case v1_8_R1:
                case v1_8_R3:
                case v1_8_R2:
                case v1_9_R1:
                case v1_9_R2:
                case v1_10_R1:
                case v1_11_R1:
                case v1_12_R1: {
                    ff = "d";
                    break;
                }
                case v1_13_R1:
                case v1_13_R2: {
                    ff = "aa_";
                    break;
                }
                case v1_14_R1:
                case v1_15_R1: {
                    ff = "b";
                    break;
                }
                case v1_17_R1:
                case v1_18_R1: {
                    ff = "Z_";
                    break;
                }
                case v1_18_R2: {
                    ff = "aa_";
                    break;
                }
                case v1_19_R1: {
                    if (Version.isCurrentSubEqual(0)) {
                        ff = "ab_";
                        break;
                    }
                    ff = "aa_";
                    break;
                }
                case v1_19_R2: {
                    ff = "ad_";
                    break;
                }
                case v1_19_R3: {
                    ff = "aq_";
                    break;
                }
                case v1_20_R1: {
                    ff = "ao_";
                    break;
                }
                case v1_20_R2: {
                    ff = "as_";
                    break;
                }
                default: {
                    ff = "ax_";
                    break;
                }
            }
            if (tile == null) {
                return null;
            }
            final Method methTag = tile.getClass().getMethod(ff, (Class<?>[])new Class[0]);
            final Object tag = methTag.invoke(tile, new Object[0]);
            return tag;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    private static Class<?> getBukkitClass(final String nmsClassString) {
        try {
            return Class.forName("org.bukkit.craftbukkit." + Version.getCurrent().toString() + "." + nmsClassString);
        }
        catch (final ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    private static Class<?> getMinecraftClass(final String nmsClassString) {
        try {
            return Class.forName("net.minecraft.server." + Version.getCurrent().toString() + "." + nmsClassString);
        }
        catch (final ClassNotFoundException ex) {
            return null;
        }
    }
    
    public static Object asNMSCopy(final ItemStack item) {
        try {
            final Method meth = CMINBT.CraftItemStack.getMethod("asNMSCopy", ItemStack.class);
            return meth.invoke(CMINBT.CraftItemStack, item);
        }
        catch (final Exception e) {
            return null;
        }
    }
    
    public static Object asBukkitCopy(final Object item) {
        try {
            final Method meth = CMINBT.CraftItemStack.getMethod("asBukkitCopy", CMINBT.IStack);
            return meth.invoke(CMINBT.CraftItemStack, item);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static Object getEntityHandle(final Entity ent) {
        Object handle = null;
        try {
            handle = CMINBT.CraftEntity.cast(ent).getClass().getMethod("getHandle", (Class<?>[])new Class[0]).invoke(CMINBT.CraftEntity.cast(ent), new Object[0]);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return handle;
    }
    
    public static boolean isNBTSimilar(final ItemStack is, final ItemStack is2) {
        try {
            final Object i1 = asNMSCopy(is);
            final Object i2 = asNMSCopy(is2);
            Method meth = null;
            if (Version.isCurrentEqualOrLower(Version.v1_17_R1)) {
                meth = i1.getClass().getMethod("equals", CMINBT.IStack, CMINBT.IStack);
            }
            else {
                meth = i1.getClass().getMethod("a", CMINBT.IStack, CMINBT.IStack);
            }
            return (boolean)meth.invoke(CMINBT.IStack, i1, i2);
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static ItemStack HideFlag(final ItemStack item, final int state) {
        final Object nmsStack = asNMSCopy(item);
        try {
            final Method methTag = nmsStack.getClass().getMethod(CMINBT.getTagName, (Class<?>[])new Class[0]);
            Object tag = methTag.invoke(nmsStack, new Object[0]);
            if (tag == null) {
                tag = CMINBT.nbtTagCompound.newInstance();
            }
            CMINBT.met_setInt.invoke(tag, "HideFlags", state);
            final Method meth2 = nmsStack.getClass().getMethod(CMINBT.setTagName, CMINBT.nbtTagCompound);
            meth2.invoke(nmsStack, tag);
            return (ItemStack)asBukkitCopy(nmsStack);
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return item;
        }
    }
    
    public static ItemStack modifyItemStack(final ItemStack stack, final String arguments) {
        final Object nmsStack = asNMSCopy(stack);
        try {
            final Object res = CMINBT.MojangsonParser.getMethod(CMINBT.parseName, String.class).invoke(CMINBT.MojangsonParser, arguments);
            nmsStack.getClass().getMethod(CMINBT.setTagName, CMINBT.nbtTagCompound).invoke(nmsStack, res);
            final Object meta = CMINBT.CraftItemStack.getMethod("getItemMeta", CMINBT.IStack).invoke(CMINBT.CraftItemStack, nmsStack);
            stack.setItemMeta((ItemMeta)meta);
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
        return stack;
    }
    
    public static String toJson(final ItemStack item) {
        if (item == null) {
            return null;
        }
        final Object nmsStack = asNMSCopy(item);
        try {
            final Method meth = CMINBT.IStack.getMethod(CMINBT.itemSaveName, CMINBT.nbtTagCompound);
            final Object res = meth.invoke(nmsStack, CMINBT.nbtTagCompound.newInstance());
            return res.toString();
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static EntityType getEggType(final ItemStack item) {
        if (!CMIMaterial.isMonsterEgg(item.getType())) {
            return null;
        }
        if (Version.isCurrentEqual(Version.v1_12_R1)) {
            try {
                if (Version.isCurrentEqualOrLower(Version.v1_11_R1)) {
                    final CMIEntityType cmiType = CMIEntityType.getById(item.getData().getData());
                    if (cmiType != null) {
                        return cmiType.getType();
                    }
                }
                final Object tag = getNbt(item);
                final Object base = CMINBT.met_getCompound.invoke(tag, "EntityTag");
                final String type = (String)CMINBT.met_getString.invoke(base, "id");
                return EntityType.fromName(type.replace("minecraft:", "").toUpperCase());
            }
            catch (final Exception e) {
                return null;
            }
        }
        final CMIEntityType type2 = CMIEntityType.getByName(item.getType().toString().replace("_SPAWN_EGG", ""));
        return (type2 == null) ? null : type2.getType();
    }
    
    public static ItemStack setEggType(final ItemStack item, final EntityType etype) {
        if (!item.getType().toString().contains("_EGG")) {
            return null;
        }
        try {
            final Object tag = getNbt(item);
            Object ttag = CMINBT.met_getCompound.invoke(tag, "EntityTag");
            if (ttag == null) {
                ttag = CMINBT.nbtTagCompound.newInstance();
            }
            final CMIEntityType ce = CMIEntityType.getByType(etype);
            if (ce == null) {
                return item;
            }
            CMINBT.met_setString.invoke(ttag, "id", ce.getName());
            CMINBT.met_set.invoke(tag, "EntityTag", ttag);
            setTag(item, tag);
            return (ItemStack)asBukkitCopy(asNMSCopy(item));
        }
        catch (final Exception e) {
            return null;
        }
    }
    
    public static Object newNBTTagList(final int type) {
        try {
            return CMINBT.nbtTagList.newInstance();
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static void addToList(final Object list, final int size, final Object data) {
        if (CMINBT.met_add == null) {
            return;
        }
        try {
            CMINBT.met_add.invoke(list, size, data);
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    public nmbtType getType() {
        return this.type;
    }
    
    static {
        CMINBT.getTagName = "getTag";
        CMINBT.setTagName = "setTag";
        CMINBT.getStringName = "getString";
        CMINBT.getIntName = "getInt";
        CMINBT.getByteName = "getByte";
        CMINBT.getLongName = "getLong";
        CMINBT.getBooleanName = "getBoolean";
        CMINBT.getFloatName = "getFloat";
        CMINBT.getShortName = "getShort";
        CMINBT.getDoubleName = "getDouble";
        CMINBT.getListName = "getList";
        CMINBT.getByteArrayName = "getByteArray";
        CMINBT.getIntArrayName = "getIntArray";
        CMINBT.getLongArrayName = "getLongArray";
        CMINBT.listGetName = "get";
        CMINBT.setBooleanName = "setBoolean";
        CMINBT.setByteName = "setByte";
        CMINBT.setShortName = "setShort";
        CMINBT.setStringName = "setString";
        CMINBT.setIntName = "setInt";
        CMINBT.setLongName = "setLong";
        CMINBT.setDoubleName = "setDouble";
        CMINBT.setIntArrayName = "setIntArray";
        CMINBT.setByteArrayName = "setByteArray";
        CMINBT.setLongArrayName = "a";
        CMINBT.setName = "set";
        CMINBT.getName = "get";
        CMINBT.removeName = "remove";
        CMINBT.getCompoundName = "getCompound";
        CMINBT.asStringName = "asString";
        CMINBT.saveName = "save";
        CMINBT.parseName = "parse";
        CMINBT.itemSaveName = "save";
        CMINBT.hasKeyName = "hasKey";
        CMINBT.getKeysName = "getKeys";
        CMINBT.getTypeIdName = "getTypeId";
        CMINBT.listAddMethod = "add";
        if (Version.isCurrentEqualOrHigher(Version.v1_17_R1)) {
            try {
                CMINBT.NBTBase = NBTBase.class;
                CMINBT.nbtTagCompound = NBTTagCompound.class;
                CMINBT.nbtTagList = NBTTagList.class;
                CMINBT.CraftItemStack = getBukkitClass("inventory.CraftItemStack");
                CMINBT.IStack = net.minecraft.world.item.ItemStack.class;
                CMINBT.CraftEntity = getBukkitClass("entity.CraftEntity");
                CMINBT.MojangsonParser = MojangsonParser.class;
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                CMINBT.NBTTagString = NBTTagString.class;
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        else {
            try {
                CMINBT.NBTBase = getMinecraftClass("NBTBase");
                CMINBT.nbtTagCompound = getMinecraftClass("NBTTagCompound");
                CMINBT.nbtTagList = getMinecraftClass("NBTTagList");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                CMINBT.NBTTagString = getMinecraftClass("NBTTagString");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                CMINBT.CraftItemStack = getBukkitClass("inventory.CraftItemStack");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                CMINBT.IStack = getMinecraftClass("ItemStack");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                CMINBT.CraftEntity = getBukkitClass("entity.CraftEntity");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                CMINBT.MojangsonParser = getMinecraftClass("MojangsonParser");
            }
            catch (final Throwable t) {}
        }
        if (Version.isCurrentEqualOrHigher(Version.v1_18_R1)) {
            CMINBT.getStringName = "l";
            CMINBT.setTagName = "c";
            CMINBT.getIntName = "h";
            CMINBT.getByteName = "f";
            CMINBT.getLongName = "i";
            CMINBT.getBooleanName = "q";
            CMINBT.getFloatName = "j";
            CMINBT.getShortName = "g";
            CMINBT.getDoubleName = "k";
            CMINBT.getListName = "c";
            CMINBT.getByteArrayName = "m";
            CMINBT.getIntArrayName = "n";
            CMINBT.getLongArrayName = "o";
            CMINBT.setBooleanName = "a";
            CMINBT.setByteName = "a";
            CMINBT.setShortName = "a";
            CMINBT.setStringName = "a";
            CMINBT.setIntName = "a";
            CMINBT.setLongName = "a";
            CMINBT.setDoubleName = "a";
            CMINBT.setIntArrayName = "a";
            CMINBT.setByteArrayName = "a";
            CMINBT.listGetName = "k";
            CMINBT.setName = "a";
            CMINBT.getName = "c";
            CMINBT.removeName = "r";
            CMINBT.getCompoundName = "p";
            CMINBT.asStringName = "e_";
            CMINBT.hasKeyName = "e";
            CMINBT.getKeysName = "d";
            CMINBT.saveName = "f";
            CMINBT.parseName = "a";
            CMINBT.itemSaveName = "b";
            CMINBT.getTypeIdName = "a";
        }
        if (Version.isCurrentEqualOrHigher(Version.v1_14_R1)) {
            CMINBT.listAddMethod = "b";
        }
        else if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
            CMINBT.listAddMethod = "add";
        }
        if (Version.isCurrentEqual(Version.v1_18_R1)) {
            CMINBT.getTagName = "s";
        }
        if (Version.isCurrentEqualOrHigher(Version.v1_18_R2)) {
            CMINBT.getTagName = "t";
        }
        if (Version.isCurrentEqualOrHigher(Version.v1_19_R1)) {
            CMINBT.getTagName = "u";
        }
        if (Version.isCurrentEqualOrLower(Version.v1_12_R1)) {
            CMINBT.asStringName = "toString";
            CMINBT.getKeysName = "c";
        }
        if (Version.isCurrentEqualOrHigher(Version.v1_19_R2)) {
            CMINBT.asStringName = "f_";
            CMINBT.getKeysName = "e";
            CMINBT.getTypeIdName = "b";
        }
        if (Version.isCurrentEqualOrHigher(Version.v1_20_R1)) {
            CMINBT.asStringName = "m_";
            CMINBT.getTagName = "v";
        }
        if (Version.isCurrentEqualOrHigher(Version.v1_20_R2)) {
            CMINBT.asStringName = "toString";
            CMINBT.listGetName = "j";
        }
        try {
            CMINBT.met_getString = CMINBT.nbtTagCompound.getMethod(CMINBT.getStringName, String.class);
            CMINBT.met_getInt = CMINBT.nbtTagCompound.getMethod(CMINBT.getIntName, String.class);
            CMINBT.met_getByte = CMINBT.nbtTagCompound.getMethod(CMINBT.getByteName, String.class);
            CMINBT.met_getLong = CMINBT.nbtTagCompound.getMethod(CMINBT.getLongName, String.class);
            CMINBT.met_getBoolean = CMINBT.nbtTagCompound.getMethod(CMINBT.getBooleanName, String.class);
            CMINBT.met_getFloat = CMINBT.nbtTagCompound.getMethod(CMINBT.getFloatName, String.class);
            CMINBT.met_getShort = CMINBT.nbtTagCompound.getMethod(CMINBT.getShortName, String.class);
            CMINBT.met_getDouble = CMINBT.nbtTagCompound.getMethod(CMINBT.getDoubleName, String.class);
            CMINBT.met_getList = CMINBT.nbtTagCompound.getMethod(CMINBT.getListName, String.class, Integer.TYPE);
            CMINBT.met_getByteArray = CMINBT.nbtTagCompound.getMethod(CMINBT.getByteArrayName, String.class);
            CMINBT.met_getIntArray = CMINBT.nbtTagCompound.getMethod(CMINBT.getIntArrayName, String.class);
            if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
                CMINBT.met_getLongArray = CMINBT.nbtTagCompound.getMethod(CMINBT.getLongArrayName, String.class);
            }
            CMINBT.met_get = CMINBT.nbtTagCompound.getMethod(CMINBT.getName, String.class);
            CMINBT.met_remove = CMINBT.nbtTagCompound.getMethod(CMINBT.removeName, String.class);
            CMINBT.met_getCompound = CMINBT.nbtTagCompound.getMethod(CMINBT.getCompoundName, String.class);
            CMINBT.met_toString = CMINBT.nbtTagCompound.getMethod(CMINBT.asStringName, (Class<?>[])new Class[0]);
            CMINBT.met_setBoolean = CMINBT.nbtTagCompound.getMethod(CMINBT.setBooleanName, String.class, Boolean.TYPE);
            CMINBT.met_setByte = CMINBT.nbtTagCompound.getMethod(CMINBT.setByteName, String.class, Byte.TYPE);
            CMINBT.met_setShort = CMINBT.nbtTagCompound.getMethod(CMINBT.setShortName, String.class, Short.TYPE);
            CMINBT.met_setString = CMINBT.nbtTagCompound.getMethod(CMINBT.setStringName, String.class, String.class);
            CMINBT.met_setInt = CMINBT.nbtTagCompound.getMethod(CMINBT.setIntName, String.class, Integer.TYPE);
            CMINBT.met_setLong = CMINBT.nbtTagCompound.getMethod(CMINBT.setLongName, String.class, Long.TYPE);
            CMINBT.met_setDouble = CMINBT.nbtTagCompound.getMethod(CMINBT.setDoubleName, String.class, Double.TYPE);
            CMINBT.met_setIntArray = CMINBT.nbtTagCompound.getMethod(CMINBT.setIntArrayName, String.class, int[].class);
            try {
                CMINBT.met_setByteArray = CMINBT.nbtTagCompound.getMethod(CMINBT.setByteArrayName, String.class, byte[].class);
                if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
                    CMINBT.met_setLongArray = CMINBT.nbtTagCompound.getMethod(CMINBT.setLongArrayName, String.class, long[].class);
                }
            }
            catch (final Throwable ex) {
                ex.printStackTrace();
            }
            CMINBT.met_set = CMINBT.nbtTagCompound.getMethod(CMINBT.setName, String.class, CMINBT.NBTBase);
            try {
                CMINBT.met_add = CMINBT.nbtTagList.getMethod(CMINBT.listAddMethod, Integer.TYPE, CMINBT.NBTBase);
            }
            catch (final Throwable t2) {}
            try {
                CMINBT.met_tagStringValueOf = CMINBT.NBTTagString.getMethod("a", String.class);
            }
            catch (final Throwable e) {
                try {
                    CMINBT.met_tagStringValueOf = CMINBT.NBTTagString.getMethod("valueOf", String.class);
                }
                catch (final Throwable t3) {}
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    public enum nmbtType
    {
        item, 
        block, 
        entity, 
        custom;
    }
}
