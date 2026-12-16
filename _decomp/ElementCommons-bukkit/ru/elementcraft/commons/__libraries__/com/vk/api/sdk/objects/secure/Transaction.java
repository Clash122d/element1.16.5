// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.secure;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Transaction implements Validable
{
    @SerializedName("date")
    private Integer date;
    @SerializedName("id")
    private Integer id;
    @SerializedName("uid_from")
    private Integer uidFrom;
    @SerializedName("uid_to")
    private Integer uidTo;
    @SerializedName("votes")
    private Integer votes;
    
    public Integer getDate() {
        return this.date;
    }
    
    public Transaction setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Transaction setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Integer getUidFrom() {
        return this.uidFrom;
    }
    
    public Transaction setUidFrom(final Integer uidFrom) {
        this.uidFrom = uidFrom;
        return this;
    }
    
    public Integer getUidTo() {
        return this.uidTo;
    }
    
    public Transaction setUidTo(final Integer uidTo) {
        this.uidTo = uidTo;
        return this;
    }
    
    public Integer getVotes() {
        return this.votes;
    }
    
    public Transaction setVotes(final Integer votes) {
        this.votes = votes;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.uidFrom, this.uidTo, this.votes, this.id);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Transaction transaction = (Transaction)o;
        return Objects.equals(this.date, transaction.date) && Objects.equals(this.uidTo, transaction.uidTo) && Objects.equals(this.votes, transaction.votes) && Objects.equals(this.id, transaction.id) && Objects.equals(this.uidFrom, transaction.uidFrom);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Transaction{");
        sb.append("date=").append(this.date);
        sb.append(", uidTo=").append(this.uidTo);
        sb.append(", votes=").append(this.votes);
        sb.append(", id=").append(this.id);
        sb.append(", uidFrom=").append(this.uidFrom);
        sb.append('}');
        return sb.toString();
    }
}
