// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum PhotoSizesType implements EnumParam<String>
{
    @SerializedName("t")
    T("t"), 
    @SerializedName("s")
    S("s"), 
    @SerializedName("m")
    M("m"), 
    @SerializedName("x")
    X("x"), 
    @SerializedName("o")
    O("o"), 
    @SerializedName("p")
    P("p"), 
    @SerializedName("q")
    Q("q"), 
    @SerializedName("r")
    R("r"), 
    @SerializedName("k")
    K("k"), 
    @SerializedName("l")
    L("l"), 
    @SerializedName("y")
    Y("y"), 
    @SerializedName("z")
    Z("z"), 
    @SerializedName("c")
    C("c"), 
    @SerializedName("w")
    W("w"), 
    @SerializedName("a")
    A("a"), 
    @SerializedName("b")
    B("b"), 
    @SerializedName("e")
    E("e"), 
    @SerializedName("i")
    I("i"), 
    @SerializedName("d")
    D("d"), 
    @SerializedName("j")
    J("j"), 
    @SerializedName("temp")
    TEMP("temp"), 
    @SerializedName("h")
    H("h"), 
    @SerializedName("g")
    G("g"), 
    @SerializedName("n")
    N("n"), 
    @SerializedName("f")
    F("f"), 
    @SerializedName("max")
    MAX("max"), 
    @SerializedName("base")
    BASE("base"), 
    @SerializedName("u")
    U("u"), 
    @SerializedName("v")
    V("v"), 
    @SerializedName("orig")
    ORIG("orig");
    
    private final String value;
    
    private PhotoSizesType(final String value) {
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
