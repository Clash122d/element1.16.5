// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining;

import ru.cwcode.soul_krt.elementcraft.elementtraining.commands.Commands;
import ru.cwcode.soul_krt.elementcraft.elementtraining.commands.executors.SetPropertyGeneralLocationSpawnExecutor;
import ru.cwcode.soul_krt.elementcraft.elementtraining.commands.executors.level.RollbackLevelSaveExecutor;
import ru.cwcode.soul_krt.elementcraft.elementtraining.commands.executors.level.SaveLevelSaveExecutor;
import ru.cwcode.commands.arguments.basic.StringArg;
import ru.cwcode.soul_krt.elementcraft.elementtraining.commands.executors.level.SetupLevelExecutor;
import ru.cwcode.commands.paperplatform.argument.PlayerArg;
import ru.cwcode.soul_krt.elementcraft.elementtraining.commands.executors.SetPassedLevelExecutor;
import ru.cwcode.commands.arguments.basic.BooleanArg;
import ru.cwcode.soul_krt.elementcraft.elementtraining.commands.executors.RunTrainingOnJoinExecutor;
import ru.cwcode.soul_krt.elementcraft.elementtraining.commands.executors.level.LeaveExecutor;
import ru.cwcode.commands.arguments.basic.IntegerArg;
import ru.cwcode.soul_krt.elementcraft.elementtraining.commands.executors.level.ChoiceExecutor;
import ru.cwcode.commands.executor.AbstractExecutor;
import ru.cwcode.commands.Argument;
import ru.cwcode.commands.arguments.ExactStringArg;
import ru.cwcode.soul_krt.elementcraft.elementtraining.commands.executors.level.TrainExecutor;
import ru.cwcode.commands.ArgumentSet;
import ru.cwcode.commands.Command;
import ru.cwcode.tkach.refreshmenu.MenuManager;
import ru.cwcode.tkach.refreshmenu.RefreshMenu;
import org.bukkit.plugin.java.JavaPlugin;
import ru.cwcode.cwutils.dynamicBossBar.personal.DynamicBossBarManager;
import com.sk89q.worldedit.WorldEdit;
import ru.cwcode.tkach.locale.platform.MiniLocale;
import ru.cwcode.tkach.locale.paper.modern.MiniLocaleNew;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.LevelRunnerService;
import ru.cwcode.tkach.minedi.extension.paper.PaperPlatform;

public final class ElementTraining extends PaperPlatform
{
    private static LevelRunnerService levelRunnerService;
    
    public void onLoad() {
        MiniLocale.setInstance((MiniLocale)new MiniLocaleNew());
        super.onLoad();
    }
    
    public void onEnable() {
        this.diApplication.getContainer().registerSingleton((Object)WorldEdit.getInstance(), (Class)WorldEdit.class);
        this.diApplication.getContainer().registerSingleton((Object)new DynamicBossBarManager((JavaPlugin)this, true, 0), (Class)DynamicBossBarManager.class);
        this.diApplication.getContainer().registerSingleton((Object)RefreshMenu.getManager((JavaPlugin)this), (Class)MenuManager.class);
        super.onEnable();
        new Command("elementtraining", "$").arguments(new ArgumentSet[] { new ArgumentSet((AbstractExecutor)new TrainExecutor(), new ExactStringArg("train"), new Argument[0]).blockForNonPlayers(), new ArgumentSet((AbstractExecutor)new ChoiceExecutor(), new ExactStringArg("choice"), new Argument[] { (Argument)new IntegerArg("level").setMin(1) }).blockForNonPlayers(), new ArgumentSet((AbstractExecutor)new LeaveExecutor(), new ExactStringArg("leave"), new Argument[0]).blockForNonPlayers() }).subCommands(new Command[] { new Command("admin", "$elementtraining.admin").subCommands(new Command[] { this.paperReload(), new Command("run-training-on-join").arguments(new ArgumentSet[] { new ArgumentSet((AbstractExecutor)new RunTrainingOnJoinExecutor(), new Argument[] { (Argument)new BooleanArg("\u0432\u043a\u043b", "\u0432\u044b\u043a\u043b") }) }), new Command("set-passed-level").arguments(new ArgumentSet[] { new ArgumentSet((AbstractExecutor)new SetPassedLevelExecutor(), new Argument[] { (Argument)new PlayerArg(), (Argument)new IntegerArg("level").setMin(-1) }) }), new Command("setup").arguments(new ArgumentSet[] { new ArgumentSet((AbstractExecutor)new SetupLevelExecutor(), new Argument[] { (Argument)new IntegerArg("level").setMin(1), (Argument)new StringArg("world"), (Argument)new StringArg("schematic") }).blockForNonPlayers() }), new Command("save").arguments(new ArgumentSet[] { new ArgumentSet((AbstractExecutor)new SaveLevelSaveExecutor(), new Argument[] { (Argument)new IntegerArg("level").setMin(1) }).blockForNonPlayers() }), new Command("rollback").arguments(new ArgumentSet[] { new ArgumentSet((AbstractExecutor)new RollbackLevelSaveExecutor(), new Argument[] { (Argument)new IntegerArg("level").setMin(1) }).blockForNonPlayers() }), new Command("set-property").arguments(new ArgumentSet[] { new ArgumentSet((AbstractExecutor)new SetPropertyGeneralLocationSpawnExecutor(), new ExactStringArg("general"), new Argument[] { (Argument)new ExactStringArg("location-spawn") }).blockForNonPlayers() }).arguments(Commands.getLevelArguments()).arguments(Commands.getFirstLevelArguments()) }) }).register();
    }
    
    public void onDisable() {
        super.onDisable();
        ElementTraining.levelRunnerService.handeServerDisable();
    }
}
