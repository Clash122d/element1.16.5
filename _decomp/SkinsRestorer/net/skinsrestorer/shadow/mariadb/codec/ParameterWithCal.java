// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.codec;

import java.sql.SQLException;
import java.io.IOException;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.client.socket.Writer;
import net.skinsrestorer.shadow.mariadb.plugin.Codec;
import java.util.Calendar;

public class ParameterWithCal<T> extends Parameter<T>
{
    private final Calendar cal;
    
    public ParameterWithCal(final Codec<T> codec, final T value, final Calendar cal) {
        super(codec, value);
        this.cal = cal;
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context) throws IOException, SQLException {
        this.codec.encodeText(encoder, context, this.value, this.cal, this.length);
    }
    
    @Override
    public void encodeBinary(final Writer encoder) throws IOException, SQLException {
        this.codec.encodeBinary(encoder, this.value, this.cal, this.length);
    }
}
