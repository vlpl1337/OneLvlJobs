package ua.darkphantom1337.onelvljobs;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

public class ConfigFile {

	private FileConfiguration filecfg;
	private Main plugin;
	private File file;

	public ConfigFile(Main plugin) {
		this.plugin = plugin;
		setupCfgFile();
		if (getCfgFile().isSet("OneLvlJobs"))
			saveCfgFile();
		else
			firstFill();
	}

	private void setupCfgFile() {
		if (!plugin.getDataFolder().exists()) {
			plugin.getDataFolder().mkdir();
		}
		file = new File(plugin.getDataFolder(), "config.yml");
		if (!file.exists()) {
			try {
				file.createNewFile();
			} catch (IOException localIOException) {
			}
		}
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	private FileConfiguration getCfgFile() {
		return filecfg;
	}

	public void saveCfgFile() {
		try {
			filecfg.save(file);
		} catch (IOException localIOException) {
		}
	}

	public void reloadCfgFile() {
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	private void firstFill() {
		getCfgFile().set("OneLvlJobs", " File: config.yml || Author: DarkPhantom1337");
		getCfgFile().set("Levels.1.ExpToNextLevel", 100);
		getCfgFile().set("Levels.1.BlockPrice", 20);
		getCfgFile().set("Levels.1.BlockExp", 10);
		getCfgFile().set("Levels.2.ExpToNextLevel", 500);
		getCfgFile().set("Levels.2.BlockPrice", 20);
		getCfgFile().set("Levels.2.BlockExp", 10);
		getCfgFile().set("Levels.3.ExpToNextLevel", 1500);
		getCfgFile().set("Levels.3.BlockPrice", 20);
		getCfgFile().set("Levels.3.BlockExp", 10);
		getCfgFile().set("Levels.4.ExpToNextLevel", 3000);
		getCfgFile().set("Levels.4.BlockPrice", 20);
		getCfgFile().set("Levels.4.BlockExp", 10);
		getCfgFile().set("Levels.5.ExpToNextLevel", 7000);
		getCfgFile().set("Levels.5.BlockPrice", 20);
		getCfgFile().set("Levels.5.BlockExp", 10);
		getCfgFile().set("Levels.6.ExpToNextLevel", 10000);
		getCfgFile().set("Levels.6.BlockPrice", 20);
		getCfgFile().set("Levels.6.BlockExp", 10);
		getCfgFile().set("Levels.7.ExpToNextLevel", 15000);
		getCfgFile().set("Levels.7.BlockPrice", 20);
		getCfgFile().set("Levels.7.BlockExp", 10);
		getCfgFile().set("Levels.8.ExpToNextLevel", 20000);
		getCfgFile().set("Levels.8.BlockPrice", 20);
		getCfgFile().set("Levels.8.BlockExp", 10);
		getCfgFile().set("Levels.9.ExpToNextLevel", 25000);
		getCfgFile().set("Levels.9.BlockPrice", 20);
		getCfgFile().set("Levels.9.BlockExp", 10);
		getCfgFile().set("Levels.10.BlockPrice", 20);
		getCfgFile().set("Levels.10.BlockExp", 10);

		getCfgFile().set("JobsAll", 0);

		getCfgFile().set("InventorySettings", "------------------------------");
		getCfgFile().set("Inventory.ChestItemName", "§aРабота §e%job_name%");
		getCfgFile().set("Inventory.ChestItemLore",
				Arrays.asList(new String[] { "§aУволься с работы", "§7Кликни для этого!" }));
		getCfgFile().set("Inventory.BottleItemName", "§eУровни");
		getCfgFile().set("Inventory.BottleItemLore",
				Arrays.asList(new String[] { "§aТекущий уровень: &e%level%", "§aТекущий опыт: &e%exp%" }));
		getCfgFile().set("Inventory.BookItemName", "§aЗарплаты и опыт");
		getCfgFile().set("Inventory.BookItemLore",
				Arrays.asList(new String[] { "§aТекущая зарплата: &e%wage%", "§aТекущий опыт: &e%expforlevel%" }));
		getCfgFile().set("NewLvlSettings", "------------------------------");
		getCfgFile().set("NewLvlBossBarTitle", "§eПоздравляем!Твой новый уровень: §b%level%");
		getCfgFile().set("#1", "Возможные цвета босс бара: BLUE/GREEN/PINK/PURPLE/RED/WHITE/YELLOW");
		getCfgFile().set("NewLvlBossBarColor", "blue");
		getCfgFile().set("#2", "Возможное количество сегментов босс бара: 0/6/10/12/20");
		getCfgFile().set("NewLvlBossBarSegments", 6);
		getCfgFile().set("#3", "Время указывается в секундах");
		getCfgFile().set("NewLvlBossBarTime", 10);
		getCfgFile().set("JobsSettings", "------------------------------");
		getCfgFile().set("EnabledJobs", Arrays.asList(new String[] { "Mover", "WoodCutter" }));

		getCfgFile().set("MoverGuardRadius", 100);
		getCfgFile().set("MoverJobName", "Грузчик");
		getCfgFile().set("MoverStartLocation", "world;x;y;z");
		getCfgFile().set("MoverFirstCorner", "world;x;y;z");
		getCfgFile().set("MoverSecondCorner", "world;x;y;z");
		getCfgFile().set("MoverBlockTake", "HAY_BLOCK");
		getCfgFile().set("MoverBlockSet", "HOPPER");
		getCfgFile().set("MoverJoinMsg",
				"&aВы устроились на работу &eГрузчиком. &aНеобходимо забрать сено из телеги и принести к воронке!");
		getCfgFile().set("MoverExitMsg", "&aВы уволились &aс работы &eГрузчика. &aМы будем ждать здесь снова.");
		getCfgFile().set("MoverBossbarTakeTitle", "&8&l< &eЗаберите сено из телеги &8&l>");
		getCfgFile().set("MoverBossbarSetTitle", "&8&l< &cСено собрано. Отнесите к воронке &8&l>");
		getCfgFile().set("MoverBossBarColor", "red");
		getCfgFile().set("MoverBossBarSegments", 20);
		getCfgFile().set("MoverJoinTitle", "&eВы устроились");
		getCfgFile().set("MoverJoinSubTitle", " &aработать грузчиком");
		getCfgFile().set("MoverExitTitle", "&eВы уволились с");
		getCfgFile().set("MoverExitSubTitle", "&aработы грузчиком");
		getCfgFile().set("-", "---------------------------------------------");
		getCfgFile().set("WoodCutterGuardRadius", 100);
		getCfgFile().set("WoodCutterJobName", "Лесоруб");
		getCfgFile().set("WoodCutterStartLocation", "world;x;y;z");
		getCfgFile().set("WoodCutterFirstCorner", "world;x;y;z");
		getCfgFile().set("WoodCutterSecondCorner", "world;x;y;z");
		getCfgFile().set("WoodCutterBlockTake", "HAY_BLOCK");
		getCfgFile().set("WoodCutterBlockSet", "HOPPER");
		getCfgFile().set("WoodCutterJoinMsg",
				"&aВы устроились на работу &eЛесорубом. &aНеобходимо забрать блок Булыжника из телеги и принести к воронке.");
		getCfgFile().set("WoodCutterExitMsg", "&aВы уволились &aс работы &eЛесорубом. &aМы будем ждать здесь снова.");
		getCfgFile().set("WoodCutterBossbarTakeTitle", "&8&l< &eЗаберите дерево из телеги &8&l>");
		getCfgFile().set("WoodCutterBossbarSetTitle", "&8&l< &cДерево собрано. Отнесите к воронке &8&l>");
		getCfgFile().set("WoodCutterBossBarColor", "red");
		getCfgFile().set("WoodCutterBossBarSegments", 20);
		getCfgFile().set("WoodCutterJoinTitle", "&eВы устроились");
		getCfgFile().set("WoodCutterJoinSubTitle", " &aработать лесорубом");
		getCfgFile().set("WoodCutterExitTitle", "&eВы уволились с");
		getCfgFile().set("WoodCutterExitSubTitle", "&aработы лесорубом");
		saveCfgFile();
	}

	public BarStyle getBarStyle(String path) {
		if (getCfgFile().getInt(path) == 0)
			return BarStyle.SOLID;
		if (getCfgFile().getInt(path) == 6)
			return BarStyle.SEGMENTED_6;
		if (getCfgFile().getInt(path) == 10)
			return BarStyle.SEGMENTED_10;
		if (getCfgFile().getInt(path) == 12)
			return BarStyle.SEGMENTED_12;
		if (getCfgFile().getInt(path) == 20)
			return BarStyle.SEGMENTED_20;
		return BarStyle.SOLID;
	}

	public BarColor getBarColor(String path) {
		return BarColor.valueOf(getCfgFile().getString(path).toUpperCase());
	}

	public List<String> getL(String path) {
		return getCfgFile().getStringList(path);
	}

	public Integer getI(String path) {
		return getCfgFile().getInt(path);
	}

	public Integer getJobsAll() {
		return getCfgFile().getInt("JobsAll");
	}

	public void addJobsAll() {
		getCfgFile().set("JobsAll", getJobsAll() + 1);
		saveCfgFile();
	}

	public Integer getBlockPrice(Integer CurrentLevel) {
		return getCfgFile().getInt("Levels." + CurrentLevel + ".BlockPrice");
	}

	public Integer getBlockExp(Integer CurrentLevel) {
		return getCfgFile().getInt("Levels." + CurrentLevel + ".BlockExp");
	}

	public Integer getExpToNextLevel(Integer CurrentLevel) {
		if (CurrentLevel == 10)
			return 2147483639;
		return getCfgFile().getInt("Levels." + CurrentLevel + ".ExpToNextLevel");
	}

	public void setStartLocation(String jobtype, Location loc) {
		getCfgFile().set(jobtype + "StartLocation",
				loc.getWorld().getName() + ";" + loc.getBlockX() + ";" + loc.getBlockY() + ";" + loc.getBlockZ());
		saveCfgFile();
	}

	public void setFirstCornterLocation(String jobtype, Location loc) {
		getCfgFile().set(jobtype + "FirstCorner",
				loc.getWorld().getName() + ";" + loc.getBlockX() + ";" + loc.getBlockY() + ";" + loc.getBlockZ());
		saveCfgFile();
	}

	public void setSecondCornterLocation(String jobtype, Location loc) {
		getCfgFile().set(jobtype + "SecondCorner",
				loc.getWorld().getName() + ";" + loc.getBlockX() + ";" + loc.getBlockY() + ";" + loc.getBlockZ());
		saveCfgFile();
	}

	public Location getStartLocation(String jobtype) {
		String[] loc = getCfgFile().getString(jobtype + "StartLocation").split(";");
		return new Location(Bukkit.getWorld(loc[0]), Double.parseDouble(loc[1]), Double.parseDouble(loc[2]),
				Double.parseDouble(loc[3]));
	}

	public Location getFirstCorner(String jobtype) {
		String[] loc = getCfgFile().getString(jobtype + "FirstCorner").split(";");
		return new Location(Bukkit.getWorld(loc[0]), Double.parseDouble(loc[1]), Double.parseDouble(loc[2]),
				Double.parseDouble(loc[3]));
	}

	public Location getSecondCorner(String jobtype) {
		String[] loc = getCfgFile().getString(jobtype + "SecondCorner").split(";");
		return new Location(Bukkit.getWorld(loc[0]), Double.parseDouble(loc[1]), Double.parseDouble(loc[2]),
				Double.parseDouble(loc[3]));
	}

	public Material getBlockTakeMaterial(String jobtype) {
		return Material.valueOf(getCfgFile().getString(jobtype + "BlockTake"));
	}

	public Material getBlockSetMaterial(String jobtype) {
		return Material.valueOf(getCfgFile().getString(jobtype + "BlockSet"));
	}

	public void setBlockTakeMaterial(String jobtype, Material mat) {
		getCfgFile().set(jobtype + "BlockTake", mat.toString());
		saveCfgFile();
	}

	public void setBlockSetMaterial(String jobtype, Material mat) {
		getCfgFile().set(jobtype + "BlockSet", mat.toString());
		saveCfgFile();
	}

	public String get(String path) {
		return getCfgFile().getString(path).replaceAll("&", "§");
	}

	public Double getD(String path) {
		return getCfgFile().getDouble(path);
	}
}
