// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.util;

import java.time.ZonedDateTime;
import com.google.gson.JsonObject;
import java.util.Date;

public class BGameVersion implements GameVersion
{
    private final String id;
    private final String name;
    private final boolean stable;
    private final int worldVersion;
    private final int protocolVersion;
    private final Date buildTime;
    private final String releaseTarget;
    
    public BGameVersion(final JsonObject jsonObject) {
        this.id = jsonObject.get("id").getAsString();
        this.name = jsonObject.get("name").getAsString();
        if (jsonObject.has("release_target")) {
            this.releaseTarget = jsonObject.get("release_target").getAsString();
        }
        else {
            this.releaseTarget = null;
        }
        this.stable = jsonObject.get("stable").getAsBoolean();
        this.worldVersion = jsonObject.get("world_version").getAsInt();
        this.protocolVersion = jsonObject.get("protocol_version").getAsInt();
        this.buildTime = Date.from(ZonedDateTime.parse(jsonObject.get("build_time").getAsString()).toInstant());
    }
    
    @Override
    public String getId() {
        return this.id;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public boolean isStable() {
        return this.stable;
    }
    
    @Override
    public int getWorldVersion() {
        return this.worldVersion;
    }
    
    @Override
    public int getProtocolVersion() {
        return this.protocolVersion;
    }
    
    @Override
    public Date getBuildTime() {
        return this.buildTime;
    }
    
    @Override
    public String getReleaseTarget() {
        return this.releaseTarget;
    }
    
    @Override
    public String toString() {
        return "BGameVersion{id='" + this.id + "', name='" + this.name + "', stable=" + this.stable + ", worldVersion=" + this.worldVersion + ", protocolVersion=" + this.protocolVersion + ", buildTime=" + String.valueOf(this.buildTime) + ", releaseTarget='" + this.releaseTarget + "'}";
    }
}
