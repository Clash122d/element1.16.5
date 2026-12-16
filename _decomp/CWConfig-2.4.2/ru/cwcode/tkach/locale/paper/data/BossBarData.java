// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.paper.data;

import ru.cwcode.tkach.locale.Placeholders;
import net.kyori.adventure.audience.Audience;
import java.util.Set;
import net.kyori.adventure.bossbar.BossBar;
import ru.cwcode.tkach.locale.Message;
import java.io.Serializable;

public class BossBarData implements Serializable
{
    private static final long serialVersionUID = 1L;
    protected Message title;
    protected BossBar.Color color;
    protected BossBar.Overlay overlay;
    protected Set<BossBar.Flag> flags;
    
    public BossBarData() {
        this.title = new Message();
        this.color = BossBar.Color.WHITE;
        this.overlay = BossBar.Overlay.NOTCHED_12;
        this.flags = Set.of();
    }
    
    public void setTitle(final Message title) {
        this.title = title;
    }
    
    public void setColor(final BossBar.Color color) {
        this.color = color;
    }
    
    public void setOverlay(final BossBar.Overlay overlay) {
        this.overlay = overlay;
    }
    
    public void setFlags(final Set<BossBar.Flag> flags) {
        this.flags = flags;
    }
    
    public Message getTitle() {
        return this.title;
    }
    
    public BossBar.Color getColor() {
        return this.color;
    }
    
    public BossBar.Overlay getOverlay() {
        return this.overlay;
    }
    
    public Set<BossBar.Flag> getFlags() {
        return this.flags;
    }
    
    public BossBar create(final Audience audience, final Placeholders placeholders) {
        return BossBar.bossBar(this.title.get(audience, placeholders), 1.0f, this.color, this.overlay, this.flags);
    }
    
    public BossBar create(final Placeholders placeholders) {
        return BossBar.bossBar(this.title.get(placeholders), 1.0f, this.color, this.overlay, this.flags);
    }
    
    public BossBar create() {
        return BossBar.bossBar(this.title.get(), 1.0f, this.color, this.overlay, this.flags);
    }
}
