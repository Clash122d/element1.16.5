// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.dev.lone.fastnbt.nms.nbt;

import java.lang.reflect.Modifier;
import org.apache.commons.lang.reflect.FieldUtils;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.nbt.MojangsonParser;
import java.util.Optional;
import net.minecraft.nbt.NBTBase;
import net.minecraft.core.HolderLookup;
import net.minecraft.server.MinecraftServer;
import java.util.Set;
import dev.lone.fastnbt_benchmark.libs.org.jetbrains.annotations.Nullable;
import java.util.List;
import java.util.UUID;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import java.lang.reflect.Field;
import lonelibs.dev.lone.fastnbt.nms.Version;
import lonelibs.dev.lone.fastnbt.nms.Implementation;
import org.bukkit.craftbukkit.v1_21_R3.inventory.CraftItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;

@Implementation.CyclicDependency(type = ICraftItemStack.class, version = Version.v1_21_4)
public class CraftItemStack_v1_21_4 implements ICraftItemStack<NBTTagList, NBTTagCompound, CraftItemStack>
{
    public static final Field FIELD_HANDLE;
    private static final boolean IS_FIELD_HANDLE_PUBLIC;
    
    public static ItemStack getHandle(final CraftItemStack craftItemStack) {
        if (CraftItemStack_v1_21_4.IS_FIELD_HANDLE_PUBLIC) {
            return craftItemStack.handle;
        }
        try {
            return (ItemStack)CraftItemStack_v1_21_4.FIELD_HANDLE.get(craftItemStack);
        }
        catch (final IllegalAccessException e) {
            new RuntimeException("Error reading handle field of CraftItemStack.", e).printStackTrace();
            return null;
        }
    }
    
    public static CraftItemStack castToCraftItemStack(final org.bukkit.inventory.ItemStack itemStack) {
        return (CraftItemStack)itemStack;
    }
    
    @Override
    public NBTTagCompound newInstance() {
        return new NBTTagCompound();
    }
    
    @Override
    public CraftItemStack convertToCraft(final org.bukkit.inventory.ItemStack itemStack) {
        if (itemStack instanceof final CraftItemStack craftItemStack) {
            return craftItemStack;
        }
        return CraftItemStack.asCraftCopy(itemStack);
    }
    
    @Override
    public boolean hasNBT(final org.bukkit.inventory.ItemStack itemStack) {
        if (!NBT.isInstanceOfCraftItemStack(itemStack)) {
            return itemStack != null && itemStack.hasItemMeta();
        }
        final ItemStack handle = getHandle(castToCraftItemStack(itemStack));
        return handle != null && handle.b(DataComponents.b);
    }
    
    private <T> boolean isDefaultComponentValue(final ItemStack itemStack, final DataComponentType<T> type) {
        return itemStack.a((DataComponentType)type).equals(itemStack.c().a((DataComponentType)type));
    }
    
     <T> void simpleMergeComponent(final ItemStack a, final ItemStack b, final DataComponentType<T> type) {
        if (b.b((DataComponentType)type) && !this.isDefaultComponentValue(b, type)) {
            a.b((DataComponentType)type, b.a((DataComponentType)type));
        }
    }
    
