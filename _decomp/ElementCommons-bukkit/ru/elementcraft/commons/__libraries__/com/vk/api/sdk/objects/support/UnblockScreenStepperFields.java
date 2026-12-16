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

public class UnblockScreenStepperFields implements UnblockScreenItem, Validable
{
    @SerializedName("questions")
    private List<UnblockScreenStepperQuestions> questions;
    @SerializedName("target")
    private String target;
    @SerializedName("type")
    @Required
    private UnblockScreenStepperFieldsType type;
    
    public List<UnblockScreenStepperQuestions> getQuestions() {
        return this.questions;
    }
    
    public UnblockScreenStepperFields setQuestions(final List<UnblockScreenStepperQuestions> questions) {
        this.questions = questions;
        return this;
    }
    
    public String getTarget() {
        return this.target;
    }
    
    public UnblockScreenStepperFields setTarget(final String target) {
        this.target = target;
        return this;
    }
    
    public UnblockScreenStepperFieldsType getType() {
        return this.type;
    }
    
    public UnblockScreenStepperFields setType(final UnblockScreenStepperFieldsType type) {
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
        final UnblockScreenStepperFields unblockScreenStepperFields = (UnblockScreenStepperFields)o;
        return Objects.equals(this.questions, unblockScreenStepperFields.questions) && Objects.equals(this.type, unblockScreenStepperFields.type) && Objects.equals(this.target, unblockScreenStepperFields.target);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UnblockScreenStepperFields{");
        sb.append("questions=").append(this.questions);
        sb.append(", type='").append(this.type).append("'");
        sb.append(", target='").append(this.target).append("'");
        sb.append('}');
        return sb.toString();
    }
}
