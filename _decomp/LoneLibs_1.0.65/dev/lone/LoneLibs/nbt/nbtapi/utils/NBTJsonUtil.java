// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.LoneLibs.nbt.nbtapi.utils;

import com.mojang.serialization.DataResult;
import dev.lone.LoneLibs.nbt.nbtapi.NbtApiException;
import java.util.Optional;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import dev.lone.LoneLibs.nbt.nbtapi.utils.nmsmappings.ReflectionMethod;
import dev.lone.LoneLibs.nbt.nbtapi.utils.nmsmappings.MojangToMapping;
import dev.lone.LoneLibs.nbt.nbtapi.utils.nmsmappings.ClassWrapper;
import com.mojang.serialization.Codec;
import com.google.gson.JsonElement;
import org.bukkit.inventory.ItemStack;

public class NBTJsonUtil
{
    public static JsonElement itemStackToJson(final ItemStack itemStack) {
        try {
            final Codec<Object> itemStackCodec = (Codec<Object>)ClassWrapper.NMS_ITEMSTACK.getClazz().getField(MojangToMapping.getMapping().get("net.minecraft.world.item.ItemStack#CODEC")).get(null);
            final Object stack = ReflectionMethod.ITEMSTACK_NMSCOPY.run(null, itemStack);
            final DataResult<JsonElement> result = (DataResult<JsonElement>)itemStackCodec.encode(stack, (DynamicOps)JsonOps.INSTANCE, (Object)JsonOps.INSTANCE.emptyMap());
            final Optional<JsonElement> opt = (Optional<JsonElement>)result.getClass().getMethod("result", (Class<?>[])new Class[0]).invoke(result, new Object[0]);
            return opt.orElse(null);
        }
        catch (final Exception ex) {
            throw new NbtApiException("Error trying to get Json of an ItemStack.", ex);
        }
    }
}
