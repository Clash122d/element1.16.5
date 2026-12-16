// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.commands;

import ru.cwcode.soul_krt.elementcraft.elementtraining.commands.executors.level.firstlevel.SetPropertyFirstLevelLocationNPCExecutor;
import ru.cwcode.soul_krt.elementcraft.elementtraining.commands.executors.level.SetPropertyLevelLocationPortalPos2Executor;
import ru.cwcode.soul_krt.elementcraft.elementtraining.commands.executors.level.SetPropertyLevelLocationPortalPos1Executor;
import ru.cwcode.soul_krt.elementcraft.elementtraining.commands.executors.level.SetPropertyLevelLocationTasksExecutor;
import ru.cwcode.commands.executor.AbstractExecutor;
import ru.cwcode.commands.arguments.ExactStringArg;
import ru.cwcode.commands.arguments.basic.IntegerArg;
import ru.cwcode.commands.Argument;
import ru.cwcode.soul_krt.elementcraft.elementtraining.commands.executors.level.SetPropertyLevelLocationTeleportExecutor;
import lombok.Generated;
import ru.cwcode.commands.ArgumentSet;

public final class Commands
{
    private static final ArgumentSet[] levelArguments;
    private static final ArgumentSet[] firstLevelArguments;
    
    @Generated
    private Commands() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    @Generated
    public static ArgumentSet[] getLevelArguments() {
        return Commands.levelArguments;
    }
    
    @Generated
    public static ArgumentSet[] getFirstLevelArguments() {
        return Commands.firstLevelArguments;
    }
    
    static {
        levelArguments = new ArgumentSet[] { new ArgumentSet((AbstractExecutor)new SetPropertyLevelLocationTeleportExecutor(), new Argument[] { (Argument)new IntegerArg("level").setMin(1), (Argument)new ExactStringArg("location-teleport") }).blockForNonPlayers(), new ArgumentSet((AbstractExecutor)new SetPropertyLevelLocationTasksExecutor(), new Argument[] { (Argument)new IntegerArg("level").setMin(1), (Argument)new ExactStringArg("location-tasks") }).blockForNonPlayers(), new ArgumentSet((AbstractExecutor)new SetPropertyLevelLocationPortalPos1Executor(), new Argument[] { (Argument)new IntegerArg("level").setMin(1), (Argument)new ExactStringArg("location-portal-pos-1") }).blockForNonPlayers(), new ArgumentSet((AbstractExecutor)new SetPropertyLevelLocationPortalPos2Executor(), new Argument[] { (Argument)new IntegerArg("level").setMin(1), (Argument)new ExactStringArg("location-portal-pos-2") }).blockForNonPlayers() };
        firstLevelArguments = new ArgumentSet[] { new ArgumentSet((AbstractExecutor)new SetPropertyFirstLevelLocationNPCExecutor(), new ExactStringArg("1"), new Argument[] { (Argument)new ExactStringArg("location-npc") }).blockForNonPlayers() };
    }
}
