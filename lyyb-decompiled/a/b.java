package a;

import a.c;
import a.d;
import java.util.Hashtable;

public final class b {
    private Hashtable b = new Hashtable();
    public static final Object a = new d();

    public b() {
    }

    public b(c c2) {
        this();
        if (c2.c() != '{') {
            throw c2.a("A JSONObject text must begin with '{'");
        }
        block8: while (true) {
            char c3 = '\u0000';
            switch (c2.c()) {
                case '\u0000': {
                    throw c2.a("A JSONObject text must end with '}'");
                }
                case '}': {
                    return;
                }
            }
            c2.a();
            Object object = c2.d().toString();
            c3 = c2.c();
            if (c3 == '=') {
                if (c2.b() != '>') {
                    c2.a();
                }
            } else if (c3 != ':') {
                throw c2.a("Expected a ':' after a key");
            }
            Object object2 = c2.d();
            b b2 = this;
            if (object == null) {
                throw new Exception("Null key.");
            }
            if (object2 != null) {
                b2.b.put(object, object2);
            } else {
                object2 = object;
                object = b2;
                ((b)object).b.remove(object2);
            }
            switch (c2.c()) {
                case ',': 
                case ';': {
                    if (c2.c() == '}') {
                        return;
                    }
                    c2.a();
                    continue block8;
                }
                case '}': {
                    return;
                }
            }
            break;
        }
        throw c2.a("Expected a ',' or '}'");
    }

    public final Object a(String string) {
        if ((string = string == null ? null : (String)this.b.get(string)) == null) {
            throw new Exception("JSONObject not found.");
        }
        return string;
    }

    public final String b(String string) {
        return this.a(string).toString();
    }
}
