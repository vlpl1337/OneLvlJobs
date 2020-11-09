package ua.darkphantom1337.onelvljobs;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

public class DataFile {

	private FileConfiguration filecfg;
	private Main plugin;
	private File file;

	public DataFile(Main plugin) {
		this.plugin = plugin;
		setupDataFile();
		if (getDataFile().isSet("OneLvlJobs"))
			saveDataFile();
		else
			firstFill();
	}

	private void setupDataFile() {
		if (!plugin.getDataFolder().exists()) {
			plugin.getDataFolder().mkdir();
		}
		file = new File(plugin.getDataFolder(), "player-data.yml");
		if (!file.exists()) {
			try {
				file.createNewFile();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	private FileConfiguration getDataFile() {
		return filecfg;
	}

	public void saveDataFile() {
		try {
			filecfg.save(file);
		} catch (IOException r) {
			r.printStackTrace();
		}
	}

	public void reloadDataFile() {
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	private void firstFill() {
		getDataFile().set("OneLvlJobs", " File: player-data.yml || Author: DarkPhantom1337");
		saveDataFile();
	}

	public Boolean isLevelSet(UUID id) {
		return getDataFile().isSet(id + ".Level");
	}

	public void setLevel(UUID id, Integer level) {
		getDataFile().set(id + ".Level", level);
		saveDataFile();
	}

	public void setExp(UUID id, Integer exp) {
		getDataFile().set(id + ".Experience", exp);
		saveDataFile();
	}

	public void setCurrentJob(UUID id, String job) {
		getDataFile().set(id + ".Job", job);
		saveDataFile();
	}
	
	public Integer getLevel(UUID id) {
		return getDataFile().getInt(id + ".Level");
	}

	public Integer getExp(UUID id) {
		return getDataFile().getInt(id + ".Experience");
	}
	
	public String getCurrentJobs(UUID id) {
		return getDataFile().getString(id + ".Job");
	}
	
}
