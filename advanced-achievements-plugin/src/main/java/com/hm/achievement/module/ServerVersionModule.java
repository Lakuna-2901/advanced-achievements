package com.hm.achievement.module;

import javax.inject.Singleton;

import org.bukkit.Bukkit;

import dagger.Module;
import dagger.Provides;

@Module
public class ServerVersionModule {

	@Provides
	@Singleton
	int provideServerVersion() {
		// Simple parsing of game version. Might need to be updated in the future depending on how the Minecraft
		// versions change in the future.
		// Lakuna port: the CraftBukkit package has had no version suffix since 1.20.5
		// (org.bukkit.craftbukkit), so the old substring(23) parsing throws. Parse the
		// minor version out of the Bukkit version string instead (e.g. "1.21.1-R0.1-SNAPSHOT" -> 21).
		String bukkitVersion = Bukkit.getBukkitVersion();
		return Integer.parseInt(bukkitVersion.split("[.]")[1]);
	}

}
