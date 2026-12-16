// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.oneofs;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.LinkProductCategory;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.prettycards.ButtonOneOf;

public class StringOneOf implements ButtonOneOf, LinkProductCategory
{
    @SerializedName("value")
    public String value;
}
