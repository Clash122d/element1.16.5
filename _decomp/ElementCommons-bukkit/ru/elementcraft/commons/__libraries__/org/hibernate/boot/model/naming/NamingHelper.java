// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming;

import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.function.Function;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class NamingHelper
{
    public static final NamingHelper INSTANCE;
    private final String charset;
    
    public static NamingHelper withCharset(final String charset) {
        return new NamingHelper(charset);
    }
    
    public NamingHelper() {
        this(null);
    }
    
    private NamingHelper(final String charset) {
        this.charset = charset;
    }
    
    public String generateHashedFkName(final String prefix, final Identifier tableName, final Identifier referencedTableName, final List<Identifier> columnNames) {
        return this.generateHashedFkName(prefix, tableName, referencedTableName, (columnNames == null || columnNames.isEmpty()) ? new Identifier[0] : columnNames.toArray(new Identifier[0]));
    }
    
    public String generateHashedFkName(final String prefix, final Identifier tableName, final Identifier referencedTableName, final Identifier... columnNames) {
        final StringBuilder sb = new StringBuilder().append("table`").append(tableName).append("`").append("references`").append(referencedTableName).append("`");
        final Identifier[] alphabeticalColumns = columnNames.clone();
        Arrays.sort(alphabeticalColumns, new Comparator<Identifier>() {
            @Override
            public int compare(final Identifier o1, final Identifier o2) {
                return o1.getCanonicalName().compareTo(o2.getCanonicalName());
            }
        });
        for (final Identifier columnName : alphabeticalColumns) {
            sb.append("column`").append(columnName).append("`");
        }
        return prefix + this.hashedName(sb.toString());
    }
    
    public String generateHashedConstraintName(final String prefix, final Identifier tableName, final Identifier... columnNames) {
        final StringBuilder sb = new StringBuilder("table`" + tableName);
        final Identifier[] alphabeticalColumns = columnNames.clone();
        Arrays.sort(alphabeticalColumns, Comparator.comparing((Function<? super Identifier, ? extends Comparable>)Identifier::getCanonicalName));
        for (final Identifier columnName : alphabeticalColumns) {
            sb.append("column`").append(columnName).append("`");
        }
        return prefix + this.hashedName(sb.toString());
    }
    
    public String generateHashedConstraintName(final String prefix, final Identifier tableName, final List<Identifier> columnNames) {
        final Identifier[] columnNamesArray = new Identifier[columnNames.size()];
        for (int i = 0; i < columnNames.size(); ++i) {
            columnNamesArray[i] = columnNames.get(i);
        }
        return this.generateHashedConstraintName(prefix, tableName, columnNamesArray);
    }
    
    public String hashedName(final String s) {
        try {
            final MessageDigest md = MessageDigest.getInstance("MD5");
            md.reset();
            md.update((this.charset != null) ? s.getBytes(this.charset) : s.getBytes());
            final byte[] digest = md.digest();
            final BigInteger bigInt = new BigInteger(1, digest);
            return bigInt.toString(35);
        }
        catch (final NoSuchAlgorithmException | UnsupportedEncodingException e) {
            throw new HibernateException("Unable to generate a hashed name", e);
        }
    }
    
    static {
        INSTANCE = new NamingHelper();
    }
}
