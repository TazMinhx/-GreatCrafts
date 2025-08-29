package io.github.greatericontop.greatcrafts.folia;

import io.github.greatericontop.greatcrafts.GreatCrafts;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.scheduler.BukkitTask;

public class SchedulerUtil {

    private final GreatCrafts plugin;
    private final boolean isFolia;

    public SchedulerUtil(GreatCrafts plugin) {
        this.plugin = plugin;
        boolean folia;
        try {
            Class.forName("io.papermc.paper.threadedregions.RegionizedServer");
            folia = true;
        } catch (ClassNotFoundException e) {
            folia = false;
        }
        this.isFolia = folia;
    }

    public BukkitTask runTask(Runnable runnable) {
        if (isFolia) {
            return Bukkit.getGlobalRegionScheduler().run(plugin, task -> runnable.run());
        } else {
            return Bukkit.getScheduler().runTask(plugin, runnable);
        }
    }

    public BukkitTask runTaskLater(Runnable runnable, long delay) {
        if (isFolia) {
            return Bukkit.getGlobalRegionScheduler().runDelayed(plugin, task -> runnable.run(), delay);
        } else {
            return Bukkit.getScheduler().runTaskLater(plugin, runnable, delay);
        }
    }

    public BukkitTask runTaskTimer(Runnable runnable, long delay, long period) {
        if (isFolia) {
            return Bukkit.getGlobalRegionScheduler().runAtFixedRate(plugin, task -> runnable.run(), delay, period);
        } else {
            return Bukkit.getScheduler().runTaskTimer(plugin, runnable, delay, period);
        }
    }

        public BukkitTask runTaskAsynchronously(Runnable runnable) {
        if (isFolia) {
            return Bukkit.getAsyncScheduler().runNow(plugin, task -> runnable.run());
        } else {
            return Bukkit.getScheduler().runTaskAsynchronously(plugin, runnable);
        }
    }

    public BukkitTask runTaskLaterAsynchronously(Runnable runnable, long delay) {
        if (isFolia) {
            return Bukkit.getAsyncScheduler().runDelayed(plugin, task -> runnable.run(), delay * 50, java.util.concurrent.TimeUnit.MILLISECONDS);
        } else {
            return Bukkit.getScheduler().runTaskLaterAsynchronously(plugin, runnable, delay);
        }
    }

    public BukkitTask runTaskTimerAsynchronously(Runnable runnable, long delay, long period) {
        if (isFolia) {
             return Bukkit.getAsyncScheduler().runAtFixedRate(plugin, task -> runnable.run(), delay * 50, period * 50, java.util.concurrent.TimeUnit.MILLISECONDS);
        } else {
            return Bukkit.getScheduler().runTaskTimerAsynchronously(plugin, runnable, delay, period);
        }
    }

    public void runTaskAtLocation(Location location, Runnable runnable) {
        if (isFolia) {
            Bukkit.getRegionScheduler().run(plugin, location, task -> runnable.run());
        } else {
            Bukkit.getScheduler().runTask(plugin, runnable);
        }
    }
    
    public void runTaskOnEntity(Entity entity, Runnable runnable) {
        if (isFolia) {
            entity.getScheduler().run(plugin, task -> runnable.run(), null);
        } else {
            Bukkit.getScheduler().runTask(plugin, runnable);
        }
    }

}