// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.commands;

import com.sk89q.minecraft.util.commands.NestedCommand;
import com.sk89q.worldedit.util.formatting.component.MessageBox;
import com.sk89q.worldedit.util.formatting.component.TextComponentProducer;
import java.util.Comparator;
import com.sk89q.worldedit.util.task.TaskStateComparator;
import java.lang.management.ThreadInfo;
import java.util.function.Predicate;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.ListenableFuture;
import com.sk89q.worldedit.util.task.FutureForwardingTask;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import java.util.concurrent.TimeUnit;
import com.sk89q.worldguard.util.profiler.ThreadNameFilter;
import com.sk89q.worldguard.util.profiler.ThreadIdFilter;
import com.sk89q.worldedit.util.auth.AuthorizationException;
import com.sk89q.worldedit.util.paste.ActorCallbackPaste;
import java.io.IOException;
import com.google.common.io.Files;
import java.nio.charset.StandardCharsets;
import java.io.File;
import com.sk89q.worldguard.util.report.ApplicableRegionsReport;
import com.sk89q.worldguard.util.report.ConfigReport;
import com.sk89q.worldedit.util.report.Report;
import com.sk89q.worldedit.util.report.SystemInfoReport;
import com.sk89q.worldedit.util.report.ReportList;
import com.sk89q.minecraft.util.commands.CommandPermissions;
import java.util.Iterator;
import com.sk89q.worldguard.config.ConfigurationManager;
import com.sk89q.worldedit.util.task.Task;
import java.util.List;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import java.util.logging.Handler;
import java.util.logging.Logger;
import java.util.logging.Level;
import com.sk89q.worldguard.util.logging.LoggerToChatHandler;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.minecraft.util.commands.Command;
import com.sk89q.minecraft.util.commands.CommandException;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.minecraft.util.commands.CommandContext;
import javax.annotation.Nullable;
import com.sk89q.worldguard.util.profiler.SamplerBuilder;
import com.sk89q.worldguard.WorldGuard;

public class WorldGuardCommands
{
    private final WorldGuard worldGuard;
    @Nullable
    private SamplerBuilder.Sampler activeSampler;
    
    public WorldGuardCommands(final WorldGuard worldGuard) {
        this.worldGuard = worldGuard;
    }
    
    @Command(aliases = { "version" }, desc = "Get the WorldGuard version", max = 0)
    public void version(final CommandContext args, final Actor sender) throws CommandException {
        sender.print("WorldGuard " + WorldGuard.getVersion());
        sender.print("http://www.enginehub.org");
        sender.printDebug("----------- Platforms -----------");
        sender.printDebug(String.format("* %s (%s)", this.worldGuard.getPlatform().getPlatformName(), this.worldGuard.getPlatform().getPlatformVersion()));
    }
    
