## Change log
----------------------

Version 2.1-SNAPSHOT
-------------

CHANGED:

- releases go to Maven Central through the Central Portal, as in the rest of the family: the
  `com.gradleup.nmcp` plugin uploads, the maintainer releases each deployment in the Portal, and a
  `RELEASE-*` tag runs the new `publish.yml`, which signs with the signing subkey that the secret
  `GPG_KEY_ID` names. An upload leaves only from CI, a release only from its tag; a half-configured key
  and a release without a key are refused. The OSSRH this project published to is shut down: its settings
  are gone, the build no longer needs `ossrhUsername` and `ossrhPassword` for a release version, and
  snapshots resolve from the Central Portal's snapshot repository


Version 2.0
-------------

ADDED:

- new libs.versions.toml file for new automatic catalog versions update

CHANGED:

- rename of module to new name 'io.github.astrapisixtynine.awt.extensions'
- update gradle to new version 8.10.2
- update of dependency lombok version to 1.18.34
- update of gradle-plugin dependency 'io.freefair.gradle:lombok-plugin' to new version 8.10.2
- update of gradle-plugin dependency 'com.github.ben-manes.versions.gradle.plugin' to new version 0.51.0
- update of gradle-plugin dependency 'org.ajoberstar.grgit:grgit-gradle' to new version 5.3.0
- update of gradle-plugin dependency 'com.diffplug.spotless:spotless-plugin-gradle' to new version 7.0.0.BETA2
- update of test dependency junit-jupiter version to new patch version 5.11.2
- dependencies are managed now over bundles

Version 1.2
-------------

ADDED:

- new bean class ComponentPositionModel for store the position of a component
- new class ComponentPositionStore for store the position of a component in the java preferences
- new enum class ComponentPositionPreference that holds the key suffixes that will be saved in the preferences

CHANGED:

- update gradle to new version 8.5
- update of dependency lombok version to 1.18.30
- update of gradle-plugin dependency 'io.freefair.gradle:lombok-plugin' to new version 8.4
- update of gradle-plugin dependency 'com.github.ben-manes.versions.gradle.plugin' to new version 0.50.0
- update of gradle-plugin dependency 'org.ajoberstar.grgit:grgit-gradle' to new version 5.2.1
- update of gradle-plugin dependency 'com.diffplug.spotless:spotless-plugin-gradle' to new version 6.23.3
- update of test dependency junit-jupiter version to new patch version 5.10.1

Version 1.1
-------------

ADDED:

- exports to the class file module-info.java for the corresponding package that have to be exported

Version 1
-------------

ADDED:

- new CHANGELOG.md file created

Notable links:
[keep a changelog](http://keepachangelog.com/en/1.0.0/) Don’t let your friends dump git logs into changelogs