    @Override
    public void merge(final org.bukkit.inventory.ItemStack itemStack, final org.bukkit.inventory.ItemStack otherItem) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final CraftItemStack other = castToCraftItemStack(otherItem);
        final ItemStack a = getHandle(craftItemStack);
        final ItemStack b = getHandle(other);
        if (a.b(DataComponents.b) && b.b(DataComponents.b)) {
            ((CustomData)a.a(DataComponents.b)).e().a(((CustomData)b.a(DataComponents.b)).e());
        }
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.c);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.d);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.e);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.f);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.g);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.h);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.j);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.k);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.l);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.m);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.n);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.o);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.p);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.q);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.r);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.s);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.t);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.u);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.v);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.w);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.A);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.B);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.I);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.J);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.K);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.L);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.M);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.N);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.O);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.P);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.Q);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.R);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.S);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.T);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.U);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.V);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.W);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.X);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.Y);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.Z);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.aa);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.ac);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.ad);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.ae);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.af);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.ag);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.ah);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.ai);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.aj);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.ak);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.al);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.am);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.an);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.ao);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.ap);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.i);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.x);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.y);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.z);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.C);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.D);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.E);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.G);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.H);
        this.simpleMergeComponent(a, b, (net.minecraft.core.component.DataComponentType<Object>)DataComponents.ab);
    }
    
    @Override
    public void setByte(final org.bukkit.inventory.ItemStack itemStack, final String key, final byte param) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final ItemStack handle = getHandle(craftItemStack);
        final CustomData data = (CustomData)handle.a(DataComponents.b);
        if (data == null) {
            handle.b(DataComponents.b, (Object)CustomData.a(new NBTTagCompound()));
        }
        ((CustomData)handle.a(DataComponents.b)).e().a(key, param);
    }
    
    @Override
    public void setShort(final org.bukkit.inventory.ItemStack itemStack, final String key, final short param) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final ItemStack handle = getHandle(craftItemStack);
        final CustomData data = (CustomData)handle.a(DataComponents.b);
        if (data == null) {
            handle.b(DataComponents.b, (Object)CustomData.a(new NBTTagCompound()));
        }
        ((CustomData)handle.a(DataComponents.b)).e().a(key, param);
    }
    
    @Override
    public void setInt(final org.bukkit.inventory.ItemStack itemStack, final String key, final int param) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final ItemStack handle = getHandle(craftItemStack);
        final CustomData data = (CustomData)handle.a(DataComponents.b);
        if (data == null) {
            handle.b(DataComponents.b, (Object)CustomData.a(new NBTTagCompound()));
        }
        ((CustomData)handle.a(DataComponents.b)).e().a(key, param);
    }
    
    @Override
    public void setLong(final org.bukkit.inventory.ItemStack itemStack, final String key, final long param) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final ItemStack handle = getHandle(craftItemStack);
        final CustomData data = (CustomData)handle.a(DataComponents.b);
        if (data == null) {
            handle.b(DataComponents.b, (Object)CustomData.a(new NBTTagCompound()));
        }
        ((CustomData)handle.a(DataComponents.b)).e().a(key, param);
    }
    
    @Override
    public void setUUID(final org.bukkit.inventory.ItemStack itemStack, final String key, final UUID param) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final ItemStack handle = getHandle(craftItemStack);
        final CustomData data = (CustomData)handle.a(DataComponents.b);
        if (data == null) {
            handle.b(DataComponents.b, (Object)CustomData.a(new NBTTagCompound()));
        }
        ((CustomData)handle.a(DataComponents.b)).e().a(key, param);
    }
    
    @Override
    public void setFloat(final org.bukkit.inventory.ItemStack itemStack, final String key, final float param) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final ItemStack handle = getHandle(craftItemStack);
        final CustomData data = (CustomData)handle.a(DataComponents.b);
        if (data == null) {
            handle.b(DataComponents.b, (Object)CustomData.a(new NBTTagCompound()));
        }
        ((CustomData)handle.a(DataComponents.b)).e().a(key, param);
    }
    
    @Override
    public void setDouble(final org.bukkit.inventory.ItemStack itemStack, final String key, final double param) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final ItemStack handle = getHandle(craftItemStack);
        final CustomData data = (CustomData)handle.a(DataComponents.b);
        if (data == null) {
            handle.b(DataComponents.b, (Object)CustomData.a(new NBTTagCompound()));
        }
        ((CustomData)handle.a(DataComponents.b)).e().a(key, param);
    }
    
    @Override
    public void setString(final org.bukkit.inventory.ItemStack itemStack, final String key, final String param) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final ItemStack handle = getHandle(craftItemStack);
        final CustomData data = (CustomData)handle.a(DataComponents.b);
        if (data == null) {
            handle.b(DataComponents.b, (Object)CustomData.a(new NBTTagCompound()));
        }
        ((CustomData)handle.a(DataComponents.b)).e().a(key, param);
    }
    
    @Override
    public void setByteArray(final org.bukkit.inventory.ItemStack itemStack, final String key, final byte[] param) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final ItemStack handle = getHandle(craftItemStack);
        final CustomData data = (CustomData)handle.a(DataComponents.b);
        if (data == null) {
            handle.b(DataComponents.b, (Object)CustomData.a(new NBTTagCompound()));
        }
        ((CustomData)handle.a(DataComponents.b)).e().a(key, param);
    }
    
    @Override
    public void setIntArray(final org.bukkit.inventory.ItemStack itemStack, final String key, final int[] param) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final ItemStack handle = getHandle(craftItemStack);
        final CustomData data = (CustomData)handle.a(DataComponents.b);
        if (data == null) {
            handle.b(DataComponents.b, (Object)CustomData.a(new NBTTagCompound()));
        }
        ((CustomData)handle.a(DataComponents.b)).e().a(key, param);
    }
    
    @Override
    public void setIntegerList(final org.bukkit.inventory.ItemStack itemStack, final String key, final List<Integer> param) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final ItemStack handle = getHandle(craftItemStack);
        final CustomData data = (CustomData)handle.a(DataComponents.b);
        if (data == null) {
            handle.b(DataComponents.b, (Object)CustomData.a(new NBTTagCompound()));
        }
        ((CustomData)handle.a(DataComponents.b)).e().b(key, (List)param);
    }
    
    @Override
    public void setLongArray(final org.bukkit.inventory.ItemStack itemStack, final String key, final long[] param) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final ItemStack handle = getHandle(craftItemStack);
        final CustomData data = (CustomData)handle.a(DataComponents.b);
        if (data == null) {
            handle.b(DataComponents.b, (Object)CustomData.a(new NBTTagCompound()));
        }
        ((CustomData)handle.a(DataComponents.b)).e().a(key, param);
    }
    
    @Override
    public void setLongList(final org.bukkit.inventory.ItemStack itemStack, final String key, final List<Long> param) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final ItemStack handle = getHandle(craftItemStack);
        final CustomData data = (CustomData)handle.a(DataComponents.b);
        if (data == null) {
            handle.b(DataComponents.b, (Object)CustomData.a(new NBTTagCompound()));
        }
        ((CustomData)handle.a(DataComponents.b)).e().c(key, (List)param);
    }
    
    @Override
    public void setBoolean(final org.bukkit.inventory.ItemStack itemStack, final String key, final boolean param) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final ItemStack handle = getHandle(craftItemStack);
        final CustomData data = (CustomData)handle.a(DataComponents.b);
        if (data == null) {
            handle.b(DataComponents.b, (Object)CustomData.a(new NBTTagCompound()));
        }
        ((CustomData)handle.a(DataComponents.b)).e().a(key, param);
    }
    
    @Override
    public boolean hasKey(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final CustomData data = (CustomData)getHandle(craftItemStack).a(DataComponents.b);
        return data != null && data.a(key);
    }
    
    @Override
    public boolean hasUUID(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final CustomData data = (CustomData)getHandle(craftItemStack).a(DataComponents.b);
        return data != null && data.e().b(key);
    }
    
    @Nullable
    @Override
    public UUID getUUID(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final CustomData data = (CustomData)getHandle(craftItemStack).a(DataComponents.b);
        if (data == null) {
            return null;
        }
        return data.e().a(key);
    }
    
    @Override
    public byte getByte(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final CustomData data = (CustomData)getHandle(craftItemStack).a(DataComponents.b);
        if (data == null) {
            return 0;
        }
        return data.e().f(key);
    }
    
    @Override
    public short getShort(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final CustomData data = (CustomData)getHandle(craftItemStack).a(DataComponents.b);
        if (data == null) {
            return 0;
        }
        return data.e().g(key);
    }
    
    @Override
    public int getInt(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final CustomData data = (CustomData)getHandle(craftItemStack).a(DataComponents.b);
        if (data == null) {
            return 0;
        }
        return data.e().h(key);
    }
    
    @Override
    public long getLong(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final CustomData data = (CustomData)getHandle(craftItemStack).a(DataComponents.b);
        if (data == null) {
            return 0L;
        }
        return data.e().i(key);
    }
    
    @Override
    public float getFloat(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final CustomData data = (CustomData)getHandle(craftItemStack).a(DataComponents.b);
        if (data == null) {
            return 0.0f;
        }
        return data.e().j(key);
    }
    
    @Override
    public double getDouble(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final CustomData data = (CustomData)getHandle(craftItemStack).a(DataComponents.b);
        if (data == null) {
            return 0.0;
        }
        return data.e().k(key);
    }
    
    @Override
    public String getString(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final CustomData data = (CustomData)getHandle(craftItemStack).a(DataComponents.b);
        if (data == null) {
            return null;
        }
        return data.e().l(key);
    }
    
    @Override
    public byte[] getByteArray(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final CustomData data = (CustomData)getHandle(craftItemStack).a(DataComponents.b);
        if (data == null) {
            return null;
        }
        return data.e().m(key);
    }
    
    @Override
    public int[] getIntArray(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final CustomData data = (CustomData)getHandle(craftItemStack).a(DataComponents.b);
        if (data == null) {
            return null;
        }
        return data.e().n(key);
    }
    
    @Override
    public long[] getLongArray(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final CustomData data = (CustomData)getHandle(craftItemStack).a(DataComponents.b);
        if (data == null) {
            return null;
        }
        return data.e().o(key);
    }
    
    @Override
    public NBTTagCompound getCompound(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final CustomData data = (CustomData)getHandle(craftItemStack).a(DataComponents.b);
        if (data == null) {
            return null;
        }
        return data.e().p(key);
    }
    
    @Override
    public NBTTagCompound getOrAddCompound(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        if (!getHandle(craftItemStack).b(DataComponents.b)) {
            getHandle(craftItemStack).b(DataComponents.b, (Object)CustomData.a(new NBTTagCompound()));
        }
        return NBT.compound.getOrAddCompound(((CustomData)getHandle(craftItemStack).a(DataComponents.b)).e(), key);
    }
    
    @Override
    public NBTTagList getList(final org.bukkit.inventory.ItemStack itemStack, final String key, final int typeID) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final CustomData data = (CustomData)getHandle(craftItemStack).a(DataComponents.b);
        if (data == null) {
            return null;
        }
        return NBT.compound.getList(data.e(), key, typeID);
    }
    
    @Override
    public NBTTagList getOrAddList(final org.bukkit.inventory.ItemStack itemStack, final String key, final int typeID) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final CustomData data = (CustomData)getHandle(craftItemStack).a(DataComponents.b);
        if (data == null) {
            getHandle(craftItemStack).b(DataComponents.b, (Object)CustomData.a(new NBTTagCompound()));
        }
        return NBT.compound.getOrAddList(data.e(), key, typeID);
    }
    
    @Override
    public void putTag(final org.bukkit.inventory.ItemStack itemStack, final String key, final Object value) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final CustomData data = (CustomData)getHandle(craftItemStack).a(DataComponents.b);
        if (data == null) {
            getHandle(craftItemStack).b(DataComponents.b, (Object)CustomData.a(new NBTTagCompound()));
        }
        NBT.compound.putTag(data.e(), key, value);
    }
    
    @Override
    public boolean getBoolean(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final ItemStack handle = getHandle(craftItemStack);
        final CustomData data = (CustomData)handle.a(DataComponents.b);
        return data != null && NBT.compound.getBoolean(data.e(), key);
    }
    
    @Override
    public Set<String> getKeys(final org.bukkit.inventory.ItemStack itemStack) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final CustomData data = (CustomData)getHandle(craftItemStack).a(DataComponents.b);
        if (data != null) {
            return data.e().e();
        }
        return null;
    }
    
    @Override
    public boolean isEmpty(final org.bukkit.inventory.ItemStack itemStack) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final ItemStack handle = getHandle(craftItemStack);
        if (handle.a().e()) {
            return true;
        }
        final CustomData data = (CustomData)handle.a(DataComponents.b);
        return data == null || data.c();
    }
    
    @Override
    public void remove(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        final CustomData data = (CustomData)getHandle(craftItemStack).a(DataComponents.b);
        if (data == null) {
            return;
        }
        data.e().r(key);
    }
    
    @Override
    public void merge(final NBTTagCompound handle, final NBTTagCompound otherHandle) {
        handle.a(otherHandle);
    }
    
    @Override
    public org.bukkit.inventory.ItemStack asCraftMirror(final org.bukkit.inventory.ItemStack itemStack) {
        final CraftItemStack craftItemStack = castToCraftItemStack(itemStack);
        return (org.bukkit.inventory.ItemStack)CraftItemStack.asCraftMirror(getHandle(craftItemStack));
    }
    
    @Override
    public ItemStack asNmsCopy(final org.bukkit.inventory.ItemStack itemStack) {
        return CraftItemStack.asNMSCopy(itemStack);
    }
    
    @Override
    public org.bukkit.inventory.ItemStack compoundToItemStack(final NBTTagCompound compound) {
        final Optional<ItemStack> parsed = ItemStack.a((HolderLookup.a)MinecraftServer.getServer().ba(), (NBTBase)compound);
        return CraftItemStack.asBukkitCopy((ItemStack)parsed.get());
    }
    
    @Override
    public NBTTagCompound itemStackToCompound(final org.bukkit.inventory.ItemStack itemStack) {
        final ItemStack nmsCopy = this.asNmsCopy(itemStack);
        return (NBTTagCompound)nmsCopy.a((HolderLookup.a)MinecraftServer.getServer().ba());
    }
    
    @Override
    public org.bukkit.inventory.ItemStack compoundStrToBukkit(final String json) {
        try {
            return this.compoundToItemStack(MojangsonParser.a(json));
        }
        catch (final CommandSyntaxException ex) {
            return null;
        }
    }
    
    @Override
    public boolean isInstanceOfCraftItemStack(final org.bukkit.inventory.ItemStack bukkitItem) {
        return bukkitItem instanceof CraftItemStack;
    }
    
    @Override
    public String toString(final org.bukkit.inventory.ItemStack itemStack) {
        return NBT.compound.toString(this.itemStackToCompound(itemStack));
    }
    
    static {
        FIELD_HANDLE = FieldUtils.getField(CraftItemStack.class, "handle", true);
        IS_FIELD_HANDLE_PUBLIC = Modifier.isPublic(CraftItemStack_v1_21_4.FIELD_HANDLE.getModifiers());
    }
}
