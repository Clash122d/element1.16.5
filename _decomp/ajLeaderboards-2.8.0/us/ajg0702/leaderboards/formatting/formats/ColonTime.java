// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.formatting.formats;

import java.util.regex.Matcher;
import us.ajg0702.leaderboards.Debug;
import java.text.DecimalFormat;
import java.util.regex.Pattern;
import us.ajg0702.leaderboards.formatting.Format;

public class ColonTime extends Format
{
    private final Pattern pattern;
    DecimalFormat decimalFormat;
    
    public ColonTime() {
        this.pattern = Pattern.compile("(([0-9]*):)?([0-9]*):([0-9]*)(:|.)?([0-9]*)?");
        this.decimalFormat = new DecimalFormat("#,#00.###");
    }
    
    @Override
    public boolean matches(final String output, final String placeholder) {
        if (output == null) {
            return false;
        }
        final boolean matches = this.pattern.matcher(output).matches();
        Debug.info("[Format: ColonTime] '" + output + "' matches: " + matches);
        return matches;
    }
    
    @Override
    public double toDouble(final String input) throws NumberFormatException {
        final Matcher matcher = this.pattern.matcher(input);
        if (!matcher.matches()) {
            Debug.info("[Format: ColonTime] Matcher in toDouble does not match!");
            throw new NumberFormatException("For input: " + input);
        }
        final int hours = Integer.parseInt((matcher.group(2) == null) ? "0" : matcher.group(2));
        final int minutes = Integer.parseInt(matcher.group(3));
        final int seconds = Integer.parseInt(matcher.group(4));
        final String secondSeparator = matcher.group(5);
        final String milliseconds = matcher.group(6);
        double result = 0.0;
        result += seconds;
        result += minutes * 60;
        result += hours * 60 * 60;
        if (secondSeparator != null && milliseconds != null) {
            if (secondSeparator.equals(":")) {
                result += Integer.parseInt(milliseconds) / 1000.0;
            }
            else if (secondSeparator.equals(".")) {
                result += Double.parseDouble("0." + milliseconds);
            }
        }
        return result;
    }
    
    @Override
    public String toFormat(final double input) {
        final int hours = (int)(input / 3600.0);
        final int minutes = (int)(input % 3600.0 / 60.0);
        final double seconds = input % 60.0;
        return ((hours == 0) ? "00" : this.addZero(hours)) + ":" + ((minutes == 0) ? "00" : this.addZero(minutes)) + ":" + ((seconds == 0.0) ? "00" : this.addZero(seconds));
    }
    
    @Override
    public String getName() {
        return "ColonTime";
    }
    
    private String addZero(final int i) {
        if (i <= 9 && i >= 0) {
            return "0" + i;
        }
        return "" + i;
    }
    
    private String addZero(final double d) {
        return this.decimalFormat.format(d);
    }
}
