// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.log;

public final class LoggerHelper
{
    private static final char[] hexArray;
    
    public static String hex(final byte[] bytes, final int offset, final int dataLength) {
        return hex(bytes, offset, dataLength, Integer.MAX_VALUE);
    }
    
    public static String hex(final byte[] bytes, final int offset, final int dataLength, final int trunkLength) {
        if (bytes == null || bytes.length == 0) {
            return "";
        }
        final char[] hexaValue = { '\0', '\0', '\0', '\0', '\0', '\0', '\0', '\0', ' ', '\0', '\0', '\0', '\0', '\0', '\0', '\0' };
        int pos = offset;
        int line = 1;
        int posHexa = 0;
        final int logLength = Math.min(dataLength, trunkLength);
        final StringBuilder sb = new StringBuilder(logLength * 3);
        sb.append("       +--------------------------------------------------+\n       |  0  1  2  3  4  5  6  7   8  9  a  b  c  d  e  f |\n+------+--------------------------------------------------+------------------+\n|000000| ");
        while (pos < logLength + offset) {
            final int byteValue = bytes[pos] & 0xFF;
            sb.append(LoggerHelper.hexArray[byteValue >>> 4]).append(LoggerHelper.hexArray[byteValue & 0xF]).append(" ");
            hexaValue[posHexa++] = ((byteValue > 31 && byteValue < 127) ? ((char)byteValue) : '.');
            if (posHexa == 8) {
                sb.append(" ");
            }
            if (posHexa == 16) {
                sb.append("| ").append(hexaValue).append(" |\n");
                if (pos + 1 != logLength + offset) {
                    sb.append("|").append(mediumIntTohexa(line++)).append("| ");
                }
                posHexa = 0;
            }
            ++pos;
        }
        int remaining = posHexa;
        if (remaining > 0) {
            if (remaining < 8) {
                while (remaining < 8) {
                    sb.append("   ");
                    ++remaining;
                }
                sb.append(" ");
            }
            while (remaining < 16) {
                sb.append("   ");
                ++remaining;
            }
            while (posHexa < 16) {
                hexaValue[posHexa] = ' ';
                ++posHexa;
            }
            sb.append("| ").append(hexaValue).append(" |\n");
        }
        if (dataLength > trunkLength) {
            sb.append("+------+-------------------truncated----------------------+------------------+\n");
        }
        else {
            sb.append("+------+--------------------------------------------------+------------------+\n");
        }
        return sb.toString();
    }
    
    private static String mediumIntTohexa(final int value) {
        final StringBuilder st = new StringBuilder(Integer.toHexString(value * 16));
        while (st.length() < 6) {
            st.insert(0, "0");
        }
        return st.toString();
    }
    
    public static String hex(final byte[] header, final byte[] bytes, final int offset, final int dataLength, final int trunkLength) {
        final byte[] complete = new byte[dataLength + header.length];
        System.arraycopy(header, 0, complete, 0, header.length);
        System.arraycopy(bytes, offset, complete, header.length, dataLength);
        return hex(complete, 0, dataLength + header.length, trunkLength);
    }
    
    static {
        hexArray = "0123456789ABCDEF".toCharArray();
    }
}
