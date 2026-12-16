// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.repackage;

import java.io.File;
import java.util.regex.Pattern;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.List;

public class Repackager
{
    private final List<List<String>> _fromPackages;
    private final List<List<String>> _toPackages;
    private Matcher[] _fromMatchers;
    private String[] _toPackageNames;
    
    public Repackager(final String repackageSpecs) {
        this._fromPackages = new ArrayList<List<String>>();
        this._toPackages = new ArrayList<List<String>>();
        final List<String> repackages = splitPath(repackageSpecs, ';');
        boolean swapped;
        do {
            swapped = false;
            for (int i = 1; i < repackages.size(); ++i) {
                final String spec1 = repackages.get(i - 1);
                final String spec2 = repackages.get(i);
                if (spec1.indexOf(58) < spec2.indexOf(58)) {
                    repackages.set(i - 1, spec2);
                    repackages.set(i, spec1);
                    swapped = true;
                }
            }
        } while (swapped);
        for (final String repackage : repackages) {
            final int j = repackage.indexOf(58);
            if (j < 0 || repackage.indexOf(58, j + 1) >= 0) {
                throw new RuntimeException("Illegal repackage specification: " + repackage);
            }
            final String from = repackage.substring(0, j);
            final String to = repackage.substring(j + 1);
            this._fromPackages.add(splitPath(from, '.'));
            this._toPackages.add(splitPath(to, '.'));
        }
        this._fromMatchers = new Matcher[this._fromPackages.size() * 2];
        this._toPackageNames = new String[this._fromPackages.size() * 2];
        this.addPatterns('.', 0);
        this.addPatterns('/', this._fromPackages.size());
    }
    
    void addPatterns(final char sep, final int off) {
        for (int i = 0; i < this._fromPackages.size(); ++i) {
            final List<String> from = this._fromPackages.get(i);
            final List<String> to = this._toPackages.get(i);
            String pattern = "";
            for (int j = 0; j < from.size(); ++j) {
                if (j > 0) {
                    pattern = pattern + "\\" + sep;
                }
                pattern += from.get(j);
            }
            String toPackage = "";
            for (int k = 0; k < to.size(); ++k) {
                if (k > 0) {
                    toPackage += sep;
                }
                toPackage += to.get(k);
            }
            this._fromMatchers[off + i] = Pattern.compile(pattern).matcher("");
            this._toPackageNames[off + i] = toPackage;
        }
    }
    
    public StringBuffer repackage(StringBuffer sb) {
        StringBuffer result = null;
        for (int i = 0; i < this._fromMatchers.length; ++i) {
            final Matcher m = this._fromMatchers[i];
            m.reset(sb);
            for (boolean found = m.find(); found; found = m.find()) {
                if (result == null) {
                    result = new StringBuffer();
                }
                m.appendReplacement(result, this._toPackageNames[i]);
            }
            if (result != null) {
                m.appendTail(result);
                sb = result;
                result = null;
            }
        }
        return sb;
    }
    
    public List<List<String>> getFromPackages() {
        return this._fromPackages;
    }
    
    public List<List<String>> getToPackages() {
        return this._toPackages;
    }
    
    public static List<String> splitPath(String path, final char separator) {
        final ArrayList<String> components = new ArrayList<String>();
        while (true) {
            final int i = path.indexOf(separator);
            if (i < 0) {
                break;
            }
            components.add(path.substring(0, i));
            path = path.substring(i + 1);
        }
        if (path.length() > 0) {
            components.add(path);
        }
        return components;
    }
    
    public static String dirForPath(final String path) {
        return new File(path).getParent();
    }
}
