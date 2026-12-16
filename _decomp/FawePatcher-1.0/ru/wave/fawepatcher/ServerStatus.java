// 
// Decompiled by Procyon v0.6.0
// 

package ru.wave.fawepatcher;

import lombok.Generated;
import java.util.HashMap;
import java.util.Map;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class ServerStatus
{
    @SerializedName("keep-alive")
    @Expose
    private long keepAlive;
    @SerializedName("ports")
    @Expose
    private Map<String, Integer> ports;
    
    @Generated
    public ServerStatus() {
        this.ports = new HashMap<String, Integer>();
    }
    
    @Generated
    public long getKeepAlive() {
        return this.keepAlive;
    }
    
    @Generated
    public Map<String, Integer> getPorts() {
        return this.ports;
    }
    
    @Generated
    public void setKeepAlive(final long keepAlive) {
        this.keepAlive = keepAlive;
    }
    
    @Generated
    public void setPorts(final Map<String, Integer> ports) {
        this.ports = ports;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ServerStatus)) {
            return false;
        }
        final ServerStatus other = (ServerStatus)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getKeepAlive() != other.getKeepAlive()) {
            return false;
        }
        final Object this$ports = this.getPorts();
        final Object other$ports = other.getPorts();
        if (this$ports == null) {
            if (other$ports == null) {
                return true;
            }
        }
        else if (this$ports.equals(other$ports)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof ServerStatus;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final long $keepAlive = this.getKeepAlive();
        result = result * 59 + (int)($keepAlive >>> 32 ^ $keepAlive);
        final Object $ports = this.getPorts();
        result = result * 59 + (($ports == null) ? 43 : $ports.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "ServerStatus(keepAlive=" + this.getKeepAlive() + ", ports=" + String.valueOf(this.getPorts());
    }
}
