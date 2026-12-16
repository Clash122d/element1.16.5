// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementdummy.repository.entity;

import lombok.Generated;
import java.lang.reflect.Type;
import org.bukkit.Location;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Table;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;

@Entity(name = "element_dummies")
@Table(name = "element_dummies")
public class DummyEntity
{
    private static final Gson GSON;
    @Id
    @Column(name = "location", nullable = false)
    private String location;
    @Column(name = "custom_name")
    private String customName;
    
    public static DummyEntity fromLocation(final Location location, final String customName) {
        final String json = DummyEntity.GSON.toJson((Object)new SerializedLocation(location.getWorld().getName(), location.getX(), location.getY(), location.getZ()), (Type)SerializedLocation.class);
        return new DummyEntity(json, customName);
    }
    
    @Generated
    public String getLocation() {
        return this.location;
    }
    
    @Generated
    public String getCustomName() {
        return this.customName;
    }
    
    @Generated
    public void setLocation(final String location) {
        this.location = location;
    }
    
    @Generated
    public void setCustomName(final String customName) {
        this.customName = customName;
    }
    
    @Generated
    public DummyEntity() {
    }
    
    @Generated
    public DummyEntity(final String location, final String customName) {
        this.location = location;
        this.customName = customName;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof DummyEntity)) {
            return false;
        }
        final DummyEntity other = (DummyEntity)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$location = this.getLocation();
        final Object other$location = other.getLocation();
        if (this$location == null) {
            if (other$location == null) {
                return true;
            }
        }
        else if (this$location.equals(other$location)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof DummyEntity;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $location = this.getLocation();
        result = result * 59 + (($location == null) ? 43 : $location.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "DummyEntity(location=" + this.getLocation() + ", customName=" + this.getCustomName();
    }
    
    static {
        GSON = new Gson();
    }
}
