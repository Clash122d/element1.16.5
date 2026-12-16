// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_12_2to1_13.rewriter;

import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.nbt.tag.NumberTag;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.libs.gson.JsonArray;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.ShortTag;
import com.viaversion.viaversion.api.minecraft.item.DataItem;
import java.util.logging.Level;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.Protocol1_12_2To1_13;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.util.ComponentUtil;
import com.viaversion.viaversion.util.SerializerVersion;
import com.viaversion.viaversion.libs.gson.JsonObject;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.ComponentRewriter;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;

public class ComponentRewriter1_13<C extends ClientboundPacketType> extends ComponentRewriter<C>
{
    public ComponentRewriter1_13(final Protocol<C, ?, ?, ?> protocol) {
        super(protocol, ReadType.JSON);
    }
    
    @Override
    protected void handleHoverEvent(final UserConnection connection, final JsonObject hoverEvent) {
        super.handleHoverEvent(connection, hoverEvent);
        final String action = hoverEvent.getAsJsonPrimitive("action").getAsString();
        if (!action.equals("show_item")) {
            return;
        }
        final JsonElement value = hoverEvent.get("value");
        if (value == null) {
            return;
        }
        CompoundTag tag;
        try {
            tag = ComponentUtil.deserializeLegacyShowItem(value, SerializerVersion.V1_12);
        }
        catch (final Exception e) {
            if (!Via.getConfig().isSuppressConversionWarnings()) {
                Protocol1_12_2To1_13.LOGGER.log(Level.WARNING, "Error reading NBT in show_item: " + value, (Throwable)e);
            }
            return;
        }
        final CompoundTag itemTag = tag.getCompoundTag("tag");
        final NumberTag damageTag = tag.getNumberTag("Damage");
        final short damage = (short)((damageTag != null) ? damageTag.asShort() : 0);
        final Item item = new DataItem();
        item.setData(damage);
        item.setTag(itemTag);
        this.protocol.getItemRewriter().handleItemToClient(null, item);
        if (damage != item.data()) {
            tag.put("Damage", new ShortTag(item.data()));
        }
        if (itemTag != null) {
            tag.put("tag", itemTag);
        }
        final JsonArray newValue = new JsonArray();
        final JsonObject showItem = new JsonObject();
        newValue.add(showItem);
        try {
            showItem.addProperty("text", SerializerVersion.V1_13.toSNBT(tag));
            hoverEvent.add("value", newValue);
        }
        catch (final Exception e2) {
            if (!Via.getConfig().isSuppressConversionWarnings()) {
                Protocol1_12_2To1_13.LOGGER.log(Level.WARNING, "Error writing NBT in show_item: " + value, (Throwable)e2);
            }
        }
    }
    
    @Override
    protected void handleTranslate(final JsonObject object, final String translate) {
        super.handleTranslate(object, translate);
        String newTranslate = Protocol1_12_2To1_13.MAPPINGS.getTranslateMapping().get(translate);
        if (newTranslate == null) {
            newTranslate = Protocol1_12_2To1_13.MAPPINGS.getMojangTranslation().get(translate);
        }
        if (newTranslate != null) {
            object.addProperty("translate", newTranslate);
        }
    }
}
