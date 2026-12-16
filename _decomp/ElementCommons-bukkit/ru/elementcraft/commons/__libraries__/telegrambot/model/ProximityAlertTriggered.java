// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class ProximityAlertTriggered implements Serializable
{
    private static final long serialVersionUID = 0L;
    private User traveler;
    private User watcher;
    private Integer distance;
    
    public User traveler() {
        return this.traveler;
    }
    
    public User watcher() {
        return this.watcher;
    }
    
    public Integer distance() {
        return this.distance;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ProximityAlertTriggered that = (ProximityAlertTriggered)o;
        return Objects.equals(this.traveler, that.traveler) && Objects.equals(this.watcher, that.watcher) && Objects.equals(this.distance, that.distance);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.traveler, this.watcher, this.distance);
    }
    
    @Override
    public String toString() {
        return "ProximityAlertTriggered{traveler=" + this.traveler + ", watcher=" + this.watcher + ", distance=" + this.distance + '}';
    }
}
