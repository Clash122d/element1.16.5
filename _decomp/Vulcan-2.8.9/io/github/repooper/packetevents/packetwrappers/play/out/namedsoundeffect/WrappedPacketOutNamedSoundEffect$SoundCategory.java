// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.namedsoundeffect;

public enum WrappedPacketOutNamedSoundEffect$SoundCategory
{
    public static final WrappedPacketOutNamedSoundEffect$SoundCategory MASTER;
    public static final WrappedPacketOutNamedSoundEffect$SoundCategory MUSIC;
    public static final WrappedPacketOutNamedSoundEffect$SoundCategory RECORDS;
    public static final WrappedPacketOutNamedSoundEffect$SoundCategory WEATHER;
    public static final WrappedPacketOutNamedSoundEffect$SoundCategory BLOCKS;
    public static final WrappedPacketOutNamedSoundEffect$SoundCategory HOSTILE;
    public static final WrappedPacketOutNamedSoundEffect$SoundCategory NEUTRAL;
    public static final WrappedPacketOutNamedSoundEffect$SoundCategory PLAYERS;
    public static final WrappedPacketOutNamedSoundEffect$SoundCategory AMBIENT;
    public static final WrappedPacketOutNamedSoundEffect$SoundCategory VOICE;
    private static final WrappedPacketOutNamedSoundEffect$SoundCategory[] $VALUES;
    private static int Vulcan_H;
    
    private WrappedPacketOutNamedSoundEffect$SoundCategory(final String name, final int ordinal) {
    }
    
    static {
        MASTER = new WrappedPacketOutNamedSoundEffect$SoundCategory("MASTER", 0);
        MUSIC = new WrappedPacketOutNamedSoundEffect$SoundCategory("MUSIC", 1);
        RECORDS = new WrappedPacketOutNamedSoundEffect$SoundCategory("RECORDS", 2);
        final int n = 0;
        WEATHER = new WrappedPacketOutNamedSoundEffect$SoundCategory("WEATHER", 3);
        BLOCKS = new WrappedPacketOutNamedSoundEffect$SoundCategory("BLOCKS", 4);
        HOSTILE = new WrappedPacketOutNamedSoundEffect$SoundCategory("HOSTILE", 5);
        NEUTRAL = new WrappedPacketOutNamedSoundEffect$SoundCategory("NEUTRAL", 6);
        PLAYERS = new WrappedPacketOutNamedSoundEffect$SoundCategory("PLAYERS", 7);
        AMBIENT = new WrappedPacketOutNamedSoundEffect$SoundCategory("AMBIENT", 8);
        Vulcan_I(n);
        VOICE = new WrappedPacketOutNamedSoundEffect$SoundCategory("VOICE", 9);
        $VALUES = new WrappedPacketOutNamedSoundEffect$SoundCategory[] { WrappedPacketOutNamedSoundEffect$SoundCategory.MASTER, WrappedPacketOutNamedSoundEffect$SoundCategory.MUSIC, WrappedPacketOutNamedSoundEffect$SoundCategory.RECORDS, WrappedPacketOutNamedSoundEffect$SoundCategory.WEATHER, WrappedPacketOutNamedSoundEffect$SoundCategory.BLOCKS, WrappedPacketOutNamedSoundEffect$SoundCategory.HOSTILE, WrappedPacketOutNamedSoundEffect$SoundCategory.NEUTRAL, WrappedPacketOutNamedSoundEffect$SoundCategory.PLAYERS, WrappedPacketOutNamedSoundEffect$SoundCategory.AMBIENT, WrappedPacketOutNamedSoundEffect$SoundCategory.VOICE };
    }
    
    public static void Vulcan_I(final int vulcan_H) {
        WrappedPacketOutNamedSoundEffect$SoundCategory.Vulcan_H = vulcan_H;
    }
    
    public static int Vulcan_W() {
        return WrappedPacketOutNamedSoundEffect$SoundCategory.Vulcan_H;
    }
    
    public static int Vulcan_b() {
        final int vulcan_W = Vulcan_W();
        try {
            if (vulcan_W == 0) {
                return 107;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
