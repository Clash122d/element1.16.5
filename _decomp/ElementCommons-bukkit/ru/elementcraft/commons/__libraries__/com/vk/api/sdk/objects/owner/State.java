// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.owner;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class State implements Validable
{
    @SerializedName("description")
    private String description;
    @SerializedName("state")
    private StateState state;
    
    public String getDescription() {
        return this.description;
    }
    
    public State setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public StateState getState() {
        return this.state;
    }
    
    public State setState(final StateState state) {
        this.state = state;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.description, this.state);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final State state = (State)o;
        return Objects.equals(this.description, state.description) && Objects.equals(state, state.state);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("State{");
        sb.append("description='").append(this.description).append("'");
        sb.append(", state=").append(this.state);
        sb.append('}');
        return sb.toString();
    }
}
