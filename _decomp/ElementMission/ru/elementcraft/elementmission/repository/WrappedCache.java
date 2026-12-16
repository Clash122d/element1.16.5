// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmission.repository;

import lombok.Generated;
import ru.elementcraft.elementmission.repository.entity.MissionEntity;
import java.util.UUID;

public class WrappedCache
{
    private final UUID id;
    private MissionEntity data;
    
    @Generated
    public UUID getId() {
        return this.id;
    }
    
    @Generated
    public MissionEntity getData() {
        return this.data;
    }
    
    @Generated
    public void setData(final MissionEntity data) {
        this.data = data;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof WrappedCache)) {
            return false;
        }
        final WrappedCache other = (WrappedCache)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$id = this.getId();
        final Object other$id = other.getId();
        Label_0065: {
            if (this$id == null) {
                if (other$id == null) {
                    break Label_0065;
                }
            }
            else if (this$id.equals(other$id)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$data = this.getData();
        final Object other$data = other.getData();
        if (this$data == null) {
            if (other$data == null) {
                return true;
            }
        }
        else if (this$data.equals(other$data)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof WrappedCache;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $id = this.getId();
        result = result * 59 + (($id == null) ? 43 : $id.hashCode());
        final Object $data = this.getData();
        result = result * 59 + (($data == null) ? 43 : $data.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "WrappedCache(id=" + String.valueOf(this.getId()) + ", data=" + String.valueOf(this.getData());
    }
    
    @Generated
    public WrappedCache(final UUID id) {
        this.data = null;
        this.id = id;
    }
    
    @Generated
    public WrappedCache(final UUID id, final MissionEntity data) {
        this.data = null;
        this.id = id;
        this.data = data;
    }
}
