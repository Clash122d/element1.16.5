// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.leadforms;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class QuestionItemOption implements Validable
{
    @SerializedName("key")
    private String key;
    @SerializedName("label")
    @Required
    private String label;
    
    public String getKey() {
        return this.key;
    }
    
    public QuestionItemOption setKey(final String key) {
        this.key = key;
        return this;
    }
    
    public String getLabel() {
        return this.label;
    }
    
    public QuestionItemOption setLabel(final String label) {
        this.label = label;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.label, this.key);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final QuestionItemOption questionItemOption = (QuestionItemOption)o;
        return Objects.equals(this.label, questionItemOption.label) && Objects.equals(this.key, questionItemOption.key);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("QuestionItemOption{");
        sb.append("label='").append(this.label).append("'");
        sb.append(", key='").append(this.key).append("'");
        sb.append('}');
        return sb.toString();
    }
}
