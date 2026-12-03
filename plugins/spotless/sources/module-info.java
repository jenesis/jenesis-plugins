/**
 * Jenesis Spotless plugin
 *
 * Formats or verifies the files of a module that the sets a project names select, with the Spotless steps each set
 * names, resolving Spotless and the tools of its steps from the repositories of the build that loads the plugin and
 * running them in a JVM of their own.
 *
 * @jenesis.release 25
 * @jenesis.alias spotless.lib com.diffplug.spotless/spotless-lib
 * @jenesis.pin build.jenesis 0.19.0 SHA-256/cf72edace00bebd2115f811c9d9ed6136025661124858d919ed5ac091733eaa6
 * @jenesis.pin build.jenesis/build.jenesis 0.19.0 SHA-256/cf72edace00bebd2115f811c9d9ed6136025661124858d919ed5ac091733eaa6
 * @jenesis.pin com.diffplug.spotless/spotless-lib 4.10.4 SHA-256/efd428f9e4fdf187dc0eca0aee020d639874cd839b458f39566bf105f61502aa
 * @jenesis.pin maven/build.jenesis/build.jenesis/pom 0.19.0 SHA-256/9804588d68417ec0f0f2a16b6adc580a05e3764c5413a874f043bb0dbf75509e
 * @jenesis.pin maven/com.diffplug.spotless/spotless-lib/pom 4.10.4 SHA-256/75f6d72eb586e18b344c945fdecf90b977933a4818aff0a22f137dcd8bf38626
 */
module build.jenesis.plugin.spotless {

    requires build.jenesis;
    requires static spotless.lib;

    exports build.jenesis.plugin.spotless;

    provides build.jenesis.BuildModuleFactory with build.jenesis.plugin.spotless.SpotlessFactory;
}
