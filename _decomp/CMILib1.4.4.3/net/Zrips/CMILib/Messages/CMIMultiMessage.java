// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Messages;

import java.util.Iterator;
import net.Zrips.CMILib.Advancements.CMIAdvancement;
import net.Zrips.CMILib.Advancements.AdvancementFrameType;
import net.Zrips.CMILib.Version.Version;
import net.Zrips.CMILib.TitleMessages.CMITitleMessage;
import net.Zrips.CMILib.Version.Schedulers.CMIScheduler;
import net.Zrips.CMILib.RawMessages.RawMessage;
import org.bukkit.Bukkit;
import net.Zrips.CMILib.BossBar.BossBarInfo;
import net.Zrips.CMILib.ActionBar.CMIActionBar;
import org.bukkit.entity.Player;
import net.Zrips.CMILib.Locale.Snd;
import net.Zrips.CMILib.Colors.CMIChatColor;
import net.Zrips.CMILib.CMILib;
import org.bukkit.command.CommandSender;
import net.Zrips.CMILib.Container.CMICommandSender;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.Zrips.CMILib.Items.CMIMaterial;
import com.Zrips.CMI.Modules.Advancements.AdvancementManager;
import java.util.ArrayList;
import java.util.List;

public class CMIMultiMessage
{
    private boolean updateSnd;
    private boolean translateColors;
    private boolean translatePlaceholders;
    private CMIMultiMessageType type;
    private String message;
    private List<Object> extra;
    
    public CMIMultiMessage(String msg) {
        this.updateSnd = false;
        this.translateColors = true;
        this.translatePlaceholders = true;
        this.type = null;
        for (final CMIMultiMessageType one : CMIMultiMessageType.values()) {
            final Pattern pattern = one.getRegex();
            final Matcher match = pattern.matcher(msg);
            if (match.find()) {
                this.type = one;
                final String title;
                switch (one) {
                    case actionBar:
                    case broadcast: {
                        msg = msg.substring(match.group().length());
                        this.message = msg;
                        break;
                    }
                    case toast: {
                        msg = msg.substring(match.group().length());
                        this.extra = new ArrayList<Object>();
                        if (match.group(2) != null) {
                            final AdvancementManager.FrameType frame = AdvancementManager.FrameType.getFromString(match.group(3));
                            if (frame != null) {
                                this.extra.add(frame);
                            }
                        }
                        if (match.group(4) != null) {
                            final CMIMaterial material = CMIMaterial.get(match.group(5));
                            if (material.isValidItem()) {
                                this.extra.add(material);
                            }
                        }
                        if (msg.startsWith(" ")) {
                            msg = msg.substring(1);
                        }
                        this.message = msg;
                        break;
                    }
                    case bossBar: {
                        msg = msg.substring(match.group().length());
                        (this.extra = new ArrayList<Object>()).add(match.group(2));
                        if (match.group(4) != null && !match.group(4).isEmpty()) {
                            this.extra.add(match.group(4));
                        }
                        this.message = msg;
                        break;
                    }
                    case customText:
                    case timedActionBar: {
                        msg = msg.substring(match.group().length());
                        (this.extra = new ArrayList<Object>()).add(match.group(2));
                        this.message = msg;
                        break;
                    }
                    case json:
                    case plain: {
                        this.message = msg;
                        break;
                    }
                    case title: {
                        title = match.group(6);
                        if (title != null && !title.isEmpty()) {
                            this.message = title;
                            (this.extra = new ArrayList<Object>()).add(match.group(8));
                        }
                        else {
                            this.message = match.group(8);
                        }
                        final String time = match.group(3);
                        if (time != null) {
                            if (this.extra == null) {
                                (this.extra = new ArrayList<Object>()).add(null);
                            }
                            this.extra.add(time);
                            break;
                        }
                        break;
                    }
                }
            }
        }
        if (this.type == null) {
            this.message = msg;
            this.type = CMIMultiMessageType.plain;
        }
    }
    
    public boolean show(final CMICommandSender sender) {
        return this.show(sender.getSender());
    }
    
