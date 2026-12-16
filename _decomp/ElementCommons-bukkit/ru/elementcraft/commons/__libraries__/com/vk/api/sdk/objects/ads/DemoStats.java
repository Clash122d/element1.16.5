// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class DemoStats implements Validable
{
    @SerializedName("id")
    private Integer id;
    @SerializedName("stats")
    private List<DemostatsFormat> stats;
    @SerializedName("type")
    private ObjectType type;
    
    public Integer getId() {
        return this.id;
    }
    
    public DemoStats setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public List<DemostatsFormat> getStats() {
        return this.stats;
    }
    
    public DemoStats setStats(final List<DemostatsFormat> stats) {
        this.stats = stats;
        return this;
    }
    
    public ObjectType getType() {
        return this.type;
    }
    
    public DemoStats setType(final ObjectType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.stats, this.id, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DemoStats demoStats = (DemoStats)o;
        return Objects.equals(this.stats, demoStats.stats) && Objects.equals(this.id, demoStats.id) && Objects.equals(this.type, demoStats.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("DemoStats{");
        sb.append("stats=").append(this.stats);
        sb.append(", id=").append(this.id);
        sb.append(", type=").append(this.type);
        sb.append('}');
        return sb.toString();
    }
}
