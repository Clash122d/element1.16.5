// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.menu;

import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import ru.cwcode.soul_krt.elementcraft.elementtraining.menu.view.CompleteLevelView;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.LevelRunner;
import ru.cwcode.tkach.refreshmenu.inventory.Menu;

public class CompleteLevelMenu extends Menu
{
    public CompleteLevelMenu(final LevelRunner nextLevelRunner) {
        this.setView("default", (View)new CompleteLevelView(nextLevelRunner));
    }
}
