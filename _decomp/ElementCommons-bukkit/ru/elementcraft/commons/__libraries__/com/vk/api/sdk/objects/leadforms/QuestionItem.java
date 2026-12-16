// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.leadforms;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class QuestionItem implements Validable
{
    @SerializedName("key")
    @Required
    private String key;
    @SerializedName("label")
    private String label;
    @SerializedName("options")
    private List<QuestionItemOption> options;
    @SerializedName("type")
    @Required
    private QuestionItemType type;
    
    public String getKey() {
        return this.key;
    }
    
    public QuestionItem setKey(final String key) {
        this.key = key;
        return this;
    }
    
    public String getLabel() {
        return this.label;
    }
    
    public QuestionItem setLabel(final String label) {
        this.label = label;
        return this;
    }
    
    public List<QuestionItemOption> getOptions() {
        return this.options;
    }
    
    public QuestionItem setOptions(final List<QuestionItemOption> options) {
        this.options = options;
        return this;
    }
    
    public QuestionItemType getType() {
        return this.type;
    }
    
    public QuestionItem setType(final QuestionItemType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.options, this.label, this.type, this.key);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final QuestionItem questionItem = (QuestionItem)o;
        return Objects.equals(this.options, questionItem.options) && Objects.equals(this.label, questionItem.label) && Objects.equals(this.type, questionItem.type) && Objects.equals(this.key, questionItem.key);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("QuestionItem{");
        sb.append("options=").append(this.options);
        sb.append(", label='").append(this.label).append("'");
        sb.append(", type='").append(this.type).append("'");
        sb.append(", key='").append(this.key).append("'");
        sb.append('}');
        return sb.toString();
    }
}
