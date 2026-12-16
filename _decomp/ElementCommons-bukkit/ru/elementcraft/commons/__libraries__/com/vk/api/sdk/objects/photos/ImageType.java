// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum ImageType implements EnumParam<String>
{
    @SerializedName("s")
    S("s"), 
    @SerializedName("m")
    M("m"), 
    @SerializedName("x")
    X("x"), 
    @SerializedName("l")
    L("l"), 
    @SerializedName("o")
    O("o"), 
    @SerializedName("p")
    P("p"), 
    @SerializedName("q")
    Q("q"), 
    @SerializedName("r")
    R("r"), 
    @SerializedName("y")
    Y("y"), 
    @SerializedName("z")
    Z("z"), 
    @SerializedName("w")
    W("w"), 
    @SerializedName("base")
    BASE("base");
    
    private final String value;
    
    private ImageType(final String value) {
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
