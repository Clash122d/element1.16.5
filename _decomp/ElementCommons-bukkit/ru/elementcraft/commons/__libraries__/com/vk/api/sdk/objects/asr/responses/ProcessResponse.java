// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.asr.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ProcessResponse implements Validable
{
    @SerializedName("task_id")
    @Required
    private String taskId;
    
    public String getTaskId() {
        return this.taskId;
    }
    
    public ProcessResponse setTaskId(final String taskId) {
        this.taskId = taskId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.taskId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ProcessResponse processResponse = (ProcessResponse)o;
        return Objects.equals(this.taskId, processResponse.taskId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ProcessResponse{");
        sb.append("taskId='").append(this.taskId).append("'");
        sb.append('}');
        return sb.toString();
    }
}
