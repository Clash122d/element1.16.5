// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ContactsItem implements Validable
{
    @SerializedName("desc")
    private String desc;
    @SerializedName("email")
    private String email;
    @SerializedName("phone")
    private String phone;
    @SerializedName("user_id")
    private Long userId;
    
    public String getDesc() {
        return this.desc;
    }
    
    public ContactsItem setDesc(final String desc) {
        this.desc = desc;
        return this;
    }
    
    public String getEmail() {
        return this.email;
    }
    
    public ContactsItem setEmail(final String email) {
        this.email = email;
        return this;
    }
    
    public String getPhone() {
        return this.phone;
    }
    
    public ContactsItem setPhone(final String phone) {
        this.phone = phone;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public ContactsItem setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.phone, this.userId, this.email, this.desc);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ContactsItem contactsItem = (ContactsItem)o;
        return Objects.equals(this.phone, contactsItem.phone) && Objects.equals(this.userId, contactsItem.userId) && Objects.equals(this.email, contactsItem.email) && Objects.equals(this.desc, contactsItem.desc);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ContactsItem{");
        sb.append("phone='").append(this.phone).append("'");
        sb.append(", userId=").append(this.userId);
        sb.append(", email='").append(this.email).append("'");
        sb.append(", desc='").append(this.desc).append("'");
        sb.append('}');
        return sb.toString();
    }
}
