package ua.darkphantom1337.onelvljobs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.boss.BossBar;
import org.bukkit.entity.Player;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

import net.milkbowl.vault.economy.Economy;

public class Main extends JavaPlugin {

	public ConfigFile cfg;
	public DataFile data;
	public HashMap<UUID, String> action = new HashMap<UUID, String>();
	public HashMap<UUID, String> actual = new HashMap<UUID, String>();
	public HashMap<UUID, BossBar> boss_bar = new HashMap<UUID, BossBar>();
	public List<UUID> in_job = new ArrayList<UUID>();
    public Economy econ = null;

	public void onEnable() {
		try {
			cfg = new ConfigFile(this);
			data = new DataFile(this);
			Bukkit.getPluginManager().registerEvents(new Events(this), this);
			Bukkit.getPluginManager().registerEvents(new JobsInventory(this), this);
			getCommand("jobs").setExecutor(new JobsCMD(this));
			startJobsGuardHandler();
			 if (!setupEconomy() ) {
				 getLogger().info(String.format("[%s] - Disabled due to no Vault dependency found!", getDescription().getName()));
		            getServer().getPluginManager().disablePlugin(this);
		            return;
		        }
			this.getLogger().info("Plugin succesfully enabled! // by DarkPhantom1337, 2020");
		} catch (Exception e) {
			e.printStackTrace();
			this.getLogger().fine("Error in enabling plugin! Plugin disabled.");
			this.setEnabled(false);
		}
	}

	public void onDisable() {
		this.getLogger().info("Plugin succesfully disabled! // by DarkPhantom1337, 2020");
	}

	public void startJobsGuardHandler() {
		new BukkitRunnable() {

			@Override
			public void run() {
				for (UUID id : in_job) {
					Player p = Bukkit.getPlayer(id);
					if (p.isOnline()) {
						String job = data.getCurrentJobs(id);
						Cuboid cub = new Cuboid(cfg.getFirstCorner(job), cfg.getSecondCorner(job));
						if (!cub.contains(Bukkit.getPlayer(id).getLocation())) {
							p.teleport(cfg.getStartLocation(job));
							p.sendMessage("§cВам запрещено выходить, пока Вы на работе!");
						}
						p.setFlying(false);
					} else
						in_job.remove(id);
				}
			}
		}.runTaskTimer(this, 20, 20);
	}

	public String getAction(UUID id) {
		return action.get(id);
	}

	public void setAction(UUID id, String action) {
		this.action.put(id, action);
	}

	public Boolean isSetAction(UUID id) {
		return action.containsKey(id);
	}
	
    private boolean setupEconomy() {
        if (getServer().getPluginManager().getPlugin("Vault") == null) {
            return false;
        }
        RegisteredServiceProvider<Economy> rsp = getServer().getServicesManager().getRegistration(Economy.class);
        if (rsp == null) {
            return false;
        }
        econ = rsp.getProvider();
        return econ != null;
    }

}
