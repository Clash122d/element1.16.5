// 
// Decompiled by Procyon v0.6.0
// 

package splug.experiencebottles.menu;

import splug.slib.menu.buttons.AbstractMenuButton;
import java.util.HashSet;
import splug.slib.config.parsers.menu.MenuSettingsParser;
import java.util.Set;
import org.bukkit.entity.Player;
import splug.experiencebottles.config.Config;
import splug.experiencebottles.ExperienceBottles;
import splug.slib.menu.AbstractMenu;

public class ExpChangeMenu extends AbstractMenu<ExperienceBottles>
{
    private final Config cfg;
    private final Player owner;
    private final Set<ExpBottleButton> expButtons;
    
    public ExpChangeMenu(final ExperienceBottles plugin, final MenuSettingsParser.MenuSettings menuSettings, final Player player) {
        super(plugin, menuSettings.getSize(), menuSettings.getTitle());
        this.expButtons = new HashSet<ExpBottleButton>();
        this.cfg = plugin.getCfg();
        this.owner = player;
        menuSettings.getButtons().forEach((slot, button) -> {
            this.addButton(slot, button);
            if (button instanceof final ExpBottleButton expBottleButton) {
                expBottleButton.setMenu(this);
                this.expButtons.add(expBottleButton);
            }
            return;
        });
        this.fill();
        this.update();
    }
    
    public void update() {
        this.expButtons.forEach(b -> b.updateItem(this.owner));
    }
    
    public Config getCfg() {
        return this.cfg;
    }
}
