// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.trait.trait;

import net.citizensnpcs.api.exception.NPCLoadException;
import net.citizensnpcs.api.util.DataKey;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.command.CommandSender;
import java.util.UUID;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("owner")
public class Owner extends Trait
{
    private UUID uuid;
    
    public Owner() {
        super("owner");
        this.uuid = null;
    }
    
    @Deprecated
    public String getOwner() {
        return (this.uuid == null) ? "SERVER" : this.uuid.toString();
    }
    
    public UUID getOwnerId() {
        return this.uuid;
    }
    
    public boolean isOwnedBy(final CommandSender sender) {
        return sender != null && ((this.uuid == null && sender instanceof ConsoleCommandSender) || (sender instanceof OfflinePlayer && this.uuid != null && this.uuid.equals(((OfflinePlayer)sender).getUniqueId())) || sender.hasPermission("citizens.admin") || (this.uuid == null && sender.hasPermission("citizens.admin")));
    }
    
    public boolean isOwnedBy(final String name) {
        return (this.uuid == null) ? "SERVER".equals(name) : (this.uuid != null && this.uuid.toString().equalsIgnoreCase(name));
    }
    
    public boolean isOwnedBy(final UUID other) {
        return (this.uuid == null) ? (other == null) : this.uuid.equals(other);
    }
    
    @Override
    public void load(final DataKey key) throws NPCLoadException {
        if (key.keyExists("uuid") && !key.getString("uuid").isEmpty()) {
            this.uuid = UUID.fromString(key.getString("uuid"));
        }
        else {
            this.uuid = null;
        }
        key.removeKey("owner");
    }
    
    @Override
    public void save(final DataKey key) {
        key.setString("uuid", (this.uuid == null) ? "" : this.uuid.toString());
    }
    
    public void setOwner(final CommandSender sender) {
        if (sender instanceof OfflinePlayer) {
            this.uuid = ((OfflinePlayer)sender).getUniqueId();
        }
        else {
            this.uuid = null;
        }
    }
    
    @Deprecated
    public void setOwner(final String owner) {
        this.setOwner(owner, null);
    }
    
    @Deprecated
    public void setOwner(final String owner, final UUID uuid) {
        this.uuid = uuid;
    }
    
    public void setOwner(final UUID uuid) {
        this.uuid = uuid;
    }
    
    @Override
    public String toString() {
        return "Owner{" + this.uuid + "}";
    }
}
