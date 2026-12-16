// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.config;

import lombok.Generated;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import org.bukkit.Location;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.tkach.minedi.common.cwcode.config.ReloadableYmlConfig;

@Config(path = "config/general")
public class GeneralConfig extends ReloadableYmlConfig
{
    @JsonProperty("location-spawn")
    private Location locationSpawn;
    @JsonProperty("run-training-on-join")
    private boolean runTrainingOnJoin;
    @JsonProperty("training-is-mandatory")
    private boolean trainingIsMandatory;
    @JsonProperty("can-retake-training")
    private boolean canRetakeTraining;
    
    private GeneralConfig() {
        this.runTrainingOnJoin = true;
        this.trainingIsMandatory = false;
        this.canRetakeTraining = true;
    }
    
    public boolean saveAllEnabled() {
        return false;
    }
    
    @Generated
    public Location getLocationSpawn() {
        return this.locationSpawn;
    }
    
    @Generated
    public boolean isRunTrainingOnJoin() {
        return this.runTrainingOnJoin;
    }
    
    @Generated
    public boolean isTrainingIsMandatory() {
        return this.trainingIsMandatory;
    }
    
    @Generated
    public boolean isCanRetakeTraining() {
        return this.canRetakeTraining;
    }
    
    @Generated
    public void setLocationSpawn(final Location locationSpawn) {
        this.locationSpawn = locationSpawn;
    }
    
    @Generated
    public void setRunTrainingOnJoin(final boolean runTrainingOnJoin) {
        this.runTrainingOnJoin = runTrainingOnJoin;
    }
    
    @Generated
    public void setTrainingIsMandatory(final boolean trainingIsMandatory) {
        this.trainingIsMandatory = trainingIsMandatory;
    }
    
    @Generated
    public void setCanRetakeTraining(final boolean canRetakeTraining) {
        this.canRetakeTraining = canRetakeTraining;
    }
}
