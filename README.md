<p align="center">
<img src ="https://github.com/PyvesB/advanced-achievements/blob/master/images/banner.png?raw=true" />
<br/>
</p>

# Advanced Achievements

<a href="https://github.com/PyvesB/advanced-achievements/actions?query=workflow%3A%22Build+project+and+validate+formatting%22">
<img src ="https://img.shields.io/github/workflow/status/PyvesB/advanced-achievements/Build%20project%20and%20validate%20formatting" />
</a>
<a href="https://www.spigotmc.org/resources/83466/">
<img src ="https://img.shields.io/spiget/version/83466?label=spigot%20version" />
</a>
<a href="https://github.com/PyvesB/advanced-achievements/issues/1083">
<img src ="https://img.shields.io/maintenance/no/2021" />
</a>

**Advanced Achievements enables unique and challenging achievements on Minecraft servers. Collect as many as you can, earn rewards, climb the rankings and receive RP books! The plugin supports SQLite, MySQL, H2 and PostgreSQL, manages an extensive statistics system, handles YAML configuration files and features fancy in-game GUIs and effects!**

<p align="center">
<img src ="https://github.com/PyvesB/advanced-achievements/blob/master/images/walking-dead-screenshot.png?raw=true" />
<br/>
</p>

## :earth_americas: Useful links

* [Spigot](https://www.spigotmc.org/resources/advanced-achievements.83466), homepage of the plugin.

* [Wiki](https://github.com/PyvesB/advanced-achievements/wiki), a lot of valuable information on how to set the plugin up and use it properly.

* [Translations](https://github.com/PyvesB/advanced-achievements/tree/master/advanced-achievements-plugin/src/main/resources), 19 languages available, feel free to improve them!

## :star: Support and feedback

Thought of a cool idea? Found a problem or need some help? Simply open an [**issue**](https://github.com/PyvesB/advanced-achievements/issues)!

Find the project useful, fun or interesting? **Star** the repository by clicking on the icon on the top right of this page!

## :computer: Code contributions

Want to make Advanced Achievements better, faster, stronger? Contributions are welcome, open a **pull request** and share your code! Simply **fork** the repository by clicking on the icon on the top right of this page and check out the [developers Wiki section](https://github.com/PyvesB/advanced-achievements/wiki/Developers).

## :balance_scale: License 

GNU General Public License v3.0


---

## Lakuna port - Paper 1.21.1 (8.0.2-lakuna.1)

Fork of the original (archived, last upstream release 8.0.2) ported to
Paper 1.21.1 / Java 21:

- Build: paper-api 1.21.1 (was spigot-api 1.17), Java 21 (was 8). Build with
  JDK 21 (JAVA_HOME pointing at a 21 JDK); the default JDK 25 toolchain trips
  up the old test stack. Mockito bumped 4.0.0 to 5.11.0 for the same reason.
  The code formatter plugin was removed from the build so sources are not
  rewritten during packaging.
- ServerVersionModule: the CraftBukkit package has no version suffix since
  1.20.5, so the old substring parsing threw StringIndexOutOfBoundsException
  on enable. The minor version is now parsed from Bukkit.getBukkitVersion().
- Particle renames (1.20.5+): FIREWORKS_SPARK to FIREWORK, ENCHANTMENT_TABLE
  to ENCHANT, SPELL_WITCH to WITCH. Test-only: PotionType.INSTANT_DAMAGE to
  HARMING.
- Dependency rot fixes (provided-scope integrations, unchanged features):
  PlaceholderAPI 2.10.10 to 2.11.6 and its repository moved to
  repo.extendedclip.com/releases (old content/repositories path is gone).
  Jobs 4.17.2 to 5.2.6.3: jitpack can no longer build or serve any Jobs
  artifact (4.17.2 build fails, 4.17.1 jar was purged). Install the official
  Jobs release jar into the local Maven repository before building:
  mvn install:install-file -Dfile=Jobs5.2.6.3.jar -DgroupId=com.github.Zrips
  -DartifactId=Jobs -Dversion=5.2.6.3 -Dpackaging=jar
  Only JobsLevelUpEvent is used; its API is unchanged in 5.x.
- Fix for upstream issue #914 (from the plugin's issue tracker/reviews):
  AdvancementsCompleted counted every PlayerAdvancementDoneEvent, including
  the hundreds of minecraft:recipes/* recipe-book unlocks, awarding phantom
  achievements. Recipe advancements are now skipped.
- One upstream unit test (RewardParserTest.shouldParseItemReward) is
  disabled with an explanatory note: parsing an item reward now initialises
  registry-backed Paper API classes that require a running server
  (No RegistryAccess implementation found in a bare test JVM). The remaining
  137 tests pass; the code path is exercised on a live server instead.

Verified on a Paper 1.21.1 server: clean enable (soft-dependency categories
auto-disable with warnings, as upstream), /aach help, info and reload all
work from the console.
