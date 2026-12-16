// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.database;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class LanguageFull implements Validable
{
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("native_name")
    @Required
    private String nativeName;
    
    public Integer getId() {
        return this.id;
    }
    
    public LanguageFull setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getNativeName() {
        return this.nativeName;
    }
    
    public LanguageFull setNativeName(final String nativeName) {
        this.nativeName = nativeName;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.nativeName, this.id);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LanguageFull languageFull = (LanguageFull)o;
        return Objects.equals(this.id, languageFull.id) && Objects.equals(this.nativeName, languageFull.nativeName);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("LanguageFull{");
        sb.append("id=").append(this.id);
        sb.append(", nativeName='").append(this.nativeName).append("'");
        sb.append('}');
        return sb.toString();
    }
}
