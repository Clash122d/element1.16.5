// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.actions;

import lombok.Generated;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import lombok.NonNull;

public class Action
{
    private final ActionType type;
    private String data;
    
    public Action(@NonNull final String string) {
        if (string == null) {
            throw new NullPointerException("string is marked non-null but is null");
        }
        if (string.contains(":")) {
            final String[] spl = string.split(":", 2);
            this.type = ActionType.getByName(spl[0]);
            this.data = ((spl.length > 1) ? spl[1] : "");
        }
        else {
            this.type = ActionType.getByName(string);
            this.data = null;
        }
        if (this.type == null) {
            throw new IllegalArgumentException("Invalid action type in action: " + string);
        }
    }
    
    public Action(@NonNull final ActionType type, @Nullable final String data) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        this.type = type;
        this.data = data;
    }
    
    public boolean execute(final Player player) {
        return this.type.execute(player, this.data);
    }
    
    @Override
    public String toString() {
        return (this.data == null) ? this.type.getName() : String.format("%s:%s", this.type.getName(), this.data);
    }
    
    @Generated
    public ActionType getType() {
        return this.type;
    }
    
    @Generated
    public String getData() {
        return this.data;
    }
    
    @Generated
    public void setData(final String data) {
        this.data = data;
    }
}
