// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum RelativeType implements EnumParam<String>
{
    @SerializedName("parent")
    PARENT("parent"), 
    @SerializedName("child")
    CHILD("child"), 
    @SerializedName("grandparent")
    GRANDPARENT("grandparent"), 
    @SerializedName("grandchild")
    GRANDCHILD("grandchild"), 
    @SerializedName("sibling")
    SIBLING("sibling");
    
    private final String value;
    
    private RelativeType(final String value) {
        this.value = value;
    }
    
    @Override
    public String getValue() {
        return this.value;
    }
    
    @Override
    public String toString() {
        return this.value.toLowerCase();
    }
}
