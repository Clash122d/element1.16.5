// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.data;

import lombok.Generated;
import java.util.Objects;

public final class OrderDTO
{
    private int id;
    private final String playerName;
    private final String donateItem;
    private final String recipientName;
    private final int moneyOffered;
    private final long creationTime;
    
    @Override
    public boolean equals(final Object o) {
        if (o instanceof final OrderDTO orderDTO) {
            return this.id == orderDTO.id;
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.id);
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
    public String getDonateItem() {
        return this.donateItem;
    }
    
    @Generated
    public String getRecipientName() {
        return this.recipientName;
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
    public void setId(final int id) {
        this.id = id;
    }
    
    @Generated
    public OrderDTO(final String playerName, final String donateItem, final String recipientName, final int moneyOffered, final long creationTime) {
        this.id = -1;
        this.playerName = playerName;
        this.donateItem = donateItem;
        this.recipientName = recipientName;
        this.moneyOffered = moneyOffered;
        this.creationTime = creationTime;
    }
    
    @Generated
    public OrderDTO(final int id, final String playerName, final String donateItem, final String recipientName, final int moneyOffered, final long creationTime) {
        this.id = -1;
        this.id = id;
        this.playerName = playerName;
        this.donateItem = donateItem;
        this.recipientName = recipientName;
        this.moneyOffered = moneyOffered;
        this.creationTime = creationTime;
    }
}
