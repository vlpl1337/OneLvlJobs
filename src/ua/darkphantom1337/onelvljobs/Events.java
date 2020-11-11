package ua.darkphantom1337.onelvljobs;

import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.boss.BossBar;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerToggleSprintEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;

import com.destroystokyo.paper.event.player.PlayerJumpEvent;

public class Events implements Listener {

	private Main plugin;

	public Events(Main plugin) {
		this.plugin = plugin;
	}

	@EventHandler
	public void onPlayerJoin(PlayerJoinEvent e) {
		Player p = e.getPlayer();
		UUID id = p.getUniqueId();
		if (!plugin.data.isLevelSet(id)) {
			plugin.data.setLevel(id, 1);
			plugin.data.setExp(id, 0);
			plugin.data.setCurrentJob(id, "NONE");
		} else {
			String job = plugin.data.getCurrentJobs(id);
			if (!job.equals("NONE")) {
				if (!plugin.isSetAction(id))
					plugin.setAction(id, "Take");
				BossBar bar = Bukkit.getServer().createBossBar(
						plugin.cfg.get(
								job + (plugin.getAction(id).equals("Take") ? "BossbarTakeTitle" : "BossbarSetTitle")),
						plugin.cfg.getBarColor(job + "BossBarColor"), plugin.cfg.getBarStyle(job + "BossBarSegments"));
				bar.addPlayer(p);
				plugin.boss_bar.put(id, bar);
				plugin.in_job.add(id);
				p.sendMessage("§aС возращением на работу!");
			}
		}
	}

	@EventHandler
	public void onPlayerQuit(PlayerQuitEvent e) {
		Player p = e.getPlayer();
		UUID id = p.getUniqueId();
		if (plugin.in_job.contains(id)) {
			plugin.in_job.remove(id);
		}
		if (plugin.boss_bar.containsKey(id)) {
			plugin.boss_bar.remove(id);
		}
	}

	@EventHandler
	public void onJump(PlayerJumpEvent e) {
		if (plugin.in_job.contains(e.getPlayer().getUniqueId()) && !plugin.getAction(e.getPlayer().getUniqueId()).equals("Take")) {
			e.getPlayer().sendMessage("§cВам запрещено прыгать, когда несешь товар!");
			e.setCancelled(true);
		}
	}
 
	@EventHandler
	public void onCmd(PlayerCommandPreprocessEvent e) {
		if (plugin.in_job.contains(e.getPlayer().getUniqueId()) && !e.getMessage().split(" ")[0].contains("jobs")) {
			e.getPlayer().sendMessage("§cКоманды не доступны во время работы!");
			e.setCancelled(true);
		}
	}

	@SuppressWarnings("deprecation")
	@EventHandler
	public void onPlayerClick(PlayerInteractEvent e) {
		if (e.getAction() == Action.LEFT_CLICK_BLOCK || e.getAction() == Action.RIGHT_CLICK_BLOCK) {
			Player p = e.getPlayer();
			UUID id = p.getUniqueId();
			if (plugin.in_job.contains(id)) {
				String job = plugin.data.getCurrentJobs(id);
				if (e.getClickedBlock() != null) {
					if (plugin.getAction(id).equals("Take")) {
						if (e.getClickedBlock().getType().equals(plugin.cfg.getBlockTakeMaterial(job))) {
							plugin.boss_bar.get(id).setTitle(plugin.cfg.get(job + "BossbarSetTitle"));
							plugin.setAction(id, "Set");
							p.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, 9999999, 1));
							e.setCancelled(true);
						}
					} else {
						if (e.getClickedBlock().getType().equals(plugin.cfg.getBlockSetMaterial(job))) {
							e.setCancelled(true);
							plugin.boss_bar.get(id).setTitle(plugin.cfg.get(job + "BossbarTakeTitle"));
							plugin.setAction(id, "Take");
							p.removePotionEffect(PotionEffectType.SLOW);
							if (plugin.data.getExp(id) + plugin.cfg.getBlockExp(plugin.data.getLevel(id)) >= plugin.cfg
									.getExpToNextLevel(plugin.data.getLevel(id))) {
								plugin.data.setLevel(id, plugin.data.getLevel(id) + 1);
								plugin.data.setExp(id, 0);
								BossBar bar = Bukkit.getServer().createBossBar(
										plugin.cfg.get("NewLvlBossBarTitle").replaceAll("%level%",
												"" + plugin.data.getLevel(id)),
										plugin.cfg.getBarColor("NewLvlBossBarColor"),
										plugin.cfg.getBarStyle("NewLvlBossBarSegments"));
								p.sendMessage("§aПоздравляем! У вас новый уровень!");
								bar.addPlayer(p);
								bar.setProgress(1.0);
								new BukkitRunnable() {

									@Override
									public void run() {
										if (bar.getProgress() - 0.1 <= 0.0) {
											bar.removeAll();
											this.cancel();
										} else {
											bar.setProgress(bar.getProgress() - 0.1);
										}
									}
								}.runTaskTimer(plugin, 1, 20);
							} else {
								plugin.econ.depositPlayer(p.getName(),
										plugin.cfg.getBlockPrice(plugin.data.getLevel(id)));
								plugin.data.setExp(id,
										plugin.data.getExp(id) + plugin.cfg.getBlockExp(plugin.data.getLevel(id)));
								p.sendMessage("§aУспешно! Вам начислено "
										+ plugin.cfg.getBlockExp(plugin.data.getLevel(id)) + " опыта и "
										+ plugin.cfg.getBlockPrice(plugin.data.getLevel(id)) + " денег!");
							}
						}
					}
				}
			}
		}
	}
}
