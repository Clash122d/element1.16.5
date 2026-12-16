// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp.user;

import java.util.UUID;

public class User
{
    private final UUID uuid;
    private boolean toggled;
    private String slotGroup;
    private String joinSound;
    private String leaveSound;
    private boolean soundToggled;
    private boolean fireworkToggled;
    private boolean messagesMuted;
    
    public UUID getUuid() {
        return this.uuid;
    }
    
    public boolean isToggled() {
        return this.toggled;
    }
    
    public String getSlotGroup() {
        return this.slotGroup;
    }
    
    public String getJoinSound() {
        return this.joinSound;
    }
    
    public String getLeaveSound() {
        return this.leaveSound;
    }
    
    public boolean isSoundToggled() {
        return this.soundToggled;
    }
    
    public boolean isFireworkToggled() {
        return this.fireworkToggled;
    }
    
    public boolean isMessagesMuted() {
        return this.messagesMuted;
    }
    
    public void setToggled(final boolean toggled) {
        this.toggled = toggled;
    }
    
    public void setSlotGroup(final String slotGroup) {
        this.slotGroup = slotGroup;
    }
    
    public void setJoinSound(final String joinSound) {
        this.joinSound = joinSound;
    }
    
    public void setLeaveSound(final String leaveSound) {
        this.leaveSound = leaveSound;
    }
    
    public void setSoundToggled(final boolean soundToggled) {
        this.soundToggled = soundToggled;
    }
    
    public void setFireworkToggled(final boolean fireworkToggled) {
        this.fireworkToggled = fireworkToggled;
    }
    
    public void setMessagesMuted(final boolean messagesMuted) {
        this.messagesMuted = messagesMuted;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof User)) {
            return false;
        }
        final User other = (User)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isToggled() != other.isToggled()) {
            return false;
        }
        if (this.isSoundToggled() != other.isSoundToggled()) {
            return false;
        }
        if (this.isFireworkToggled() != other.isFireworkToggled()) {
            return false;
        }
        if (this.isMessagesMuted() != other.isMessagesMuted()) {
            return false;
        }
        final Object this$uuid = this.getUuid();
        final Object other$uuid = other.getUuid();
        Label_0117: {
            if (this$uuid == null) {
                if (other$uuid == null) {
                    break Label_0117;
                }
            }
            else if (this$uuid.equals(other$uuid)) {
                break Label_0117;
            }
            return false;
        }
        final Object this$slotGroup = this.getSlotGroup();
        final Object other$slotGroup = other.getSlotGroup();
        Label_0154: {
            if (this$slotGroup == null) {
                if (other$slotGroup == null) {
                    break Label_0154;
                }
            }
            else if (this$slotGroup.equals(other$slotGroup)) {
                break Label_0154;
            }
            return false;
        }
        final Object this$joinSound = this.getJoinSound();
        final Object other$joinSound = other.getJoinSound();
        Label_0191: {
            if (this$joinSound == null) {
                if (other$joinSound == null) {
                    break Label_0191;
                }
            }
            else if (this$joinSound.equals(other$joinSound)) {
                break Label_0191;
            }
            return false;
        }
        final Object this$leaveSound = this.getLeaveSound();
        final Object other$leaveSound = other.getLeaveSound();
        if (this$leaveSound == null) {
            if (other$leaveSound == null) {
                return true;
            }
        }
        else if (this$leaveSound.equals(other$leaveSound)) {
            return true;
        }
        return false;
    }
    
    protected boolean canEqual(final Object other) {
        return other instanceof User;
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isToggled() ? 79 : 97);
        result = result * 59 + (this.isSoundToggled() ? 79 : 97);
        result = result * 59 + (this.isFireworkToggled() ? 79 : 97);
        result = result * 59 + (this.isMessagesMuted() ? 79 : 97);
        final Object $uuid = this.getUuid();
        result = result * 59 + (($uuid == null) ? 43 : $uuid.hashCode());
        final Object $slotGroup = this.getSlotGroup();
        result = result * 59 + (($slotGroup == null) ? 43 : $slotGroup.hashCode());
        final Object $joinSound = this.getJoinSound();
        result = result * 59 + (($joinSound == null) ? 43 : $joinSound.hashCode());
        final Object $leaveSound = this.getLeaveSound();
        result = result * 59 + (($leaveSound == null) ? 43 : $leaveSound.hashCode());
        return result;
    }
    
    @Override
    public String toString() {
        return "User(uuid=" + this.getUuid() + ", toggled=" + this.isToggled() + ", slotGroup=" + this.getSlotGroup() + ", joinSound=" + this.getJoinSound() + ", leaveSound=" + this.getLeaveSound() + ", soundToggled=" + this.isSoundToggled() + ", fireworkToggled=" + this.isFireworkToggled() + ", messagesMuted=" + this.isMessagesMuted();
    }
    
    public User(final UUID uuid, final boolean toggled, final String slotGroup, final String joinSound, final String leaveSound, final boolean soundToggled, final boolean fireworkToggled, final boolean messagesMuted) {
        this.uuid = uuid;
        this.toggled = toggled;
        this.slotGroup = slotGroup;
        this.joinSound = joinSound;
        this.leaveSound = leaveSound;
        this.soundToggled = soundToggled;
        this.fireworkToggled = fireworkToggled;
        this.messagesMuted = messagesMuted;
    }
    
    public User(final UUID uuid) {
        this.uuid = uuid;
    }
}
