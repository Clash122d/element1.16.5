// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Scope implements Validable
{
    @SerializedName("name")
    @Required
    private ScopeName name;
    @SerializedName("title")
    private String title;
    
    public ScopeName getName() {
        return this.name;
    }
    
    public Scope setName(final ScopeName name) {
        this.name = name;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public Scope setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.title);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Scope scope = (Scope)o;
        return Objects.equals(this.name, scope.name) && Objects.equals(this.title, scope.title);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Scope{");
        sb.append("name='").append(this.name).append("'");
        sb.append(", title='").append(this.title).append("'");
        sb.append('}');
        return sb.toString();
    }
}
