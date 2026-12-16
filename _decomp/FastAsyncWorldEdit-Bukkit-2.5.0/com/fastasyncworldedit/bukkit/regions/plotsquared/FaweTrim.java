// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.regions.plotsquared;

import com.fastasyncworldedit.core.util.TaskManager;
import com.plotsquared.core.configuration.caption.Templates;
import com.plotsquared.core.PlotSquared;
import com.plotsquared.core.configuration.caption.StaticCaption;
import com.plotsquared.core.configuration.caption.Caption;
import com.fastasyncworldedit.core.adventure.adventure.text.minimessage.Template;
import com.plotsquared.core.configuration.caption.TranslatableCaption;
import com.plotsquared.core.player.PlotPlayer;
import com.plotsquared.core.command.CommandCategory;
import com.plotsquared.core.command.RequiredType;
import com.plotsquared.core.command.CommandDeclaration;
import com.plotsquared.core.command.SubCommand;

@CommandDeclaration(command = "trimchunks", permission = "plots.admin", description = "Delete unmodified portions of your plotworld", requiredType = RequiredType.PLAYER, category = CommandCategory.ADMINISTRATION)
public class FaweTrim extends SubCommand
{
    private boolean ran;
    
    public FaweTrim() {
        this.ran = false;
    }
    
    public boolean onCommand(final PlotPlayer plotPlayer, final String[] strings) {
        if (this.ran) {
            plotPlayer.sendMessage((Caption)TranslatableCaption.of("error.task_in_process"), new Template[0]);
            return false;
        }
        if (strings.length != 2) {
            plotPlayer.sendMessage((Caption)StaticCaption.of("First make a backup of your world called <world-copy> then stand in the middle of an empty plot"), new Template[0]);
            plotPlayer.sendMessage((Caption)StaticCaption.of("use /plot trimall <world> <boolean-delete-unowned>"), new Template[0]);
            return false;
        }
        if (!PlotSquared.platform().worldUtil().isWorld(strings[0])) {
            plotPlayer.sendMessage((Caption)TranslatableCaption.of("errors.not_valid_plot_world"), new Template[] { Templates.of("value", strings[0]) });
            return false;
        }
        this.ran = true;
        TaskManager.taskManager().async(() -> this.ran = false);
        return true;
    }
}