    public boolean show(final CommandSender sender) {
        if (this.message.isEmpty()) {
            return false;
        }
        this.message = CMILib.getInstance().getLM().filterNewLine(this.message);
        if (this.isTranslateColors()) {
            this.message = CMIChatColor.translate(this.message);
        }
        if (this.isUpdateSnd()) {
            this.message = CMILib.getInstance().getLM().updateSnd(new Snd().setSender(sender).setTarget(sender), this.message);
        }
        if (sender instanceof Player && this.isTranslatePlaceholders()) {
            this.message = CMILib.getInstance().getPlaceholderAPIManager().updatePlaceHolders((Player)sender, this.message);
        }
        Label_0875: {
            final String title;
            switch (this.type) {
                case actionBar: {
                    CMIActionBar.send(sender, this.message);
                    break;
                }
                case bossBar: {
                    if (!(sender instanceof Player)) {
                        return false;
                    }
                    final String bName = this.getExtra().get(0);
                    int keepfor = 30;
                    if (this.getExtra().size() > 1) {
                        try {
                            keepfor = (int)(Double.parseDouble(this.getExtra().get(1)) * 20.0);
                        }
                        catch (final Throwable t) {}
                    }
                    final BossBarInfo barInfo = new BossBarInfo((Player)sender, bName);
                    barInfo.setKeepForTicks(keepfor);
                    barInfo.setTitleOfBar(this.message);
                    CMILib.getInstance().getBossBarManager().addBossBar((Player)sender, barInfo);
                    break;
                }
                case broadcast: {
                    final CMIMultiMessage sub = new CMIMultiMessage(this.message);
                    switch (sub.getType()) {
                        case customText: {
                            for (final Player one : Bukkit.getOnlinePlayers()) {
                                sub.show((CommandSender)one);
                            }
                            break Label_0875;
                        }
                        default: {
                            if (!(sender instanceof Player)) {
                                sender.sendMessage(this.message);
                            }
                            CMIMessages.broadcastMessage(sender, this.message);
                            break Label_0875;
                        }
                    }
                    break;
                }
                case json: {
                    final RawMessage rmc = RawMessage.translateRawMessage(sender, this.message);
                    final RawMessage rm = new RawMessage();
                    rm.addText(rmc.getTextOnly());
                    CMIScheduler.get().runTask(() -> rm.show(sender));
                    break;
                }
                case timedActionBar: {
                    if (!(sender instanceof Player)) {
                        return false;
                    }
                    int ime = 0;
                    try {
                        ime = Integer.parseInt(this.getExtra().get(0));
                    }
                    catch (final Throwable t2) {}
                    CMIActionBar.send((Player)sender, this.message, ime);
                    break;
                }
                case title: {
                    title = this.message;
                    final String subtitle = this.getExtra().isEmpty() ? null : this.getExtra().get(0);
                    int keepTime = 40;
                    if (this.getExtra().size() > 1) {
                        try {
                            keepTime = (int)(Double.parseDouble(this.getExtra().get(1)) * 20.0);
                        }
                        catch (final Throwable t3) {}
                    }
                    if (sender instanceof Player) {
                        CMITitleMessage.send((Player)sender, title, subtitle, 0, keepTime, 10);
                        break;
                    }
                    break;
                }
                case toast: {
                    if (!(sender instanceof Player)) {
                        return false;
                    }
                    if (Version.isCurrentLower(Version.v1_12_R1)) {
                        sender.sendMessage(this.message);
                        break;
                    }
                    CMIMaterial material = CMIMaterial.BLACK_STAINED_GLASS_PANE;
                    AdvancementFrameType frametype = AdvancementFrameType.CHALLENGE;
                    if (this.extra != null) {
                        for (final Object oneS : this.extra) {
                            if (oneS instanceof CMIMaterial) {
                                material = (CMIMaterial)oneS;
                            }
                            else {
                                if (!(oneS instanceof AdvancementFrameType)) {
                                    continue;
                                }
                                frametype = (AdvancementFrameType)oneS;
                            }
                        }
                    }
                    new CMIAdvancement().setFrame(frametype).setIcon(material).setTitle(this.message).show((Player)sender);
                    break;
                }
                default: {
                    if (sender == null) {
                        break;
                    }
                    if (Version.isCurrentEqualOrHigher(Version.v1_16_R1) && sender instanceof Player) {
                        final RawMessage rm = new RawMessage();
                        rm.addText(this.message);
                        rm.show(sender);
                        break;
                    }
                    if (Version.isCurrentLower(Version.v1_16_R1)) {
                        this.message = CMIChatColor.stripHexColor(this.message);
                    }
                    sender.sendMessage(this.message);
                    break;
                }
            }
        }
        return true;
    }
    
    public boolean isTranslateColors() {
        return this.translateColors;
    }
    
    public void setTranslateColors(final boolean translateColors) {
        this.translateColors = translateColors;
    }
    
    public boolean isUpdateSnd() {
        return this.updateSnd;
    }
    
    public void setUpdateSnd(final boolean updateSnd) {
        this.updateSnd = updateSnd;
    }
    
    public CMIMultiMessageType getType() {
        return this.type;
    }
    
    public String getMessage() {
        return this.message;
    }
    
    public List<Object> getExtra() {
        if (this.extra == null) {
            this.extra = new ArrayList<Object>();
        }
        return this.extra;
    }
    
    public boolean isMultiType() {
        return this.type != null && !this.type.equals(CMIMultiMessageType.plain);
    }
    
    public boolean isTranslatePlaceholders() {
        return this.translatePlaceholders;
    }
    
    public void setTranslatePlaceholders(final boolean translatePlaceholders) {
        this.translatePlaceholders = translatePlaceholders;
    }
    
    public void setType(final CMIMultiMessageType type) {
        this.type = type;
    }
}
