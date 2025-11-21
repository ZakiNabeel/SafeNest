module SafeNest {
    requires transitive java.sql;   // makes Connection visible to other modules
    exports com.safenest.util;
}
