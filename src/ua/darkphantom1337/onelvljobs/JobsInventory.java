package ua.darkphantom1337.onelvljobs;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.URL;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.Statistic;
import org.bukkit.boss.BossBar;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class JobsInventory implements Listener {

	private static Main plugin;

	public JobsInventory(Main plugin) {
		this.plugin = plugin;
	}

	public static void openJobMenu(Player komu) {
		UUID id = komu.getUniqueId();
		Inventory jobsmenu = Bukkit.createInventory(null, 9, "                §eМеню Работ");
		ItemStack chest = new ItemStack(Material.CHEST);
		ItemMeta meta = chest.getItemMeta();
		meta.setDisplayName(plugin.cfg.get("Inventory.ChestItemName").replaceAll("%job_name%",
				(plugin.data.getCurrentJobs(id).equals("NONE") ? ""
						: plugin.cfg.get(plugin.data.getCurrentJobs(id) + "JobName"))));
		meta.setLore(r(plugin.cfg.getL("Inventory.ChestItemLore"), id));
		chest.setItemMeta(meta);
		jobsmenu.setItem(1, chest);
		ItemStack expb = new ItemStack(Material.EXP_BOTTLE);
		meta = expb.getItemMeta();
		meta.setDisplayName(plugin.cfg.get("Inventory.BottleItemName"));
		meta.setLore(r(plugin.cfg.getL("Inventory.BottleItemLore"), id));
		expb.setItemMeta(meta);
		jobsmenu.setItem(4, expb);
		ItemStack wrb = new ItemStack(Material.BOOK);
		meta = wrb.getItemMeta();
		meta.setDisplayName(plugin.cfg.get("Inventory.BookItemName"));
		meta.setLore(r(plugin.cfg.getL("Inventory.BookItemLore"), id));
		wrb.setItemMeta(meta);
		jobsmenu.setItem(7, wrb);
		komu.openInventory(jobsmenu);
	}

	public static List<String> r(List<String> lore, UUID id) {
		List<String> nl = new ArrayList<String>();
		for (String s : lore) {
			s = s.replaceAll("&", "§").replaceAll("%level%", "" + plugin.data.getLevel(id)).replaceAll("%exp%",
					"" + plugin.data.getExp(id)).replaceAll("%wage%","" + plugin.cfg.getI("Levels." + plugin.data.getLevel(id) + ".BlockPrice"))
			.replaceAll("%expforlevel%","" + plugin.cfg.getI("Levels." + plugin.data.getLevel(id) + ".BlockExp"));
			nl.add(s);
		}
		return nl;
	}

	@SuppressWarnings("deprecation")
	@EventHandler
	public void onMenuClick(InventoryClickEvent e) {
		if (e.getClickedInventory() != null) {
			if (e.getClickedInventory().getSize() == 9) {
				if (e.getView().getTitle().equals("                §eМеню Работ")) {
					if (e.getCurrentItem() != null && e.getCurrentItem().hasItemMeta()
							&& e.getCurrentItem().getItemMeta().hasDisplayName()) {
						if (e.getCurrentItem().getItemMeta().hasDisplayName() && e.getCurrentItem().getItemMeta().getDisplayName().contains("Работа")) {
							String job = plugin.data.getCurrentJobs(e.getWhoClicked().getUniqueId());
							if (!job.equals("NONE")) {

								plugin.boss_bar.get(e.getWhoClicked().getUniqueId()).removePlayer((Player)e.getWhoClicked());
								plugin.action.remove(e.getWhoClicked().getUniqueId());
								plugin.data.setCurrentJob(e.getWhoClicked().getUniqueId(),"NONE");
								plugin.in_job.remove(e.getWhoClicked().getUniqueId());
								e.getWhoClicked().sendMessage(plugin.cfg.get(job + "ExitMsg"));
								((Player) e.getWhoClicked()).sendTitle(plugin.cfg.get(job + "ExitTitle"), plugin.cfg.get(job + "ExitSubTitle"));
							} else {
								e.getWhoClicked().setGameMode(GameMode.SURVIVAL);
								((Player) e.getWhoClicked()).setFlying(false);
								
								plugin.data.setCurrentJob(e.getWhoClicked().getUniqueId(), plugin.actual.get(e.getWhoClicked().getUniqueId()));
								plugin.setAction(e.getWhoClicked().getUniqueId(), "Take");
								BossBar bar = Bukkit.getServer().createBossBar(
										plugin.cfg
												.get(plugin.actual.get(e.getWhoClicked().getUniqueId()) + (plugin.getAction(e.getWhoClicked().getUniqueId()).equals("Take")
														? "BossbarTakeTitle"
														: "BossbarSetTitle")),
										plugin.cfg.getBarColor(plugin.actual.get(e.getWhoClicked().getUniqueId()) + "BossBarColor"),
										plugin.cfg.getBarStyle(plugin.actual.get(e.getWhoClicked().getUniqueId()) + "BossBarSegments"));
								bar.addPlayer((Player) e.getWhoClicked());
								plugin.boss_bar.put(e.getWhoClicked().getUniqueId(), bar);
								plugin.in_job.add(e.getWhoClicked().getUniqueId());
								e.getWhoClicked().sendMessage(plugin.cfg.get(plugin.actual.get(e.getWhoClicked().getUniqueId()) + "JoinMsg"));
								((Player) e.getWhoClicked()).sendTitle(plugin.cfg.get(plugin.actual.get(e.getWhoClicked().getUniqueId()) + "JoinTitle"),
										plugin.cfg.get(plugin.actual.get(e.getWhoClicked().getUniqueId()) + "JoinSubTitle"));
								plugin.cfg.addJobsAll();
							}
							e.getWhoClicked().closeInventory();
							return;
						}
						
					}
					e.setCancelled(true);
				}
			}
		}
	}

}
