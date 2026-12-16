// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.data;

import lombok.Generated;
import java.util.Optional;
import java.util.Objects;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.OrderService;

public class Order
{
    private static OrderService orderService;
    private final int id;
    private final String playerName;
    private final Donate donate;
    private final String recipientName;
    private final String[] params;
    private final int moneyOffered;
    private final long creationTime;
    
    public OrderDTO toDTO() {
        return new OrderDTO(this.getId(), this.getPlayerName(), this.getDonateItem(), this.getRecipientName(), this.getMoneyOffered(), this.getCreationTime());
    }
    
    public String getDonateItem() {
        final String donateItem = this.getDonate().getKey();
        if (this.params.length == 0) {
            return donateItem;
        }
        return donateItem.concat(":").concat(String.join(".", (CharSequence[])this.params));
    }
    
    public double calculateProfit() {
        final int coinsPrice = this.getDonate().calculateCoinsPrice(this.getRecipientName(), this.getParams());
        return (coinsPrice > 0) ? (this.getMoneyOffered() / (double)coinsPrice) : 0.0;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o instanceof final Order order) {
            return this.id == order.id;
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.id);
    }
    
    public static Optional<Order> fromDTO(final OrderDTO dto) {
        return Order.orderService.parseOrder(dto);
    }
    
    @Generated
    public int getId() {
        return this.id;
    }
    
    @Generated
    public String getPlayerName() {
        return this.playerName;
    }
    
    @Generated
    public Donate getDonate() {
        return this.donate;
    }
    
    @Generated
    public String getRecipientName() {
        return this.recipientName;
    }
    
    @Generated
    public String[] getParams() {
        return this.params;
    }
    
    @Generated
    public int getMoneyOffered() {
        return this.moneyOffered;
    }
    
    @Generated
    public long getCreationTime() {
        return this.creationTime;
    }
    
    @Generated
    public Order(final int id, final String playerName, final Donate donate, final String recipientName, final String[] params, final int moneyOffered, final long creationTime) {
        this.id = id;
        this.playerName = playerName;
        this.donate = donate;
        this.recipientName = recipientName;
        this.params = params;
        this.moneyOffered = moneyOffered;
        this.creationTime = creationTime;
    }
}
