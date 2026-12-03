/**
 * Jenesis Clojure plugin
 *
 * Compiles the Clojure namespaces of a module ahead of time with the Clojure the module depends on, after javac and
 * against the classes it wrote, and ships their sources beside the classes, for every module that holds a .clj or a
 * .cljc file.
 *
 * @jenesis.release 25
 * @jenesis.pin build.jenesis 0.19.0 SHA-256/cf72edace00bebd2115f811c9d9ed6136025661124858d919ed5ac091733eaa6
 * @jenesis.pin build.jenesis/build.jenesis 0.19.0 SHA-256/cf72edace00bebd2115f811c9d9ed6136025661124858d919ed5ac091733eaa6
 * @jenesis.pin maven/build.jenesis/build.jenesis/pom 0.19.0 SHA-256/9804588d68417ec0f0f2a16b6adc580a05e3764c5413a874f043bb0dbf75509e
 */
module build.jenesis.plugin.clojure {

    requires build.jenesis;

    exports build.jenesis.plugin.clojure;

    provides build.jenesis.LanguageFactory with build.jenesis.plugin.clojure.ClojureFactory;
}
