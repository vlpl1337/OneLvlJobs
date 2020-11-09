package ua.darkphantom1337.onelvljobs;

import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.boss.BossBar;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class JobsCMD implements CommandExecutor {

	private Main plugin;

	public JobsCMD(Main plugin) {
		this.plugin = plugin;
	}

	@SuppressWarnings("deprecation")
	@Override
	public boolean onCommand(CommandSender sender, Command arg1, String arg2, String[] args) {
		if (sender instanceof Player) {
			if (args.length == 0) {
				if (plugin.data.getCurrentJobs(((Player) sender).getUniqueId()).equals("NONE")) {
					sender.sendMessage("§cИспользуйте §e/jobs <jobs_type>!");
					return true;
				} else {
					JobsInventory.openJobMenu((Player) sender);
				}
				return false;
			}
			if (args.length == 1) {
				if (args[0].equals("create")) {
					if (sender.hasPermission("jobs.create")) {
						sender.sendMessage("§cИспользуйте §e/jobs create <jobs_type>!");
						return false;
					} else {
						sender.sendMessage("§e[JOBS] §f-> §cУ вас нет права на выполнение этого действия!");
						return true;
					}
				}
				if (args[0].equals("stats") && sender.hasPermission("jobs.stats")){
					sender.sendMessage("§e[JOBS] §f-> §aУстроилось всего: §e" + plugin.cfg.getJobsAll());
					return true;
				}
				if (plugin.cfg.getL("EnabledJobs").contains(args[0])) {
					if (plugin.data.getCurrentJobs(((Player) sender).getUniqueId()).equals("NONE")) {
						plugin.data.setCurrentJob(((Player) sender).getUniqueId(), args[0]);
						plugin.setAction(((Player) sender).getUniqueId(), "Take");
						BossBar bar = Bukkit.getServer().createBossBar(
								plugin.cfg
										.get(args[0] + (plugin.getAction(((Player) sender).getUniqueId()).equals("Take")
												? "BossbarTakeTitle"
												: "BossbarSetTitle")),
								plugin.cfg.getBarColor(args[0] + "BossBarColor"),
								plugin.cfg.getBarStyle(args[0] + "BossBarSegments"));
						bar.addPlayer((Player) sender);
						plugin.boss_bar.put(((Player) sender).getUniqueId(), bar);
						plugin.in_job.add(((Player) sender).getUniqueId());
						sender.sendMessage(plugin.cfg.get(args[0] + "JoinMsg"));
						((Player) sender).sendTitle(plugin.cfg.get(args[0] + "JoinTitle"),
								plugin.cfg.get(args[0] + "JoinSubTitle"));
						plugin.cfg.addJobsAll();
						return true;
					} else {
						sender.sendMessage(
								"§e[JOBS] §f-> §cСначала увольтесь с текущей работы, после этого устройтесь на новую :-)");
						return true;
					}
				} else {
					sender.sendMessage("§e[JOBS] §f-> §cДанная работа сейчас не активна!");
					return true;
				}
			}
			if (args.length == 2) {
				if (args[0].equals("create")) {
					if (sender.hasPermission("jobs.create")) {
						if (plugin.cfg.getL("EnabledJobs").contains(args[1])) {
							plugin.cfg.setStartLocation(args[1], ((Player) sender).getLocation());
							Integer guard = plugin.cfg.getI(args[1] + "GuardRadius") / 2;
							plugin.cfg.setFirstCornterLocation(args[1],
									((Player) sender).getLocation().add(-guard, -guard, -guard));
							plugin.cfg.setSecondCornterLocation(args[1],
									((Player) sender).getLocation().add(guard, guard, guard));
							sender.sendMessage(
									"§e[JOBS] §f-> §aСтартовая локация для работы §e" + args[1] + "§a установлена!");
							sender.sendMessage(
									"§e[JOBS] §f-> §aДля просмотра статистики используйте /jobs stats");
							return false;
						} else {
							sender.sendMessage("§e[JOBS] §f-> §cДанная работа сейчас не активна! Добавье айди §e"
									+ args[1] + "§a в список EnabledJobs для включения!");
							return true;
						}
					} else {
						sender.sendMessage("§e[JOBS] §f-> §cУ вас нет права на выполнение этого действия!");
						return true;
					}
				}
			}
			sender.sendMessage("§e[JOBS] §f-> §aИспользуйте /jobs <ИмяРаботы> чтобы устроиться :-)");
			return false;
		} else {
			sender.sendMessage("§e[JOBS] §f-> §cКоманда только для игроков!");
			return false;
		}
	}

}
