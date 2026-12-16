// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.commands.subs;

import java.util.Iterator;
import java.nio.file.Path;
import java.awt.image.BufferedImage;
import me.filoghost.holographicdisplays.plugin.internal.hologram.InternalHologram;
import me.filoghost.holographicdisplays.plugin.format.ColorScheme;
import me.filoghost.holographicdisplays.plugin.event.InternalHologramChangeEvent;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Colors;
import me.filoghost.holographicdisplays.plugin.internal.hologram.InternalHologramLine;
import me.filoghost.holographicdisplays.plugin.image.ImageMessage;
import java.io.IOException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.logging.Log;
import me.filoghost.holographicdisplays.plugin.image.ImageReadException;
import java.net.MalformedURLException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.validation.CommandException;
import me.filoghost.holographicdisplays.plugin.format.DisplayFormat;
import me.filoghost.holographicdisplays.plugin.image.ImageReader;
import java.net.URL;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.validation.CommandValidate;
import java.util.Collection;
import java.util.ArrayList;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub.SubCommandContext;
import org.bukkit.command.CommandSender;
import java.util.Arrays;
import net.md_5.bungee.api.ChatColor;
import java.util.List;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.CommandContext;
import me.filoghost.holographicdisplays.plugin.commands.InternalHologramEditor;

public class ReadImageCommand extends LineEditingCommand
{
    private final InternalHologramEditor hologramEditor;
    
    public ReadImageCommand(final InternalHologramEditor hologramEditor) {
        super("readImage", new String[] { "image" });
        this.setMinArgs(3);
        this.setUsageArgs("<hologram> <imageWithExtension> <width>");
        this.hologramEditor = hologramEditor;
    }
    
    @Override
    public List<String> getDescription(final CommandContext context) {
        return Arrays.asList("Reads an image from a file. Tutorial:", "1) Move the image in the plugin's folder", "2) Do not use spaces in the name", "3) Do " + this.getFullUsageText(context), "4) Choose <width> to automatically resize the image", "5) (Optional) Use the flag \"-a\" if you only want to append", "   the image to the hologram without clearing the lines", "", "Example: you have an image named \"logo.png\", you want to append", "it to the lines of the hologram named \"test\", with a width of", "50 pixels. In this case you would execute the following command:", ChatColor.YELLOW + "/" + context.getRootLabel() + " " + this.getName() + " test logo.png 50 -a", "", "The symbols used to create the image are taken from the config.yml.");
    }
    
    @Override
    public void execute(final CommandSender sender, String[] args, final SubCommandContext context) throws CommandException {
        final List<String> newArgs = new ArrayList<String>(Arrays.asList(args));
        final boolean append = this.extractAppendFlag(newArgs);
        args = newArgs.toArray(new String[0]);
        final InternalHologram hologram = this.hologramEditor.getExistingHologram(args[0]);
        final int width = CommandValidate.parseInteger(args[2]);
        CommandValidate.check(width >= 2, "The width of the image must be 2 or greater.");
        CommandValidate.check(width <= 150, "The width of the image must be 150 or lower.");
        boolean isUrl = false;
        final String fileName = args[1];
        BufferedImage image;
        try {
            if (fileName.startsWith("http://") || fileName.startsWith("https://")) {
                isUrl = true;
                image = ImageReader.readImage(new URL(fileName));
            }
            else {
                if (fileName.matches(".*[a-zA-Z0-9\\-]+\\.[a-zA-Z0-9\\-]{1,4}/.+")) {
                    DisplayFormat.sendWarning(sender, "The image path seems to be an URL. If so, please use the http[s]:// prefix.");
                }
                final Path targetImage = this.hologramEditor.getUserReadableFile(fileName);
                image = ImageReader.readImage(targetImage);
            }
        }
        catch (final MalformedURLException e) {
            throw new CommandException("The provided URL was not valid.");
        }
        catch (final ImageReadException e2) {
            throw new CommandException("The plugin was unable to read the image. Be sure that the format is supported.");
        }
        catch (final IOException e3) {
            Log.warning("Error while reading an image", e3);
            throw new CommandException("I/O error while reading the image. " + (isUrl ? "Is the URL valid?" : "Is it in use?"));
        }
        final ImageMessage imageMessage = new ImageMessage(image, width);
        final List<InternalHologramLine> newLines = new ArrayList<InternalHologramLine>();
        for (final String newLine : imageMessage.getLines()) {
            newLines.add(this.hologramEditor.parseHologramLine(Colors.uncolorize(newLine)));
        }
        if (newLines.size() < 5) {
            DisplayFormat.sendTip(sender, "The image has a very low height. You can increase it by increasing the width, it will scale automatically.");
        }
        if (append) {
            hologram.addLines(newLines);
        }
        else {
            hologram.setLines(newLines);
        }
        this.hologramEditor.saveChanges(hologram, InternalHologramChangeEvent.ChangeType.EDIT_LINES);
        if (append) {
            sender.sendMessage(ColorScheme.PRIMARY + "Added the image at the end of the hologram.");
        }
        else {
            sender.sendMessage(ColorScheme.PRIMARY + "Hologram content replaced with the image.");
        }
    }
    
    private boolean extractAppendFlag(final List<String> args) {
        final Iterator<String> iterator = args.iterator();
        while (iterator.hasNext()) {
            final String arg = iterator.next();
            if (arg.equalsIgnoreCase("-a") || arg.equalsIgnoreCase("-append")) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }
}
