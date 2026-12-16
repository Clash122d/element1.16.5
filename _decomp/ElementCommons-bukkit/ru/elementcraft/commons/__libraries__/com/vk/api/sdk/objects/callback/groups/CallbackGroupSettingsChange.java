// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.groups;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;

public class CallbackGroupSettingsChange<T>
{
    @SerializedName("old_value")
    private T oldValue;
    @SerializedName("new_value")
    private T newValue;
    
    public T getOldValue() {
        return this.oldValue;
    }
    
    public T getNewValue() {
        return this.newValue;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CallbackGroupSettingsChange<?> that = (CallbackGroupSettingsChange<?>)o;
        return Objects.equals(this.oldValue, that.oldValue) && Objects.equals(this.newValue, that.newValue);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.oldValue, this.newValue);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("CallbackGroupSettingsChange{");
        sb.append("newValue=").append(this.newValue);
        sb.append(", oldValue=").append(this.oldValue);
        sb.append('}');
        return sb.toString();
    }
}
