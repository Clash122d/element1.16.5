// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.location;

public enum YawDirection
{
    NORTH, 
    NORTH_EAST(0, 2), 
    EAST, 
    SOUTH_EAST(2, 4), 
    SOUTH, 
    SOUTH_WEST(4, 6), 
    WEST, 
    NORTH_WEST(6, 0);
    
    public static final float SEGMENT_SIZE = 22.5f;
    final float from;
    final float to;
    int[] primary;
    float middle;
    private boolean isPrimary;
    
    private YawDirection(final int prima1, final int prima2) {
        this();
        this.isPrimary = false;
        this.primary[0] = prima1;
        this.primary[1] = prima2;
    }
    
    private YawDirection() {
        this.primary = new int[2];
        this.isPrimary = true;
        this.from = normalize(-22.5f + this.ordinal() * 2 * 22.5f);
        this.to = normalize(this.from + 45.0f);
        this.middle = this.from + 22.5f;
    }
    
    public static float normalize(float yaw) {
        yaw %= 360.0f;
        if (yaw < 0.0f) {
            yaw += 360.0f;
        }
        return yaw;
    }
    
    public static YawDirection parseToPrimaries(final float yaw) {
        final YawDirection direction = parse(yaw);
        if (direction.isPrimary) {
            return direction;
        }
        YawDirection best = null;
        float bestDif = -1.0f;
        for (final int i : direction.primary) {
            final float dif = Math.abs(values()[i].middle - yaw);
            if (bestDif == -1.0f || dif < bestDif) {
                bestDif = dif;
                best = values()[i];
            }
        }
        return best;
    }
    
    public static YawDirection parse(float yaw) {
        yaw = normalize(yaw);
        for (final YawDirection direction : values()) {
            if (Math.abs(direction.middle - yaw) <= 22.5f || (direction.middle == 360.0f && yaw <= 22.5f)) {
                return direction;
            }
        }
        return null;
    }
}
