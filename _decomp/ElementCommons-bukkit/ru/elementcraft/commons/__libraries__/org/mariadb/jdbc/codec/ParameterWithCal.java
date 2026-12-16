// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.codec;

import java.sql.SQLException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Codec;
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
    public void encodeBinary(final Writer encoder, final Context context) throws IOException, SQLException {
        this.codec.encodeBinary(encoder, context, this.value, this.cal, this.length);
    }
}
