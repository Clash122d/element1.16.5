// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.orders;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Order implements Validable
{
    @SerializedName("amount")
    @Required
    private String amount;
    @SerializedName("app_order_id")
    @Required
    private String appOrderId;
    @SerializedName("cancel_transaction_id")
    private String cancelTransactionId;
    @SerializedName("date")
    @Required
    private String date;
    @SerializedName("id")
    @Required
    private String id;
    @SerializedName("item")
    @Required
    private String item;
    @SerializedName("receiver_id")
    @Required
    private String receiverId;
    @SerializedName("status")
    @Required
    private OrderStatus status;
    @SerializedName("transaction_id")
    private String transactionId;
    @SerializedName("user_id")
    @Required
    private String userId;
    
    public String getAmount() {
        return this.amount;
    }
    
    public Order setAmount(final String amount) {
        this.amount = amount;
        return this;
    }
    
    public String getAppOrderId() {
        return this.appOrderId;
    }
    
    public Order setAppOrderId(final String appOrderId) {
        this.appOrderId = appOrderId;
        return this;
    }
    
    public String getCancelTransactionId() {
        return this.cancelTransactionId;
    }
    
    public Order setCancelTransactionId(final String cancelTransactionId) {
        this.cancelTransactionId = cancelTransactionId;
        return this;
    }
    
    public String getDate() {
        return this.date;
    }
    
    public Order setDate(final String date) {
        this.date = date;
        return this;
    }
    
    public String getId() {
        return this.id;
    }
    
    public Order setId(final String id) {
        this.id = id;
        return this;
    }
    
    public String getItem() {
        return this.item;
    }
    
    public Order setItem(final String item) {
        this.item = item;
        return this;
    }
    
    public String getReceiverId() {
        return this.receiverId;
    }
    
    public Order setReceiverId(final String receiverId) {
        this.receiverId = receiverId;
        return this;
    }
    
    public OrderStatus getStatus() {
        return this.status;
    }
    
    public Order setStatus(final OrderStatus status) {
        this.status = status;
        return this;
    }
    
    public String getTransactionId() {
        return this.transactionId;
    }
    
    public Order setTransactionId(final String transactionId) {
        this.transactionId = transactionId;
        return this;
    }
    
    public String getUserId() {
        return this.userId;
    }
    
    public Order setUserId(final String userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.amount, this.item, this.receiverId, this.appOrderId, this.cancelTransactionId, this.id, this.userId, this.transactionId, this.status);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Order order = (Order)o;
        return Objects.equals(this.date, order.date) && Objects.equals(this.transactionId, order.transactionId) && Objects.equals(this.cancelTransactionId, order.cancelTransactionId) && Objects.equals(this.amount, order.amount) && Objects.equals(this.item, order.item) && Objects.equals(this.userId, order.userId) && Objects.equals(this.receiverId, order.receiverId) && Objects.equals(this.id, order.id) && Objects.equals(this.appOrderId, order.appOrderId) && Objects.equals(this.status, order.status);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Order{");
        sb.append("date='").append(this.date).append("'");
        sb.append(", transactionId='").append(this.transactionId).append("'");
        sb.append(", cancelTransactionId='").append(this.cancelTransactionId).append("'");
        sb.append(", amount='").append(this.amount).append("'");
        sb.append(", item='").append(this.item).append("'");
        sb.append(", userId='").append(this.userId).append("'");
        sb.append(", receiverId='").append(this.receiverId).append("'");
        sb.append(", id='").append(this.id).append("'");
        sb.append(", appOrderId='").append(this.appOrderId).append("'");
        sb.append(", status='").append(this.status).append("'");
        sb.append('}');
        return sb.toString();
    }
}
