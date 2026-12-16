// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi.utils;

import com.mojang.serialization.DataResult;
import ru.elementcraft.commons.__libraries__.nbtapi.NbtApiException;
import java.util.Optional;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import ru.elementcraft.commons.__libraries__.nbtapi.utils.nmsmappings.ReflectionMethod;
import ru.elementcraft.commons.__libraries__.nbtapi.utils.nmsmappings.MojangToMapping;
import ru.elementcraft.commons.__libraries__.nbtapi.utils.nmsmappings.ClassWrapper;
import com.mojang.serialization.Codec;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import org.bukkit.inventory.ItemStack;

public class NBTJsonUtil
{
    public static JsonElement itemStackToJson(final ItemStack itemStack) {
        try {
            final Codec<Object> itemStackCodec = (Codec<Object>)ClassWrapper.NMS_ITEMSTACK.getClazz().getField(MojangToMapping.getMapping().get("net.minecraft.world.item.ItemStack#CODEC")).get(null);
            final Object stack = ReflectionMethod.ITEMSTACK_NMSCOPY.run(null, itemStack);
            final DataResult<JsonElement> result = itemStackCodec.encode(stack, JsonOps.INSTANCE, JsonOps.INSTANCE.emptyMap());
            final Optional<JsonElement> opt = (Optional<JsonElement>)result.getClass().getMethod("result", (Class<?>[])new Class[0]).invoke(result, new Object[0]);
            return opt.orElse(null);
        }
        catch (final Exception ex) {
            throw new NbtApiException("Error trying to get Json of an ItemStack.", ex);
        }
    }
}
