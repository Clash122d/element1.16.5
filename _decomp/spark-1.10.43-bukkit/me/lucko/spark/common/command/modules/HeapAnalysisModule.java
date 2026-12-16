// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.command.modules;

import me.lucko.spark.lib.adventure.text.ComponentBuilder;
import java.util.function.LongConsumer;
import me.lucko.spark.common.util.FormatUtil;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.Iterator;
import me.lucko.spark.common.util.Compression;
import me.lucko.spark.common.heapdump.HeapDump;
import java.nio.file.Path;
import me.lucko.spark.proto.SparkHeapProtos;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import me.lucko.spark.common.activitylog.Activity;
import me.lucko.spark.lib.adventure.text.event.ClickEvent;
import me.lucko.spark.lib.adventure.text.TextComponent;
import me.lucko.spark.lib.protobuf.AbstractMessageLite;
import me.lucko.spark.lib.adventure.text.format.TextColor;
import me.lucko.spark.lib.adventure.text.format.NamedTextColor;
import me.lucko.spark.common.heapdump.HeapDumpSummary;
import me.lucko.spark.lib.adventure.text.Component;
import me.lucko.spark.common.command.Arguments;
import me.lucko.spark.common.command.CommandResponseHandler;
import me.lucko.spark.common.command.sender.CommandSender;
import me.lucko.spark.common.SparkPlatform;
import java.util.List;
import me.lucko.spark.common.command.tabcomplete.TabCompleter;
import me.lucko.spark.common.command.Command;
import java.util.function.Consumer;
import me.lucko.spark.common.command.CommandModule;

public class HeapAnalysisModule implements CommandModule
{
    @Override
    public void registerCommands(final Consumer<Command> consumer) {
        consumer.accept(Command.builder().aliases("heapsummary").argumentUsage("save-to-file", null).executor(HeapAnalysisModule::heapSummary).tabCompleter((platform, sender, arguments) -> TabCompleter.completeForOpts(arguments, "--save-to-file", "--run-gc-before")).build());
        consumer.accept(Command.builder().aliases("heapdump").argumentUsage("compress", "type").executor(HeapAnalysisModule::heapDump).tabCompleter((platform, sender, arguments) -> TabCompleter.completeForOpts(arguments, "--compress", "--run-gc-before", "--include-non-live")).build());
    }
    
