// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class TokenPermissionSetting implements Validable
{
    @SerializedName("name")
    @Required
    private String name;
    @SerializedName("setting")
    @Required
    private Integer setting;
    
    public String getName() {
        return this.name;
    }
    
    public TokenPermissionSetting setName(final String name) {
        this.name = name;
        return this;
    }
    
    public Integer getSetting() {
        return this.setting;
    }
    
    public TokenPermissionSetting setSetting(final Integer setting) {
        this.setting = setting;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.setting);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final TokenPermissionSetting tokenPermissionSetting = (TokenPermissionSetting)o;
        return Objects.equals(this.name, tokenPermissionSetting.name) && Objects.equals(this.setting, tokenPermissionSetting.setting);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("TokenPermissionSetting{");
        sb.append("name='").append(this.name).append("'");
        sb.append(", setting=").append(this.setting);
        sb.append('}');
        return sb.toString();
    }
}
