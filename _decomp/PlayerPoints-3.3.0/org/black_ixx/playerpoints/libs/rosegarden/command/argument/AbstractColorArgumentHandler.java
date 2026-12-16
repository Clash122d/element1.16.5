// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.command.argument;

import java.util.HashMap;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.black_ixx.playerpoints.libs.rosegarden.utils.StringPlaceholders;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.InputIterator;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.Argument;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandContext;
import org.bukkit.Color;
import java.util.Map;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.ArgumentHandler;

public abstract class AbstractColorArgumentHandler<T> extends ArgumentHandler<T>
{
    private static final Map<String, Color> COLOR_NAME_MAP;
    
    protected AbstractColorArgumentHandler(final Class<T> clazz) {
        super(clazz);
    }
    
    protected abstract T rgbToColor(final int p0, final int p1, final int p2);
    
    @Override
    public final T handle(final CommandContext context, final Argument argument, final InputIterator inputIterator) throws HandledArgumentException {
        final String input = inputIterator.next();
        if (input.startsWith("#")) {
            try {
                final java.awt.Color color = java.awt.Color.decode(input);
                return this.rgbToColor(color.getRed(), color.getGreen(), color.getBlue());
            }
            catch (final NumberFormatException e) {
                throw new HandledArgumentException("argument-handler-color-hex", StringPlaceholders.of("input", input));
            }
        }
        final Color namedColor = AbstractColorArgumentHandler.COLOR_NAME_MAP.get(input.toLowerCase());
        if (namedColor != null) {
            return this.rgbToColor(namedColor.getRed(), namedColor.getGreen(), namedColor.getBlue());
        }
        final String input2 = inputIterator.next();
        final String input3 = inputIterator.next();
        if (input2.isEmpty() && input3.isEmpty()) {
            throw new HandledArgumentException("argument-handler-color-hex", StringPlaceholders.of("input", input));
        }
        try {
            return this.rgbToColor(Integer.parseInt(input), Integer.parseInt(input2), Integer.parseInt(input3));
        }
        catch (final NumberFormatException e2) {
            throw new HandledArgumentException("argument-handler-color-rgb");
        }
    }
    
    @Override
    public final List<String> suggest(final CommandContext context, final Argument argument, final String[] args) {
        if (args.length == 0 || args.length == 1) {
            final List<String> inputs = new ArrayList<String>(Arrays.asList("<#hexCode>", "<0-255> <0-255> <0-255>"));
            inputs.addAll(AbstractColorArgumentHandler.COLOR_NAME_MAP.keySet());
            return inputs;
        }
        if (args.length == 2) {
            return Collections.singletonList("<0-255> <0-255>");
        }
        if (args.length == 3) {
            return Collections.singletonList("<0-255>");
        }
        return Collections.emptyList();
    }
    
    static {
        (COLOR_NAME_MAP = new HashMap<String, Color>()).put("red", Color.fromRGB(255, 0, 0));
        AbstractColorArgumentHandler.COLOR_NAME_MAP.put("orange", Color.fromRGB(255, 140, 0));
        AbstractColorArgumentHandler.COLOR_NAME_MAP.put("yellow", Color.fromRGB(255, 255, 0));
        AbstractColorArgumentHandler.COLOR_NAME_MAP.put("lime", Color.fromRGB(50, 205, 50));
        AbstractColorArgumentHandler.COLOR_NAME_MAP.put("green", Color.fromRGB(0, 128, 0));
        AbstractColorArgumentHandler.COLOR_NAME_MAP.put("blue", Color.fromRGB(0, 0, 255));
        AbstractColorArgumentHandler.COLOR_NAME_MAP.put("cyan", Color.fromRGB(0, 139, 139));
        AbstractColorArgumentHandler.COLOR_NAME_MAP.put("light_blue", Color.fromRGB(173, 216, 230));
        AbstractColorArgumentHandler.COLOR_NAME_MAP.put("purple", Color.fromRGB(138, 43, 226));
        AbstractColorArgumentHandler.COLOR_NAME_MAP.put("magenta", Color.fromRGB(202, 31, 123));
        AbstractColorArgumentHandler.COLOR_NAME_MAP.put("pink", Color.fromRGB(255, 182, 193));
        AbstractColorArgumentHandler.COLOR_NAME_MAP.put("brown", Color.fromRGB(139, 69, 19));
        AbstractColorArgumentHandler.COLOR_NAME_MAP.put("black", Color.fromRGB(0, 0, 0));
        AbstractColorArgumentHandler.COLOR_NAME_MAP.put("gray", Color.fromRGB(128, 128, 128));
        AbstractColorArgumentHandler.COLOR_NAME_MAP.put("light_gray", Color.fromRGB(192, 192, 192));
        AbstractColorArgumentHandler.COLOR_NAME_MAP.put("white", Color.fromRGB(255, 255, 255));
    }
}
