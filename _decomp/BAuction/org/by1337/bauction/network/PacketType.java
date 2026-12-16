// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.network;

import java.util.ArrayList;
import java.util.function.Supplier;
import org.by1337.bauction.network.impl.PacketCallEvent;
import org.by1337.bauction.network.impl.PacketGiveMoneyResponse;
import org.by1337.bauction.network.impl.PacketGiveMoneyRequest;
import org.by1337.bauction.network.impl.PacketPingResponse;
import org.by1337.bauction.network.impl.PacketPingRequest;
import org.by1337.bauction.network.impl.PacketSendMessage;
import org.by1337.bauction.network.impl.PacketUpdateUser;
import org.by1337.bauction.network.impl.PacketRemoveUnsoldItem;
import org.by1337.bauction.network.impl.PacketAddUnsoldItem;
import org.by1337.bauction.network.impl.PacketRemoveSellItem;
import org.by1337.bauction.network.impl.PacketAddSellItem;
import java.util.List;

public final class PacketType<T extends Packet>
{
    private static final List<PacketType<?>> types;
    public static final PacketType<PacketAddSellItem> ADD_SELL_ITEM;
    public static final PacketType<PacketRemoveSellItem> REMOVE_SELL_ITEM;
    public static final PacketType<PacketAddUnsoldItem> ADD_UNSOLD_ITEM;
    public static final PacketType<PacketRemoveUnsoldItem> REMOVE_UNSOLD_ITEM;
    public static final PacketType<PacketUpdateUser> UPDATE_USER;
    public static final PacketType<PacketSendMessage> SEND_MESSAGE;
    public static final PacketType<PacketPingRequest> PING_REQUEST;
    public static final PacketType<PacketPingResponse> PING_RESPONSE;
    public static final PacketType<PacketGiveMoneyRequest> GIVE_MONEY_REQUEST;
    public static final PacketType<PacketGiveMoneyResponse> GIVE_MONEY_RESPONSE;
    public static final PacketType<PacketCallEvent> CALL_EVENT;
    private final Supplier<T> suppler;
    private final int id;
    
    PacketType(final Supplier<T> suppler, final int id) {
        this.suppler = suppler;
        this.id = id;
    }
    
    private static <T extends Packet> PacketType<T> register(final Supplier<T> suppler) {
        final int id = PacketType.types.size();
        final PacketType<T> type = new PacketType<T>(suppler, id);
        PacketType.types.add(type);
        return type;
    }
    
    public int ordinal() {
        return this.getId();
    }
    
    public int getId() {
        return this.id;
    }
    
    public static PacketType<?> byId(final int id) {
        return PacketType.types.get(id);
    }
    
    public static PacketType<?>[] values() {
        return PacketType.types.toArray(new PacketType[0]);
    }
    
    public Supplier<? extends Packet> getSuppler() {
        return this.suppler;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o instanceof PacketType) {
            final PacketType<?> type = (PacketType<?>)o;
            return this.id == type.id;
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return this.id;
    }
    
    static {
        types = new ArrayList<PacketType<?>>();
        ADD_SELL_ITEM = register(PacketAddSellItem::new);
        REMOVE_SELL_ITEM = register(PacketRemoveSellItem::new);
        ADD_UNSOLD_ITEM = register(PacketAddUnsoldItem::new);
        REMOVE_UNSOLD_ITEM = register(PacketRemoveUnsoldItem::new);
        UPDATE_USER = register(PacketUpdateUser::new);
        SEND_MESSAGE = register(PacketSendMessage::new);
        PING_REQUEST = register(PacketPingRequest::new);
        PING_RESPONSE = register(PacketPingResponse::new);
        GIVE_MONEY_REQUEST = register(PacketGiveMoneyRequest::new);
        GIVE_MONEY_RESPONSE = register(PacketGiveMoneyResponse::new);
        CALL_EVENT = register(PacketCallEvent::new);
    }
}
