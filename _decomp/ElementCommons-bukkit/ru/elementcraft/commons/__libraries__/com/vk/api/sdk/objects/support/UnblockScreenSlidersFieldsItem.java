// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.support;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UnblockScreenSlidersFieldsItem implements Validable
{
    @SerializedName("short_desc")
    private String shortDesc;
    @SerializedName("target_screen")
    private String targetScreen;
    @SerializedName("title")
    private String title;
    
    public String getShortDesc() {
        return this.shortDesc;
    }
    
    public UnblockScreenSlidersFieldsItem setShortDesc(final String shortDesc) {
        this.shortDesc = shortDesc;
        return this;
    }
    
    public String getTargetScreen() {
        return this.targetScreen;
    }
    
    public UnblockScreenSlidersFieldsItem setTargetScreen(final String targetScreen) {
        this.targetScreen = targetScreen;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public UnblockScreenSlidersFieldsItem setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.targetScreen, this.shortDesc, this.title);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UnblockScreenSlidersFieldsItem unblockScreenSlidersFieldsItem = (UnblockScreenSlidersFieldsItem)o;
        return Objects.equals(this.targetScreen, unblockScreenSlidersFieldsItem.targetScreen) && Objects.equals(this.shortDesc, unblockScreenSlidersFieldsItem.shortDesc) && Objects.equals(this.title, unblockScreenSlidersFieldsItem.title);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UnblockScreenSlidersFieldsItem{");
        sb.append("targetScreen='").append(this.targetScreen).append("'");
        sb.append(", shortDesc='").append(this.shortDesc).append("'");
        sb.append(", title='").append(this.title).append("'");
        sb.append('}');
        return sb.toString();
    }
}
