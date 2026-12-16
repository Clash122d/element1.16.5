// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.commands.subs;

import java.nio.file.Path;
import me.filoghost.holographicdisplays.plugin.internal.hologram.InternalHologram;
import me.filoghost.holographicdisplays.plugin.format.ColorScheme;
import me.filoghost.holographicdisplays.plugin.util.FileUtils;
import me.filoghost.holographicdisplays.plugin.event.InternalHologramChangeEvent;
import me.filoghost.holographicdisplays.plugin.config.InternalHologramLoadException;
import me.filoghost.holographicdisplays.plugin.config.InternalHologramLineParser;
import me.filoghost.holographicdisplays.plugin.internal.hologram.InternalHologramLine;
import java.util.ArrayList;
import me.filoghost.holographicdisplays.plugin.format.DisplayFormat;
import java.io.IOException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.validation.CommandException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.logging.Log;
import java.nio.file.Files;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub.SubCommandContext;
import org.bukkit.command.CommandSender;
import java.util.Arrays;
import net.md_5.bungee.api.ChatColor;
import java.util.List;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.CommandContext;
import me.filoghost.holographicdisplays.plugin.commands.InternalHologramEditor;

public class ReadTextCommand extends LineEditingCommand
{
    private final InternalHologramEditor hologramEditor;
    
    public ReadTextCommand(final InternalHologramEditor hologramEditor) {
        super("readText", new String[] { "readLines" });
        this.setMinArgs(2);
        this.setUsageArgs("<hologram> <fileWithExtension>");
        this.hologramEditor = hologramEditor;
    }
    
    @Override
    public List<String> getDescription(final CommandContext context) {
        return Arrays.asList("Reads the lines from a text file. Tutorial:", "1) Create a new text file in the plugin's folder", "2) Do not use spaces in the name", "3) Each line will be a line in the hologram", "4) Do " + this.getFullUsageText(context), "", "Example: you have a file named \"info.txt\", and you want", "to paste it in the hologram named \"test\". In this case you", "would execute " + ChatColor.YELLOW + "/" + context.getRootLabel() + " " + this.getName() + " test info.txt");
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final SubCommandContext context) throws CommandException {
        final InternalHologram hologram = this.hologramEditor.getExistingHologram(args[0]);
        final String fileName = args[1];
        final Path fileToRead = this.hologramEditor.getUserReadableFile(fileName);
        List<String> serializedLines;
        try {
            serializedLines = Files.readAllLines(fileToRead);
        }
        catch (final IOException e) {
            Log.warning("Error while reading a file", e);
            throw new CommandException("I/O error while reading the file. Is it in use?");
        }
        int linesAmount = serializedLines.size();
        if (linesAmount > 40) {
            DisplayFormat.sendWarning(sender, "The file is too long, only the first 40 lines will be used.");
            linesAmount = 40;
        }
        final List<InternalHologramLine> newLines = new ArrayList<InternalHologramLine>();
        for (int i = 0; i < linesAmount; ++i) {
            try {
                final InternalHologramLine line = InternalHologramLineParser.parseLine(serializedLines.get(i));
                newLines.add(line);
            }
            catch (final InternalHologramLoadException e2) {
                throw new CommandException("Error at line " + (i + 1) + ": " + e2.getMessage());
            }
        }
        hologram.setLines(newLines);
        this.hologramEditor.saveChanges(hologram, InternalHologramChangeEvent.ChangeType.EDIT_LINES);
        if (FileUtils.hasFileExtension(fileToRead, "jpg", "png", "jpeg", "gif")) {
            DisplayFormat.sendWarning(sender, "It looks like the file is an image. If it is, you should use instead /" + context.getRootLabel() + " readImage.");
        }
        sender.sendMessage(ColorScheme.PRIMARY + "Hologram content replaced with " + linesAmount + " lines from the file.");
    }
}
