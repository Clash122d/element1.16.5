// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.command;

import org.bukkit.World;
import org.bukkit.Bukkit;
import com.google.common.collect.Iterables;
import org.bukkit.util.EulerAngle;
import net.citizensnpcs.api.command.exception.CommandException;
import org.bukkit.command.BlockCommandSender;
import org.bukkit.entity.Player;
import com.google.common.base.Joiner;
import java.util.List;
import com.google.common.collect.Lists;
import com.google.common.base.CharMatcher;
import com.google.common.collect.Maps;
import java.util.HashSet;
import com.google.common.base.Splitter;
import java.util.regex.Pattern;
import java.util.Map;
import org.bukkit.command.CommandSender;
import org.bukkit.Location;
import java.util.Set;

public class CommandContext
{
    protected String[] args;
    protected final Set<Character> flags;
    private Location location;
    private final String[] rawArgs;
    private final CommandSender sender;
    protected final Map<String, String> valueFlags;
    private static final Pattern FLAG;
    private static final Splitter LOCATION_SPLITTER;
    private static final Pattern VALUE_FLAG;
    
    public CommandContext(final boolean clearFlags, final CommandSender sender, final String[] args) {
        this.flags = new HashSet<Character>();
        this.location = null;
        this.valueFlags = Maps.newHashMap();
        this.sender = sender;
        System.arraycopy(args, 0, this.rawArgs = new String[args.length], 0, args.length);
        for (int i = 1; i < args.length; ++i) {
            args[i] = args[i].trim();
            if (args[i].length() != 0) {
                if (args[i].charAt(0) == '{') {
                    String json = args[i];
                    for (int inner = i + 1; inner < args.length && CharMatcher.is('{').countIn((CharSequence)json) - CharMatcher.is('}').countIn((CharSequence)json) != 0; json = json + " " + args[inner], args[inner] = "", ++inner) {}
                    args[i] = json;
                }
                else if (args[i].charAt(0) == '\'' || args[i].charAt(0) == '\"' || args[i].charAt(0) == '`') {
                    final char quote = args[i].charAt(0);
                    String quoted = args[i].substring(1);
                    if (quoted.length() > 0 && quoted.charAt(quoted.length() - 1) == quote) {
                        args[i] = quoted.substring(0, quoted.length() - 1);
                    }
                    else {
                        for (int inner2 = i + 1; inner2 < args.length; ++inner2) {
                            if (!args[inner2].isEmpty()) {
                                final String test = args[inner2].trim();
                                quoted = quoted + " " + test;
                                if (test.charAt(test.length() - 1) == quote) {
                                    args[i] = quoted.substring(0, quoted.length() - 1);
                                    for (int j = i + 1; j <= inner2; ++j) {
                                        args[j] = "";
                                    }
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
        for (int i = 1; i < args.length; ++i) {
            final int length = args[i].length();
            if (length != 0) {
                if (i + 1 < args.length && length > 2 && CommandContext.VALUE_FLAG.matcher(args[i]).matches()) {
                    int inner = i + 1;
                    while (args[inner].length() == 0) {
                        if (++inner >= args.length) {
                            inner = -1;
                            break;
                        }
                    }
                    if (inner != -1) {
                        this.valueFlags.put(args[i].toLowerCase().substring(2), args[inner]);
                        if (clearFlags) {
                            args[inner] = (args[i] = "");
                        }
                    }
                }
                else if (CommandContext.FLAG.matcher(args[i]).matches()) {
                    for (int k = 1; k < args[i].length(); ++k) {
                        this.flags.add(args[i].charAt(k));
                    }
                    args[i] = "";
                }
            }
        }
        final List<String> copied = Lists.newArrayList();
        for (String arg : args) {
            arg = arg.trim();
            if (arg != null) {
                if (!arg.isEmpty()) {
                    copied.add(arg.trim());
                }
            }
        }
        this.args = copied.toArray(new String[copied.size()]);
    }
    
    public CommandContext(final CommandSender sender, final String[] args) {
        this(true, sender, args);
    }
    
    public CommandContext(final String[] args) {
        this(null, args);
    }
    
    public int argsLength() {
        return this.args.length - 1;
    }
    
    public String getCommand() {
        return this.args[0];
    }
    
    public double getDouble(final int index) throws NumberFormatException {
        return Double.parseDouble(this.args[index + 1]);
    }
    
    public double getDouble(final int index, final double def) throws NumberFormatException {
        return (index + 1 < this.args.length) ? Double.parseDouble(this.args[index + 1]) : def;
    }
    
    public String getFlag(final String ch) {
        return this.valueFlags.get(ch);
    }
    
    public String getFlag(final String ch, final String def) {
        final String value = this.valueFlags.get(ch);
        if (value == null) {
            return def;
        }
        return value;
    }
    
    public double getFlagDouble(final String ch) throws NumberFormatException {
        return Double.parseDouble(this.valueFlags.get(ch));
    }
    
    public double getFlagDouble(final String ch, final double def) throws NumberFormatException {
        final String value = this.valueFlags.get(ch);
        if (value == null) {
            return def;
        }
        return Double.parseDouble(value);
    }
    
    public int getFlagInteger(final String ch) throws NumberFormatException {
        return Integer.parseInt(this.valueFlags.get(ch));
    }
    
    public int getFlagInteger(final String ch, final int def) throws NumberFormatException {
        final String value = this.valueFlags.get(ch);
        if (value == null) {
            return def;
        }
        return Integer.parseInt(value);
    }
    
    public Set<Character> getFlags() {
        return this.flags;
    }
    
    public int getFlagTicks(final String ch) throws NumberFormatException {
        return this.parseTicks(this.valueFlags.get(ch));
    }
    
    public int getFlagTicks(final String ch, final int def) throws NumberFormatException {
        final String value = this.valueFlags.get(ch);
        if (value == null) {
            return def;
        }
        return this.parseTicks(value);
    }
    
    public int getInteger(final int index) throws NumberFormatException {
        return Integer.parseInt(this.args[index + 1]);
    }
    
    public int getInteger(final int index, final int def) throws NumberFormatException {
        if (index + 1 < this.args.length) {
            try {
                return Integer.parseInt(this.args[index + 1]);
            }
            catch (final NumberFormatException ex) {}
        }
        return def;
    }
    
    public String getJoinedStrings(final int initialIndex) {
        return this.getJoinedStrings(initialIndex, ' ');
    }
    
    public String getJoinedStrings(int initialIndex, final char delimiter) {
        ++initialIndex;
        final StringBuilder buffer = new StringBuilder(this.args[initialIndex]);
        for (int i = initialIndex + 1; i < this.args.length; ++i) {
            buffer.append(delimiter).append(this.args[i]);
        }
        return buffer.toString().trim();
    }
    
    public String[] getPaddedSlice(final int index, final int padding) {
        final String[] slice = new String[this.args.length - index + padding];
        System.arraycopy(this.args, index, slice, padding, this.args.length - index);
        return slice;
    }
    
    public String getRawCommand() {
        return Joiner.on(' ').join((Object[])this.rawArgs);
    }
    
    public Location getSenderLocation() throws CommandException {
        if (this.location != null || this.sender == null) {
            return this.location;
        }
        if (this.hasValueFlag("location")) {
            return parseLocation(this.location, this.getFlag("location"));
        }
        if (this.sender instanceof Player) {
            this.location = ((Player)this.sender).getLocation();
        }
        else if (this.sender instanceof BlockCommandSender) {
            this.location = ((BlockCommandSender)this.sender).getBlock().getLocation();
        }
        return this.location;
    }
    
    public Location getSenderTargetBlockLocation() throws CommandException {
        if (this.sender == null) {
            return this.location;
        }
        if (this.hasValueFlag("location")) {
            return parseLocation(this.location, this.getFlag("location"));
        }
        if (this.sender instanceof Player) {
            this.location = ((Player)this.sender).getTargetBlock((Set)null, 50).getLocation();
        }
        else if (this.sender instanceof BlockCommandSender) {
            this.location = ((BlockCommandSender)this.sender).getBlock().getLocation();
        }
        return this.location;
    }
    
    public String[] getSlice(final int index) {
        final String[] slice = new String[this.args.length - index - 1];
        System.arraycopy(this.args, index + 1, slice, 0, this.args.length - index - 1);
        return slice;
    }
    
    public String getString(final int index) {
        return this.args[index + 1];
    }
    
    public String getString(final int index, final String def) {
        return (index + 1 < this.args.length) ? this.args[index + 1] : def;
    }
    
    public int getTicks(final int index) throws NumberFormatException {
        return this.parseTicks(this.args[index + 1]);
    }
    
    public Map<String, String> getValueFlags() {
        return this.valueFlags;
    }
    
    public boolean hasAnyFlags() {
        return this.valueFlags.size() > 0 || this.flags.size() > 0;
    }
    
    public boolean hasAnyValueFlag(final String... strings) {
        for (final String s : strings) {
            if (this.hasValueFlag(s)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean hasFlag(final char ch) {
        return this.flags.contains(ch);
    }
    
    public boolean hasValueFlag(final String ch) {
        return this.valueFlags.containsKey(ch);
    }
    
    public int length() {
        return this.args.length;
    }
    
    public boolean matches(final String command) {
        return this.args[0].equalsIgnoreCase(command);
    }
    
    public EulerAngle parseEulerAngle(final String input) {
        final List<Double> pose = Lists.newArrayList(Iterables.transform(Splitter.on(',').split((CharSequence)input), s -> Double.parseDouble(s)));
        return new EulerAngle((double)pose.get(0), (double)pose.get(1), (double)pose.get(2));
    }
    
    public int parseTicks(String dur) {
        dur = dur.trim();
        final char last = Character.toLowerCase(dur.charAt(dur.length() - 1));
        if (Character.isDigit(last)) {
            return Integer.parseInt(dur);
        }
        int factor = 1;
        if (last == 's') {
            factor = 20;
        }
        if (last == 'm') {
            factor = 1200;
        }
        if (last == 'h') {
            factor = 72000;
        }
        if (last == 'd') {
            factor = 1728000;
        }
        return (int)Math.ceil(Double.parseDouble(dur.substring(0, dur.length() - 1)) * factor);
    }
    
    public static Location parseLocation(final Location currentLocation, final String flag) throws CommandException {
        final boolean denizen = flag.startsWith("l@");
        final String[] parts = (String[])Iterables.toArray(CommandContext.LOCATION_SPLITTER.split((CharSequence)flag.replaceFirst("l@", "")), (Class)String.class);
        if (parts.length > 0) {
            String worldName = (currentLocation != null) ? currentLocation.getWorld().getName() : "";
            double x = 0.0;
            double y = 0.0;
            double z = 0.0;
            float yaw = 0.0f;
            float pitch = 0.0f;
            switch (parts.length) {
                case 6:
                    Label_0132: {
                        if (denizen) {
                            worldName = parts[5].replaceFirst("w@", "");
                            break Label_0132;
                        }
                        pitch = Float.parseFloat(parts[5]);
                        break Label_0132;
                    }
                case 5:
                    Label_0155: {
                        if (denizen) {
                            pitch = Float.parseFloat(parts[4]);
                            break Label_0155;
                        }
                        yaw = Float.parseFloat(parts[4]);
                        break Label_0155;
                    }
                case 4:
                    Label_0189: {
                        if (denizen && parts.length > 4) {
                            yaw = Float.parseFloat(parts[3]);
                            break Label_0189;
                        }
                        worldName = parts[3].replaceFirst("w@", "");
                        break Label_0189;
                    }
                case 3: {
                    x = Double.parseDouble(parts[0]);
                    y = Double.parseDouble(parts[1]);
                    z = Double.parseDouble(parts[2]);
                    final World world = Bukkit.getWorld(worldName);
                    if (world == null) {
                        throw new CommandException("citizens.commands.npc.create.invalid-location");
                    }
                    return new Location(world, x, y, z, yaw, pitch);
                }
                default: {
                    throw new CommandException("citizens.commands.npc.create.invalid-location");
                }
            }
        }
        else {
            final Player search = Bukkit.getPlayerExact(flag);
            if (search == null) {
                throw new CommandException("citizens.commands.npc.create.no-player-for-spawn");
            }
            return search.getLocation();
        }
    }
    
    static {
        FLAG = Pattern.compile("^-[a-zA-Z]+$");
        LOCATION_SPLITTER = Splitter.on(Pattern.compile("[,:]")).omitEmptyStrings();
        VALUE_FLAG = Pattern.compile("^--[a-zA-Z0-9-]+$");
    }
}
