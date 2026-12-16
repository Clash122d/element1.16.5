// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.asr;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Task implements Validable
{
    @SerializedName("id")
    @Required
    private String id;
    @SerializedName("status")
    @Required
    private TaskStatus status;
    @SerializedName("text")
    @Required
    private String text;
    
    public String getId() {
        return this.id;
    }
    
    public Task setId(final String id) {
        this.id = id;
        return this;
    }
    
    public TaskStatus getStatus() {
        return this.status;
    }
    
    public Task setStatus(final TaskStatus status) {
        this.status = status;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public Task setText(final String text) {
        this.text = text;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.text, this.status);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Task task = (Task)o;
        return Objects.equals(this.id, task.id) && Objects.equals(this.text, task.text) && Objects.equals(this.status, task.status);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Task{");
        sb.append("id='").append(this.id).append("'");
        sb.append(", text='").append(this.text).append("'");
        sb.append(", status='").append(this.status).append("'");
        sb.append('}');
        return sb.toString();
    }
}
