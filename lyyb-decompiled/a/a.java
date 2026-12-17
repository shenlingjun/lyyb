package a;

import a.c;
import java.util.Vector;

public final class a {
    private Vector a = new Vector();

    public a() {
    }

    public a(c c2) {
        this();
        if (c2.c() != '[') {
            throw c2.a("A JSONArray text must start with '['");
        }
        if (c2.c() == ']') {
            return;
        }
        c2.a();
        block4: while (true) {
            if (c2.c() == ',') {
                c2.a();
                this.a.addElement(null);
            } else {
                c2.a();
                this.a.addElement(c2.d());
            }
            switch (c2.c()) {
                case ',': 
                case ';': {
                    if (c2.c() == ']') {
                        return;
                    }
                    c2.a();
                    continue block4;
                }
                case ']': {
                    return;
                }
            }
            break;
        }
        throw c2.a("Expected a ',' or ']'");
    }

    public a(String string) {
        this(new c(string));
    }

    /*
     * Unable to fully structure code
     */
    public final Object a(int var1_1) {
        var2_2 = var1_1;
        if (var2_2 < 0) ** GOTO lbl-1000
        var3_3 = this;
        if (var2_2 >= var3_3.a.size()) lbl-1000:
        // 2 sources

        {
            v0 = null;
        } else {
            v0 = this = (a)this.a.elementAt(var2_2);
        }
        if (v0 == null) {
            throw new Exception("JSONArray[" + var1_1 + "] not found.");
        }
        return this;
    }

    public final int a() {
        return this.a.size();
    }
}
