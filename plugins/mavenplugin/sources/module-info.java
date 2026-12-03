/**
 * Jenesis Maven plugin plugin
 *
 * Writes the plugin descriptor of a Maven plugin into the classes of a module, with the descriptor generator of Maven's
 * plugin tools over the module's classes, sources and dependencies, resolving the tools from the repositories of the
 * build that loads the plugin and running them in a JVM of their own.
 *
 * @jenesis.release 25
 * @jenesis.pin build.jenesis 0.19.0 SHA-256/cf72edace00bebd2115f811c9d9ed6136025661124858d919ed5ac091733eaa6
 * @jenesis.pin build.jenesis/build.jenesis 0.19.0 SHA-256/cf72edace00bebd2115f811c9d9ed6136025661124858d919ed5ac091733eaa6
 * @jenesis.pin maven/build.jenesis/build.jenesis/pom 0.19.0 SHA-256/9804588d68417ec0f0f2a16b6adc580a05e3764c5413a874f043bb0dbf75509e
 */
module build.jenesis.plugin.mavenplugin {

    requires build.jenesis;
    requires java.xml;

    exports build.jenesis.plugin.mavenplugin;

    provides build.jenesis.BuildModuleFactory with build.jenesis.plugin.mavenplugin.MavenPluginFactory;
}
