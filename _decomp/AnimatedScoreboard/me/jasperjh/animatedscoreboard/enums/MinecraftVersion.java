// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.enums;

public enum MinecraftVersion
{
    v1_7(16, true, false), 
    v1_8(16, true), 
    v1_9(16, true), 
    v1_10(16, true), 
    v1_11(16, true), 
    v1_12(16, true), 
    v1_13(64, false), 
    v1_14(64, false), 
    v1_15(64, false), 
    v1_16(64, false), 
    v1_17(64, false), 
    v1_18(64, false), 
    v1_19(64, false), 
    v1_20(64, false), 
    v1_21(64, false), 
    UNKNOWN(64, false, false);
    
    private final int scoreboardLength;
    private final int titleLength;
    private final boolean legacy;
    private final boolean fullySupported;
    
    private MinecraftVersion(final int scoreboardLength, final boolean legacy) {
        this(scoreboardLength, legacy, true);
    }
    
    private MinecraftVersion(final int scoreboardLength, final boolean legacy, final boolean fullySupported) {
        this(scoreboardLength, scoreboardLength * 2, legacy, fullySupported);
    }
    
    private MinecraftVersion(final int scoreboardLength, final int titleLength, final boolean legacy, final boolean fullySupported) {
        this.scoreboardLength = scoreboardLength;
        this.titleLength = titleLength;
        this.legacy = legacy;
        this.fullySupported = fullySupported;
    }
    
    public boolean isNewerThanOrEqualTo(final MinecraftVersion version) {
        return this != MinecraftVersion.UNKNOWN && version != MinecraftVersion.UNKNOWN && this.ordinal() >= version.ordinal();
    }
    
    public boolean isNewerThan(final MinecraftVersion version) {
        return this != MinecraftVersion.UNKNOWN && version != MinecraftVersion.UNKNOWN && this.ordinal() > version.ordinal();
    }
    
    public int getTitleLength() {
        if (ConfigSetting.FORCE_LEGACY.getValue() && !this.isLegacy()) {
            return MinecraftVersion.v1_12.titleLength;
        }
        return this.titleLength;
    }
    
    public int getScoreboardLength() {
        if (ConfigSetting.FORCE_LEGACY.getValue() && !this.isLegacy()) {
            return MinecraftVersion.v1_12.scoreboardLength;
        }
        return this.scoreboardLength;
    }
    
    public String getScoreboardActionClass() {
        return this.isNewerThanOrEqualTo(MinecraftVersion.v1_13) ? "ScoreboardServer$Action" : "PacketPlayOutScoreboardScore$EnumScoreboardAction";
    }
    
    public String getScoreboardColorField() {
        return (this.isLegacy() || this.isNewerThanOrEqualTo(MinecraftVersion.v1_17)) ? null : "g";
    }
    
    public String getScoreboardNamesField(final boolean isNewerThan1_20_5) {
        if (isNewerThan1_20_5) {
            return "k";
        }
        if (this.isNewerThanOrEqualTo(MinecraftVersion.v1_17)) {
            return "j";
        }
        return this.isNewerThanOrEqualTo(MinecraftVersion.v1_9) ? "h" : "g";
    }
    
    public String getScoreboardModeField(final boolean isNewerThan1_20_5) {
        if (isNewerThan1_20_5) {
            return "i";
        }
        return (this.isNewerThanOrEqualTo(MinecraftVersion.v1_9) && !this.isNewerThanOrEqualTo(MinecraftVersion.v1_17)) ? "i" : "h";
    }
    
    public String getScoreboardOptionsField() {
        return this.isNewerThanOrEqualTo(MinecraftVersion.v1_9) ? "j" : "i";
    }
    
    public String getScoreboardCollisionField() {
        return this.isNewerThanOrEqualTo(MinecraftVersion.v1_9) ? "f" : null;
    }
    
    public String getScoreboardObjectiveNameField(final boolean isNewerThan1_20_5) {
        if (isNewerThan1_20_5) {
            return "e";
        }
        return this.isNewerThanOrEqualTo(MinecraftVersion.v1_17) ? "d" : "a";
    }
    
    public String getScoreboardObjectiveDisplayNameField(final boolean isNewerThan1_20_5) {
        if (isNewerThan1_20_5) {
            return "f";
        }
        return this.isNewerThanOrEqualTo(MinecraftVersion.v1_17) ? "e" : "b";
    }
    
    public String getScoreboardObjectiveHealthDisplayField(final boolean isNewerThan1_20_5) {
        if (isNewerThan1_20_5) {
            return "g";
        }
        return this.isNewerThanOrEqualTo(MinecraftVersion.v1_17) ? "f" : "c";
    }
    
    public String getScoreboardObjectiveModeField(final boolean isNewerThan1_20_3, final boolean isNewerThan1_20_5) {
        if (isNewerThan1_20_5) {
            return "i";
        }
        if (this.isNewerThanOrEqualTo(MinecraftVersion.v1_17)) {
            return isNewerThan1_20_3 ? "h" : "g";
        }
        return "d";
    }
    
    public String getScoreboardTeamNameField(final boolean isNewerThan1_20_5) {
        if (isNewerThan1_20_5) {
            return "j";
        }
        return this.isNewerThanOrEqualTo(MinecraftVersion.v1_17) ? "i" : "a";
    }
    
    public String getScoreboardTeamDisplayNameField() {
        return this.isNewerThanOrEqualTo(MinecraftVersion.v1_17) ? null : "b";
    }
    
    public String getScoreboardTeamPrefixField() {
        return this.isNewerThanOrEqualTo(MinecraftVersion.v1_17) ? null : "c";
    }
    
    public String getScoreboardTeamSuffixField() {
        return this.isNewerThanOrEqualTo(MinecraftVersion.v1_17) ? null : "d";
    }
    
    public String getScoreboardTeamDataField(final boolean isNewerThan1_20_5) {
        if (isNewerThan1_20_5) {
            return "l";
        }
        return this.isNewerThanOrEqualTo(MinecraftVersion.v1_17) ? "k" : null;
    }
    
    public boolean isLegacy() {
        return this.legacy;
    }
    
    public boolean isFullySupported() {
        return this.fullySupported;
    }
}