    @Command(aliases = { "reload" }, desc = "Reload WorldGuard configuration", max = 0)
    @CommandPermissions({ "worldguard.reload" })
    public void reload(final CommandContext args, final Actor sender) throws CommandException {
        final List<Task<?>> tasks = WorldGuard.getInstance().getSupervisor().getTasks();
        if (!tasks.isEmpty()) {
            throw new CommandException("There are currently pending tasks. Use /wg running to monitor these tasks first.");
        }
        LoggerToChatHandler handler = null;
        Logger minecraftLogger = null;
        if (sender instanceof LocalPlayer) {
            handler = new LoggerToChatHandler(sender);
            handler.setLevel(Level.ALL);
            minecraftLogger = Logger.getLogger("com.sk89q.worldguard");
            minecraftLogger.addHandler(handler);
        }
        try {
            final ConfigurationManager config = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
            config.unload();
            config.load();
            for (final World world : WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.GAME_HOOKS).getWorlds()) {
                config.get(world);
            }
            WorldGuard.getInstance().getPlatform().getRegionContainer().reload();
            sender.print("§a\u041a\u043e\u043d\u0444\u0438\u0433\u0443\u0440\u0430\u0446\u0438\u044f WorldGuard \u043f\u0435\u0440\u0435\u0437\u0430\u0433\u0440\u0443\u0436\u0435\u043d\u0430.");
        }
        catch (final Throwable t) {
            sender.printError("Error while reloading: " + t.getMessage());
        }
        finally {
            if (minecraftLogger != null) {
                minecraftLogger.removeHandler(handler);
            }
        }
    }
    
    @Command(aliases = { "report" }, desc = "Writes a report on WorldGuard", flags = "p", max = 0)
    @CommandPermissions({ "worldguard.report" })
    public void report(final CommandContext args, final Actor sender) throws CommandException, AuthorizationException {
        final ReportList report = new ReportList("Report");
        this.worldGuard.getPlatform().addPlatformReports(report);
        report.add((Report)new SystemInfoReport());
        report.add((Report)new ConfigReport());
        if (sender instanceof LocalPlayer) {
            report.add((Report)new ApplicableRegionsReport((LocalPlayer)sender));
        }
        final String result = report.toString();
        try {
            final File dest = new File(this.worldGuard.getPlatform().getConfigDir().toFile(), "report.txt");
            Files.write((CharSequence)result, dest, StandardCharsets.UTF_8);
            sender.print("WorldGuard report written to " + dest.getAbsolutePath());
        }
        catch (final IOException e) {
            throw new CommandException("Failed to write report: " + e.getMessage());
        }
        if (args.hasFlag('p')) {
            sender.checkPermission("worldguard.report.pastebin");
            ActorCallbackPaste.pastebin(this.worldGuard.getSupervisor(), sender, result, "WorldGuard report: %s.report");
        }
    }
    
    @Command(aliases = { "profile" }, usage = "[-p] [-i <interval>] [-t <thread filter>] [<minutes>]", desc = "Profile the CPU usage of the server", min = 0, max = 1, flags = "t:i:p")
    @CommandPermissions({ "worldguard.profile" })
    public void profile(final CommandContext args, final Actor sender) throws CommandException, AuthorizationException {
        final String threadName = args.getFlag('t');
        boolean pastebin;
        if (args.hasFlag('p')) {
            sender.checkPermission("worldguard.report.pastebin");
            pastebin = true;
        }
        else {
            pastebin = false;
        }
        Predicate<ThreadInfo> threadFilter;
        if (threadName == null) {
            threadFilter = new ThreadIdFilter(Thread.currentThread().getId());
        }
        else if (threadName.equals("*")) {
            threadFilter = (thread -> true);
        }
        else {
            threadFilter = new ThreadNameFilter(threadName);
        }
        int minutes;
        if (args.argsLength() == 0) {
            minutes = 5;
        }
        else {
            minutes = args.getInteger(0);
            if (minutes < 1) {
                throw new CommandException("You must run the profile for at least 1 minute.");
            }
            if (minutes > 10) {
                throw new CommandException("You can profile for, at maximum, 10 minutes.");
            }
        }
        int interval = 20;
        if (args.hasFlag('i')) {
            interval = args.getFlagInteger('i');
            if (interval < 1 || interval > 100) {
                throw new CommandException("Interval must be between 1 and 100 (in milliseconds)");
            }
            if (interval < 10) {
                sender.printDebug("Note: A low interval may cause additional slowdown during profiling.");
            }
        }
        final SamplerBuilder.Sampler sampler;
        synchronized (this) {
            if (this.activeSampler != null) {
                throw new CommandException("A profile is currently in progress! Please use /wg stopprofile to cancel the current profile.");
            }
            final SamplerBuilder builder = new SamplerBuilder();
            builder.setThreadFilter(threadFilter);
            builder.setRunTime(minutes, TimeUnit.MINUTES);
            builder.setInterval(interval);
            final SamplerBuilder.Sampler start = builder.start();
            this.activeSampler = start;
            sampler = start;
        }
        sender.print(((TextComponent)((TextComponent)((TextComponent)TextComponent.of("Starting CPU profiling. Results will be available in " + minutes + " minutes.", TextColor.LIGHT_PURPLE).append((Component)TextComponent.newline())).append((Component)TextComponent.of("Use ", TextColor.GRAY))).append(TextComponent.of("/wg stopprofile", TextColor.AQUA).clickEvent(ClickEvent.of(ClickEvent.Action.SUGGEST_COMMAND, "/wg stopprofile")))).append((Component)TextComponent.of(" at any time to cancel CPU profiling.", TextColor.GRAY)));
        this.worldGuard.getSupervisor().monitor((Task)FutureForwardingTask.create((ListenableFuture)sampler.getFuture(), "CPU profiling for " + minutes + " minutes", (Object)sender));
        sampler.getFuture().addListener(() -> {
            synchronized (this) {
                this.activeSampler = null;
            }
            return;
        }, MoreExecutors.directExecutor());
        Futures.addCallback((ListenableFuture)sampler.getFuture(), (FutureCallback)new FutureCallback<SamplerBuilder.Sampler>() {
            public void onSuccess(final SamplerBuilder.Sampler result) {
                final String output = result.toString();
                try {
                    final File dest = new File(WorldGuardCommands.this.worldGuard.getPlatform().getConfigDir().toFile(), "profile.txt");
                    Files.write((CharSequence)output, dest, StandardCharsets.UTF_8);
                    sender.print("CPU profiling data written to " + dest.getAbsolutePath());
                }
                catch (final IOException e) {
                    sender.printError("Failed to write CPU profiling data: " + e.getMessage());
                }
                if (pastebin) {
                    ActorCallbackPaste.pastebin(WorldGuardCommands.this.worldGuard.getSupervisor(), sender, output, "Profile result: %s.profile");
                }
            }
            
            public void onFailure(final Throwable throwable) {
            }
        });
    }
    
    @Command(aliases = { "stopprofile" }, usage = "", desc = "Stop a running profile", min = 0, max = 0)
    @CommandPermissions({ "worldguard.profile" })
    public void stopProfile(final CommandContext args, final Actor sender) throws CommandException {
        synchronized (this) {
            if (this.activeSampler == null) {
                throw new CommandException("No CPU profile is currently running.");
            }
            this.activeSampler.cancel();
            this.activeSampler = null;
        }
        sender.print("The running CPU profile has been cancelled.");
    }
    
    @Command(aliases = { "flushstates", "clearstates" }, usage = "[player]", desc = "Flush the state manager", max = 1)
    @CommandPermissions({ "worldguard.flushstates" })
    public void flushStates(final CommandContext args, final Actor sender) throws CommandException {
        if (args.argsLength() == 0) {
            WorldGuard.getInstance().getPlatform().getSessionManager().resetAllStates();
            sender.print("Cleared all states.");
        }
        else {
            final LocalPlayer player = this.worldGuard.getPlatform().getMatcher().matchSinglePlayer(sender, args.getString(0));
            if (player != null) {
                WorldGuard.getInstance().getPlatform().getSessionManager().resetState(player);
                sender.print("Cleared states for player \"" + player.getName() + "\".");
            }
        }
    }
    
    @Command(aliases = { "running", "queue" }, desc = "List running tasks", max = 0)
    @CommandPermissions({ "worldguard.running" })
    public void listRunningTasks(final CommandContext args, final Actor sender) throws CommandException {
        final List<Task<?>> tasks = WorldGuard.getInstance().getSupervisor().getTasks();
        if (tasks.isEmpty()) {
            sender.print("There are currently no running tasks.");
        }
        else {
            tasks.sort((Comparator<? super Task<?>>)new TaskStateComparator());
            final MessageBox builder = new MessageBox("Running Tasks", new TextComponentProducer());
            builder.append((Component)TextComponent.of("Note: Some 'running' tasks may be waiting to be start.", TextColor.GRAY));
            for (final Task<?> task : tasks) {
                builder.append((Component)TextComponent.newline());
                builder.append((Component)TextComponent.of("(" + task.getState().name() + ") ", TextColor.BLUE));
                builder.append((Component)TextComponent.of(CommandUtils.getOwnerName(task.getOwner()) + ": ", TextColor.YELLOW));
                builder.append((Component)TextComponent.of(task.getName(), TextColor.WHITE));
            }
            sender.print((Component)builder.create());
        }
    }
    
    @Command(aliases = { "debug" }, desc = "Debugging commands")
    @NestedCommand({ DebuggingCommands.class })
    public void debug(final CommandContext args, final Actor sender) {
    }
}
