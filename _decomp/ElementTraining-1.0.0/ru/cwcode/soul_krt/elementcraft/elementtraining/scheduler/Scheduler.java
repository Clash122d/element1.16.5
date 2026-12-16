// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.scheduler;

import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.LevelRunner;
import ru.cwcode.cwutils.scheduler.annotationRepeatable.Repeat;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.LevelRunnerService;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class Scheduler
{
    private static LevelRunnerService levelRunnerService;
    
    private Scheduler() {
    }
    
    @Repeat
    private static void everyTickSync() {
        Scheduler.levelRunnerService.getRunners().forEach(leverRunner -> {
            if (!(!leverRunner.isRegistered())) {
                leverRunner.getStage().onTickPassedSync();
            }
        });
    }
    
    @Repeat(async = true)
    private static void everyTickAsync() {
        Scheduler.levelRunnerService.getRunners().forEach(leverRunner -> {
            if (!(!leverRunner.isRegistered())) {
                leverRunner.getStage().onTickPassedAsync();
            }
        });
    }
    
    @Repeat(delay = 20L)
    private static void everySecondSync() {
        Scheduler.levelRunnerService.getRunners().forEach(leverRunner -> {
            if (!(!leverRunner.isRegistered())) {
                leverRunner.getStage().onSecondPassedSync();
            }
        });
    }
    
    @Repeat(delay = 20L, async = true)
    private static void everySecondAsync() {
        Scheduler.levelRunnerService.getRunners().forEach(leverRunner -> {
            if (!(!leverRunner.isRegistered())) {
                leverRunner.getStage().onSecondPassedAsync();
            }
        });
    }
}
