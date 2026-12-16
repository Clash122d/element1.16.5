// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.support;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonPrimitive;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UnblockScreenStepperQuestions implements Validable
{
    @SerializedName("no_desc")
    private JsonPrimitive noDesc;
    @SerializedName("step")
    private Number step;
    @SerializedName("target_screen")
    @Required
    private String targetScreen;
    @SerializedName("title")
    @Required
    private String title;
    @SerializedName("yes_desc")
    private JsonPrimitive yesDesc;
    
    public JsonPrimitive getNoDesc() {
        return this.noDesc;
    }
    
    public UnblockScreenStepperQuestions setNoDesc(final JsonPrimitive noDesc) {
        this.noDesc = noDesc;
        return this;
    }
    
    public Number getStep() {
        return this.step;
    }
    
    public UnblockScreenStepperQuestions setStep(final Number step) {
        this.step = step;
        return this;
    }
    
    public String getTargetScreen() {
        return this.targetScreen;
    }
    
    public UnblockScreenStepperQuestions setTargetScreen(final String targetScreen) {
        this.targetScreen = targetScreen;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public UnblockScreenStepperQuestions setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public JsonPrimitive getYesDesc() {
        return this.yesDesc;
    }
    
    public UnblockScreenStepperQuestions setYesDesc(final JsonPrimitive yesDesc) {
        this.yesDesc = yesDesc;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.noDesc, this.yesDesc, this.step, this.targetScreen, this.title);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UnblockScreenStepperQuestions unblockScreenStepperQuestions = (UnblockScreenStepperQuestions)o;
        return Objects.equals(this.yesDesc, unblockScreenStepperQuestions.yesDesc) && Objects.equals(this.step, unblockScreenStepperQuestions.step) && Objects.equals(this.targetScreen, unblockScreenStepperQuestions.targetScreen) && Objects.equals(this.title, unblockScreenStepperQuestions.title) && Objects.equals(this.noDesc, unblockScreenStepperQuestions.noDesc);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UnblockScreenStepperQuestions{");
        sb.append("yesDesc=").append(this.yesDesc);
        sb.append(", step=").append(this.step);
        sb.append(", targetScreen='").append(this.targetScreen).append("'");
        sb.append(", title='").append(this.title).append("'");
        sb.append(", noDesc=").append(this.noDesc);
        sb.append('}');
        return sb.toString();
    }
}
