// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining;

import lombok.Generated;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.TrainingSQLService;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.MessageService;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.LevelRunnerService;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.LevelRunnerFactory;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.LevelDataService;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.LevelArenaService;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.HologramService;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.levelconfiguration.FirstLevelConfigurationService;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.levelconfiguration.ConfigurationServiceProvider;

public final class ElementTrainingAPI
{
    private static ConfigurationServiceProvider configurationServiceProvider;
    private static FirstLevelConfigurationService firstLevelConfigurationService;
    private static HologramService hologramService;
    private static LevelArenaService levelArenaService;
    private static LevelDataService levelDataService;
    private static LevelRunnerFactory levelRunnerFactory;
    private static LevelRunnerService levelRunnerService;
    private static MessageService messageService;
    private static TrainingSQLService trainingSQLService;
    
    @Generated
    private ElementTrainingAPI() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    @Generated
    public static ConfigurationServiceProvider getConfigurationServiceProvider() {
        return ElementTrainingAPI.configurationServiceProvider;
    }
    
    @Generated
    public static FirstLevelConfigurationService getFirstLevelConfigurationService() {
        return ElementTrainingAPI.firstLevelConfigurationService;
    }
    
    @Generated
    public static HologramService getHologramService() {
        return ElementTrainingAPI.hologramService;
    }
    
    @Generated
    public static LevelArenaService getLevelArenaService() {
        return ElementTrainingAPI.levelArenaService;
    }
    
    @Generated
    public static LevelDataService getLevelDataService() {
        return ElementTrainingAPI.levelDataService;
    }
    
    @Generated
    public static LevelRunnerFactory getLevelRunnerFactory() {
        return ElementTrainingAPI.levelRunnerFactory;
    }
    
    @Generated
    public static LevelRunnerService getLevelRunnerService() {
        return ElementTrainingAPI.levelRunnerService;
    }
    
    @Generated
    public static MessageService getMessageService() {
        return ElementTrainingAPI.messageService;
    }
    
    @Generated
    public static TrainingSQLService getTrainingSQLService() {
        return ElementTrainingAPI.trainingSQLService;
    }
}
