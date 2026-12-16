// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp.spigot.data;

import java.util.logging.Logger;
import com.dbsoftwares.djp.DonatorJoinCore;
import java.util.function.Supplier;
import com.dbsoftwares.djp.spigot.utils.XSound;
import be.dieterblancke.configuration.api.ISection;
import java.util.List;
import org.bukkit.Sound;
import java.util.Random;

public class EventData
{
    private static final Random RANDOM;
    private EventType type;
    private boolean enabled;
    private Object message;
    private boolean soundEnabled;
    private Sound sound;
    private boolean firework;
    private boolean commandsEnabled;
    private long delay;
    private List<String> commands;
    
    public EventData(final EventType type) {
        this.type = type;
    }
    
    public void fromSection(final ISection section) {
        this.enabled = section.getBoolean("enabled");
        if (section.isList("message")) {
            this.message = section.getList("message");
        }
        else if (section.isSection("message")) {
            this.message = section.getSection("message");
        }
        else {
            this.message = section.getString("message");
        }
        this.delay = (section.exists("delay") ? section.getLong("delay") : 0L);
        final ISection sound = section.getSection("sound");
        this.soundEnabled = sound.getBoolean("enabled");
        if (this.soundEnabled) {
            try {
                this.sound = XSound.matchXSound(sound.getString("sound").toUpperCase()).orElseThrow((Supplier<? extends Throwable>)IllegalAccessError::new).parseSound();
            }
            catch (final IllegalArgumentException e) {
                final Logger logger = DonatorJoinCore.getInstance().getLogger();
                logger.warning("The sound that was entered is invalid!");
                logger.warning("For all available sounds, please check out: https://github.com/dieterblancke/DonatorJoinPlus/blob/master/spigot/src/main/java/com/dbsoftwares/djp/spigot/utils/XSound.java#L70-L883");
                logger.warning("You could also use /djp listsounds to get a list of sounds available in your current version.");
                return;
            }
        }
        this.firework = section.getBoolean("firework");
        if (section.exists("commands")) {
            final ISection commands = section.getSection("commands");
            this.commandsEnabled = commands.getBoolean("enabled");
            this.commands = commands.getStringList("commands");
        }
    }
    
    public Object getMessage() {
        if (this.message instanceof final List list) {
            return list.get(EventData.RANDOM.nextInt(((List)this.message).size()));
        }
        return this.message;
    }
    
    public EventType getType() {
        return this.type;
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
    
    public boolean isSoundEnabled() {
        return this.soundEnabled;
    }
    
    public Sound getSound() {
        return this.sound;
    }
    
    public boolean isFirework() {
        return this.firework;
    }
    
    public boolean isCommandsEnabled() {
        return this.commandsEnabled;
    }
    
    public long getDelay() {
        return this.delay;
    }
    
    public List<String> getCommands() {
        return this.commands;
    }
    
    public void setType(final EventType type) {
        this.type = type;
    }
    
    public void setEnabled(final boolean enabled) {
        this.enabled = enabled;
    }
    
    public void setMessage(final Object message) {
        this.message = message;
    }
    
    public void setSoundEnabled(final boolean soundEnabled) {
        this.soundEnabled = soundEnabled;
    }
    
    public void setSound(final Sound sound) {
        this.sound = sound;
    }
    
    public void setFirework(final boolean firework) {
        this.firework = firework;
    }
    
    public void setCommandsEnabled(final boolean commandsEnabled) {
        this.commandsEnabled = commandsEnabled;
    }
    
    public void setDelay(final long delay) {
        this.delay = delay;
    }
    
    public void setCommands(final List<String> commands) {
        this.commands = commands;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof EventData)) {
            return false;
        }
        final EventData other = (EventData)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isEnabled() != other.isEnabled()) {
            return false;
        }
        if (this.isSoundEnabled() != other.isSoundEnabled()) {
            return false;
        }
        if (this.isFirework() != other.isFirework()) {
            return false;
        }
        if (this.isCommandsEnabled() != other.isCommandsEnabled()) {
            return false;
        }
        if (this.getDelay() != other.getDelay()) {
            return false;
        }
        final Object this$type = this.getType();
        final Object other$type = other.getType();
        Label_0131: {
            if (this$type == null) {
                if (other$type == null) {
                    break Label_0131;
                }
            }
            else if (this$type.equals(other$type)) {
                break Label_0131;
            }
            return false;
        }
        final Object this$message = this.getMessage();
        final Object other$message = other.getMessage();
        Label_0168: {
            if (this$message == null) {
                if (other$message == null) {
                    break Label_0168;
                }
            }
            else if (this$message.equals(other$message)) {
                break Label_0168;
            }
            return false;
        }
        final Object this$sound = this.getSound();
        final Object other$sound = other.getSound();
        Label_0205: {
            if (this$sound == null) {
                if (other$sound == null) {
                    break Label_0205;
                }
            }
            else if (this$sound.equals(other$sound)) {
                break Label_0205;
            }
            return false;
        }
        final Object this$commands = this.getCommands();
        final Object other$commands = other.getCommands();
        if (this$commands == null) {
            if (other$commands == null) {
                return true;
            }
        }
        else if (this$commands.equals(other$commands)) {
            return true;
        }
        return false;
    }
    
    protected boolean canEqual(final Object other) {
        return other instanceof EventData;
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isEnabled() ? 79 : 97);
        result = result * 59 + (this.isSoundEnabled() ? 79 : 97);
        result = result * 59 + (this.isFirework() ? 79 : 97);
        result = result * 59 + (this.isCommandsEnabled() ? 79 : 97);
        final long $delay = this.getDelay();
        result = result * 59 + (int)($delay >>> 32 ^ $delay);
        final Object $type = this.getType();
        result = result * 59 + (($type == null) ? 43 : $type.hashCode());
        final Object $message = this.getMessage();
        result = result * 59 + (($message == null) ? 43 : $message.hashCode());
        final Object $sound = this.getSound();
        result = result * 59 + (($sound == null) ? 43 : $sound.hashCode());
        final Object $commands = this.getCommands();
        result = result * 59 + (($commands == null) ? 43 : $commands.hashCode());
        return result;
    }
    
    @Override
    public String toString() {
        return "EventData(type=" + this.getType() + ", enabled=" + this.isEnabled() + ", message=" + this.getMessage() + ", soundEnabled=" + this.isSoundEnabled() + ", sound=" + this.getSound() + ", firework=" + this.isFirework() + ", commandsEnabled=" + this.isCommandsEnabled() + ", delay=" + this.getDelay() + ", commands=" + this.getCommands();
    }
    
    static {
        RANDOM = new Random();
    }
    
    public enum EventType
    {
        JOIN, 
        QUIT;
    }
}
