// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util;

import java.io.Writer;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.logging.Level;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.logging.LogRecord;
import java.util.logging.Formatter;

public class LogFormat extends Formatter
{
    @Override
    public String format(final LogRecord record) {
        String text = new SimpleDateFormat("MM-dd-yyyy HH:mm").format(new Date(record.getMillis()));
        final Level level = record.getLevel();
        if (level == Level.WARNING) {
            text += " [WARNING]";
        }
        else if (level == Level.SEVERE) {
            text += " [SEVERE]";
        }
        else {
            text += " [INFO]";
        }
        text = text + " " + record.getMessage();
        text += "\r\n";
        final Throwable thrown = record.getThrown();
        if (thrown != null) {
            final StringWriter stringWriter = new StringWriter();
            thrown.printStackTrace(new PrintWriter(stringWriter));
            text += stringWriter;
        }
        text = text.replaceAll("(\\u001b\\[\\d{1,3}(?:;\\d+)*m|(?:\\u001b\\[m)*)", "");
        text = Colorizer.stripColors(text);
        return text;
    }
}