    private static void heapSummary(final SparkPlatform platform, final CommandSender sender, final CommandResponseHandler resp, final Arguments arguments) {
        if (arguments.boolFlag("run-gc-before")) {
            resp.broadcastPrefixed(Component.text("Running garbage collector..."));
            System.gc();
        }
        resp.broadcastPrefixed(Component.text("Creating a new heap dump summary, please wait..."));
        HeapDumpSummary heapDump;
        try {
            heapDump = HeapDumpSummary.createNew();
        }
        catch (final Exception e) {
            resp.broadcastPrefixed(Component.text("An error occurred whilst inspecting the heap.", NamedTextColor.RED));
            e.printStackTrace();
            return;
        }
        final SparkHeapProtos.HeapData output = heapDump.toProto(platform, sender);
        boolean saveToFile = false;
        if (arguments.boolFlag("save-to-file")) {
            saveToFile = true;
        }
        else {
            try {
                final String key = platform.getBytebinClient().postContent(output, "application/x-spark-heap").key();
                final String url = platform.getViewerUrl() + key;
                resp.broadcastPrefixed(Component.text("Heap dump summmary output:", NamedTextColor.GOLD));
                resp.broadcast(((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text().content(url)).color((TextColor)NamedTextColor.GRAY)).clickEvent(ClickEvent.openUrl(url))).build());
                platform.getActivityLog().addToLog(Activity.urlActivity(sender, System.currentTimeMillis(), "Heap dump summary", url));
            }
            catch (final Exception e2) {
                resp.broadcastPrefixed(Component.text("An error occurred whilst uploading the data. Attempting to save to disk instead.", NamedTextColor.RED));
                e2.printStackTrace();
                saveToFile = true;
            }
        }
        if (saveToFile) {
            final Path file = platform.resolveSaveFile("heapsummary", "sparkheap");
            try {
                Files.write(file, output.toByteArray(), new OpenOption[0]);
                resp.broadcastPrefixed(((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text().content("Heap dump summary written to: ")).color((TextColor)NamedTextColor.GOLD)).append(Component.text(file.toString(), NamedTextColor.GRAY))).build());
                resp.broadcastPrefixed(Component.text("You can read the heap dump summary file using the viewer web-app - " + platform.getViewerUrl(), NamedTextColor.GRAY));
                platform.getActivityLog().addToLog(Activity.fileActivity(sender, System.currentTimeMillis(), "Heap dump summary", file.toString()));
            }
            catch (final IOException e3) {
                resp.broadcastPrefixed(Component.text("An error occurred whilst saving the data.", NamedTextColor.RED));
                e3.printStackTrace();
            }
        }
    }
    
    private static void heapDump(final SparkPlatform platform, final CommandSender sender, final CommandResponseHandler resp, final Arguments arguments) {
        final Path file = platform.resolveSaveFile("heap", HeapDump.isOpenJ9() ? "phd" : "hprof");
        final boolean liveOnly = !arguments.boolFlag("include-non-live");
        if (arguments.boolFlag("run-gc-before")) {
            resp.broadcastPrefixed(Component.text("Running garbage collector..."));
            System.gc();
        }
        resp.broadcastPrefixed(Component.text("Creating a new heap dump, please wait..."));
        try {
            HeapDump.dumpHeap(file, liveOnly);
        }
        catch (final Exception e) {
            resp.broadcastPrefixed(Component.text("An error occurred whilst creating a heap dump.", NamedTextColor.RED));
            e.printStackTrace();
            return;
        }
        resp.broadcastPrefixed(((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text().content("Heap dump written to: ")).color((TextColor)NamedTextColor.GOLD)).append(Component.text(file.toString(), NamedTextColor.GRAY))).build());
        platform.getActivityLog().addToLog(Activity.fileActivity(sender, System.currentTimeMillis(), "Heap dump", file.toString()));
        Compression compressionMethod = null;
        final Iterator<String> compressArgs = arguments.stringFlag("compress").iterator();
        if (compressArgs.hasNext()) {
            try {
                compressionMethod = Compression.valueOf(compressArgs.next().toUpperCase());
            }
            catch (final IllegalArgumentException ex) {}
        }
        if (compressionMethod != null) {
            try {
                heapDumpCompress(platform, resp, file, compressionMethod);
            }
            catch (final IOException e2) {
                e2.printStackTrace();
            }
        }
    }
    
    private static void heapDumpCompress(final SparkPlatform platform, final CommandResponseHandler resp, final Path file, final Compression method) throws IOException {
        resp.broadcastPrefixed(Component.text("Compressing heap dump, please wait..."));
        final long size = Files.size(file);
        final AtomicLong lastReport = new AtomicLong(System.currentTimeMillis());
        final LongConsumer progressHandler = progress -> {
            final long timeSinceLastReport = System.currentTimeMillis() - lastReport.get();
            if (timeSinceLastReport > TimeUnit.SECONDS.toMillis(5L)) {
                lastReport.set(System.currentTimeMillis());
                platform.getPlugin().executeAsync(() -> resp.broadcastPrefixed(((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).color((TextColor)NamedTextColor.GRAY)).append(Component.text("Compressed "))).append(Component.text(FormatUtil.formatBytes(progress), NamedTextColor.GOLD))).append(Component.text(" / "))).append(Component.text(FormatUtil.formatBytes(size), NamedTextColor.GOLD))).append(Component.text(" so far... ("))).append(Component.text(FormatUtil.percent((double)progress, (double)size), NamedTextColor.GREEN))).append(Component.text(")"))).build()));
            }
            return;
        };
        final Path compressedFile = method.compress(file, progressHandler);
        final long compressedSize = Files.size(compressedFile);
        resp.broadcastPrefixed(((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).color((TextColor)NamedTextColor.GRAY)).append(Component.text("Compression complete: "))).append(Component.text(FormatUtil.formatBytes(size), NamedTextColor.GOLD))).append(Component.text(" --> "))).append(Component.text(FormatUtil.formatBytes(compressedSize), NamedTextColor.GOLD))).append(Component.text(" ("))).append(Component.text(FormatUtil.percent((double)compressedSize, (double)size), NamedTextColor.GREEN))).append(Component.text(")"))).build());
        resp.broadcastPrefixed(((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text().content("Compressed heap dump written to: ")).color((TextColor)NamedTextColor.GOLD)).append(Component.text(compressedFile.toString(), NamedTextColor.GRAY))).build());
    }
}
