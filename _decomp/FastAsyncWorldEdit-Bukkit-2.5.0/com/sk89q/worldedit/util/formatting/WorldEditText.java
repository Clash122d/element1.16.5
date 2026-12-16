// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting;

import org.enginehub.piston.config.Config;
import org.enginehub.piston.config.TextConfig;
import org.enginehub.piston.util.TextHelper;
import com.sk89q.worldedit.WorldEdit;
import java.util.Locale;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.config.ConfigHolder;
import org.enginehub.piston.config.ConfigRenderer;

public class WorldEditText
{
    private static final ConfigRenderer RENDERER;
    public static final ConfigHolder CONFIG_HOLDER;
    
    public static Component format(final Component component, final Locale locale) {
        return WorldEdit.getInstance().getTranslationManager().convertText(WorldEditText.RENDERER.render(component, WorldEditText.CONFIG_HOLDER), locale);
    }
    
    public static String reduceToText(final Component component, final Locale locale) {
        return TextHelper.reduceToText(format(component, locale));
    }
    
    private WorldEditText() {
    }
    
    static {
        RENDERER = ConfigRenderer.getInstance();
        CONFIG_HOLDER = ConfigHolder.create();
        WorldEditText.CONFIG_HOLDER.getConfig((Config<String>)TextConfig.commandPrefix()).setValue("/");
    }
}
