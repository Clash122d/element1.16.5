// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.support;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UnblockScreenTutorialFields implements UnblockScreenItem, Validable
{
    @SerializedName("questions")
    private List<UnblockScreenTutorialQuestions> questions;
    @SerializedName("target")
    private String target;
    @SerializedName("type")
    @Required
    private UnblockScreenTutorialFieldsType type;
    
    public List<UnblockScreenTutorialQuestions> getQuestions() {
        return this.questions;
    }
    
    public UnblockScreenTutorialFields setQuestions(final List<UnblockScreenTutorialQuestions> questions) {
        this.questions = questions;
        return this;
    }
    
    public String getTarget() {
        return this.target;
    }
    
    public UnblockScreenTutorialFields setTarget(final String target) {
        this.target = target;
        return this;
    }
    
    public UnblockScreenTutorialFieldsType getType() {
        return this.type;
    }
    
    public UnblockScreenTutorialFields setType(final UnblockScreenTutorialFieldsType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.questions, this.type, this.target);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UnblockScreenTutorialFields unblockScreenTutorialFields = (UnblockScreenTutorialFields)o;
        return Objects.equals(this.questions, unblockScreenTutorialFields.questions) && Objects.equals(this.type, unblockScreenTutorialFields.type) && Objects.equals(this.target, unblockScreenTutorialFields.target);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UnblockScreenTutorialFields{");
        sb.append("questions=").append(this.questions);
        sb.append(", type='").append(this.type).append("'");
        sb.append(", target='").append(this.target).append("'");
        sb.append('}');
        return sb.toString();
    }
}
