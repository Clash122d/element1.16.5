// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UserSettingsInterest implements Validable
{
    @SerializedName("title")
    @Required
    private String title;
    @SerializedName("value")
    @Required
    private String value;
    
    public String getTitle() {
        return this.title;
    }
    
    public UserSettingsInterest setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public String getValue() {
        return this.value;
    }
    
    public UserSettingsInterest setValue(final String value) {
        this.value = value;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.title, this.value);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UserSettingsInterest userSettingsInterest = (UserSettingsInterest)o;
        return Objects.equals(this.title, userSettingsInterest.title) && Objects.equals(this.value, userSettingsInterest.value);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UserSettingsInterest{");
        sb.append("title='").append(this.title).append("'");
        sb.append(", value='").append(this.value).append("'");
        sb.append('}');
        return sb.toString();
    }
}
