// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.command.level1;

import java.util.Iterator;
import java.util.List;
import java.util.HashMap;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.packets.IChatBaseComponent;
import java.util.ArrayList;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.command.SubCommand;

public class WidthCommand extends SubCommand
{
    public WidthCommand() {
        super("width", "tab.width");
    }
    
    @Override
    public void execute(final TabPlayer sender, final String[] args) {
        if (sender == null) {
            this.sendMessage(sender, "&cThis command must be ran from the game");
            return;
        }
        if (args.length == 1) {
            char c;
            if (args[0].length() == 1) {
                c = args[0].charAt(0);
            }
            else {
                try {
                    final int i = Integer.parseInt(args[0]);
                    if (i > 65535) {
                        this.sendMessage(sender, "&cCharacter ID out of range: 0-65535");
                        return;
                    }
                    c = (char)i;
                }
                catch (final NumberFormatException e) {
                    this.sendMessage(sender, "&c" + args[0] + " is not a valid number/character!");
                    return;
                }
            }
            final List<IChatBaseComponent> messages = new ArrayList<IChatBaseComponent>();
            final IChatBaseComponent charMessage = new IChatBaseComponent(TAB.getInstance().getPlaceholderManager().color("&2" + c + " &d|"));
            messages.add(new IChatBaseComponent("§b[TAB] Click the line with closest width"));
            messages.add(this.getText(1, c));
            messages.add(charMessage);
            messages.add(this.getText(2, c));
            messages.add(this.getText(3, c));
            messages.add(charMessage);
            messages.add(this.getText(4, c));
            messages.add(this.getText(5, c));
            messages.add(charMessage);
            messages.add(this.getText(6, c));
            messages.add(this.getText(7, c));
            messages.add(charMessage);
            messages.add(this.getText(8, c));
            messages.add(this.getText(9, c));
            messages.add(charMessage);
            messages.add(this.getText(10, c));
            for (final IChatBaseComponent message : messages) {
                sender.sendMessage(message);
            }
        }
        else if (args.length == 2) {
            final int c2 = Integer.parseInt(args[0]);
            final int width = Integer.parseInt(args[1]);
            if (!TAB.getInstance().getConfiguration().premiumconfig.hasConfigOption("extra-character-widths")) {
                TAB.getInstance().getConfiguration().premiumconfig.set("extra-character-widths", new HashMap());
            }
            TAB.getInstance().getConfiguration().premiumconfig.getConfigurationSection("extra-character-widths").put(c2, width);
            TAB.getInstance().getConfiguration().premiumconfig.save();
            this.sendMessage(sender, "&2[TAB] Successfully set width of &6" + (char)c2 + " &2(&6" + c2 + "&2) to &6" + width + "&2 pixels.");
            if (TAB.getInstance().debugMode) {
                this.execute(sender, new String[] { c2 + 1 + "" });
            }
        }
        else {
            this.sendMessage(sender, "Usage: /tab width <character>");
        }
    }
    
    private IChatBaseComponent getText(final int width, final int c) {
        String text;
        int pixelsRemaining;
        for (text = "", pixelsRemaining = width + 1; pixelsRemaining % 2 != 0; pixelsRemaining -= 3, text += "l") {}
        while (pixelsRemaining > 0) {
            pixelsRemaining -= 2;
            text += "i";
        }
        return new IChatBaseComponent(TAB.getInstance().getPlaceholderManager().color("&b&k" + text + " &e|&b (" + width + " pixels) &7&l[Click to apply]")).onClickRunCommand("/tab width " + c + " " + width).onHoverShowText("Click to set width to " + width + " pixels");
    }
}
